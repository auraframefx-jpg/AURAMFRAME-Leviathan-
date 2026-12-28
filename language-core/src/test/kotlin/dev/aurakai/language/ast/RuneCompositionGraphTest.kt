package dev.aurakai.language.ast

import dev.aurakai.language.NineRune
import dev.aurakai.language.UnicodeSequenceSnapshot
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RuneCompositionGraphTest {
    @Test
    fun `root sequence and group members preserve structural order only`() {
        val source = "A · aЯ · aЯG"
        val composition = RuneAstComposer.compose(source)
        val graph = RuneCompositionGraphBuilder.build(composition.source, composition.program)

        val sequence = graph.edges
            .filter { it.fromNodeId == RuneCompositionGraphBuilder.ROOT_NODE_ID }
            .sortedBy { it.order }

        assertEquals(3, sequence.size)
        assertEquals(listOf(0, 1, 2), sequence.map { it.order })
        assertEquals(CompositionNodeKind.ROOT, graph.node(RuneCompositionGraphBuilder.ROOT_NODE_ID)!!.kind)

        val groupId = "root/segment-1"
        val group = graph.node(groupId)!!
        assertEquals(CompositionNodeKind.GROUP, group.kind)
        assertEquals("aЯ", group.rawText)

        val members = graph.edges
            .filter { it.fromNodeId == groupId && it.kind == CompositionEdgeKind.MEMBER }
            .sortedBy { it.order }
            .map { graph.node(it.toNodeId)!! }

        assertEquals(listOf(0, 1), graph.edges.filter {
            it.fromNodeId == groupId && it.kind == CompositionEdgeKind.MEMBER
        }.sortedBy { it.order }.map { it.order })
        assertEquals(listOf("a", "Я"), members.map { it.rawText })

        val astGroup = (composition.program.statements[1] as ExpressionStatement)
            .expression as CompoundRuneNode
        assertEquals(NineRune.RUNE_6_FULL_RETURN, astGroup.compoundRune)
        assertEquals("aЯ", astGroup.compoundRune.surfaceForm)
    }

    @Test
    fun `unresolved status remains on AST and is not copied into structural nodes`() {
        val source = "KaIRiRos"
        val composition = RuneAstComposer.compose(source)
        val graph = RuneCompositionGraphBuilder.build(composition.source, composition.program)

        assertEquals(listOf("K", "RiRos"), composition.unresolvedSegments.map { it.rawText })
        assertFalse(composition.isCompletelyResolved)
        assertTrue(composition.unresolvedSegments.all {
            it.epistemicStatus.name == "UNRESOLVED"
        })

        val sequence = graph.edges
            .filter { it.fromNodeId == RuneCompositionGraphBuilder.ROOT_NODE_ID }
            .sortedBy { it.order }
            .map { graph.node(it.toNodeId)!! }

        assertEquals(listOf("K", "a", "I", "RiRos"), sequence.map { it.rawText })
        assertTrue(sequence.all { it.kind == CompositionNodeKind.SEGMENT })
    }

    @Test
    fun `supplementary scalar and malformed surrogate remain exact in source and AST`() {
        val source = "\uD83D\uDE00\uD800"
        val composition = RuneAstComposer.compose(source)
        val graph = RuneCompositionGraphBuilder.build(composition.source, composition.program)
        val unresolved = composition.unresolvedSegments.single()

        assertEquals(source, graph.source.rawText)
        assertEquals(listOf(0x1F600, 0xD800), graph.source.codePoints)
        assertTrue(graph.source.hasMalformedSurrogates)
        assertEquals(source, unresolved.rawText)
        assertEquals(0 until 3, unresolved.span)
        assertEquals(source, graph.node("root/segment-0")!!.rawText)
        assertEquals(SourceSpan(0, 3), graph.node("root/segment-0")!!.span)
    }

    @Test
    fun `Unicode identity remains in source snapshot and recognition remains in AST`() {
        val source = "ЯR"
        val composition = RuneAstComposer.compose(source)
        val graph = RuneCompositionGraphBuilder.build(composition.source, composition.program)

        assertEquals(listOf(0x042F, 0x0052), graph.source.codePoints)
        val first = (composition.program.statements[0] as ExpressionStatement)
            .expression as RuneLiteralNode
        assertEquals(NineRune.RUNE_3_FLIPPED_RETURN, first.rune)
        assertEquals(listOf("R"), composition.unresolvedSegments.map { it.rawText })
        assertEquals(listOf(CompositionNodeKind.SEGMENT, CompositionNodeKind.SEGMENT),
            graph.edges.filter { it.fromNodeId == RuneCompositionGraphBuilder.ROOT_NODE_ID }
                .sortedBy { it.order }
                .map { graph.node(it.toNodeId)!!.kind })
        assertEquals(listOf("Я", "R"), graph.edges
            .filter { it.fromNodeId == RuneCompositionGraphBuilder.ROOT_NODE_ID }
            .sortedBy { it.order }
            .map { graph.node(it.toNodeId)!!.rawText })
    }

    @Test
    fun `graph collections are immutable snapshots`() {
        val source = "A · aЯ"
        val graph = RuneCompositionGraphBuilder.build(
            UnicodeSequenceSnapshot.capture(source),
            RuneAstComposer.compose(source).program
        )

        assertThrows(UnsupportedOperationException::class.java) {
            (graph.nodes as MutableList).clear()
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (graph.edges as MutableList).clear()
        }
    }

    @Test
    fun `AST spans must bind to the exact captured source`() {
        val source = "A"
        val mismatched = UnicodeSequenceSnapshot.capture("a")
        val composition = RuneAstComposer.compose(source)

        assertThrows(IllegalArgumentException::class.java) {
            RuneCompositionGraphBuilder.build(mismatched, composition.program)
        }
    }

    @Test
    fun `application node retains ordered operand edge without operator or geometry metadata`() {
        val source = "F(a)"
        val operand = RuneLiteralNode(NineRune.RUNE_2_IN_BREATH, 2 until 3)
        val application = OperatorApplicationNode(RuneOperator.FLIP, operand, 0 until source.length)
        val program = ProgramNode(
            listOf(ExpressionStatement(application, 0 until source.length)),
            0 until source.length
        )
        val graph = RuneCompositionGraphBuilder.build(
            UnicodeSequenceSnapshot.capture(source),
            program
        )

        val applicationNode = graph.node("root/segment-0")!!
        assertEquals(CompositionNodeKind.APPLICATION, applicationNode.kind)
        assertEquals("F(a)", applicationNode.rawText)

        val operandEdge = graph.edges.single { it.kind == CompositionEdgeKind.OPERAND }
        assertEquals(0, operandEdge.order)
        val operandNode = graph.node(operandEdge.toNodeId)!!
        assertEquals(CompositionNodeKind.SEGMENT, operandNode.kind)
        assertEquals("a", operandNode.rawText)
        assertEquals(RuneOperator.FLIP, application.operator)
    }

    @Test
    fun `graph node API contains structural data only`() {
        val graph = RuneCompositionGraphBuilder.build(
            UnicodeSequenceSnapshot.capture("aЯG"),
            RuneAstComposer.compose("aЯG").program
        )
        val forbiddenFields = setOf(
            "runeIdentity",
            "epistemicStatus",
            "exactSurfaceIdentity",
            "operator"
        )

        assertTrue(graph.nodes.isNotEmpty())
        assertTrue(graph.nodes.all { node ->
            node::class.java.declaredFields.none { it.name in forbiddenFields }
        })
        assertTrue(graph.nodes.all {
            it.kind in setOf(
                CompositionNodeKind.ROOT,
                CompositionNodeKind.SEGMENT,
                CompositionNodeKind.GROUP,
                CompositionNodeKind.APPLICATION
            )
        })
    }
}
