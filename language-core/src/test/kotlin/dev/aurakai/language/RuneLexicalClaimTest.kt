package dev.aurakai.language

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class RuneLexicalClaimTest {
    @Test
    fun `claim remains separate from exact symbol identity`() {
        val cyrillic = RuneSymbolIdentity.capture("Я")
        val latin = RuneSymbolIdentity.capture("R")
        val citation = RuneSourceCitation(
            documentPath = "fixture/source.md",
            sectionOrLocator = "fixture §1",
            verbatimExcerpt = "Flipped Return",
            status = MappingEpistemicStatus.DOCUMENTED_CLAIM,
        )
        val claim = RuneLexicalClaim(
            subject = cyrillic,
            kind = RuneLexicalClaimKind.CANONICAL_TITLE,
            exactText = "Flipped Return",
            status = MappingEpistemicStatus.DOCUMENTED_CLAIM,
            sourceCitation = citation,
        )

        assertEquals("Я", claim.subject.rawSurface)
        assertEquals(listOf(0x042F), claim.subject.codePoints)
        assertNotEquals(claim.subject, latin)
        assertEquals("Flipped Return", claim.exactText)
        assertEquals(citation, claim.sourceCitation)
    }

    @Test
    fun `documented claim requires matching explicit provenance`() {
        val subject = RuneSymbolIdentity.capture("aЯ")

        assertThrows(IllegalArgumentException::class.java) {
            RuneLexicalClaim(
                subject = subject,
                kind = RuneLexicalClaimKind.OPERATIONAL_MEANING,
                exactText = "supplied claim",
                status = MappingEpistemicStatus.DOCUMENTED_CLAIM,
            )
        }

        val mismatchedCitation = RuneSourceCitation(
            documentPath = "fixture/source.md",
            sectionOrLocator = "fixture §2",
            verbatimExcerpt = "candidate",
            status = MappingEpistemicStatus.CANDIDATE_MAPPING,
        )
        assertThrows(IllegalArgumentException::class.java) {
            RuneLexicalClaim(
                subject = subject,
                kind = RuneLexicalClaimKind.OPERATIONAL_MEANING,
                exactText = "supplied claim",
                status = MappingEpistemicStatus.DOCUMENTED_CLAIM,
                sourceCitation = mismatchedCitation,
            )
        }
    }

    @Test
    fun `candidate claim can explicitly retain unavailable provenance`() {
        val claim = RuneLexicalClaim(
            subject = RuneSymbolIdentity.capture("aЯG"),
            kind = RuneLexicalClaimKind.CANONICAL_TITLE,
            exactText = "Turning Stone",
            status = MappingEpistemicStatus.CANDIDATE_MAPPING,
        )

        assertNull(claim.sourceCitation)
        assertEquals(MappingEpistemicStatus.CANDIDATE_MAPPING, claim.status)
        assertEquals("aЯG", claim.subject.rawSurface)
    }

    @Test
    fun `claim text and subject preserve supplementary and malformed code units`() {
        val rawSubject = "\uD83D\uDE00\uD800"
        val rawClaim = "claim\uDC00"
        val claim = RuneLexicalClaim(
            subject = RuneSymbolIdentity.capture(rawSubject),
            kind = RuneLexicalClaimKind.OPERATIONAL_MEANING,
            exactText = rawClaim,
            status = MappingEpistemicStatus.UNRESOLVED,
        )

        assertEquals(rawSubject, claim.subject.rawSurface)
        assertEquals(listOf(0x1F600, 0xD800), claim.subject.codePoints)
        assertEquals(rawClaim, claim.exactText)
    }

    @Test
    fun `empty lexical text is not recorded as a claim`() {
        assertThrows(IllegalArgumentException::class.java) {
            RuneLexicalClaim(
                subject = RuneSymbolIdentity.capture("A"),
                kind = RuneLexicalClaimKind.CANONICAL_TITLE,
                exactText = "",
                status = MappingEpistemicStatus.UNRESOLVED,
            )
        }
    }
}
