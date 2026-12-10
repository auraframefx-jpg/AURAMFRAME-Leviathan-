package dev.aurakai.language.ast

import dev.aurakai.language.*

private fun <T> immutableListSnapshot(values: Collection<T>): List<T> =
    java.util.Collections.unmodifiableList(java.util.ArrayList(values))

private fun <K, V> immutableMapSnapshot(values: Map<K, V>): Map<K, V> =
    java.util.Collections.unmodifiableMap(java.util.LinkedHashMap(values))

/**
 * Common AST Node interface for UGIA-001 (Section 4 & Section 5 / §16).
 */
sealed interface RuneAstNode {
    val span: IntRange
}

/** Root Program AST node containing an owned, immutable statement snapshot. */
class ProgramNode(
    statements: List<RuneStatementNode>,
    override val span: IntRange
) : RuneAstNode {
    val statements: List<RuneStatementNode> = immutableListSnapshot(statements)

    fun copy(
        statements: List<RuneStatementNode> = this.statements,
        span: IntRange = this.span
    ): ProgramNode = ProgramNode(statements, span)

    operator fun component1(): List<RuneStatementNode> = statements
    operator fun component2(): IntRange = span

    override fun equals(other: Any?): Boolean =
        other is ProgramNode && statements == other.statements && span == other.span

    override fun hashCode(): Int = 31 * statements.hashCode() + span.hashCode()

    override fun toString(): String = "ProgramNode(statements=$statements, span=$span)"
}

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

/** Compound rune identity remains distinct from its owned, ordered atomic constituents. */
class CompoundRuneNode(
    val compoundRune: NineRune,
    atomicConstituents: List<RuneLiteralNode>,
    override val span: IntRange
) : RuneExpressionNode {
    val atomicConstituents: List<RuneLiteralNode> = immutableListSnapshot(atomicConstituents)
    override val epistemicStatus: MappingEpistemicStatus get() = compoundRune.epistemicStatus

    fun copy(
        compoundRune: NineRune = this.compoundRune,
        atomicConstituents: List<RuneLiteralNode> = this.atomicConstituents,
        span: IntRange = this.span
    ): CompoundRuneNode = CompoundRuneNode(compoundRune, atomicConstituents, span)

    operator fun component1(): NineRune = compoundRune
    operator fun component2(): List<RuneLiteralNode> = atomicConstituents
    operator fun component3(): IntRange = span

    override fun equals(other: Any?): Boolean =
        other is CompoundRuneNode &&
            compoundRune == other.compoundRune &&
            atomicConstituents == other.atomicConstituents &&
            span == other.span

    override fun hashCode(): Int {
        var result = compoundRune.hashCode()
        result = 31 * result + atomicConstituents.hashCode()
        result = 31 * result + span.hashCode()
        return result
    }

    override fun toString(): String =
        "CompoundRuneNode(compoundRune=$compoundRune, atomicConstituents=$atomicConstituents, span=$span)"
}

/** Explicitly preserved unresolved string segment. */
data class UnresolvedSegmentNode(
    val rawText: String,
    override val span: IntRange
) : RuneExpressionNode {
    override val epistemicStatus: MappingEpistemicStatus get() = MappingEpistemicStatus.UNRESOLVED
}

/** Geometric transformation operator applied to a Rune expression. */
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

/** Geometric result; it is not part of AST composition. */
data class GeometricProjection(
    val glyph: LatticeGlyph,
    val validationResult: ConstraintValidationResult
)

/**
 * AST-only composition result. The immutable Unicode snapshot is retained as
 * the exact source binding; no geometric projection or semantic interpretation
 * is performed by the composer.
 */
