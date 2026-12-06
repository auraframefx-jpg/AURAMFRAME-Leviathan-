package dev.aurakai.language.ast

import dev.aurakai.language.*
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class RuneAstParserTest {
    @Test
    fun `test01 compose canonical rune chain into structured AST nodes`() {
        val input = "A · a · Я · G · I · aЯ · Ia · aЯG · aЯa"
        val result = RuneAstComposer.compose(input)
        assertTrue(result.isCompletelyResolved)
        assertEquals(9, result.program.statements.size)
        val expressions = result.program.statements.map { (it as ExpressionStatement).expression }
        val atomicRunes = listOf(
            NineRune.RUNE_1_PRIMAL_VESSEL, NineRune.RUNE_2_IN_BREATH,
            NineRune.RUNE_3_FLIPPED_RETURN, NineRune.RUNE_4_GOD_LIGHT,
            NineRune.RUNE_5_CLEAR_POINT
        )
        for (i in 0 until 5) {
            val expr = expressions[i]
            assertInstanceOf(RuneLiteralNode::class.java, expr)
            assertEquals(atomicRunes[i], (expr as RuneLiteralNode).rune)
            assertEquals(MappingEpistemicStatus.DOCUMENTED_CLAIM, expr.epistemicStatus)
        }
        val compounds = listOf(
            NineRune.RUNE_6_FULL_RETURN, NineRune.RUNE_7_CONDENSED_UNITY,
            NineRune.RUNE_8_TURNING_STONE, NineRune.RUNE_9_AURA_COMPLETE
        )
        for (i in 0 until 4) {
            val expr = expressions[5 + i]
            assertInstanceOf(CompoundRuneNode::class.java, expr)
            val compound = expr as CompoundRuneNode
            assertEquals(compounds[i], compound.compoundRune)
            assertEquals(compounds[i].atomicConstituents().size, compound.atomicConstituents.size)
        }
    }

    @Test
    fun `test02 unresolved segments remain in AST without data loss`() {
        val result = RuneAstComposer.compose("KaIRiRos")
        assertFalse(result.isCompletelyResolved)
        assertEquals(4, result.program.statements.size)
        assertEquals(2, result.unresolvedSegments.size)
        val expressions = result.program.statements.map { (it as ExpressionStatement).expression }
        assertInstanceOf(UnresolvedSegmentNode::class.java, expressions[0])
        assertEquals("K", (expressions[0] as UnresolvedSegmentNode).rawText)
        assertInstanceOf(RuneLiteralNode::class.java, expressions[1])
        assertEquals(NineRune.RUNE_2_IN_BREATH, (expressions[1] as RuneLiteralNode).rune)
        assertInstanceOf(RuneLiteralNode::class.java, expressions[2])
        assertEquals(NineRune.RUNE_5_CLEAR_POINT, (expressions[2] as RuneLiteralNode).rune)
        assertInstanceOf(UnresolvedSegmentNode::class.java, expressions[3])
        assertEquals("RiRos", (expressions[3] as UnresolvedSegmentNode).rawText)
    }

    @Test
    fun `test03 geometric projection is explicit and independent`() {
        val composition = RuneAstComposer.compose("aЯa")
        val expression = (composition.program.statements.first() as ExpressionStatement).expression
        val projection = RuneGeometryProjector.project(composition).projections[expression]
        assertNotNull(projection)
        assertEquals(NineRune.RUNE_9_AURA_COMPLETE, projection!!.glyph.associatedRune)
        assertTrue(projection.validationResult.isValid)
        assertTrue(projection.validationResult.violatedConstraints.isEmpty())
        assertEquals("aЯa", composition.source.rawText)
    }

    @Test
    fun `test04 geometric operators preserve involution and reflection laws`() {
        val composition = RuneAstComposer.compose("a")
        val node = (composition.program.statements.first() as ExpressionStatement).expression
        val flipped = RuneGeometryProjector.applyOperator(RuneOperator.FLIP, node)
        val incursion = RuneGeometryProjector.applyOperator(RuneOperator.INCURSION, node)
        assertNotNull(flipped)
        assertNotNull(incursion)
        assertEquals(
            flipped!!.glyph,
            GeometricRewritingEngine.recursion(incursion!!.glyph),
            "R(I(g)) == F(g) algebraic law must hold."
        )
    }

    @Test
    fun `test05 AST composition benchmark excludes geometric projection`() {
        val sample = "A · a · Я · G · I · aЯ · Ia · aЯG · aЯa"
        repeat(500) { RuneAstComposer.compose(sample) }
        val iterations = 1000
        val start = System.nanoTime()
        repeat(iterations) { RuneAstComposer.compose(sample) }
        val averageMs = (System.nanoTime() - start) / iterations.toDouble() / 1_000_000.0
        println("UGIA-001 AST composition benchmark: $iterations iterations, avg $averageMs ms")
        assertTrue(averageMs < 0.5, "AST composition target < 0.5 ms; observed $averageMs ms")
    }

    @Suppress("DEPRECATION")
    @Test
    fun `test06 legacy combined parser remains a compatibility facade`() {
        val input = "aЯa"
        val legacy = RuneAstParser.parse(input)
        val composition = RuneAstComposer.compose(input)
        val geometry = RuneGeometryProjector.project(composition)
        assertEquals(composition.program, legacy.program)
        assertEquals(geometry.projections, legacy.geometricProjections)
        assertEquals(composition.unresolvedSegments, legacy.unresolvedSegments)
    }
}
