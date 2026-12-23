package dev.aurakai.language.ast

import dev.aurakai.language.MappingEpistemicStatus
import dev.aurakai.language.NineRune
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class RuneCompositionGraphTest {
    @Test
    fun `retains compound identity and ordered atomic constituents`() {
        val parsed = RuneAstParser.parse("aЯG")
        val graph = RuneCompositionGraph.from(parsed.program)

        assertEquals(1, graph.rootNodeIds.size)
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
        // The compound root is node 0; its three constituents follow in global node order.
        assertEquals(listOf(1, 2, 3), children.map { it.sourceOrder })
    }

    @Test
    fun `operator application retains its operand as a child node`() {
        fun graphFor(source: String): RuneCompositionGraph {
            val operand = (RuneAstParser.parse(source).program.statements.single() as ExpressionStatement)
                .expression
            val operator = OperatorApplicationNode(
                RuneOperator.FLIP,
                operand,
                0 until 1
            )
            val program = ProgramNode(
                listOf(ExpressionStatement(operator, operator.span)),
                operator.span
            )
            return RuneCompositionGraph.from(program)
        }

        val uppercaseGraph = graphFor("A")
        val lowercaseGraph = graphFor("a")
        val uppercaseRoot = uppercaseGraph.nodes.single { it.id == uppercaseGraph.rootNodeIds.single() }
        val lowercaseRoot = lowercaseGraph.nodes.single { it.id == lowercaseGraph.rootNodeIds.single() }

        assertEquals(CompositionNodeKind.OPERATOR_APPLICATION, uppercaseRoot.kind)
        assertEquals("F()", uppercaseRoot.surface)
        assertEquals(1, uppercaseGraph.edges.size)
        assertEquals("A", uppercaseGraph.constituentsOf(uppercaseRoot.id).single().surface)
        assertEquals("a", lowercaseGraph.constituentsOf(lowercaseRoot.id).single().surface)
        assertNotEquals(uppercaseGraph, lowercaseGraph)
    }

    @Test
    fun `unresolved source remains unresolved and is not assigned a rune identity`() {
        val parsed = RuneAstParser.parse("KaIRiRos")
        val graph = RuneCompositionGraph.from(parsed.program)
        val unresolved = graph.nodes.filter { it.kind == CompositionNodeKind.UNRESOLVED_SEGMENT }

        assertEquals(listOf("K", "RiRos"), unresolved.map { it.surface })
        assertTrue(unresolved.all { it.runeIdentity == null })
        assertTrue(unresolved.all { it.epistemicStatus == MappingEpistemicStatus.UNRESOLVED })
    }

    @Test
    fun `preserves supplementary and malformed surrogate source without normalization`() {
        val raw = "\uD83D\uDE00\uD800"
        val parsed = RuneAstParser.parse(raw)
        val graph = RuneCompositionGraph.from(parsed.program)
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