class AstCompositionResult(
    val source: UnicodeSequenceSnapshot,
    val program: ProgramNode,
    unresolvedSegments: List<UnresolvedSegmentNode>
) {
    val unresolvedSegments: List<UnresolvedSegmentNode> = immutableListSnapshot(unresolvedSegments)
    val isCompletelyResolved: Boolean get() = unresolvedSegments.isEmpty()

    fun copy(
        source: UnicodeSequenceSnapshot = this.source,
        program: ProgramNode = this.program,
        unresolvedSegments: List<UnresolvedSegmentNode> = this.unresolvedSegments
    ): AstCompositionResult = AstCompositionResult(source, program, unresolvedSegments)

    operator fun component1(): UnicodeSequenceSnapshot = source
    operator fun component2(): ProgramNode = program
    operator fun component3(): List<UnresolvedSegmentNode> = unresolvedSegments

    override fun equals(other: Any?): Boolean =
        other is AstCompositionResult &&
            source == other.source &&
            program == other.program &&
            unresolvedSegments == other.unresolvedSegments

    override fun hashCode(): Int {
        var result = source.hashCode()
        result = 31 * result + program.hashCode()
        result = 31 * result + unresolvedSegments.hashCode()
        return result
    }

    override fun toString(): String =
        "AstCompositionResult(source=$source, program=$program, unresolvedSegments=$unresolvedSegments)"
}

/** Independent geometric projection result over an already-composed AST. */
class GeometryProjectionResult(
    projections: Map<RuneExpressionNode, GeometricProjection>
) {
    val projections: Map<RuneExpressionNode, GeometricProjection> = immutableMapSnapshot(projections)

    fun copy(
        projections: Map<RuneExpressionNode, GeometricProjection> = this.projections
    ): GeometryProjectionResult = GeometryProjectionResult(projections)

    operator fun component1(): Map<RuneExpressionNode, GeometricProjection> = projections

    override fun equals(other: Any?): Boolean =
        other is GeometryProjectionResult && projections == other.projections

    override fun hashCode(): Int = projections.hashCode()

    override fun toString(): String = "GeometryProjectionResult(projections=$projections)"
}

/** Compatibility result for callers of the historical combined pipeline. */
class AstPipelineResult(
    val program: ProgramNode,
    geometricProjections: Map<RuneExpressionNode, GeometricProjection>,
    unresolvedSegments: List<UnresolvedSegmentNode>
) {
    val geometricProjections: Map<RuneExpressionNode, GeometricProjection> =
        immutableMapSnapshot(geometricProjections)
    val unresolvedSegments: List<UnresolvedSegmentNode> = immutableListSnapshot(unresolvedSegments)
    val isCompletelyResolved: Boolean get() = unresolvedSegments.isEmpty()

    fun copy(
        program: ProgramNode = this.program,
        geometricProjections: Map<RuneExpressionNode, GeometricProjection> = this.geometricProjections,
        unresolvedSegments: List<UnresolvedSegmentNode> = this.unresolvedSegments
    ): AstPipelineResult = AstPipelineResult(program, geometricProjections, unresolvedSegments)

    operator fun component1(): ProgramNode = program
    operator fun component2(): Map<RuneExpressionNode, GeometricProjection> = geometricProjections
    operator fun component3(): List<UnresolvedSegmentNode> = unresolvedSegments

    override fun equals(other: Any?): Boolean =
        other is AstPipelineResult &&
            program == other.program &&
            geometricProjections == other.geometricProjections &&
            unresolvedSegments == other.unresolvedSegments

    override fun hashCode(): Int {
        var result = program.hashCode()
        result = 31 * result + geometricProjections.hashCode()
        result = 31 * result + unresolvedSegments.hashCode()
        return result
    }

    override fun toString(): String =
        "AstPipelineResult(program=$program, geometricProjections=$geometricProjections, unresolvedSegments=$unresolvedSegments)"
}

/**
 * Performs lexical recognition and AST construction only.
 * All source offsets remain UTF-16 code-unit offsets into source.rawText.
 */
object RuneAstComposer {
    fun compose(input: String): AstCompositionResult =
        compose(UnicodeSequenceSnapshot.capture(input))

