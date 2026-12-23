package dev.aurakai.language.ast

import dev.aurakai.language.*
import java.util.Collections

/** Common AST Node interface for UGIA-001 (Section 4 & Section 5 / §16). */
sealed interface RuneAstNode { val span: IntRange }

/**
 * Immutable root node. This retains the former data-class constructor, equality,
 * hash, destructuring and copy surface while taking ownership of statements.
 */
class ProgramNode(
    statements: List<RuneStatementNode>,
    override val span: IntRange
) : RuneAstNode {
    val statements: List<RuneStatementNode> =
        Collections.unmodifiableList(ArrayList(statements))
    operator fun component1() = statements
    operator fun component2() = span
    fun copy(statements: List<RuneStatementNode> = this.statements, span: IntRange = this.span) =
        ProgramNode(statements, span)
    override fun equals(other: Any?) =
        this === other || (other is ProgramNode && statements == other.statements && span == other.span)
    override fun hashCode() = 31 * statements.hashCode() + span.hashCode()
    override fun toString() = "ProgramNode(statements=$statements, span=$span)"
}

sealed interface RuneStatementNode : RuneAstNode

data class ExpressionStatement(
    val expression: RuneExpressionNode,
    override val span: IntRange
) : RuneStatementNode

sealed interface RuneExpressionNode : RuneAstNode {
    val epistemicStatus: MappingEpistemicStatus
}

data class RuneLiteralNode(
    val rune: NineRune,
    override val span: IntRange
) : RuneExpressionNode {
    override val epistemicStatus: MappingEpistemicStatus get() = rune.epistemicStatus
}

/** Immutable compound node retaining ordered atomic constituents. */
class CompoundRuneNode(
    val compoundRune: NineRune,
    atomicConstituents: List<RuneLiteralNode>,
    override val span: IntRange
) : RuneExpressionNode {
    val atomicConstituents: List<RuneLiteralNode> =
        Collections.unmodifiableList(ArrayList(atomicConstituents))
    override val epistemicStatus: MappingEpistemicStatus get() = compoundRune.epistemicStatus
    operator fun component1() = compoundRune
    operator fun component2() = atomicConstituents
    operator fun component3() = span
    fun copy(
        compoundRune: NineRune = this.compoundRune,
        atomicConstituents: List<RuneLiteralNode> = this.atomicConstituents,
        span: IntRange = this.span
    ) = CompoundRuneNode(compoundRune, atomicConstituents, span)
    override fun equals(other: Any?) = this === other ||
        (other is CompoundRuneNode && compoundRune == other.compoundRune &&
            atomicConstituents == other.atomicConstituents && span == other.span)
    override fun hashCode(): Int =
        31 * (31 * compoundRune.hashCode() + atomicConstituents.hashCode()) + span.hashCode()
    override fun toString() =
        "CompoundRuneNode(compoundRune=$compoundRune, atomicConstituents=$atomicConstituents, span=$span)"
}

data class UnresolvedSegmentNode(
    val rawText: String,
    override val span: IntRange
) : RuneExpressionNode {
    override val epistemicStatus: MappingEpistemicStatus get() = MappingEpistemicStatus.UNRESOLVED
}

enum class RuneOperator(val symbol: String, val description: String) {
    INCURSION("I()", "Incursion operator (X-axis reflection / inward contraction)"),
    RECURSION("R()", "Recursion operator (Y-axis reflection completing central inversion)"),
    FLIP("F()", "Central inversion operator F(x, y) = (-x, -y)"),
    ROTATE_CCW("ROT()", "90-degree CCW discrete lattice rotation")
}

data class OperatorApplicationNode(
    val operator: RuneOperator,
    val operand: RuneExpressionNode,
    override val span: IntRange
) : RuneExpressionNode {
    override val epistemicStatus: MappingEpistemicStatus get() = operand.epistemicStatus
}

data class GeometricProjection(
    val glyph: LatticeGlyph,
    val validationResult: ConstraintValidationResult
)

class AstCompositionResult internal constructor(
    val program: ProgramNode,
    unresolvedSegments: List<UnresolvedSegmentNode>
) {
    val unresolvedSegments: List<UnresolvedSegmentNode> =
        Collections.unmodifiableList(ArrayList(unresolvedSegments))
    val isCompletelyResolved: Boolean get() = unresolvedSegments.isEmpty()
}

