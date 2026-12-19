package dev.aurakai.language.ast

import dev.aurakai.language.MappingEpistemicStatus
import dev.aurakai.language.NineRune
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class RuneAstCompositionBoundaryTest {
    @Test
    fun `structure parse preserves ordered compound and unresolved source without projection`() {
        val raw = "aЯG😀"
        val composition = RuneAstParser.parseStructure(raw)
        val expressions = composition.program.statements
            .map { (it as ExpressionStatement).expression }

        val compound = expressions.first() as CompoundRuneNode
        assertEquals(NineRune.RUNE_8_TURNING_STONE, compound.compoundRune)
        assertEquals(listOf("a", "Я", "G"), compound.atomicConstituents.map { it.rune.surfaceForm })
        val unresolved = expressions.filterIsInstance<UnresolvedSegmentNode>()
        assertEquals("😀", unresolved.single().rawText)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, unresolved.single().epistemicStatus)
        assertFalse(composition.isCompletelyResolved)
        assertEquals(0 until raw.length, composition.program.span)
    }

    @Test
    fun `geometry projection is explicit and does not mutate the AST`() {
        val composition = RuneAstParser.parseStructure("aЯa")
        val expression = (composition.program.statements.single() as ExpressionStatement).expression

        val projections = RuneAstParser.projectGeometry(composition.program)

        assertTrue(projections.containsKey(expression))
        assertTrue(projections.getValue(expression).validationResult.isValid)
        assertSame(expression, (composition.program.statements.single() as ExpressionStatement).expression)
    }

    @Test
    fun `compatibility parse composes structure and projection with same unresolved findings`() {
        val raw = "aЯa?x"
        val composition = RuneAstParser.parseStructure(raw)
        val combined = RuneAstParser.parse(raw)

        assertEquals(composition.program, combined.program)
        assertEquals(composition.unresolvedSegments, combined.unresolvedSegments)
        assertEquals(
            RuneAstParser.projectGeometry(composition.program),
            combined.geometricProjections
        )
    }

    @Test
    fun `published composition collections reject mutation`() {
        val composition = RuneAstParser.parseStructure("a?")
        assertThrows(UnsupportedOperationException::class.java) {
            (composition.program.statements as MutableList).clear()
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (composition.unresolvedSegments as MutableList).clear()
        }
    }
}
