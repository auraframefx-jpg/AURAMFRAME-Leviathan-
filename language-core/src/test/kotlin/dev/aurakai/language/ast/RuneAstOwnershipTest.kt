package dev.aurakai.language.ast

import dev.aurakai.language.NineRune
import dev.aurakai.language.UnicodeSequenceSnapshot
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RuneAstOwnershipTest {
    @Test
    fun `program node snapshots caller statements and exposes a read only list`() {
        val input = mutableListOf<RuneStatementNode>(
            ExpressionStatement(RuneLiteralNode(NineRune.RUNE_1_PRIMAL_VESSEL, 0 until 1), 0 until 1)
        )
        val program = ProgramNode(input, 0 until 1)
        input.clear()

        assertEquals(1, program.statements.size)
        assertThrows(UnsupportedOperationException::class.java) {
            (program.statements as MutableList).clear()
        }
        assertEquals(program, program.copy())
        val (statements, span) = program
        assertEquals(program.statements, statements)
        assertEquals(0 until 1, span)
    }

    @Test
    fun `compound node snapshots ordered constituents and preserves data class value behavior`() {
        val input = mutableListOf(
            RuneLiteralNode(NineRune.RUNE_2_IN_BREATH, 0 until 1),
            RuneLiteralNode(NineRune.RUNE_3_FLIPPED_RETURN, 1 until 2)
        )
        val compound = CompoundRuneNode(NineRune.RUNE_6_FULL_RETURN, input, 0 until 2)
        input.reverse()
        input.clear()

        assertEquals(
            listOf(NineRune.RUNE_2_IN_BREATH, NineRune.RUNE_3_FLIPPED_RETURN),
            compound.atomicConstituents.map { it.rune }
        )
        assertThrows(UnsupportedOperationException::class.java) {
            (compound.atomicConstituents as MutableList).clear()
        }
        assertEquals(compound, compound.copy())
        val (identity, constituents, span) = compound
        assertEquals(NineRune.RUNE_6_FULL_RETURN, identity)
        assertEquals(2, constituents.size)
        assertEquals(0 until 2, span)
    }

    @Test
    fun `composition and compatibility results own their collection inputs`() {
        val composition = RuneAstComposer.compose("?")
        val unresolvedInput = mutableListOf(UnresolvedSegmentNode("?", 0 until 1))
        val result = AstCompositionResult(
            UnicodeSequenceSnapshot.capture("?"),
            composition.program,
            unresolvedInput
        )
        unresolvedInput.clear()

        assertEquals(listOf("?"), result.unresolvedSegments.map { it.rawText })
        assertThrows(UnsupportedOperationException::class.java) {
            (result.unresolvedSegments as MutableList).clear()
        }
        assertEquals(result, result.copy())

        val resolved = RuneAstComposer.compose("A")
        val expression = (resolved.program.statements.single() as ExpressionStatement).expression
        val projection = RuneGeometryProjector.project(resolved).projections.getValue(expression)
        val projectionInput = linkedMapOf(expression to projection)
        val geometry = GeometryProjectionResult(projectionInput)
        val pipelineUnresolved = mutableListOf<UnresolvedSegmentNode>()
        val pipeline = AstPipelineResult(resolved.program, projectionInput, pipelineUnresolved)

        projectionInput.clear()
        pipelineUnresolved += UnresolvedSegmentNode("later", 1 until 6)

        assertEquals(1, geometry.projections.size)
        assertEquals(1, pipeline.geometricProjections.size)
        assertTrue(pipeline.unresolvedSegments.isEmpty())
        assertThrows(UnsupportedOperationException::class.java) {
            (geometry.projections as MutableMap).clear()
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (pipeline.geometricProjections as MutableMap).clear()
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (pipeline.unresolvedSegments as MutableList).clear()
        }
        assertEquals(geometry, geometry.copy())
        assertEquals(pipeline, pipeline.copy())
    }
}