/** Compatibility result; owns both collections even when directly constructed. */
class AstPipelineResult(
    val program: ProgramNode,
    geometricProjections: Map<RuneExpressionNode, GeometricProjection>,
    unresolvedSegments: List<UnresolvedSegmentNode>
) {
    val geometricProjections: Map<RuneExpressionNode, GeometricProjection> =
        Collections.unmodifiableMap(LinkedHashMap(geometricProjections))
    val unresolvedSegments: List<UnresolvedSegmentNode> =
        Collections.unmodifiableList(ArrayList(unresolvedSegments))
    val isCompletelyResolved: Boolean get() = unresolvedSegments.isEmpty()
    operator fun component1() = program
    operator fun component2() = geometricProjections
    operator fun component3() = unresolvedSegments
    fun copy(
        program: ProgramNode = this.program,
        geometricProjections: Map<RuneExpressionNode, GeometricProjection> = this.geometricProjections,
        unresolvedSegments: List<UnresolvedSegmentNode> = this.unresolvedSegments
    ) = AstPipelineResult(program, geometricProjections, unresolvedSegments)
    override fun equals(other: Any?) = this === other ||
        (other is AstPipelineResult && program == other.program &&
            geometricProjections == other.geometricProjections &&
            unresolvedSegments == other.unresolvedSegments)
    override fun hashCode(): Int =
        31 * (31 * program.hashCode() + geometricProjections.hashCode()) + unresolvedSegments.hashCode()
    override fun toString() =
        "AstPipelineResult(program=$program, geometricProjections=$geometricProjections, unresolvedSegments=$unresolvedSegments)"
}

object RuneAstParser {
    fun parseStructure(input: String): AstCompositionResult {
        val statements = ArrayList<RuneStatementNode>()
        val unresolved = ArrayList<UnresolvedSegmentNode>()
        for (token in NineRune.tokenize(input)) {
            when (token) {
                is RuneToken.RecognizedRune -> {
                    val expression: RuneExpressionNode = if (token.rune.isCompound) {
                        var currentOffset = token.startIndex
                        val constituents = token.rune.atomicConstituents().map { atomic ->
                            val atomLength = atomic.surfaceForm.length
                            RuneLiteralNode(atomic, currentOffset until (currentOffset + atomLength))
                                .also { currentOffset += atomLength }
                        }
                        CompoundRuneNode(token.rune, constituents, token.startIndex until token.endIndex)
                    } else RuneLiteralNode(token.rune, token.startIndex until token.endIndex)
                    statements += ExpressionStatement(expression, token.startIndex until token.endIndex)
                }
                is RuneToken.UnresolvedSegment -> {
                    val segment = UnresolvedSegmentNode(token.surface, token.startIndex until token.endIndex)
                    statements += ExpressionStatement(segment, token.startIndex until token.endIndex)
                    unresolved += segment
                }
            }
        }
        return AstCompositionResult(
            ProgramNode(statements, 0 until input.length),
            unresolved
        )
    }

    fun projectGeometry(program: ProgramNode): Map<RuneExpressionNode, GeometricProjection> {
        val projections = LinkedHashMap<RuneExpressionNode, GeometricProjection>()
        for (statement in program.statements) {
            val expression = (statement as? ExpressionStatement)?.expression ?: continue
            val rune = when (expression) {
                is RuneLiteralNode -> expression.rune
                is CompoundRuneNode -> expression.compoundRune
                else -> null
            } ?: continue
            val glyph = GeometricRewritingEngine.canonicalNineRuneGlyphs[rune] ?: continue
            projections[expression] = GeometricProjection(
                glyph, GeometricRewritingEngine.validateConstraints(glyph)
            )
        }
        return Collections.unmodifiableMap(LinkedHashMap(projections))
    }

    fun parse(input: String): AstPipelineResult {
        val composition = parseStructure(input)
        return AstPipelineResult(
            composition.program,
            projectGeometry(composition.program),
            composition.unresolvedSegments
        )
    }

    fun applyOperator(operator: RuneOperator, node: RuneExpressionNode): GeometricProjection? {
        val baseRune = when (node) {
            is RuneLiteralNode -> node.rune
            is CompoundRuneNode -> node.compoundRune
            else -> return null
        }
        val canonicalGlyph = GeometricRewritingEngine.canonicalNineRuneGlyphs[baseRune] ?: return null
        val transformedGlyph = when (operator) {
            RuneOperator.INCURSION -> GeometricRewritingEngine.incursion(canonicalGlyph)
            RuneOperator.RECURSION -> GeometricRewritingEngine.recursion(canonicalGlyph)
            RuneOperator.FLIP -> GeometricRewritingEngine.flip(canonicalGlyph)
            RuneOperator.ROTATE_CCW -> GeometricRewritingEngine.rotate90Ccw(canonicalGlyph)
        }
        return GeometricProjection(
            transformedGlyph, GeometricRewritingEngine.validateConstraints(transformedGlyph)
        )
    }
}
