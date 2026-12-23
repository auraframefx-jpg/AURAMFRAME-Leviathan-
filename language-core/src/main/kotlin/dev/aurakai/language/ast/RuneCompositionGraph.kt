package dev.aurakai.language.ast

import dev.aurakai.language.MappingEpistemicStatus
import dev.aurakai.language.NineRune
import java.util.Collections

/**
 * Structural classification only. This graph does not infer lexical meaning,
 * geometric form, function inheritance, lifecycle, or authority.
 */
enum class CompositionNodeKind {
    RUNE_LITERAL,
    COMPOUND_RUNE,
    UNRESOLVED_SEGMENT,
    OPERATOR_APPLICATION
}

/**
 * A value-only graph node. [sourceSpan] retains RuneAst's UTF-16 source offsets.
 * [sourceOrder] is the deterministic insertion order in the graph snapshot.
 */
data class CompositionGraphNode(
    val id: Int,
    val sourceOrder: Int,
    val kind: CompositionNodeKind,
    val surface: String,
    val sourceSpan: IntRange,
    val runeIdentity: NineRune?,
    val epistemicStatus: MappingEpistemicStatus
)

/** Ordered parent-to-constituent relation; ordinal is zero-based within its parent. */
data class CompositionGraphEdge(
    val parentNodeId: Int,
    val constituentNodeId: Int,
    val ordinal: Int
)

/**
 * Immutable ordered structural projection of a parsed program.
 *
 * Compound identity remains on the parent node; its atomic sequence is represented
 * by ordered outgoing edges. Operator applications retain their operand as an ordered
 * child edge, recursively preserving the operand structure. Unresolved source remains
 * a node with UNRESOLVED status. No geometric projection or semantic interpretation
 * is performed here.
 */
class RuneCompositionGraph private constructor(
    nodes: List<CompositionGraphNode>,
    edges: List<CompositionGraphEdge>,
    rootNodeIds: List<Int>
) {
    val nodes: List<CompositionGraphNode> =
        Collections.unmodifiableList(ArrayList(nodes))
    val edges: List<CompositionGraphEdge> =
        Collections.unmodifiableList(ArrayList(edges))
    val rootNodeIds: List<Int> =
        Collections.unmodifiableList(ArrayList(rootNodeIds))

    fun constituentsOf(parentNodeId: Int): List<CompositionGraphNode> {
        val byId = nodes.associateBy { it.id }
        return Collections.unmodifiableList(
            edges.asSequence()
                .filter { it.parentNodeId == parentNodeId }
                .sortedBy { it.ordinal }
                .mapNotNull { byId[it.constituentNodeId] }
                .toList()
        )
    }

    companion object {
        fun from(program: ProgramNode): RuneCompositionGraph {
            val nodes = ArrayList<CompositionGraphNode>()
            val edges = ArrayList<CompositionGraphEdge>()
            val roots = ArrayList<Int>()

            fun addNode(
                kind: CompositionNodeKind,
                surface: String,
                span: IntRange,
                rune: NineRune?,
                status: MappingEpistemicStatus
            ): Int {
                val id = nodes.size
                nodes += CompositionGraphNode(
                    id = id,
                    sourceOrder = id,
                    kind = kind,
                    surface = surface,
                    sourceSpan = span,
                    runeIdentity = rune,
                    epistemicStatus = status
                )
                return id
            }

            fun addExpression(expression: RuneExpressionNode): Int {
                val parentId = when (expression) {
                    is RuneLiteralNode -> addNode(
                        CompositionNodeKind.RUNE_LITERAL,
                        expression.rune.surfaceForm,
                        expression.span,
                        expression.rune,
                        expression.epistemicStatus
                    )
                    is CompoundRuneNode -> addNode(
                        CompositionNodeKind.COMPOUND_RUNE,
                        expression.compoundRune.surfaceForm,
                        expression.span,
                        expression.compoundRune,
                        expression.epistemicStatus
                    )
                    is UnresolvedSegmentNode -> addNode(
                        CompositionNodeKind.UNRESOLVED_SEGMENT,
                        expression.rawText,
                        expression.span,
                        null,
                        MappingEpistemicStatus.UNRESOLVED
                    )
                    is OperatorApplicationNode -> addNode(
                        CompositionNodeKind.OPERATOR_APPLICATION,
                        expression.operator.symbol,
                        expression.span,
                        null,
                        expression.epistemicStatus
                    )
                }

                when (expression) {
                    is CompoundRuneNode -> expression.atomicConstituents.forEachIndexed { ordinal, atom ->
                        val childId = addExpression(atom)
                        edges += CompositionGraphEdge(parentId, childId, ordinal)
                    }
                    is OperatorApplicationNode -> {
                        val operandId = addExpression(expression.operand)
                        edges += CompositionGraphEdge(parentId, operandId, 0)
                    }
                    is RuneLiteralNode, is UnresolvedSegmentNode -> Unit
                }
                return parentId
            }

            for (statement in program.statements) {
                val expression = (statement as? ExpressionStatement)?.expression
                    ?: continue
                roots += addExpression(expression)
            }
            return RuneCompositionGraph(nodes, edges, roots)
        }
    }
}
