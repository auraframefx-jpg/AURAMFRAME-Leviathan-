package dev.aurakai.language.reconciliation.rr001

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RegistryReconciliationTest {
    private fun sourceRef(locator: String = "Pasted text.txt:L1") = SourceArtifactRef(
        artifactId = "source-artifact-001",
        artifactName = "Pasted text.txt",
        revision = "captured-revision-001",
        sourceLocator = locator,
    )

    private fun record(
        id: String,
        literal: String,
        codePoint: Int,
        status: String = "SYNTHETIC_DRAFT",
        category: String = "SYNTHETIC",
    ) = SourceRecordOccurrence(
        occurrenceId = "snapshot-a:$id",
        recordId = id,
        snapshotId = "snapshot-a",
        entryCategory = category,
        status = status,
        source = sourceRef("$id"),
        sourceOrdinal = null,
        rawRecord = "$id\t$literal\tU+${codePoint.toString(16).uppercase()}",
        recordedSequence = RecordedUnicodeSequence(
            rawNotation = "U+${codePoint.toString(16).uppercase()}",
            parsedCodePoints = listOf(codePoint),
            parseStatus = SequenceParseStatus.PARSED,
        ),
        observedIdentity = ObservedUnicodeIdentity.capture(literal),
        capturedFields = mapOf("literal" to literal, "status" to status),
    )

    private fun manifest(
        records: List<SourceRecordOccurrence>,
        proposals: List<CorrectionProposalOccurrence> = emptyList(),
        claims: List<RegistryCountClaim> = emptyList(),
    ) = RegistrySnapshotManifest(
        snapshotId = "snapshot-a",
        declaredVersion = "v0.1",
        registryState = "HOLD / UNSEALED (DRAFT)",
        recordOccurrences = records,
        proposalOccurrences = proposals,
        countClaims = claims,
    )

    @Test
    fun rawStatusIsPreserved() {
        val occurrence = record("SYN-RUNE-001", "∅", 0x2205, status = "SYNTHETIC_DRAFT")
        assertEquals("SYNTHETIC_DRAFT", occurrence.status)
        assertEquals(AuthorityEffect.NONE, occurrence.authorityEffect)
    }

    @Test
    fun recordedAndObservedUnicodeIdentitiesRemainSeparate() {
        val occurrence = record("SYN-RUNE-046", "✺", 0x2735)
        val report = DefaultRegistryValidator().validate(manifest(listOf(occurrence)))

        assertTrue(report.discrepancies.any {
            it.kind == DiscrepancyKind.GLYPH_TO_CODEPOINT_MISMATCH &&
                it.affectedRecordIds == listOf("SYN-RUNE-046")
        })
        assertEquals(listOf(0x2735), occurrence.recordedSequence?.parsedCodePoints)
        assertEquals(listOf(0x273A), occurrence.observedIdentity?.observedCodePoints)
    }

    @Test
    fun duplicateCodePointAndLiteralAreSeparateFindings() {
        val codePointReuse = listOf(
            record("SYN-RUNE-050", "❊", 0x274B),
            record("SYN-RUNE-079", "❋", 0x274B),
        )
        val literalReuse = listOf(
            record("SYN-RUNE-074", "❆", 0x2746),
            record("SYN-RUNE-105", "❆", 0x2747),
        )

        val codePointReport = DefaultRegistryValidator().validate(manifest(codePointReuse))
        val literalReport = DefaultRegistryValidator().validate(manifest(literalReuse))

        assertTrue(codePointReport.discrepancies.any { it.kind == DiscrepancyKind.DUPLICATE_CODEPOINT_CLAIM })
        assertFalse(codePointReport.discrepancies.any { it.kind == DiscrepancyKind.DUPLICATE_LITERAL_CLAIM })
        assertTrue(literalReport.discrepancies.any { it.kind == DiscrepancyKind.DUPLICATE_LITERAL_CLAIM })
    }

    @Test
    fun supplementaryScalarIsPreservedAsOneScalar() {
        val identity = ObservedUnicodeIdentity.capture("\uD83D\uDE00")
        assertEquals(listOf(0x1F600), identity.observedCodePoints)
        assertTrue(identity.hasSupplementaryCodePoints)
        assertFalse(identity.malformedUtf16)
    }

    @Test
    fun unpairedSurrogateIsReportedWithoutRepair() {
        val malformed = "\uD800"
        val occurrence = SourceRecordOccurrence(
            occurrenceId = "snapshot-a:malformed",
            recordId = "SYN-RUNE-MALFORMED",
            snapshotId = "snapshot-a",
            entryCategory = "SYNTHETIC",
            status = "SYNTHETIC_DRAFT",
            source = sourceRef("malformed"),
            sourceOrdinal = null,
            rawRecord = malformed,
            recordedSequence = null,
            observedIdentity = ObservedUnicodeIdentity.capture(malformed),
            capturedFields = mapOf("literal" to malformed),
        )

        val report = DefaultRegistryValidator().validate(manifest(listOf(occurrence)))
        assertTrue(report.discrepancies.any { it.kind == DiscrepancyKind.MALFORMED_UNICODE_SEQUENCE })
        assertEquals(malformed, occurrence.observedIdentity?.rawLiteral)
    }

    @Test
    fun pendingCorrectionProposalRemainsUnresolved() {
        val proposal = CorrectionProposalOccurrence(
            occurrenceId = "snapshot-a:PROP-REC-046",
            proposalId = "PROP-REC-046",
            targetRecordId = "SYN-RUNE-046",
            rawRecord = "PROP-REC-046\tSYN-RUNE-046\t✺ / U+2735",
            alternativeA = "Keep literal; propose U+273A",
            alternativeB = "Keep U+2735; propose ✵",
            reviewChoice = "UNSPECIFIED_PENDING_REVIEW",
            source = sourceRef("PROP-REC-046"),
        )

        val report = DefaultRegistryValidator().validate(manifest(emptyList(), listOf(proposal)))
        assertTrue(report.discrepancies.any {
            it.kind == DiscrepancyKind.UNRESOLVED_PROPOSAL_PENDING
        })
        assertEquals(AuthorityEffect.NONE, proposal.authorityEffect)
    }

    @Test
    fun countClaimsAreComparedWithIndexedOccurrences() {
        val records = listOf(record("SYN-RUNE-001", "∅", 0x2205))
        val claim = RegistryCountClaim(
            claimId = "declared-total",
            scope = CountScope.TOTAL_RECORDS,
            declaredCount = 125,
            source = sourceRef("count-claim"),
        )

        val report = DefaultRegistryValidator().validate(manifest(records, claims = listOf(claim)))
        assertTrue(report.discrepancies.any { it.kind == DiscrepancyKind.COUNT_CLAIM_MISMATCH })
        assertEquals(1, report.totalRecordOccurrences)
    }

    @Test
    fun missingProvenanceIsReportedRatherThanFabricated() {
        val occurrence = SourceRecordOccurrence(
            occurrenceId = "snapshot-a:missing-provenance",
            recordId = "SYN-RUNE-002",
            snapshotId = "snapshot-a",
            entryCategory = "SYNTHETIC",
            status = "SYNTHETIC_DRAFT",
            source = null,
            sourceOrdinal = null,
            rawRecord = "SYN-RUNE-002\t⑂\tU+2442",
            recordedSequence = null,
            observedIdentity = ObservedUnicodeIdentity.capture("⑂"),
            capturedFields = mapOf("literal" to "⑂"),
        )

        val report = DefaultRegistryValidator().validate(manifest(listOf(occurrence)))
        assertEquals(
            listOf("artifactId", "artifactName", "revision", "sourceLocator"),
            report.provenanceReport.gaps.single().missingFields,
        )
        assertTrue(report.discrepancies.any { it.kind == DiscrepancyKind.MISSING_PROVENANCE })
    }

    @Test
    fun snapshotAndCapturedFieldsAreDefensivelyCopied() {
        val fields = linkedMapOf("literal" to "∅")
        val occurrence = SourceRecordOccurrence(
            occurrenceId = "snapshot-a:copy",
            recordId = "SYN-RUNE-001",
            snapshotId = "snapshot-a",
            entryCategory = "SYNTHETIC",
            status = "SYNTHETIC_DRAFT",
            source = sourceRef("copy"),
            sourceOrdinal = 1,
            rawRecord = "original-row",
            recordedSequence = null,
            observedIdentity = ObservedUnicodeIdentity.capture("∅"),
            capturedFields = fields,
        )
        val mutableRecords = mutableListOf(occurrence)
        val snapshot = manifest(mutableRecords)

        fields["literal"] = "changed"
        mutableRecords.clear()

        assertEquals("∅", occurrence.capturedFields["literal"])
        assertEquals(1, snapshot.recordOccurrences.size)
        assertEquals("original-row", snapshot.recordOccurrences.single().rawRecord)
        assertThrows(UnsupportedOperationException::class.java) {
            (occurrence.capturedFields as MutableMap<String, String>)["literal"] = "mutated"
        }
    }

    @Test
    fun validatorOutputsHaveNoAuthorityEffect() {
        val report = DefaultRegistryValidator().validate(
            manifest(listOf(record("SYN-RUNE-001", "∅", 0x2205)))
        )
        assertEquals(AuthorityEffect.NONE, report.authorityEffect)
        assertEquals(AuthorityEffect.NONE, report.provenanceReport.authorityEffect)
        assertTrue(report.discrepancies.all { it.authorityEffect == AuthorityEffect.NONE })
    }
}
