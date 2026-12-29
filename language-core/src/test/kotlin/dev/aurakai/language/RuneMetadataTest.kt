package dev.aurakai.language

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertIs
import org.junit.jupiter.api.Assertions.assertNotSame
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RuneMetadataTest {
    @Test
    fun `surface identity preserves case and script distinctions`() {
        val upper = RuneSurfaceIdentity(1, "A")
        val lower = RuneSurfaceIdentity(2, "a")
        val cyrillic = RuneSurfaceIdentity(3, "\u042F")
        val latin = RuneSurfaceIdentity(4, "R")

        assertNotSame(upper, lower)
        assertEquals(listOf(0x41), upper.codePointValues)
        assertEquals(listOf(0x61), lower.codePointValues)
        assertEquals(listOf(0x42F), cyrillic.codePointValues)
        assertEquals(listOf(0x52), latin.codePointValues)
        assertTrue(cyrillic.exactSurface != latin.exactSurface)
    }

    @Test
    fun `surface identity retains supplementary scalar and isolated surrogate value`() {
        val raw = "\uD83D\uDE00\uD800"
        val identity = RuneSurfaceIdentity(10, raw)

        assertEquals(raw, identity.exactSurface)
        assertEquals(listOf(0x1F600, 0xD800), identity.codePointValues)
        assertThrows(UnsupportedOperationException::class.java) {
            (identity.codePointValues as MutableList<Int>).add(0x41)
        }
    }

    @Test
    fun `legacy adapter separates dimensions and leaves absent provenance unspecified`() {
        val metadata = NineRune.RUNE_3_FLIPPED_RETURN.toMetadata()

        assertEquals(RuneSurfaceIdentity(3, "\u042F"), metadata.identity)
        assertEquals("Flipped Return", metadata.lexicalClaim.title)
        assertTrue(metadata.lexicalClaim.text.contains("U+042F"))
        assertEquals(RuneCompositionClass.ATOMIC, metadata.compositionClass)
        assertEquals(
            MappingEpistemicStatus.DOCUMENTED_CLAIM,
            metadata.epistemicClassification.status
        )
        assertIs<RuneProvenance.Unspecified>(metadata.provenance)
    }

    @Test
    fun `lexical claim and epistemic classification can vary independently`() {
        val original = NineRune.RUNE_8_TURNING_STONE.toMetadata()
        val revisedClaim = original.copy(
            lexicalClaim = RuneLexicalClaim("Unverified title", "Unverified wording")
        )

        assertEquals(original.identity, revisedClaim.identity)
        assertEquals(original.compositionClass, revisedClaim.compositionClass)
        assertEquals(original.epistemicClassification, revisedClaim.epistemicClassification)
        assertEquals(RuneProvenance.Unspecified, revisedClaim.provenance)
        assertEquals(
            MappingEpistemicStatus.CANDIDATE_MAPPING,
            revisedClaim.epistemicClassification.status
        )
    }

    @Test
    fun `cited provenance snapshots its source list without inventing citations`() {
        val citation = RuneSourceCitation(
            "docs/source.md",
            "section-4",
            "verbatim source excerpt",
            MappingEpistemicStatus.OBSERVED_FORM
        )
        val callerOwned = mutableListOf(citation)
        val provenance = RuneProvenance.Cited(callerOwned)
        callerOwned.clear()

        assertEquals(listOf(citation), provenance.citations)
        assertThrows(UnsupportedOperationException::class.java) {
            (provenance.citations as MutableList<RuneSourceCitation>).clear()
        }
        assertThrows(IllegalArgumentException::class.java) {
            RuneProvenance.Cited(emptyList())
        }
    }
}
