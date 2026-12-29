package dev.aurakai.language

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class RuneCompositionClassificationTest {
    @Test
    fun `composition classification is independent of lexical claim`() {
        val subject = RuneSymbolIdentity.capture("aЯG")
        val citation = RuneSourceCitation(
            documentPath = "fixture/source.md",
            sectionOrLocator = "fixture §1",
            verbatimExcerpt = "Turning Stone",
            status = MappingEpistemicStatus.DOCUMENTED_CLAIM
        )
        val lexicalClaim = RuneLexicalClaim(
            subject = subject,
            kind = RuneLexicalClaimKind.CANONICAL_TITLE,
            exactText = "Turning Stone",
            status = MappingEpistemicStatus.DOCUMENTED_CLAIM,
            sourceCitation = citation
        )
        val composition = RuneCompositionClassification(
            subject = subject,
            kind = RuneCompositionKind.COMPOUND,
            status = MappingEpistemicStatus.CANDIDATE_MAPPING
        )

        assertEquals(subject, lexicalClaim.subject)
        assertEquals(subject, composition.subject)
        assertEquals(MappingEpistemicStatus.DOCUMENTED_CLAIM, lexicalClaim.status)
        assertEquals(MappingEpistemicStatus.CANDIDATE_MAPPING, composition.status)
        assertEquals(RuneCompositionKind.COMPOUND, composition.kind)
        assertNull(composition.sourceCitation)
    }

    @Test
    fun `atomic and compound classifications retain exact identity`() {
        val atomic = RuneCompositionClassification(
            subject = RuneSymbolIdentity.capture("Я"),
            kind = RuneCompositionKind.ATOMIC,
            status = MappingEpistemicStatus.OBSERVED_FORM
        )
        val compound = RuneCompositionClassification(
            subject = RuneSymbolIdentity.capture("aЯ"),
            kind = RuneCompositionKind.COMPOUND,
            status = MappingEpistemicStatus.OBSERVED_FORM
        )

        assertEquals("Я", atomic.subject.rawSurface)
        assertEquals(listOf(0x042F), atomic.subject.codePoints)
        assertEquals("aЯ", compound.subject.rawSurface)
        assertEquals(listOf(0x0061, 0x042F), compound.subject.codePoints)
    }

    @Test
    fun `documented composition classification requires matching provenance`() {
        val subject = RuneSymbolIdentity.capture("aЯ")

        assertThrows(IllegalArgumentException::class.java) {
            RuneCompositionClassification(
                subject = subject,
                kind = RuneCompositionKind.COMPOUND,
                status = MappingEpistemicStatus.DOCUMENTED_CLAIM
            )
        }

        val mismatched = RuneSourceCitation(
            "fixture/source.md",
            "fixture §2",
            "candidate excerpt",
            MappingEpistemicStatus.CANDIDATE_MAPPING
        )
        assertThrows(IllegalArgumentException::class.java) {
            RuneCompositionClassification(
                subject = subject,
                kind = RuneCompositionKind.COMPOUND,
                status = MappingEpistemicStatus.DOCUMENTED_CLAIM,
                sourceCitation = mismatched
            )
        }
    }

    @Test
    fun `unresolved status rejects atomic and compound classifications`() {
        val subject = RuneSymbolIdentity.capture("KaIRiRos")

        assertThrows(IllegalArgumentException::class.java) {
            RuneCompositionClassification(
                subject = subject,
                kind = RuneCompositionKind.ATOMIC,
                status = MappingEpistemicStatus.UNRESOLVED
            )
        }
        assertThrows(IllegalArgumentException::class.java) {
            RuneCompositionClassification(
                subject = subject,
                kind = RuneCompositionKind.COMPOUND,
                status = MappingEpistemicStatus.UNRESOLVED
            )
        }
    }

    @Test
    fun `unresolved classification stays unresolved without a mapping`() {
        val unresolved = RuneCompositionClassification(
            subject = RuneSymbolIdentity.capture("KaIRiRos"),
            kind = RuneCompositionKind.UNCLASSIFIED,
            status = MappingEpistemicStatus.UNRESOLVED
        )

        assertEquals("KaIRiRos", unresolved.subject.rawSurface)
        assertEquals(RuneCompositionKind.UNCLASSIFIED, unresolved.kind)
        assertEquals(MappingEpistemicStatus.UNRESOLVED, unresolved.status)
        assertNull(unresolved.sourceCitation)
    }
}
