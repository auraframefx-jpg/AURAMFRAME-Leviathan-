package dev.aurakai.language.ast

import dev.aurakai.language.MappingEpistemicStatus
import dev.aurakai.language.NineRune
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class RuneCompositionGraphTest {
    @Test
    fun `retains compound identity and ordered atomic constituents`() {
        val graph = RuneCompositionGraph.from(RuneAstParser.parse("aЯG").program)
        val rootId = graph.rootNodeIds.single()
        val root = graph.nodes.single { it.id == rootId }

        assertEquals(CompositionNodeKind.COMPOUND_RUNE, root.kind)
        assertEquals(NineRune.RUNE_8_TURNING_STONE, root.runeIdentity)
        assertEquals("aЯG", root.surface)

        val children = graph.constituentsOf(rootId)
        assertEquals(
            listOf(NineRune.RUNE_2_IN_BREATH, NineRune.RUNE_3_FLIPPED_RETURN, NineRune.RUNE_4_GOD_LIGHT),
            children.map { it.runeIdentity }
        )
        assertEquals(listOf(0, 1, 2), graph.edges.map { it.ordinal })
        assertEquals(listOf(1, 2, 3), children.map { it.sourceOrder })
    }

    @Test
    fun `operator application retains ordered operand and nested compound edges`() {
        val first = RuneLiteralNode(NineRune.RUNE_2_IN_BREATH, 0 until 1)
        val second = RuneLiteralNode(NineRune.RUNE_3_FLIPPED_RETURN, 1 until 2)
        val compound = CompoundRuneNode(
            NineRune.RUNE_6_FULL_RETURN,
            listOf(first, second),
            0 until 2
        )
        val application = OperatorApplicationNode(RuneOperator.FLIP, compound, 0 until 2)
        val program = ProgramNode(
            listOf(ExpressionStatement(application, 0 until 2)),
            0 until 2
        )

        val graph = RuneCompositionGraph.from(program)
        val operator = graph.nodes.single { it.kind == CompositionNodeKind.OPERATOR_APPLICATION }
        val operand = graph.constituentsOf(operator.id).single()

        assertEquals("F()", operator.surface)
        assertEquals(CompositionNodeKind.COMPOUND_RUNE, operand.kind)
        assertEquals(NineRune.RUNE_6_FULL_RETURN, operand.runeIdentity)
        assertEquals(listOf(0), graph.edges.filter { it.parentNodeId == operator.id }.map { it.ordinal })
        assertEquals(
            listOf(NineRune.RUNE_2_IN_BREATH, NineRune.RUNE_3_FLIPPED_RETURN),
            graph.constituentsOf(operand.id).map { it.runeIdentity }
        )
        assertEquals(
            listOf(0, 1),
            graph.edges.filter { it.parentNodeId == operand.id }.map { it.ordinal }
        )
    }

    @Test
    fun `operator application preserves unresolved operand status and raw source`() {
        val raw = "R i R o S"
        val unresolved = UnresolvedSegmentNode(raw, 0 until raw.length)
        val application = OperatorApplicationNode(
            RuneOperator.RECURSION,
            unresolved,
            0 until raw.length
        )
        val program = ProgramNode(
            listOf(ExpressionStatement(application, 0 until raw.length)),
            0 until raw.length
        )

        val graph = RuneCompositionGraph.from(program)
        val operator = graph.nodes.single { it.kind == CompositionNodeKind.OPERATOR_APPLICATION }
        val operand = graph.constituentsOf(operator.id).single()

        assertEquals(MappingEpistemicStatus.UNRESOLVED, operator.epistemicStatus)
        assertEquals(raw, operand.surface)
        assertEquals(0 until raw.length, operand.sourceSpan)
        assertNull(operand.runeIdentity)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, operand.epistemicStatus)
    }

    @Test
    fun `unresolved source remains unresolved and has no rune identity`() {
        val graph = RuneCompositionGraph.from(RuneAstParser.parse("KaIRiRos").program)
        val unresolved = graph.nodes.filter { it.kind == CompositionNodeKind.UNRESOLVED_SEGMENT }

        assertEquals(listOf("K", "RiRos"), unresolved.map { it.surface })
        assertTrue(unresolved.all { it.runeIdentity == null })
        assertTrue(unresolved.all { it.epistemicStatus == MappingEpistemicStatus.UNRESOLVED })
    }

    @Test
    fun `preserves supplementary and malformed surrogate source without normalization`() {
        val raw = "\uD83D\uDE00\uD800"
        val graph = RuneCompositionGraph.from(RuneAstParser.parse(raw).program)
        val unresolved = graph.nodes.single()

        assertEquals(raw, unresolved.surface)
        assertEquals(0 until raw.length, unresolved.sourceSpan)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, unresolved.epistemicStatus)
        assertNull(unresolved.runeIdentity)
    }

    @Test
    fun `published graph collections reject mutation`() {
        val graph = RuneCompositionGraph.from(RuneAstParser.parse("aЯ").program)

        assertThrows(UnsupportedOperationException::class.java) {
            (graph.nodes as MutableList).clear()
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (graph.edges as MutableList).clear()
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (graph.rootNodeIds as MutableList).clear()
        }
    }
}
