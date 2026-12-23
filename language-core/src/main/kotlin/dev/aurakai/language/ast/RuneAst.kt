package dev.aurakai.language.ast

import dev.aurakai.language.*
import java.util.Collections

/**
 * Common AST Node interface for UGIA-001 (Section 4 & Section 5 / §16).
 */
sealed interface RuneAstNode {
    val span: IntRange
}

/** Root Program AST node containing parsed statement sequence. */
data class ProgramNode(
    val statements: List<RuneStatementNode>,
    override val span: IntRange
) : RuneAstNode

sealed interface RuneStatementNode : RuneAstNode

data class ExpressionStatement(
    val expression: RuneExpressionNode,
    override val span: IntRange
) : RuneStatementNode

/** Epistemic-aware expression node in the Rune grammar. */
sealed interface RuneExpressionNode : RuneAstNode {
    val epistemicStatus: MappingEpistemicStatus
}

/** Atomic single rune literal (`A`, `a`, `Я`, `G`, `I`). */
data class RuneLiteralNode(
    val rune: NineRune,
    override val span: IntRange
) : RuneExpressionNode {
    override val epistemicStatus: MappingEpistemicStatus get() = rune.epistemicStatus
}

/** Compound rune node retaining its ordered atomic constituent sequence. */
data class CompoundRuneNode(
    val compoundRune: NineRune,
    val atomicConstituents: List<RuneLiteralNode>,
    override val span: IntRange
) : RuneExpressionNode {
    override val epistemicStatus: MappingEpistemicStatus get() = compoundRune.epistemicStatus
}

/** Explicitly preserved unresolved string segment. */
data class UnresolvedSegmentNode(
    val rawText: String,
    override val span: IntRange
) : RuneExpressionNode {
    override val epistemicStatus: MappingEpistemicStatus get() = MappingEpistemicStatus.UNRESOLVED
}

/** Geometric transformation operator application in the AST grammar. */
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

/** Complete geometric projection on the 5x5 discrete lattice. */
data class GeometricProjection(
    val glyph: LatticeGlyph,
    val validationResult: ConstraintValidationResult
)

/**
 * AST-only composition result. It carries structural nodes and unresolved source,
 * but no geometric projection or semantic interpretation.
 */
class AstCompositionResult internal constructor(
    val program: ProgramNode,
    unresolvedSegments: List<UnresolvedSegmentNode>
) {
    val unresolvedSegments: List<UnresolvedSegmentNode> =
        Collections.unmodifiableList(ArrayList(unresolvedSegments))

    val isCompletelyResolved: Boolean get() = unresolvedSegments.isEmpty()
}

/** Compatibility result combining the AST-only result with its geometric projection. */
data class AstPipelineResult(
    val program: ProgramNode,
    val geometricProjections: Map<RuneExpressionNode, GeometricProjection>,
    val unresolvedSegments: List<UnresolvedSegmentNode>
) {
    val isCompletelyResolved: Boolean get() = unresolvedSegments.isEmpty()
}

/**
 * AST composition and geometric projection are separate operations.
 * parseStructure performs token recognition and structural construction only.
 * projectGeometry performs the independent canonical-glyph lookup and validation.
 * parse remains the compatibility composition of those two operations.
 */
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
                            RuneLiteralNode(
                                atomic,
                                currentOffset until (currentOffset + atomLength)
                            ).also { currentOffset += atomLength }
                        }
                        CompoundRuneNode(
                            token.rune,
                            Collections.unmodifiableList(ArrayList(constituents)),
                            token.startIndex until token.endIndex
                        )
                    } else {
                        RuneLiteralNode(token.rune, token.startIndex until token.endIndex)
                    }
                    statements += ExpressionStatement(
                        expression,
                        token.startIndex until token.endIndex
                    )
                }
                is RuneToken.UnresolvedSegment -> {
                    val segment = UnresolvedSegmentNode(
                        token.surface,
                        token.startIndex until token.endIndex
                    )
                    statements += ExpressionStatement(
                        segment,
                        token.startIndex until token.endIndex
                    )
                    unresolved += segment
                }
            }
        }

        val program = ProgramNode(
            Collections.unmodifiableList(ArrayList(statements)),
            0 until input.length
        )
        return AstCompositionResult(program, unresolved)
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
                glyph,
                GeometricRewritingEngine.validateConstraints(glyph)
            )
        }
        return Collections.unmodifiableMap(LinkedHashMap(projections))
    }

    /** Compatibility entry point preserving the existing combined result contract. */
    fun parse(input: String): AstPipelineResult {
        val composition = parseStructure(input)
        return AstPipelineResult(
            program = composition.program,
            geometricProjections = projectGeometry(composition.program),
            unresolvedSegments = composition.unresolvedSegments
        )
    }

    /** Applies a geometric operator to an AST expression, generating a transformed glyph. */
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
            transformedGlyph,
            GeometricRewritingEngine.validateConstraints(transformedGlyph)
        )
    }
}