    fun compose(source: UnicodeSequenceSnapshot): AstCompositionResult {
        val input = source.rawText
        val statements = mutableListOf<RuneStatementNode>()
        val unresolved = mutableListOf<UnresolvedSegmentNode>()

        for (token in NineRune.tokenize(input)) {
            when (token) {
                is RuneToken.RecognizedRune -> {
                    val expression: RuneExpressionNode = if (token.rune.isCompound) {
                        var currentOffset = token.startIndex
                        val constituents = token.rune.atomicConstituents().map { atomic ->
                            val end = currentOffset + atomic.surfaceForm.length
                            RuneLiteralNode(atomic, currentOffset until end).also {
                                currentOffset = end
                            }
                        }
                        CompoundRuneNode(token.rune, constituents, token.startIndex until token.endIndex)
                    } else {
                        RuneLiteralNode(token.rune, token.startIndex until token.endIndex)
                    }
                    statements += ExpressionStatement(expression, token.startIndex until token.endIndex)
                }
                is RuneToken.UnresolvedSegment -> {
                    val segment = UnresolvedSegmentNode(
                        token.surface,
                        token.startIndex until token.endIndex
                    )
                    statements += ExpressionStatement(segment, segment.span)
                    unresolved += segment
                }
            }
        }

        return AstCompositionResult(
            source = source,
            program = ProgramNode(statements.toList(), 0 until input.length),
            unresolvedSegments = unresolved.toList()
        )
    }
}

/**
 * Projects geometric glyphs from an AST in a separate, explicitly invoked step.
 * This class does not alter the AST or source snapshot.
 */
object RuneGeometryProjector {
    fun project(composition: AstCompositionResult): GeometryProjectionResult {
        val projections = linkedMapOf<RuneExpressionNode, GeometricProjection>()
        composition.program.statements.forEach { statement ->
            val expression = (statement as? ExpressionStatement)?.expression ?: return@forEach
            val rune = when (expression) {
                is RuneLiteralNode -> expression.rune
                is CompoundRuneNode -> expression.compoundRune
                is UnresolvedSegmentNode, is OperatorApplicationNode -> null
            } ?: return@forEach
            val glyph = GeometricRewritingEngine.canonicalNineRuneGlyphs[rune]
                ?: return@forEach
            projections[expression] = GeometricProjection(
                glyph,
                GeometricRewritingEngine.validateConstraints(glyph)
            )
        }
        return GeometryProjectionResult(projections.toMap())
    }

    fun applyOperator(operator: RuneOperator, node: RuneExpressionNode): GeometricProjection? {
        val baseRune = when (node) {
            is RuneLiteralNode -> node.rune
            is CompoundRuneNode -> node.compoundRune
            is UnresolvedSegmentNode, is OperatorApplicationNode -> return null
        }
        val canonicalGlyph = GeometricRewritingEngine.canonicalNineRuneGlyphs[baseRune] ?: return null
        val transformed = when (operator) {
            RuneOperator.INCURSION -> GeometricRewritingEngine.incursion(canonicalGlyph)
            RuneOperator.RECURSION -> GeometricRewritingEngine.recursion(canonicalGlyph)
            RuneOperator.FLIP -> GeometricRewritingEngine.flip(canonicalGlyph)
            RuneOperator.ROTATE_CCW -> GeometricRewritingEngine.rotate90Ccw(canonicalGlyph)
        }
        return GeometricProjection(
            transformed,
            GeometricRewritingEngine.validateConstraints(transformed)
        )
    }
}

/**
 * Compatibility facade for the former combined parser/projection API.
 * New code should call RuneAstComposer.compose() and, only when needed,
 * RuneGeometryProjector.project() as separate operations.
 */
object RuneAstParser {
    fun compose(input: String): AstCompositionResult = RuneAstComposer.compose(input)

    fun project(composition: AstCompositionResult): GeometryProjectionResult =
        RuneGeometryProjector.project(composition)

    @Deprecated(
        message = "Use RuneAstComposer.compose() and RuneGeometryProjector.project() separately.",
        replaceWith = ReplaceWith("RuneAstComposer.compose(input)")
    )
    fun parse(input: String): AstPipelineResult {
        val composition = RuneAstComposer.compose(input)
        val geometry = RuneGeometryProjector.project(composition)
        return AstPipelineResult(
            program = composition.program,
            geometricProjections = geometry.projections,
            unresolvedSegments = composition.unresolvedSegments
        )
    }

    @Deprecated(
        message = "Use RuneGeometryProjector.applyOperator().",
        replaceWith = ReplaceWith("RuneGeometryProjector.applyOperator(operator, node)")
    )
    fun applyOperator(operator: RuneOperator, node: RuneExpressionNode): GeometricProjection? =
        RuneGeometryProjector.applyOperator(operator, node)
}
