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
        assertEquals(RuneAstParser.projectGeometry(composition.program), combined.geometricProjections)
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

    @Test
    fun `public AST constructors defensively own caller collections`() {
        val parsed = RuneAstParser.parseStructure("aЯG?")
        val sourceStatements = parsed.program.statements.toMutableList()
        val program = ProgramNode(sourceStatements, parsed.program.span)
        sourceStatements.clear()
        assertEquals(2, program.statements.size)
        assertThrows(UnsupportedOperationException::class.java) {
            (program.statements as MutableList).clear()
        }

        val compound = (parsed.program.statements.first() as ExpressionStatement)
            .expression as CompoundRuneNode
        val sourceAtoms = compound.atomicConstituents.toMutableList()
        val ownedCompound = CompoundRuneNode(compound.compoundRune, sourceAtoms, compound.span)
        sourceAtoms.clear()
        assertEquals(listOf("a", "Я", "G"), ownedCompound.atomicConstituents.map { it.rune.surfaceForm })
        assertThrows(UnsupportedOperationException::class.java) {
            (ownedCompound.atomicConstituents as MutableList).clear()
        }

        val sourceProjections = RuneAstParser.projectGeometry(parsed.program).toMutableMap()
        val sourceUnresolved = parsed.unresolvedSegments.toMutableList()
        val result = AstPipelineResult(program, sourceProjections, sourceUnresolved)
        sourceProjections.clear()
        sourceUnresolved.clear()
        assertFalse(result.geometricProjections.isEmpty())
        assertEquals(1, result.unresolvedSegments.size)
        assertThrows(UnsupportedOperationException::class.java) {
            (result.geometricProjections as MutableMap).clear()
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (result.unresolvedSegments as MutableList).clear()
        }
    }

    @Test
    fun `AST copy and destructuring preserve data class value behavior and reown collections`() {
        val parsed = RuneAstParser.parse("aЯG?")
        val (statements, programSpan) = parsed.program
        assertEquals(parsed.program.statements, statements)
        assertEquals(parsed.program.span, programSpan)
        assertEquals(parsed.program, parsed.program.copy())
        assertEquals(parsed.program.hashCode(), parsed.program.copy().hashCode())

        val (compoundRune, atoms, compoundSpan) =
            ((parsed.program.statements.first() as ExpressionStatement).expression as CompoundRuneNode)
        val compound = CompoundRuneNode(compoundRune, atoms, compoundSpan)
        assertEquals(compound, compound.copy())
        assertEquals(compound.hashCode(), compound.copy().hashCode())

        val (program, projections, unresolved) = parsed
        val copied = parsed.copy()
        assertEquals(program, copied.program)
        assertEquals(projections, copied.geometricProjections)
        assertEquals(unresolved, copied.unresolvedSegments)
        assertEquals(parsed, copied)
        assertEquals(parsed.hashCode(), copied.hashCode())

        val replacementStatements = statements.toMutableList()
        val copiedProgram = parsed.program.copy(statements = replacementStatements)
        replacementStatements.clear()
        assertEquals(statements, copiedProgram.statements)
        assertThrows(UnsupportedOperationException::class.java) {
            (copiedProgram.statements as MutableList).clear()
        }

        val replacementUnresolved = unresolved.toMutableList()
        val copiedResult = parsed.copy(unresolvedSegments = replacementUnresolved)
        replacementUnresolved.clear()
        assertEquals(unresolved, copiedResult.unresolvedSegments)
        assertThrows(UnsupportedOperationException::class.java) {
            (copiedResult.unresolvedSegments as MutableList).clear()
        }
    }
}
