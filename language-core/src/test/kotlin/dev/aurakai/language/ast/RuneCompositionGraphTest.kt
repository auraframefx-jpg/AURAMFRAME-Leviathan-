package dev.aurakai.language.ast

import dev.aurakai.language.MappingEpistemicStatus
import dev.aurakai.language.NineRune
import dev.aurakai.language.RuneSymbolIdentity
import dev.aurakai.language.UnicodeSequenceSnapshot
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RuneCompositionGraphTest {
    @Test
    fun `canonical compounds retain identity and ordered constituents`() {
        val source = "A · aЯ · aЯG"
        val composition = RuneAstComposer.compose(source)
        val graph = RuneCompositionGraphBuilder.build(
            composition.source,
            composition.program
        )

        val sequence = graph.edges
            .filter { it.fromNodeId == RuneCompositionGraphBuilder.PROGRAM_NODE_ID }
            .sortedBy { it.order }

        assertEquals(3, sequence.size)
        assertEquals(listOf(0, 1, 2), sequence.map { it.order })

        val compoundId = "program/statement-1"
        val compound = graph.node(compoundId)!!
        assertEquals(CompositionNodeKind.COMPOUND_RUNE, compound.kind)
        assertEquals(NineRune.RUNE_6_FULL_RETURN, compound.runeIdentity)
        assertEquals("aЯ", compound.rawText)

        val constituents = graph.edges
            .filter { it.fromNodeId == compoundId && it.kind == CompositionEdgeKind.CONSTITUENT }
            .sortedBy { it.order }
            .map { graph.node(it.toNodeId)!! }

        assertEquals(listOf(NineRune.RUNE_2_IN_BREATH, NineRune.RUNE_3_FLIPPED_RETURN),
            constituents.map { it.runeIdentity })
        assertEquals(listOf("a", "Я"), constituents.map { it.rawText })
        assertEquals(MappingEpistemicStatus.DOCUMENTED_CLAIM, compound.epistemicStatus)
    }

    @Test
    fun `unresolved segments remain explicit and are not mapped`() {
        val source = "KaIRiRos"
        val composition = RuneAstComposer.compose(source)
        val graph = RuneCompositionGraphBuilder.build(
            composition.source,
            composition.program
        )
        val unresolved = graph.nodes.filter {
            it.kind == CompositionNodeKind.UNRESOLVED_SEGMENT
        }

        assertEquals(listOf("K", "RiRos"), unresolved.map { it.rawText })
        assertTrue(unresolved.all {
            it.epistemicStatus == MappingEpistemicStatus.UNRESOLVED
        })
        assertTrue(unresolved.all { it.runeIdentity == null })
        assertTrue(unresolved.all { it.exactSurfaceIdentity?.rawSurface == it.rawText })
    }

    @Test
    fun `supplementary and malformed surrogate source units are preserved`() {
        val source = "\uD83D\uDE00\uD800"
        val composition = RuneAstComposer.compose(source)
        val graph = RuneCompositionGraphBuilder.build(composition.source, composition.program)
        val unresolved = graph.nodes.single {
            it.kind == CompositionNodeKind.UNRESOLVED_SEGMENT
        }

        assertEquals(source, graph.source.rawText)
        assertEquals(listOf(0x1F600, 0xD800), graph.source.codePoints)
        assertTrue(graph.source.hasMalformedSurrogates)
        assertEquals(source, unresolved.rawText)
        assertEquals(SourceSpan(0, 3), unresolved.span)
        assertEquals(source, unresolved.exactSurfaceIdentity?.rawSurface)
        assertEquals(listOf(0x1F600, 0xD800), unresolved.exactSurfaceIdentity?.codePoints)
        assertTrue(unresolved.exactSurfaceIdentity?.hasMalformedSurrogateUnits == true)
    }

    @Test
    fun `exact surface identity remains separate from recognition and status`() {
        val source = "ЯR aЯ"
        val composition = RuneAstComposer.compose(source)
        val graph = RuneCompositionGraphBuilder.build(composition.source, composition.program)
        val cyrillic = graph.node("program/statement-0")!!
        val latin = graph.node("program/statement-1")!!
        val compound = graph.node("program/statement-2")!!

        assertEquals(NineRune.RUNE_3_FLIPPED_RETURN, cyrillic.runeIdentity)
        assertEquals("Я", cyrillic.exactSurfaceIdentity?.rawSurface)
        assertEquals(listOf(0x042F), cyrillic.exactSurfaceIdentity?.codePoints)
        assertEquals("R", latin.exactSurfaceIdentity?.rawSurface)
        assertEquals(listOf(0x0052), latin.exactSurfaceIdentity?.codePoints)
        assertFalse(cyrillic.exactSurfaceIdentity == latin.exactSurfaceIdentity)
        assertEquals("aЯ", compound.exactSurfaceIdentity?.rawSurface)
        assertEquals(listOf(0x0061, 0x042F), compound.exactSurfaceIdentity?.codePoints)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, latin.epistemicStatus)
    }

    @Test
    fun `copy cannot detach exact identity from changed source text`() {
        val composition = RuneAstComposer.compose("Я")
        val graph = RuneCompositionGraphBuilder.build(composition.source, composition.program)
        val node = graph.node("program/statement-0")!!

        assertThrows(IllegalArgumentException::class.java) {
            node.copy(rawText = "R")
        }
        val explicitlyRecaptured = node.copy(
            kind = CompositionNodeKind.UNRESOLVED_SEGMENT,
            rawText = "R",
            runeIdentity = null,
            epistemicStatus = MappingEpistemicStatus.UNRESOLVED,
            exactSurfaceIdentity = RuneSymbolIdentity.capture("R")
        )
        assertEquals("R", explicitlyRecaptured.exactSurfaceIdentity?.rawSurface)
        assertEquals(null, explicitlyRecaptured.runeIdentity)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, explicitlyRecaptured.epistemicStatus)
    }

    @Test
    fun `constructor rejects an identity for a different exact surface`() {
        assertThrows(IllegalArgumentException::class.java) {
            CompositionGraphNode(
                id = "mismatch",
                kind = CompositionNodeKind.UNRESOLVED_SEGMENT,
                rawText = "Я",
                span = SourceSpan(0, 1),
                epistemicStatus = MappingEpistemicStatus.UNRESOLVED,
                exactSurfaceIdentity = RuneSymbolIdentity.capture("R")
            )
        }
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
    fun `operator applications retain an operand edge without geometric projection`() {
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

        val applicationNode = graph.node("program/statement-0")!!
        assertEquals(CompositionNodeKind.OPERATOR_APPLICATION, applicationNode.kind)
        assertEquals(RuneOperator.FLIP, applicationNode.operator)
        assertEquals("F(a)", applicationNode.rawText)

        val operandEdge = graph.edges.single { it.kind == CompositionEdgeKind.OPERAND }
        assertEquals(0, operandEdge.order)
        val operandNode = graph.node(operandEdge.toNodeId)!!
        assertEquals(CompositionNodeKind.ATOMIC_RUNE, operandNode.kind)
        assertEquals("a", operandNode.rawText)
    }

    @Test
    fun `graph contains no geometric projection or semantic result`() {
        val source = "aЯG"
        val graph = RuneCompositionGraphBuilder.build(
            UnicodeSequenceSnapshot.capture(source),
            RuneAstComposer.compose(source).program
        )

        assertFalse(graph.nodes.isEmpty())
        assertTrue(graph.nodes.all { it.epistemicStatus != null || it.kind == CompositionNodeKind.PROGRAM })
    }
}
