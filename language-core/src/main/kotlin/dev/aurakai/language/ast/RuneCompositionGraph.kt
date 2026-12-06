package dev.aurakai.language.ast

import dev.aurakai.language.MappingEpistemicStatus
import dev.aurakai.language.NineRune
import dev.aurakai.language.UnicodeSequenceSnapshot
import java.util.Collections

/**
 * Half-open UTF-16 source span. Offsets refer to the exact captured JVM String;
 * they are not grapheme-cluster indices.
 */
data class SourceSpan(
    val startUtf16: Int,
    val endUtf16Exclusive: Int
) {
    init {
        require(startUtf16 >= 0)
        require(endUtf16Exclusive >= startUtf16)
    }
}

enum class CompositionNodeKind {
    PROGRAM,
    ATOMIC_RUNE,
    COMPOUND_RUNE,
    UNRESOLVED_SEGMENT
}

enum class CompositionEdgeKind {
    SEQUENCE,
    CONSTITUENT
}

data class CompositionGraphNode(
    val id: String,
    val kind: CompositionNodeKind,
    val rawText: String,
    val span: SourceSpan,
    val runeIdentity: NineRune? = null,
    val epistemicStatus: MappingEpistemicStatus? = null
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
 * The source snapshot remains the lossless Unicode identity record. Nodes retain
 * exact source slices and AST classification; edges retain order and relation.
 * This graph does not project geometry, interpret lexical meaning, resolve unknown
 * symbols, or confer authority.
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

/**
 * Builds an ordered composition graph from an already parsed AST and the exact
 * source snapshot from which that AST was produced.
 */
object RuneCompositionGraphBuilder {
    const val PROGRAM_NODE_ID = "program"

    fun build(
        source: UnicodeSequenceSnapshot,
        program: ProgramNode
    ): RuneCompositionGraph {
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

        program.statements.forEachIndexed { statementOrder, statement ->
            val expressionStatement = statement as? ExpressionStatement
                ?: throw IllegalArgumentException("Unsupported Rune statement node.")
            val expression = expressionStatement.expression
            val expressionSpan = toSpan(expression.span)
            require(expressionSpan == toSpan(statement.span)) {
                "Expression and statement spans must match."
            }
            val expressionText = sourceText.slice(expressionSpan)

            val expressionId = "$PROGRAM_NODE_ID/statement-$statementOrder"
            when (expression) {
                is RuneLiteralNode -> {
                    require(expressionText == expression.rune.surfaceForm) {
                        "Atomic rune source slice does not match its exact surface form."
                    }
                    nodes += CompositionGraphNode(
                        id = expressionId,
                        kind = CompositionNodeKind.ATOMIC_RUNE,
                        rawText = expressionText,
                        span = expressionSpan,
                        runeIdentity = expression.rune,
                        epistemicStatus = expression.epistemicStatus
                    )
                }
                is CompoundRuneNode -> {
                    require(expressionText == expression.compoundRune.surfaceForm) {
                        "Compound rune source slice does not match its exact surface form."
                    }
                    require(expression.atomicConstituents.joinToString("") { it.rune.surfaceForm } == expressionText) {
                        "Ordered constituents must reproduce the exact compound surface."
                    }
                    nodes += CompositionGraphNode(
                        id = expressionId,
                        kind = CompositionNodeKind.COMPOUND_RUNE,
                        rawText = expressionText,
                        span = expressionSpan,
                        runeIdentity = expression.compoundRune,
                        epistemicStatus = expression.epistemicStatus
                    )
                    expression.atomicConstituents.forEachIndexed { constituentOrder, atom ->
                        val atomSpan = toSpan(atom.span)
                        val atomText = sourceText.slice(atomSpan)
                        require(atomText == atom.rune.surfaceForm) {
                            "Constituent source slice does not match its exact rune surface."
                        }
                        val atomId = "$expressionId/constituent-$constituentOrder"
                        nodes += CompositionGraphNode(
                            id = atomId,
                            kind = CompositionNodeKind.ATOMIC_RUNE,
                            rawText = atomText,
                            span = atomSpan,
                            runeIdentity = atom.rune,
                            epistemicStatus = atom.epistemicStatus
                        )
                        edges += CompositionGraphEdge(
                            fromNodeId = expressionId,
                            toNodeId = atomId,
                            kind = CompositionEdgeKind.CONSTITUENT,
                            order = constituentOrder
                        )
                    }
                }
                is UnresolvedSegmentNode -> {
                    require(expressionText == expression.rawText) {
                        "Unresolved source slice must remain byte-for-code-unit exact."
                    }
                    nodes += CompositionGraphNode(
                        id = expressionId,
                        kind = CompositionNodeKind.UNRESOLVED_SEGMENT,
                        rawText = expressionText,
                        span = expressionSpan,
                        epistemicStatus = MappingEpistemicStatus.UNRESOLVED
                    )
                }
            }
            edges += CompositionGraphEdge(
                fromNodeId = PROGRAM_NODE_ID,
                toNodeId = expressionId,
                kind = CompositionEdgeKind.SEQUENCE,
                order = statementOrder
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
