package dev.aurakai.language.ast

import dev.aurakai.language.*
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RuneAstImmutabilityTest {
    private val atomicRunes = NineRune.entries.filterNot { it.isCompound }
    private val atomicRune = atomicRunes.first()
    private val secondAtomicRune = atomicRunes[1]

    @Test
    fun programNodeOwnsStatementsAndCopyCannotReintroduceMutableInput() {
        val statement = ExpressionStatement(
            RuneLiteralNode(atomicRune, 0 until 1),
            0 until 1
        )
        val callerOwned = mutableListOf<RuneStatementNode>(statement)
        val node = ProgramNode(callerOwned, 0 until 1)
        callerOwned.clear()

        assertEquals(listOf(statement), node.statements)
        assertEquals(node, node.copy())
        assertEquals(node.statements, node.component1())
        assertThrows(UnsupportedOperationException::class.java) {
            (node.statements as MutableList<RuneStatementNode>).clear()
        }

        val copyInput = mutableListOf<RuneStatementNode>(statement)
        val copied = node.copy(statements = copyInput)
        copyInput.clear()
        assertEquals(listOf(statement), copied.statements)
        assertThrows(UnsupportedOperationException::class.java) {
            (copied.statements as MutableList<RuneStatementNode>).clear()
        }
    }

    @Test
    fun compoundRuneOwnsOrderedConstituentsAndCopyCannotReintroduceMutableInput() {
        val compoundRune = NineRune.entries.first { it.isCompound }
        val first = RuneLiteralNode(atomicRune, 0 until 1)
        val second = RuneLiteralNode(secondAtomicRune, 1 until 2)
        val callerOwned = mutableListOf(first, second)
        val node = CompoundRuneNode(compoundRune, callerOwned, 0 until 2)
        callerOwned.clear()

        assertEquals(listOf(first, second), node.atomicConstituents)
        assertEquals(node, node.copy())
        assertEquals(node.atomicConstituents, node.component2())
        assertThrows(UnsupportedOperationException::class.java) {
            (node.atomicConstituents as MutableList<RuneLiteralNode>).clear()
        }

        val copyInput = mutableListOf(first, second)
        val copied = node.copy(atomicConstituents = copyInput)
        copyInput.clear()
        assertEquals(listOf(first, second), copied.atomicConstituents)
        assertThrows(UnsupportedOperationException::class.java) {
            (copied.atomicConstituents as MutableList<RuneLiteralNode>).clear()
        }
    }

    @Test
    fun compositionResultOwnsUnresolvedSegmentsAcrossConstructorAndCopy() {
        val source = UnicodeSequenceSnapshot.capture("A?")
        val program = ProgramNode(emptyList(), 0 until 2)
        val segment = UnresolvedSegmentNode("?", 1 until 2)
        val callerOwned = mutableListOf(segment)
        val result = AstCompositionResult(source, program, callerOwned)
        callerOwned.clear()

        assertEquals(listOf(segment), result.unresolvedSegments)
        assertFalse(result.isCompletelyResolved)
        assertEquals(result, result.copy())
        assertThrows(UnsupportedOperationException::class.java) {
            (result.unresolvedSegments as MutableList<UnresolvedSegmentNode>).clear()
        }

        val copyInput = mutableListOf(segment)
        val copied = result.copy(unresolvedSegments = copyInput)
        copyInput.clear()
        assertEquals(listOf(segment), copied.unresolvedSegments)
        assertThrows(UnsupportedOperationException::class.java) {
            (copied.unresolvedSegments as MutableList<UnresolvedSegmentNode>).clear()
        }
    }

    @Test
    fun geometryProjectionResultOwnsMapAcrossConstructorAndCopy() {
        val key = RuneLiteralNode(atomicRune, 0 until atomicRune.surfaceForm.length)
        val glyph = GeometricRewritingEngine.canonicalNineRuneGlyphs.getValue(atomicRune)
        val projection = GeometricProjection(
            glyph,
            GeometricRewritingEngine.validateConstraints(glyph)
        )
        val callerOwned = linkedMapOf<RuneExpressionNode, GeometricProjection>(key to projection)
        val result = GeometryProjectionResult(callerOwned)
        callerOwned.clear()

        assertEquals(1, result.projections.size)
        assertEquals(result, result.copy())
        assertThrows(UnsupportedOperationException::class.java) {
            (result.projections as MutableMap<RuneExpressionNode, GeometricProjection>).clear()
        }

        val copyInput = linkedMapOf<RuneExpressionNode, GeometricProjection>(key to projection)
        val copied = result.copy(projections = copyInput)
        copyInput.clear()
        assertEquals(1, copied.projections.size)
        assertThrows(UnsupportedOperationException::class.java) {
            (copied.projections as MutableMap<RuneExpressionNode, GeometricProjection>).clear()
        }
    }

    @Test
    fun compatibilityPipelineOwnsBothProjectionMapAndUnresolvedList() {
        val key = RuneLiteralNode(atomicRune, 0 until atomicRune.surfaceForm.length)
        val statement = ExpressionStatement(key, key.span)
        val program = ProgramNode(listOf(statement), 0 until key.span.last + 1)
        val segment = UnresolvedSegmentNode("?", key.span.last + 1 until key.span.last + 2)
        val glyph = GeometricRewritingEngine.canonicalNineRuneGlyphs.getValue(atomicRune)
        val projection = GeometricProjection(glyph, GeometricRewritingEngine.validateConstraints(glyph))
        val callerMap = linkedMapOf<RuneExpressionNode, GeometricProjection>(key to projection)
        val callerList = mutableListOf(segment)

        val result = AstPipelineResult(program, callerMap, callerList)
        callerMap.clear()
        callerList.clear()

        assertEquals(1, result.geometricProjections.size)
        assertEquals(listOf(segment), result.unresolvedSegments)
        assertFalse(result.isCompletelyResolved)
        assertTrue(result.copy().unresolvedSegments.isNotEmpty())
        assertThrows(UnsupportedOperationException::class.java) {
            (result.geometricProjections as MutableMap<RuneExpressionNode, GeometricProjection>).clear()
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (result.unresolvedSegments as MutableList<UnresolvedSegmentNode>).clear()
        }

        val copyMap = linkedMapOf<RuneExpressionNode, GeometricProjection>(key to projection)
        val copyList = mutableListOf(segment)
        val copied = result.copy(geometricProjections = copyMap, unresolvedSegments = copyList)
        copyMap.clear()
        copyList.clear()
        assertEquals(1, copied.geometricProjections.size)
        assertEquals(listOf(segment), copied.unresolvedSegments)
    }
}
