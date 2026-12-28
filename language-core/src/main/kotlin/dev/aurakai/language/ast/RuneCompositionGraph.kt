package dev.aurakai.language.ast

import dev.aurakai.language.UnicodeSequenceSnapshot
import java.util.Collections

/** Half-open UTF-16 source span into the exact captured JVM String. */
data class SourceSpan(val startUtf16: Int, val endUtf16Exclusive: Int) {
    init {
        require(startUtf16 >= 0)
        require(endUtf16Exclusive >= startUtf16)
    }
}

/** Structural roles only; recognition and unresolved status remain on the AST. */
enum class CompositionNodeKind {
    ROOT,
    SEGMENT,
    GROUP,
    APPLICATION
}

enum class CompositionEdgeKind {
    SEQUENCE,
    MEMBER,
    OPERAND
}

data class CompositionGraphNode(
    val id: String,
    val kind: CompositionNodeKind,
    val rawText: String,
    val span: SourceSpan
)

data class CompositionGraphEdge(
    val fromNodeId: String,
    val toNodeId: String,
    val kind: CompositionEdgeKind,
    val order: Int
)

/**
 * Immutable structural projection of a Rune AST.
 *
 * The source snapshot owns exact Unicode source identity. Graph nodes and edges
 * carry only raw source slices, UTF-16 spans, structural roles, and ordered
 * relationships. Rune identity, lexical claims, unresolved status, geometry,
 * semantic interpretation, provenance, authority, and execution remain outside
 * this projection.
 */
class RuneCompositionGraph internal constructor(
    val source: UnicodeSequenceSnapshot,
    nodes: List<CompositionGraphNode>,
    edges: List<CompositionGraphEdge>
) {
    val nodes: List<CompositionGraphNode> =
        Collections.unmodifiableList(ArrayList(nodes))
    val edges: List<CompositionGraphEdge> =
        Collections.unmodifiableList(ArrayList(edges))

    fun node(id: String): CompositionGraphNode? = nodes.firstOrNull { it.id == id }
}

object RuneCompositionGraphBuilder {
    const val ROOT_NODE_ID = "root"

    fun build(source: UnicodeSequenceSnapshot, program: ProgramNode): RuneCompositionGraph {
        val sourceText = source.rawText
        val rootSpan = toSpan(program.span)
        require(rootSpan == SourceSpan(0, source.utf16Length)) {
            "Program span must cover the exact captured source."
        }

        val nodes = mutableListOf<CompositionGraphNode>()
        val edges = mutableListOf<CompositionGraphEdge>()
        nodes += CompositionGraphNode(
            id = ROOT_NODE_ID,
            kind = CompositionNodeKind.ROOT,
            rawText = sourceText,
            span = rootSpan
        )

        fun appendExpression(id: String, expression: RuneExpressionNode): CompositionGraphNode {
            val span = toSpan(expression.span)
            val raw = sourceText.slice(span)
            val node = when (expression) {
                is RuneLiteralNode -> {
                    require(raw == expression.rune.surfaceForm) {
                        "Atomic AST source slice does not match its exact recognized surface."
                    }
                    CompositionGraphNode(id, CompositionNodeKind.SEGMENT, raw, span)
                }
                is CompoundRuneNode -> {
                    require(raw == expression.compoundRune.surfaceForm) {
                        "Compound AST source slice does not match its exact recognized surface."
                    }
                    var expectedStart = span.startUtf16
                    val constituentSurface = buildString {
                        expression.atomicConstituents.forEach { atom ->
                            val atomSpan = toSpan(atom.span)
                            require(atomSpan.startUtf16 == expectedStart &&
                                atomSpan.endUtf16Exclusive <= span.endUtf16Exclusive) {
                                "Member spans must be contiguous, ordered, and contained by the group span."
                            }
                            append(atom.rune.surfaceForm)
                            expectedStart = atomSpan.endUtf16Exclusive
                        }
                    }
                    require(expectedStart == span.endUtf16Exclusive && constituentSurface == raw) {
                        "Ordered member spans and surfaces must reproduce the exact group source."
                    }
                    CompositionGraphNode(id, CompositionNodeKind.GROUP, raw, span)
                }
                is UnresolvedSegmentNode -> {
                    require(raw == expression.rawText) {
                        "Unresolved AST source slice must remain exact."
                    }
                    CompositionGraphNode(id, CompositionNodeKind.SEGMENT, raw, span)
                }
                is OperatorApplicationNode -> {
                    val operandSpan = toSpan(expression.operand.span)
                    require(operandSpan.startUtf16 >= span.startUtf16 &&
                        operandSpan.endUtf16Exclusive <= span.endUtf16Exclusive) {
                        "Application operand span must be contained by its application span."
                    }
                    CompositionGraphNode(id, CompositionNodeKind.APPLICATION, raw, span)
                }
            }
            nodes += node

            when (expression) {
                is CompoundRuneNode -> expression.atomicConstituents.forEachIndexed { order, atom ->
                    val memberId = "$id/member-$order"
                    appendExpression(memberId, atom)
                    edges += CompositionGraphEdge(id, memberId, CompositionEdgeKind.MEMBER, order)
                }
                is OperatorApplicationNode -> {
                    val operandId = "$id/operand"
                    appendExpression(operandId, expression.operand)
                    edges += CompositionGraphEdge(id, operandId, CompositionEdgeKind.OPERAND, 0)
                }
                else -> Unit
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
            edges += CompositionGraphEdge(
                ROOT_NODE_ID, expressionId, CompositionEdgeKind.SEQUENCE, order
            )
        }

        return RuneCompositionGraph(source, nodes, edges)
    }

    private fun toSpan(range: IntRange): SourceSpan =
        SourceSpan(range.first, range.last + 1)

    private fun String.slice(span: SourceSpan): String {
        require(span.endUtf16Exclusive <= length) {
            "AST source span exceeds captured UTF-16 source length."
        }
        return substring(span.startUtf16, span.endUtf16Exclusive)
    }
}
