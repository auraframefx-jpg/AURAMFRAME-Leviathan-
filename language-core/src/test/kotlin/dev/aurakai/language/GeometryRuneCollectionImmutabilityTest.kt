package dev.aurakai.language

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class GeometryRuneCollectionImmutabilityTest {

    @Test
    fun latticePointAtlasIsAnUnmodifiableSnapshot() {
        assertEquals(25, LatticePoint.ALL_5X5_POINTS.size)
        assertFailsWith<UnsupportedOperationException> {
            (LatticePoint.ALL_5X5_POINTS as MutableSet<LatticePoint>).clear()
        }
        assertEquals(25, LatticePoint.ALL_5X5_POINTS.size)
    }

    @Test
    fun placedStrokeCoveredPointsCannotBeMutated() {
        val stroke = PlacedStroke.createCanonical(
            ConcretePrimitive.VERTICAL_I,
            LatticePoint(0, -2),
            LatticePoint(0, 2)
        )
        assertEquals(5, stroke.pointsCovered.size)
        assertFailsWith<UnsupportedOperationException> {
            (stroke.pointsCovered as MutableSet<LatticePoint>).clear()
        }
        assertEquals(5, stroke.pointsCovered.size)
    }

    @Test
    fun constraintValidationResultSnapshotsInputsAndCopyArguments() {
        val violations = linkedSetOf(GeometricConstraint.ANCHOR)
        val diagnostics = mutableListOf("original diagnostic")
        val result = ConstraintValidationResult(false, violations, diagnostics)

        violations += GeometricConstraint.INTERSECT
        diagnostics += "later diagnostic"

        assertEquals(setOf(GeometricConstraint.ANCHOR), result.violatedConstraints)
        assertEquals(listOf("original diagnostic"), result.diagnosticMessages)
        assertFailsWith<UnsupportedOperationException> {
            (result.violatedConstraints as MutableSet<GeometricConstraint>).clear()
        }
        assertFailsWith<UnsupportedOperationException> {
            (result.diagnosticMessages as MutableList<String>).clear()
        }

        val copyViolations = linkedSetOf(GeometricConstraint.ROTATION)
        val copyDiagnostics = mutableListOf("copy diagnostic")
        val copied = result.copy(
            violatedConstraints = copyViolations,
            diagnosticMessages = copyDiagnostics
        )
        copyViolations.clear()
        copyDiagnostics.clear()

        assertEquals(setOf(GeometricConstraint.ROTATION), copied.violatedConstraints)
        assertEquals(listOf("copy diagnostic"), copied.diagnosticMessages)
        assertEquals(result, result.copy())
        val (isValid, copiedViolationsSnapshot, copiedDiagnosticsSnapshot) = copied
        assertEquals(false, isValid)
        assertEquals(setOf(GeometricConstraint.ROTATION), copiedViolationsSnapshot)
        assertEquals(listOf("copy diagnostic"), copiedDiagnosticsSnapshot)

        val engineResult = GeometricRewritingEngine.validateConstraints(LatticeGlyph("empty", emptyList()))
        assertTrue(!engineResult.isValid)
        assertFailsWith<UnsupportedOperationException> {
            (engineResult.violatedConstraints as MutableSet<GeometricConstraint>).clear()
        }
        assertFailsWith<UnsupportedOperationException> {
            (engineResult.diagnosticMessages as MutableList<String>).clear()
        }
    }

    @Test
    fun latticeGlyphOwnsStrokeAndCanonicalStrokeSnapshotsAcrossCopy() {
        val stroke = PlacedStroke.createCanonical(
            ConcretePrimitive.VERTICAL_I,
            LatticePoint(0, -2),
            LatticePoint(0, 2)
        )
        val input = mutableListOf(stroke)
        val glyph = LatticeGlyph("owned-glyph", input, NineRune.RUNE_1_PRIMAL_VESSEL)
        input.clear()

        assertEquals(listOf(stroke), glyph.strokes)
        assertEquals(listOf(stroke), glyph.canonicalStrokes)
        assertFailsWith<UnsupportedOperationException> {
            (glyph.strokes as MutableList<PlacedStroke>).clear()
        }
        assertFailsWith<UnsupportedOperationException> {
            (glyph.canonicalStrokes as MutableList<PlacedStroke>).clear()
        }

        val copyInput = mutableListOf(stroke)
        val copied = glyph.copy(strokes = copyInput)
        copyInput.clear()
        assertEquals(listOf(stroke), copied.strokes)
        assertEquals(glyph, glyph.copy())
        val (id, copiedStrokes, associatedRune) = copied
        assertEquals("owned-glyph", id)
        assertEquals(listOf(stroke), copiedStrokes)
        assertEquals(NineRune.RUNE_1_PRIMAL_VESSEL, associatedRune)
    }

    @Test
    fun canonicalRuneGlyphAtlasAndNestedGlyphCollectionsAreUnmodifiable() {
        val atlas = GeometricRewritingEngine.canonicalNineRuneGlyphs
        assertEquals(9, atlas.size)
        assertFailsWith<UnsupportedOperationException> {
            (atlas as MutableMap<NineRune, LatticeGlyph>).clear()
        }
        assertFailsWith<UnsupportedOperationException> {
            (atlas.getValue(NineRune.RUNE_1_PRIMAL_VESSEL).strokes as MutableList<PlacedStroke>).clear()
        }
    }

    @Test
    fun atomicConstituentsPreserveOrderAndCannotBeMutated() {
        val constituents = NineRune.RUNE_6_FULL_RETURN.atomicConstituents()
        assertEquals(
            listOf(NineRune.RUNE_2_IN_BREATH, NineRune.RUNE_3_FLIPPED_RETURN),
            constituents
        )
        assertFailsWith<UnsupportedOperationException> {
            (constituents as MutableList<NineRune>).clear()
        }
    }

    @Test
    fun tokenizerReturnsAnImmutableListWithoutChangingLiteralSurfacesOrOffsets() {
        val tokens = NineRune.tokenize("aЯ😀")
        assertEquals(listOf("aЯ", "😀"), tokens.map { it.surface })
        assertEquals(listOf(0 to 2, 2 to 4), tokens.map { it.startIndex to it.endIndex })
        assertFailsWith<UnsupportedOperationException> {
            (tokens as MutableList<RuneToken>).clear()
        }
        assertEquals(listOf("aЯ", "😀"), tokens.map { it.surface })
    }

    @Test
    fun cipherArtifactRecordsDefensivelyOwnUnresolvedPortionsAndCopyInputs() {
        val input = mutableListOf("R i R o S")
        val record = CipherArtifactRecord(
            exactString = "KaIRiRos",
            observedStructure = "mixed-case observed sequence",
            epistemicStatus = MappingEpistemicStatus.UNRESOLVED,
            unresolvedPortions = input,
            notes = "preserve without decoding"
        )
        input.clear()

        assertEquals(listOf("R i R o S"), record.unresolvedPortions)
        assertFailsWith<UnsupportedOperationException> {
            (record.unresolvedPortions as MutableList<String>).clear()
        }

        val copyInput = mutableListOf("unresolved-copy")
        val copied = record.copy(unresolvedPortions = copyInput)
        copyInput.clear()
        assertEquals(listOf("unresolved-copy"), copied.unresolvedPortions)
        assertEquals(record, record.copy())
        val (exact, structure, status, portions, notes) = copied
        assertEquals("KaIRiRos", exact)
        assertEquals("mixed-case observed sequence", structure)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, status)
        assertEquals(listOf("unresolved-copy"), portions)
        assertEquals("preserve without decoding", notes)
    }

    @Test
    fun cipherArtifactRegistryAndNestedRecordsAreUnmodifiable() {
        assertEquals(5, NineRunesAtlasRegistry.cipherArtifacts.size)
        assertFailsWith<UnsupportedOperationException> {
            (NineRunesAtlasRegistry.cipherArtifacts as MutableList<CipherArtifactRecord>).clear()
        }
        assertFailsWith<UnsupportedOperationException> {
            (NineRunesAtlasRegistry.cipherArtifacts.last().unresolvedPortions as MutableList<String>).clear()
        }
    }
}
