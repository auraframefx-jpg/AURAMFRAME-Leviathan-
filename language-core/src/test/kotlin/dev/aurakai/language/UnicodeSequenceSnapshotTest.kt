package dev.aurakai.language

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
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

    @Test
    fun `isolated high surrogate is retained and independently marked malformed`() {
        val raw = "\uD800"
        val snapshot = UnicodeSequenceSnapshot.capture(raw)

        assertEquals(raw, snapshot.rawText)
        assertEquals(listOf(0xD800), snapshot.codePoints)
        assertEquals(1, snapshot.units.size)
        assertFalse(snapshot.units.single().isWellFormed)
        assertTrue(snapshot.hasMalformedSurrogates)
    }

    @Test
    fun `isolated low surrogate is retained and independently marked malformed`() {
        val raw = "\uDC00"
        val snapshot = UnicodeSequenceSnapshot.capture(raw)

        assertEquals(raw, snapshot.rawText)
        assertEquals(listOf(0xDC00), snapshot.codePoints)
        assertEquals(1, snapshot.units.size)
        assertFalse(snapshot.units.single().isWellFormed)
        assertTrue(snapshot.hasMalformedSurrogates)
    }

    @Test
    fun `unpaired high surrogate adjacent to valid supplementary pair remains distinct`() {
        val raw = "\uD800😀"
        val snapshot = UnicodeSequenceSnapshot.capture(raw)

        assertEquals(raw, snapshot.rawText)
        assertEquals(listOf(0xD800, 0x1F600), snapshot.codePoints)
        assertEquals(
            listOf(
                UnicodeCodePointUnit(0xD800, 0, 1, false),
                UnicodeCodePointUnit(0x1F600, 1, 3, true)
            ),
            snapshot.units
        )
        assertTrue(snapshot.hasMalformedSurrogates)
    }

    @Test
    fun `unpaired low surrogate adjacent to valid supplementary pair remains distinct`() {
        val raw = "😀\uDC00"
        val snapshot = UnicodeSequenceSnapshot.capture(raw)

        assertEquals(raw, snapshot.rawText)
        assertEquals(listOf(0x1F600, 0xDC00), snapshot.codePoints)
        assertEquals(
            listOf(
                UnicodeCodePointUnit(0x1F600, 0, 2, true),
                UnicodeCodePointUnit(0xDC00, 2, 3, false)
            ),
            snapshot.units
        )
        assertTrue(snapshot.hasMalformedSurrogates)
    }

    @Test
    fun `half open spans cover source contiguously and reproduce every original unit`() {
        val raw = "A😀\uD800B\uDC00Я"
        val snapshot = UnicodeSequenceSnapshot.capture(raw)

        assertEquals(raw.length, snapshot.utf16Length)
        assertEquals(0, snapshot.units.first().utf16Start)
        assertEquals(snapshot.utf16Length, snapshot.units.last().utf16EndExclusive)

        snapshot.units.forEachIndexed { index, unit ->
            assertTrue(unit.utf16Start >= 0)
            assertTrue(unit.utf16EndExclusive <= snapshot.utf16Length)
            assertEquals(
                if (unit.codePoint == 0x1F600) 2 else 1,
                unit.utf16EndExclusive - unit.utf16Start
            )
            assertEquals(
                raw.substring(unit.utf16Start, unit.utf16EndExclusive),
                String(Character.toChars(unit.codePoint).takeIf { unit.isWellFormed }
                    ?: charArrayOf(unit.codePoint.toChar()))
            )
            if (index > 0) {
                assertEquals(snapshot.units[index - 1].utf16EndExclusive, unit.utf16Start)
            }
        }
    }

    @Test
    fun `unit and code point collections reject mutation`() {
        val snapshot = UnicodeSequenceSnapshot.capture("A😀")

        assertThrows(UnsupportedOperationException::class.java) {
            (snapshot.units as MutableList<UnicodeCodePointUnit>).add(
                UnicodeCodePointUnit(0x42, 3, 4, true)
            )
        }
        assertThrows(UnsupportedOperationException::class.java) {
            (snapshot.codePoints as MutableList<Int>).add(0x42)
        }

        assertEquals(listOf(0x41, 0x1F600), snapshot.codePoints)
        assertEquals(2, snapshot.units.size)
    }

    @Test
    fun `separate captures remain isolated from later source captures`() {
        val firstRaw = "A😀\uD800"
        val first = UnicodeSequenceSnapshot.capture(firstRaw)
        val firstUnits = first.units.toList()
        val firstCodePoints = first.codePoints.toList()

        val second = UnicodeSequenceSnapshot.capture("different\uDC00")

        assertEquals(firstRaw, first.rawText)
        assertEquals(firstUnits, first.units)
        assertEquals(firstCodePoints, first.codePoints)
        assertTrue(first.hasMalformedSurrogates)
        assertEquals("different\uDC00", second.rawText)
        assertTrue(second.hasMalformedSurrogates)
    }

    @Test
    fun `compatibility snapshot delegates to the canonical source capture`() {
        val raw = "A Я R 😀 e\u0301 \uD800x\uDC00"
        val canonical = dev.aurakai.language.source.UnicodeSourceSnapshot.capture(raw)
        val compatibility = UnicodeSequenceSnapshot.capture(raw)

        assertEquals(raw, compatibility.rawText)
        assertEquals(canonical.utf16Length, compatibility.utf16Length)
        assertEquals(
            canonical.units.map { listOf(it.rawValue, it.utf16Start, it.utf16EndExclusive) },
            compatibility.units.map { listOf(it.codePoint, it.utf16Start, it.utf16EndExclusive) }
        )
        assertEquals(
            canonical.units.map { it.kind == dev.aurakai.language.source.UnicodeSourceUnitKind.UNICODE_SCALAR },
            compatibility.units.map { it.isWellFormed }
        )
        assertEquals(canonical.units.map { it.rawValue }, compatibility.codePoints)
        assertEquals(!canonical.isWellFormedUnicode, compatibility.hasMalformedSurrogates)
        assertEquals(raw, canonical.rawText)
    }


    @Test
    fun `compatibility units reject inconsistent scalar and surrogate classification`() {
        assertThrows(IllegalArgumentException::class.java) {
            UnicodeCodePointUnit(0xD800, 0, 1, true)
        }
        assertThrows(IllegalArgumentException::class.java) {
            UnicodeCodePointUnit(0x0041, 0, 1, false)
        }
        assertThrows(IllegalArgumentException::class.java) {
            UnicodeCodePointUnit(0x1F600, 0, 1, true)
        }
    }

}
