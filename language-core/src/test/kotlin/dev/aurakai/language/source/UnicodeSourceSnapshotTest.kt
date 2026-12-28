package dev.aurakai.language.source

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class UnicodeSourceSnapshotTest {
    @Test
    fun `captures BMP and supplementary scalars with exact UTF16 offsets`() {
        val source = "A\uD83E\uDDECЯ"
        val snapshot = UnicodeSourceSnapshot.capture(source)

        assertEquals(source, snapshot.rawText)
        assertEquals(4, snapshot.utf16Length)
        assertTrue(snapshot.isWellFormedUnicode)
        assertEquals(
            listOf(0x0041, 0x1F9EC, 0x042F),
            snapshot.units.map { it.rawValue },
        )
        assertEquals(
            listOf(0 to 1, 1 to 3, 3 to 4),
            snapshot.units.map { it.utf16Start to it.utf16EndExclusive },
        )
        assertTrue(snapshot.units.all { it.kind == UnicodeSourceUnitKind.UNICODE_SCALAR })
    }

    @Test
    fun `preserves unpaired high and low surrogates as malformed source units`() {
        val source = "A\uD800B\uDC00"
        val snapshot = UnicodeSourceSnapshot.capture(source)

        assertEquals(source, snapshot.rawText)
        assertFalse(snapshot.isWellFormedUnicode)
        assertEquals(
            listOf(
                UnicodeSourceUnitKind.UNICODE_SCALAR,
                UnicodeSourceUnitKind.UNPAIRED_HIGH_SURROGATE,
                UnicodeSourceUnitKind.UNICODE_SCALAR,
                UnicodeSourceUnitKind.UNPAIRED_LOW_SURROGATE,
            ),
            snapshot.units.map { it.kind },
        )
        assertEquals(listOf(0x0041, 0xD800, 0x0042, 0xDC00), snapshot.units.map { it.rawValue })
        assertEquals(listOf(0, 1, 2, 3), snapshot.units.map { it.utf16Start })
        assertEquals(listOf(1, 2, 3, 4), snapshot.units.map { it.utf16EndExclusive })
    }

    @Test
    fun `a high surrogate followed by a valid pair remains one malformed unit then one scalar`() {
        val source = "\uD800\uD83E\uDDEC"
        val snapshot = UnicodeSourceSnapshot.capture(source)

        assertEquals(2, snapshot.units.size)
        assertEquals(UnicodeSourceUnitKind.UNPAIRED_HIGH_SURROGATE, snapshot.units[0].kind)
        assertEquals(0xD800, snapshot.units[0].rawValue)
        assertEquals(UnicodeSourceUnitKind.UNICODE_SCALAR, snapshot.units[1].kind)
        assertEquals(0x1F9EC, snapshot.units[1].rawValue)
        assertEquals(3, snapshot.utf16Length)
    }

    @Test
    fun `a low surrogate before a valid pair remains one malformed unit then one scalar`() {
        val source = "\uDC00\uD83E\uDDEC"
        val snapshot = UnicodeSourceSnapshot.capture(source)

        assertEquals(source, snapshot.rawText)
        assertEquals(2, snapshot.units.size)
        assertEquals(0, snapshot.units[0].ordinal)
        assertEquals(UnicodeSourceUnitKind.UNPAIRED_LOW_SURROGATE, snapshot.units[0].kind)
        assertEquals(0xDC00, snapshot.units[0].rawValue)
        assertEquals(0, snapshot.units[0].utf16Start)
        assertEquals(1, snapshot.units[0].utf16EndExclusive)
        assertEquals(1, snapshot.units[1].ordinal)
        assertEquals(UnicodeSourceUnitKind.UNICODE_SCALAR, snapshot.units[1].kind)
        assertEquals(0x1F9EC, snapshot.units[1].rawValue)
        assertEquals(1, snapshot.units[1].utf16Start)
        assertEquals(3, snapshot.units[1].utf16EndExclusive)
        assertEquals(3, snapshot.utf16Length)
        assertFalse(snapshot.isWellFormedUnicode)
    }

    @Test
    fun `does not normalize canonically equivalent text`() {
        val composed = UnicodeSourceSnapshot.capture("\u00E9")
        val decomposed = UnicodeSourceSnapshot.capture("e\u0301")

        assertEquals("\u00E9", composed.rawText)
        assertEquals("e\u0301", decomposed.rawText)
        assertFalse(composed.rawText == decomposed.rawText)
        assertEquals(listOf(0x00E9), composed.units.map { it.rawValue })
        assertEquals(listOf(0x0065, 0x0301), decomposed.units.map { it.rawValue })
    }

    @Test
    fun `exposes an immutable ordered unit list`() {
        val snapshot = UnicodeSourceSnapshot.capture("AЯ")
        @Suppress("UNCHECKED_CAST")
        val attemptedMutation = snapshot.units as MutableList<UnicodeSourceUnit>

        assertThrows(UnsupportedOperationException::class.java) {
            attemptedMutation.add(
                UnicodeSourceUnit(
                    ordinal = 2,
                    rawValue = 0x0042,
                    kind = UnicodeSourceUnitKind.UNICODE_SCALAR,
                    utf16Start = 2,
                    utf16EndExclusive = 3,
                )
            )
        }
        assertEquals(2, snapshot.units.size)
        assertEquals(listOf(0, 1), snapshot.units.map { it.ordinal })
    }

    @Test
    fun `empty input produces an empty well formed snapshot`() {
        val snapshot = UnicodeSourceSnapshot.capture("")

        assertEquals("", snapshot.rawText)
        assertEquals(0, snapshot.utf16Length)
        assertTrue(snapshot.units.isEmpty())
        assertTrue(snapshot.isWellFormedUnicode)
    }
}
