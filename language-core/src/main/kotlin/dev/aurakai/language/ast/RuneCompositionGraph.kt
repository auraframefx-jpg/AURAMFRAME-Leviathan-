package dev.aurakai.language.ast

import dev.aurakai.language.MappingEpistemicStatus
import dev.aurakai.language.NineRune
import dev.aurakai.language.RuneSymbolIdentity
import dev.aurakai.language.UnicodeSequenceSnapshot
import java.util.Collections

/** Half-open UTF-16 source span into the exact captured JVM String. */
data class SourceSpan(val startUtf16: Int, val endUtf16Exclusive: Int) {
    init {
        require(startUtf16 >= 0)
        require(endUtf16Exclusive >= startUtf16)
    }
}

enum class CompositionNodeKind {
    PROGRAM,
    ATOMIC_RUNE,
    COMPOUND_RUNE,
    UNRESOLVED_SEGMENT,
    OPERATOR_APPLICATION
}

enum class CompositionEdgeKind {
    SEQUENCE,
    CONSTITUENT,
    OPERAND
}

data class CompositionGraphNode(
    val id: String,
    val kind: CompositionNodeKind,
    val rawText: String,
    val span: SourceSpan,
    val runeIdentity: NineRune? = null,
    val operator: RuneOperator? = null,
    val epistemicStatus: MappingEpistemicStatus? = null,
    /** Exact source identity; independent of recognition, lexical claims, geometry, or status. */
    val exactSurfaceIdentity: RuneSymbolIdentity? =
        rawText.takeIf { it.isNotEmpty() }?.let { RuneSymbolIdentity.capture(it) }
) {
    init {
        val expectedIdentity = rawText
            .takeIf { it.isNotEmpty() }
            ?.let { RuneSymbolIdentity.capture(it) }
        require(exactSurfaceIdentity == expectedIdentity) {
            "Exact surface identity must match rawText; non-empty surfaces require an identity."
        }
    }
}

data class CompositionGraphEdge(
    val fromNodeId: String,
    val toNodeId: String,
    val kind: CompositionEdgeKind,
    val order: Int
)

/**
 * Immutable structural projection of a Rune AST. The Unicode snapshot is the
 * lossless source identity record; graph edges preserve structural order only.
 * No geometry, semantic interpretation, resolution, authority, or execution occurs.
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
    const val PROGRAM_NODE_ID = "program"

    fun build(source: UnicodeSequenceSnapshot, program: ProgramNode): RuneCompositionGraph {
        val sourceText = source.rawText
        val programSpan = toSpan(program.span)
        require(programSpan == SourceSpan(0, source.utf16Length)) {
            "Program span must cover the exact captured source."
        }

        val nodes = mutableListOf<CompositionGraphNode>()
        val edges = mutableListOf<CompositionGraphEdge>()
        nodes += CompositionGraphNode(
            id = PROGRAM_NODE_ID,
            kind = CompositionNodeKind.PROGRAM,
            rawText = sourceText,
            span = programSpan
        )

        fun appendExpression(id: String, expression: RuneExpressionNode): CompositionGraphNode {
            val span = toSpan(expression.span)
            val raw = sourceText.slice(span)
            val node = when (expression) {
                is RuneLiteralNode -> {
                    require(raw == expression.rune.surfaceForm) {
                        "Atomic rune source slice does not match its exact surface form."
                    }
                    CompositionGraphNode(
                        id, CompositionNodeKind.ATOMIC_RUNE, raw, span,
                        runeIdentity = expression.rune,
                        epistemicStatus = expression.epistemicStatus
                    )
                }
                is CompoundRuneNode -> {
                    require(raw == expression.compoundRune.surfaceForm) {
                        "Compound rune source slice does not match its exact surface form."
                    }
                    var expectedStart = span.startUtf16
                    val constituentSurface = buildString {
                        expression.atomicConstituents.forEach { atom ->
                            val atomSpan = toSpan(atom.span)
                            require(atomSpan.startUtf16 == expectedStart &&
                                atomSpan.endUtf16Exclusive <= span.endUtf16Exclusive) {
                                "Constituent spans must be contiguous, ordered, and contained by the compound span."
                            }
                            append(atom.rune.surfaceForm)
                            expectedStart = atomSpan.endUtf16Exclusive
                        }
                    }
                    require(expectedStart == span.endUtf16Exclusive && constituentSurface == raw) {
                        "Ordered constituent spans and surfaces must reproduce the exact compound source."
                    }
                    CompositionGraphNode(
                        id, CompositionNodeKind.COMPOUND_RUNE, raw, span,
                        runeIdentity = expression.compoundRune,
                        epistemicStatus = expression.epistemicStatus
                    )
                }
                is UnresolvedSegmentNode -> {
                    require(raw == expression.rawText) {
                        "Unresolved source slice must remain exact."
                    }
                    CompositionGraphNode(
                        id, CompositionNodeKind.UNRESOLVED_SEGMENT, raw, span,
                        epistemicStatus = MappingEpistemicStatus.UNRESOLVED
                    )
                }
                is OperatorApplicationNode -> {
                    val operandSpan = toSpan(expression.operand.span)
                    require(operandSpan.startUtf16 >= span.startUtf16 &&
                        operandSpan.endUtf16Exclusive <= span.endUtf16Exclusive) {
                        "Operator operand span must be contained by its application span."
                    }
                    CompositionGraphNode(
                        id, CompositionNodeKind.OPERATOR_APPLICATION, raw, span,
                        operator = expression.operator,
                        epistemicStatus = expression.epistemicStatus
                    )
                }
            }
            nodes += node

            when (expression) {
                is CompoundRuneNode -> expression.atomicConstituents.forEachIndexed { order, atom ->
                    val atomId = "$id/constituent-$order"
                    appendExpression(atomId, atom)
                    edges += CompositionGraphEdge(id, atomId, CompositionEdgeKind.CONSTITUENT, order)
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
            val expressionId = "$PROGRAM_NODE_ID/statement-$order"
            appendExpression(expressionId, expressionStatement.expression)
            edges += CompositionGraphEdge(
                PROGRAM_NODE_ID, expressionId, CompositionEdgeKind.SEQUENCE, order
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
