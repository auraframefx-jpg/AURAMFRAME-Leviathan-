package dev.aurakai.language.ast

import dev.aurakai.language.UnicodeSequenceSnapshot
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RuneAstCompositionSeparationTest {
    @Test
    fun `AST composition retains exact source and unresolved spans without invoking geometry`() {
        val source = UnicodeSequenceSnapshot.capture("A · aЯ · KaIRiRos")
        val composition = RuneAstComposer.compose(source)

        assertSame(source, composition.source)
        assertEquals(source.rawText.length, composition.program.span.last + 1)
        assertFalse(composition.isCompletelyResolved)
        assertEquals(listOf("K", "RiRos"), composition.unresolvedSegments.map { it.rawText })

        composition.program.statements.forEach { statement ->
            val expression = (statement as ExpressionStatement).expression
            val start = expression.span.first
            val endExclusive = expression.span.last + 1
            assertEquals(source.rawText.substring(start, endExclusive), when (expression) {
                is RuneLiteralNode -> expression.rune.surfaceForm
                is CompoundRuneNode -> expression.compoundRune.surfaceForm
                is UnresolvedSegmentNode -> expression.rawText
                is OperatorApplicationNode -> source.rawText.substring(start, endExclusive)
            })
        }
    }

    @Test
    fun `geometry is an explicit independent projection over an unchanged AST`() {
        val composition = RuneAstComposer.compose("A · aЯ · unresolved")
        val originalProgram = composition.program
        val originalSource = composition.source.rawText

        val geometry = RuneGeometryProjector.project(composition)

        assertEquals(2, geometry.projections.size)
        assertSame(originalProgram, composition.program)
        assertEquals(originalSource, composition.source.rawText)
        assertEquals("unresolved", composition.unresolvedSegments.single().rawText)
    }

    @Test
    fun `composition accepts supplementary and malformed source without replacement`() {
        val supplementary = "\uD83D\uDE00"
        val malformed = "\uD800"
        val raw = supplementary + malformed
        val source = UnicodeSequenceSnapshot.capture(raw)
        val composition = RuneAstComposer.compose(source)

        assertEquals(raw, source.rawText)
        assertTrue(source.hasMalformedSurrogates)
        assertEquals(listOf(supplementary, malformed), composition.unresolvedSegments.map { it.rawText })
        assertEquals(listOf(0 until 2, 2 until 3), composition.unresolvedSegments.map { it.span })
        assertEquals(raw, composition.unresolvedSegments.joinToString("") { it.rawText })
    }

    @Test
    fun `composition graph can be built before any geometric projection`() {
        val composition = RuneAstComposer.compose("aЯG")
        val graph = RuneCompositionGraphBuilder.build(
            composition.source,
            composition.program
        )

        assertEquals("aЯG", graph.node("program/statement-0")!!.rawText)
        assertTrue(graph.nodes.none { it.kind == CompositionNodeKind.OPERATOR_APPLICATION })
    }
}
