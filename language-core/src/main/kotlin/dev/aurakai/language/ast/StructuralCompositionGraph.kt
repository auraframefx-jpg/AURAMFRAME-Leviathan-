package dev.aurakai.language.ast

import dev.aurakai.language.UnicodeSequenceSnapshot
import java.util.Collections

/**
 * UTF-16 half-open span into the exact immutable source snapshot.
 *
 * This structural projection deliberately carries no rune identity, lexical claim,
 * epistemic status, geometry, or provenance interpretation.
 */
data class StructuralSourceSpan(
    val startUtf16: Int,
    val endUtf16Exclusive: Int
) {
    init {
        require(startUtf16 >= 0)
        require(endUtf16Exclusive >= startUtf16)
    }
}

enum class StructuralCompositionNodeKind {
    ROOT,
    SEGMENT,
    GROUP,
    APPLICATION
}

enum class StructuralCompositionEdgeKind {
    SEQUENCE,
    MEMBER,
    OPERAND
}

data class StructuralCompositionNode(
    val id: String,
    val kind: StructuralCompositionNodeKind,
    val rawText: String,
    val span: StructuralSourceSpan
)

data class StructuralCompositionEdge(
    val fromNodeId: String,
    val toNodeId: String,
    val kind: StructuralCompositionEdgeKind,
    val order: Int
) {
    init {
        require(order >= 0)
    }
}

/**
 * Immutable, ordered structural view over one exact Unicode source snapshot.
 *
 * Nodes contain only source text, UTF-16 spans, and structural roles. Recognition
 * and unresolved classifications remain in the AST/tokenization result; lexical
 * interpretation and geometric projection are separate operations.
 */
class StructuralCompositionGraph internal constructor(
    val source: UnicodeSequenceSnapshot,
    nodes: List<StructuralCompositionNode>,
    edges: List<StructuralCompositionEdge>
) {
    val nodes: List<StructuralCompositionNode> =
        Collections.unmodifiableList(ArrayList(nodes))
    val edges: List<StructuralCompositionEdge> =
        Collections.unmodifiableList(ArrayList(edges))

    fun node(id: String): StructuralCompositionNode? =
        nodes.firstOrNull { it.id == id }
}

/**
 * Projects ordered structure from an existing AST without copying rune identities,
 * epistemic statuses, lexical meanings, or geometric results into the graph.
 *
 * The AST remains the recognition-bearing representation. This graph is an
 * additive structural projection and does not resolve or reclassify any segment.
 */
object StructuralCompositionGraphBuilder {
    const val ROOT_NODE_ID = "root"

    fun build(composition: AstCompositionResult): StructuralCompositionGraph =
        build(composition.source, composition.program)

    fun build(
        source: UnicodeSequenceSnapshot,
        program: ProgramNode
    ): StructuralCompositionGraph {
        val rootSpan = toSpan(program.span)
        require(rootSpan == StructuralSourceSpan(0, source.utf16Length)) {
            "Program span must cover the exact captured source."
        }

        val nodes = mutableListOf<StructuralCompositionNode>()
        val edges = mutableListOf<StructuralCompositionEdge>()

        nodes += StructuralCompositionNode(
            id = ROOT_NODE_ID,
            kind = StructuralCompositionNodeKind.ROOT,
            rawText = source.rawText,
            span = rootSpan
        )

        fun sourceSlice(span: StructuralSourceSpan): String {
            require(span.endUtf16Exclusive <= source.utf16Length) {
                "AST span exceeds the captured UTF-16 source length."
            }
            return source.rawText.substring(span.startUtf16, span.endUtf16Exclusive)
        }

        fun appendExpression(
            id: String,
            expression: RuneExpressionNode
        ): StructuralCompositionNode {
            val span = toSpan(expression.span)
            val raw = sourceSlice(span)
            val kind = when (expression) {
                is RuneLiteralNode -> {
                    require(raw == expression.rune.surfaceForm) {
                        "Recognized AST segment does not match its exact source slice."
                    }
                    StructuralCompositionNodeKind.SEGMENT
                }
                is UnresolvedSegmentNode -> {
                    require(raw == expression.rawText) {
                        "Unresolved AST segment does not match its exact source slice."
                    }
                    StructuralCompositionNodeKind.SEGMENT
                }
                is CompoundRuneNode -> {
                    require(raw == expression.compoundRune.surfaceForm) {
                        "Compound AST node does not match its exact source slice."
                    }
                    var expectedStart = span.startUtf16
                    val reconstructed = buildString {
                        expression.atomicConstituents.forEach { atom ->
                            val atomSpan = toSpan(atom.span)
                            require(
                                atomSpan.startUtf16 == expectedStart &&
                                    atomSpan.endUtf16Exclusive <= span.endUtf16Exclusive
                            ) {
                                "Group members must be contiguous, ordered, and contained by the group span."
                            }
                            append(sourceSlice(atomSpan))
                            expectedStart = atomSpan.endUtf16Exclusive
                        }
                    }
                    require(
                        expression.atomicConstituents.isNotEmpty() &&
                            expectedStart == span.endUtf16Exclusive &&
                            reconstructed == raw
                    ) {
                        "Ordered group members must reproduce the exact group source."
                    }
                    StructuralCompositionNodeKind.GROUP
                }
                is OperatorApplicationNode -> {
                    val operandSpan = toSpan(expression.operand.span)
                    require(
                        operandSpan.startUtf16 >= span.startUtf16 &&
                            operandSpan.endUtf16Exclusive <= span.endUtf16Exclusive
                    ) {
                        "Application operand must be contained by its application span."
                    }
                    StructuralCompositionNodeKind.APPLICATION
                }
            }

            val node = StructuralCompositionNode(id, kind, raw, span)
            nodes += node

            when (expression) {
                is CompoundRuneNode -> expression.atomicConstituents.forEachIndexed { order, atom ->
                    val childId = "$id/member-$order"
                    appendExpression(childId, atom)
                    edges += StructuralCompositionEdge(
                        id, childId, StructuralCompositionEdgeKind.MEMBER, order
                    )
                }
                is OperatorApplicationNode -> {
                    val operandId = "$id/operand"
                    appendExpression(operandId, expression.operand)
                    edges += StructuralCompositionEdge(
                        id, operandId, StructuralCompositionEdgeKind.OPERAND, 0
                    )
                }
                is RuneLiteralNode, is UnresolvedSegmentNode -> Unit
            }
            return node
        }

        program.statements.forEachIndexed { order, statement ->
            val expressionStatement = statement as? ExpressionStatement
                ?: throw IllegalArgumentException("Unsupported Rune statement node.")
            require(toSpan(expressionStatement.expression.span) == toSpan(statement.span)) {
                "Expression and statement spans must match."
            }
            val expressionId = "$ROOT_NODE_ID/segment-$order"
            appendExpression(expressionId, expressionStatement.expression)
            edges += StructuralCompositionEdge(
                ROOT_NODE_ID, expressionId, StructuralCompositionEdgeKind.SEQUENCE, order
            )
        }

        return StructuralCompositionGraph(source, nodes, edges)
    }

    private fun toSpan(range: IntRange): StructuralSourceSpan =
        if (range.isEmpty()) StructuralSourceSpan(0, 0)
        else StructuralSourceSpan(range.first, range.last + 1)
}
