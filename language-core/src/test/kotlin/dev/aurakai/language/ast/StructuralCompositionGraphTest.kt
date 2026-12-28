package dev.aurakai.language.ast

import dev.aurakai.language.UnicodeSequenceSnapshot
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class StructuralCompositionGraphTest {
    @Test
    fun `root sequence and group members preserve source order`() {
        val composition = RuneAstComposer.compose("A · aЯ · aЯG")
        val graph = StructuralCompositionGraphBuilder.build(composition)

        val sequence = graph.edges
            .filter { it.fromNodeId == StructuralCompositionGraphBuilder.ROOT_NODE_ID }
            .sortedBy { it.order }

        assertEquals(listOf(0, 1, 2), sequence.map { it.order })
        assertEquals(listOf("A", "aЯ", "aЯG"), sequence.map { graph.node(it.toNodeId)!!.rawText })

        val groupId = "root/segment-1"
        val members = graph.edges
            .filter { it.fromNodeId == groupId && it.kind == StructuralCompositionEdgeKind.MEMBER }
            .sortedBy { it.order }
            .map { graph.node(it.toNodeId)!!.rawText }

        assertEquals(listOf("a", "Я"), members)
        assertEquals(StructuralCompositionNodeKind.GROUP, graph.node(groupId)!!.kind)
    }

    @Test
    fun `unresolved classifications remain in AST and are not copied into structural nodes`() {
        val composition = RuneAstComposer.compose("KaIRiRos")
        val graph = StructuralCompositionGraphBuilder.build(composition)

        assertEquals(listOf("K", "RiRos"), composition.unresolvedSegments.map { it.rawText })
        assertEquals(
            listOf("K", "a", "I", "RiRos"),
            graph.edges
                .filter { it.fromNodeId == StructuralCompositionGraphBuilder.ROOT_NODE_ID }
                .sortedBy { it.order }
                .map { graph.node(it.toNodeId)!!.rawText }
        )
        assertFalse(
            StructuralCompositionNode::class.java.declaredFields.any {
                it.name in setOf("runeIdentity", "epistemicStatus", "operator", "lexicalMeaning")
            }
        )
    }

    @Test
    fun `Cyrillic Ya and Latin R remain distinct exact source segments`() {
        val composition = RuneAstComposer.compose("ЯR")
        val graph = StructuralCompositionGraphBuilder.build(composition)
        val segments = graph.edges
            .filter { it.fromNodeId == StructuralCompositionGraphBuilder.ROOT_NODE_ID }
            .sortedBy { it.order }
            .map { graph.node(it.toNodeId)!! }

        assertEquals(listOf("Я", "R"), segments.map { it.rawText })
        assertEquals(listOf(0x042F, 0x0052), graph.source.codePoints)
        assertEquals(listOf("R"), composition.unresolvedSegments.map { it.rawText })
    }

    @Test
    fun `supplementary scalar and malformed surrogate remain exact source units`() {
        val raw = "\uD83D\uDE00\uD800"
        val composition = RuneAstComposer.compose(raw)
        val graph = StructuralCompositionGraphBuilder.build(composition)
        val segment = graph.edges
            .single { it.fromNodeId == StructuralCompositionGraphBuilder.ROOT_NODE_ID }
            .let { graph.node(it.toNodeId)!! }

        assertEquals(raw, graph.source.rawText)
        assertEquals(listOf(0x1F600, 0xD800), graph.source.codePoints)
        assertTrue(graph.source.hasMalformedSurrogates)
        assertEquals(raw, segment.rawText)
        assertEquals(StructuralSourceSpan(0, 3), segment.span)
    }

    @Test
    fun `operator application keeps ordered operand edge without projection`() {
        val raw = "F(a)"
        val operand = RuneLiteralNode(dev.aurakai.language.NineRune.RUNE_2_IN_BREATH, 2 until 3)
        val application = OperatorApplicationNode(RuneOperator.FLIP, operand, 0 until raw.length)
        val program = ProgramNode(
            listOf(ExpressionStatement(application, 0 until raw.length)),
            0 until raw.length
        )
        val graph = StructuralCompositionGraphBuilder.build(
            UnicodeSequenceSnapshot.capture(raw),
            program
        )

        val applicationNode = graph.node("root/segment-0")!!
        val operandEdge = graph.edges.single { it.kind == StructuralCompositionEdgeKind.OPERAND }
        assertEquals(StructuralCompositionNodeKind.APPLICATION, applicationNode.kind)
        assertEquals("F(a)", applicationNode.rawText)
        assertEquals(0, operandEdge.order)
        assertEquals("a", graph.node(operandEdge.toNodeId)!!.rawText)
    }

    @Test
    fun `graph collections are immutable snapshots`() {
        val graph = StructuralCompositionGraphBuilder.build(RuneAstComposer.compose("A · aЯ"))

        assertThrows(UnsupportedOperationException::class.java) {
            (graph.nodes as MutableList).clear()
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (graph.edges as MutableList).clear()
        }
    }

    @Test
    fun `source snapshot and AST spans must agree`() {
        val composition = RuneAstComposer.compose("A")

        assertThrows(IllegalArgumentException::class.java) {
            StructuralCompositionGraphBuilder.build(
                UnicodeSequenceSnapshot.capture("a"),
                composition.program
            )
        }
    }

    @Test
    fun `empty operand retains its nonzero source offset`() {
        val raw = "F()"
        val emptyOperand = UnresolvedSegmentNode("", 2 until 2)
        val application = OperatorApplicationNode(
            RuneOperator.FLIP,
            emptyOperand,
            0 until raw.length
        )
        val program = ProgramNode(
            listOf(ExpressionStatement(application, 0 until raw.length)),
            0 until raw.length
        )
        val graph = StructuralCompositionGraphBuilder.build(
            UnicodeSequenceSnapshot.capture(raw),
            program
        )

        val operandEdge = graph.edges.single {
            it.kind == StructuralCompositionEdgeKind.OPERAND
        }
        val operand = graph.node(operandEdge.toNodeId)!!

        assertEquals("", operand.rawText)
        assertEquals(StructuralSourceSpan(2, 2), operand.span)
    }

    @Test
    fun `empty source has an empty root span`() {
        val composition = RuneAstComposer.compose("")
        val graph = StructuralCompositionGraphBuilder.build(composition)

        assertEquals(StructuralSourceSpan(0, 0), graph.node("root")!!.span)
        assertTrue(graph.edges.isEmpty())
        assertEquals("", graph.source.rawText)
    }
}
