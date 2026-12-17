package dev.aurakai.language

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RuneSymbolIdentityTest {
    @Test
    fun `identity preserves exact case and script distinctions`() {
        val upper = RuneSymbolIdentity.capture("A")
        val lower = RuneSymbolIdentity.capture("a")
        val cyrillic = RuneSymbolIdentity.capture("Я")
        val latin = RuneSymbolIdentity.capture("R")

        assertNotEqualsIdentity(upper, lower)
        assertNotEqualsIdentity(cyrillic, latin)
        assertEquals(listOf(0x0041), upper.codePoints)
        assertEquals(listOf(0x0061), lower.codePoints)
        assertEquals(listOf(0x042F), cyrillic.codePoints)
        assertEquals(listOf(0x0052), latin.codePoints)
    }

    @Test
    fun `supplementary characters remain one code point and exact raw text`() {
        val identity = RuneSymbolIdentity.capture("😀")

        assertEquals("😀", identity.rawSurface)
        assertEquals(listOf(0x1F600), identity.codePoints)
        assertFalse(identity.hasMalformedSurrogateUnits)
    }

    @Test
    fun `isolated surrogate units remain visible without replacement`() {
        val high = RuneSymbolIdentity.capture("\uD800")
        val low = RuneSymbolIdentity.capture("\uDC00")
        val mixed = RuneSymbolIdentity.capture("\uD800a\uDC00")

        assertEquals("\uD800", high.rawSurface)
        assertEquals(listOf(0xD800), high.codePoints)
        assertTrue(high.hasMalformedSurrogateUnits)
        assertEquals("\uDC00", low.rawSurface)
        assertEquals(listOf(0xDC00), low.codePoints)
        assertTrue(low.hasMalformedSurrogateUnits)
        assertEquals(listOf(0xD800, 0x0061, 0xDC00), mixed.codePoints)
        assertTrue(mixed.hasMalformedSurrogateUnits)
    }

    @Test
    fun `valid surrogate pair is not reported as malformed`() {
        val identity = RuneSymbolIdentity.capture("\uD83D\uDE00")

        assertEquals(listOf(0x1F600), identity.codePoints)
        assertFalse(identity.hasMalformedSurrogateUnits)
    }

    @Test
    fun `code point view is immutable`() {
        val identity = RuneSymbolIdentity.capture("a😀")

        assertThrows(UnsupportedOperationException::class.java) {
            (identity.codePoints as MutableList).clear()
        }
        assertEquals("a😀", identity.rawSurface)
        assertEquals(listOf(0x0061, 0x1F600), identity.codePoints)
    }

    @Test
    fun `empty surface is rejected without inventing an identity`() {
        assertThrows(IllegalArgumentException::class.java) {
            RuneSymbolIdentity.capture("")
        }
    }

    private fun assertNotEqualsIdentity(left: RuneSymbolIdentity, right: RuneSymbolIdentity) {
        assertFalse(left == right)
        assertTrue(left.rawSurface != right.rawSurface)
    }
}
