package dev.aurakai.language

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertFalse

class NineRuneTokenizerSurrogatePreservationTest {

    @Test
    fun preservesSupplementaryScalarsAndMalformedSurrogateCodeUnitsWithUtf16Offsets() {
        val isolatedHigh = "\uD800"
        val supplementary = "\uD83D\uDE00"
        val isolatedLow = "\uDC00"
        val source = isolatedHigh + "A" + supplementary + "a" + isolatedLow

        val tokens = NineRune.tokenize(source)

        assertEquals(
            listOf(isolatedHigh, "A", supplementary, "a", isolatedLow),
            tokens.map { it.surface }
        )
        assertEquals(
            listOf(0 to 1, 1 to 2, 2 to 4, 4 to 5, 5 to 6),
            tokens.map { it.startIndex to it.endIndex }
        )
        assertIs<RuneToken.UnresolvedSegment>(tokens[0])
        assertIs<RuneToken.RecognizedRune>(tokens[1])
        assertIs<RuneToken.UnresolvedSegment>(tokens[2])
        assertIs<RuneToken.RecognizedRune>(tokens[3])
        assertIs<RuneToken.UnresolvedSegment>(tokens[4])

        assertEquals(MappingEpistemicStatus.UNRESOLVED, tokens[0].status)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, tokens[2].status)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, tokens[4].status)
        assertEquals(source, tokens.joinToString(separator = "") { it.surface })
    }

    @Test
    fun preservesWellFormedAdjacentSurrogatePairAsOneSupplementaryScalar() {
        val source = "\uD800\uDC00"
        val snapshot = UnicodeSequenceSnapshot.capture(source)
        val tokens = NineRune.tokenize(source)

        assertEquals(listOf(0x10000), snapshot.codePoints)
        assertEquals(listOf(0 to 2), snapshot.units.map { it.utf16Start to it.utf16EndExclusive })
        assertEquals(listOf(true), snapshot.units.map { it.isWellFormed })
        assertEquals(listOf(source), tokens.map { it.surface })
        assertEquals(0, tokens.single().startIndex)
        assertEquals(2, tokens.single().endIndex)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, tokens.single().status)
        assertEquals(source, tokens.single().surface)
    }

    @Test
    fun preservesRepeatedUnpairedHighAndLowSurrogatesIndividually() {
        // The recognized ASCII rune separates unpaired high and low units,
        // preventing either side from accidentally forming a valid surrogate pair.
        val source = "\uD800\uD800" + "A" + "\uDC00\uDC00"
        val snapshot = UnicodeSequenceSnapshot.capture(source)
        val tokens = NineRune.tokenize(source)

        assertEquals(listOf(0xD800, 0xD800, 0x41, 0xDC00, 0xDC00), snapshot.codePoints)
        assertEquals(listOf(0, 1, 2, 3, 4), snapshot.units.map { it.utf16Start })
        assertEquals(listOf(1, 2, 3, 4, 5), snapshot.units.map { it.utf16EndExclusive })
        assertEquals(listOf(false, false, true, false, false), snapshot.units.map { it.isWellFormed })
        assertEquals(
            listOf("\uD800", "\uD800", "A", "\uDC00", "\uDC00"),
            tokens.map { it.surface }
        )
        assertEquals(
            listOf(0 to 1, 1 to 2, 2 to 3, 3 to 4, 4 to 5),
            tokens.map { it.startIndex to it.endIndex }
        )
        assertIs<RuneToken.UnresolvedSegment>(tokens[0])
        assertIs<RuneToken.UnresolvedSegment>(tokens[1])
        assertIs<RuneToken.RecognizedRune>(tokens[2])
        assertIs<RuneToken.UnresolvedSegment>(tokens[3])
        assertIs<RuneToken.UnresolvedSegment>(tokens[4])
        assertEquals(MappingEpistemicStatus.UNRESOLVED, tokens[0].status)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, tokens[1].status)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, tokens[3].status)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, tokens[4].status)
        assertEquals(source, tokens.joinToString(separator = ""))
    }
}
