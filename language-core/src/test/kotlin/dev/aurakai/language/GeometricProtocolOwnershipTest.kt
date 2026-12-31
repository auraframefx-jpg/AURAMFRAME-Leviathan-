package dev.aurakai.language

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class GeometricProtocolOwnershipTest {
    @Test
    fun `lattice glyph snapshots caller strokes and exposes unmodifiable views`() {
        val stroke = PlacedStroke.createCanonical(
            ConcretePrimitive.VERTICAL_I,
            LatticePoint(0, -1),
            LatticePoint(0, 1)
        )
        val input = mutableListOf(stroke)
        val glyph = LatticeGlyph("owned", input, NineRune.RUNE_2_IN_BREATH)
        input.clear()

        assertEquals(listOf(stroke), glyph.strokes)
        assertEquals(1, glyph.canonicalStrokes.size)
        assertThrows(UnsupportedOperationException::class.java) {
            (glyph.strokes as MutableList).clear()
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (glyph.canonicalStrokes as MutableList).clear()
        }
        assertEquals(glyph, glyph.copy())
        assertEquals(glyph.hashCode(), glyph.copy().hashCode())

        val (id, strokes, associatedRune) = glyph
        assertEquals("owned", id)
        assertEquals(listOf(stroke), strokes)
        assertEquals(NineRune.RUNE_2_IN_BREATH, associatedRune)
    }

    @Test
    fun `lattice glyph copy takes a fresh defensive snapshot`() {
        val stroke = PlacedStroke.createCanonical(
            ConcretePrimitive.VERTICAL_I,
            LatticePoint(0, -1),
            LatticePoint(0, 1)
        )
        val replacement = mutableListOf(stroke)
        val copied = LatticeGlyph("original", emptyList()).copy(strokes = replacement)
        replacement.clear()

        assertEquals(listOf(stroke), copied.strokes)
        assertEquals("original", copied.id)
    }

    @Test
    fun `constraint validation result snapshots both caller collections`() {
        val violated = linkedSetOf(GeometricConstraint.ANCHOR)
        val messages = mutableListOf("missing anchor")
        val result = ConstraintValidationResult(false, violated, messages)
        violated.clear()
        messages.clear()

        assertEquals(setOf(GeometricConstraint.ANCHOR), result.violatedConstraints)
        assertEquals(listOf("missing anchor"), result.diagnosticMessages)
        assertThrows(UnsupportedOperationException::class.java) {
            (result.violatedConstraints as MutableSet).clear()
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (result.diagnosticMessages as MutableList).clear()
        }
        assertEquals(result, result.copy())
        assertEquals(result.hashCode(), result.copy().hashCode())

        val (isValid, copiedViolations, copiedMessages) = result
        assertEquals(false, isValid)
        assertEquals(setOf(GeometricConstraint.ANCHOR), copiedViolations)
        assertEquals(listOf("missing anchor"), copiedMessages)
    }
    @Test
    fun `lattice point atlas is an unmodifiable snapshot`() {
        assertEquals(25, LatticePoint.ALL_5X5_POINTS.size)
        assertThrows(UnsupportedOperationException::class.java) {
            (LatticePoint.ALL_5X5_POINTS as MutableSet<LatticePoint>).clear()
        }
        assertEquals(25, LatticePoint.ALL_5X5_POINTS.size)
    }

    @Test
    fun `placed stroke covered points cannot be mutated`() {
        val stroke = PlacedStroke.createCanonical(
            ConcretePrimitive.VERTICAL_I,
            LatticePoint(0, -2),
            LatticePoint(0, 2)
        )
        assertEquals(5, stroke.pointsCovered.size)
        assertThrows(UnsupportedOperationException::class.java) {
            (stroke.pointsCovered as MutableSet<LatticePoint>).clear()
        }
        assertEquals(5, stroke.pointsCovered.size)
    }

}
