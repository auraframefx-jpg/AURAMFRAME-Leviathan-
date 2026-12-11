package dev.aurakai.language

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class UnicodeSequenceSnapshotTest {

    @Test
    fun `preserves exact source and distinguishes case and script code points`() {
        val raw = "A a Я R"
        val snapshot = UnicodeSequenceSnapshot.capture(raw)

        assertEquals(raw, snapshot.rawText)
        assertEquals(listOf(0x41, 0x20, 0x61, 0x20, 0x042F, 0x20, 0x52), snapshot.codePoints)
        assertFalse(snapshot.hasMalformedSurrogates)
    }

    @Test
    fun `represents supplementary code point as one unit with two UTF16 offsets`() {
        val raw = "x😀y"
        val snapshot = UnicodeSequenceSnapshot.capture(raw)

        assertEquals(listOf(0x78, 0x1F600, 0x79), snapshot.codePoints)
        assertEquals(
            UnicodeCodePointUnit(0x1F600, 1, 3, true),
            snapshot.units[1]
        )
        assertEquals(4, snapshot.utf16Length)
    }

    @Test
    fun `preserves combining sequence without normalization or grapheme claims`() {
        val raw = "e\u0301"
        val snapshot = UnicodeSequenceSnapshot.capture(raw)

        assertEquals(raw, snapshot.rawText)
        assertEquals(listOf(0x65, 0x0301), snapshot.codePoints)
        assertEquals(2, snapshot.units.size)
        assertFalse(snapshot.hasMalformedSurrogates)
    }

    @Test
    fun `retains unpaired surrogates and marks them malformed without replacement`() {
        val raw = "a\uD800b\uDC00"
        val snapshot = UnicodeSequenceSnapshot.capture(raw)

        assertEquals(raw, snapshot.rawText)
        assertEquals(listOf(0x61, 0xD800, 0x62, 0xDC00), snapshot.codePoints)
        assertTrue(snapshot.hasMalformedSurrogates)
        assertFalse(snapshot.units[1].isWellFormed)
        assertFalse(snapshot.units[3].isWellFormed)
        assertEquals(1, snapshot.units[1].utf16Start)
        assertEquals(2, snapshot.units[1].utf16EndExclusive)
    }

    @Test
    fun `empty input produces an empty well formed snapshot`() {
        val snapshot = UnicodeSequenceSnapshot.capture("")

        assertEquals("", snapshot.rawText)
        assertTrue(snapshot.units.isEmpty())
        assertTrue(snapshot.codePoints.isEmpty())
        assertFalse(snapshot.hasMalformedSurrogates)
    }
}
