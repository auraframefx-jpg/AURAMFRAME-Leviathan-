package dev.aurakai.language.reconciliation.rr001

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RR001HistoricalImportTest {
    private fun importManifests(): List<RegistrySnapshotManifest> {
        val stream = javaClass.getResourceAsStream("/rr001/historical-occurrences.jsonl.gz")
            ?: error("RR-001 historical occurrence resource is missing")
        return RR001HistoricalImporter().importAll(stream)
    }

    @Test
    fun importsAll765OccurrencesIntoNineIndependentSets() {
        val manifests = importManifests().associateBy { it.snapshotId }
        val expected = linkedMapOf(
            "SNAP-122-SYN-109" to 122,
            "SNAP-123-SYN-110" to 123,
            "SNAP-124-SYN-111" to 124,
            "SNAP-125-SYN-112" to 125,
            "SNAP-127-SYN-114" to 127,
            "APPX-A-SYN-114" to 114,
            "APPX-PXV-010" to 10,
            "APPX-CONF-GR-003" to 3,
        )
        assertEquals(expected.keys + "CORR-PENDING-017", manifests.keys)
        expected.forEach { (setId, count) ->
            assertEquals(count, manifests.getValue(setId).recordOccurrences.size, setId)
            assertTrue(manifests.getValue(setId).proposalOccurrences.isEmpty(), setId)
        }
        val proposals = manifests.getValue("CORR-PENDING-017")
        assertEquals(17, proposals.proposalOccurrences.size)
        assertTrue(proposals.recordOccurrences.isEmpty())
        assertEquals(765, manifests.values.sumOf {
            it.recordOccurrences.size + it.proposalOccurrences.size
        })
    }

    @Test
    fun preservesEnvelopeProvenanceRawRowsAndExactCapturedKeys() {
        val manifests = importManifests().associateBy { it.snapshotId }
        val allRecords = manifests.values.flatMap { it.recordOccurrences }
        assertTrue(allRecords.all {
            it.sourceOrdinal != null &&
                it.source?.sourceLocator?.startsWith("Pasted text.txt:L") == true &&
                it.rawRecord.isNotEmpty() &&
                it.authorityEffect == AuthorityEffect.NONE
        })
        assertTrue(allRecords.all {
            it.capturedFields.keys == setOf("auth", "id", "lit", "obs", "reg", "seq", "st")
        })
        assertTrue(allRecords.all { it.capturedFields["auth"] == "NONE" })

        val first = manifests.getValue("SNAP-122-SYN-109").recordOccurrences.first()
        assertEquals("SYN-RUNE-001", first.recordId)
        assertEquals(1, first.sourceOrdinal)
        assertEquals("Pasted text.txt:L11", first.source?.sourceLocator)
        assertEquals("SYN-RUNE-001\t∅\tU+2205\tSYNTHETIC\tSYNTHETIC_DRAFT\tNONE", first.rawRecord)
        assertEquals(first.capturedFields["lit"], first.observedIdentity?.rawLiteral)
        assertNotNull(first.capturedFields["obs"])
    }

    @Test
    fun preservesMultiAlternativeNotationWithoutInventingAnIdentity() {
        val conflict = importManifests()
            .first { it.snapshotId == "APPX-CONF-GR-003" }
            .recordOccurrences.first { it.recordId == "CONF-GR-02" }
        assertEquals("U+0061 vs. U+1D00", conflict.recordedSequence?.rawNotation)
        assertEquals(SequenceParseStatus.MULTI_ALTERNATIVE, conflict.recordedSequence?.parseStatus)
        assertEquals(null, conflict.recordedSequence?.parsedCodePoints)
        assertNotNull(conflict.capturedFields["lit"])
        assertEquals(conflict.capturedFields["lit"], conflict.observedIdentity?.rawLiteral)
    }

    @Test
    fun preservesPartXvEscapedPipeInRawRecord() {
        val partXv = importManifests().first { it.snapshotId == "APPX-PXV-010" }
        val escaped = partXv.recordOccurrences.first { it.recordId == "OP-PXV-02" }
        assertTrue(escaped.rawRecord.contains("\\|"))
        assertEquals(2, escaped.sourceOrdinal)
    }

    @Test
    fun keepsCorrectionProposalsPendingAndRetainsAllCapturedFields() {
        val proposals = importManifests()
            .first { it.snapshotId == "CORR-PENDING-017" }
            .proposalOccurrences
        assertEquals(17, proposals.size)
        assertTrue(proposals.all { it.reviewChoice == "UNSPECIFIED_PENDING_REVIEW" })
        assertTrue(proposals.all { it.authorityEffect == AuthorityEffect.NONE })
        assertTrue(proposals.all {
            it.capturedFields.keys == setOf("a", "auth", "b", "choice", "pair", "pid", "target")
        })
        assertTrue(proposals.all { it.capturedFields["auth"] == "NONE" })
        val first = proposals.first { it.proposalId == "PROP-REC-046" }
        assertEquals("SYN-RUNE-046", first.targetRecordId)
        assertEquals("✺ / U+2735", first.capturedFields["pair"])
        assertEquals("Pasted text.txt:L1605", first.source?.sourceLocator)
        assertEquals(1, first.sourceOrdinal)
    }

    @Test
    fun validatesEachIndependentSetWithoutGrantingAuthority() {
        val manifests = importManifests()
        assertEquals(9, manifests.size)
        manifests.forEach { manifest ->
            val report = DefaultRegistryValidator().validate(manifest)
            assertEquals(manifest.recordOccurrences.size, report.totalRecordOccurrences)
            assertEquals(manifest.proposalOccurrences.size, report.totalProposalOccurrences)
            assertEquals(manifest.recordOccurrences.size + manifest.proposalOccurrences.size,
                report.provenanceReport.totalOccurrences)
            assertEquals(AuthorityEffect.NONE, report.authorityEffect)
            assertEquals(AuthorityEffect.NONE, report.provenanceReport.authorityEffect)
            assertTrue(report.discrepancies.all { it.authorityEffect == AuthorityEffect.NONE })
        }
        RR001EvidenceLedgerWriter.write(
            manifests,
            java.io.File("build/language-core-evidence/rr001"),
        )
        assertTrue(java.io.File("build/language-core-evidence/rr001/rr001-evidence-index.json").isFile)
    }

    @Test
    fun preservesSupplementaryAndMalformedUtf16AndKeepsObsIsolated() {
        val jsonl = listOf(
            """{"k":"S","s":"UNICODE-EDGE-TEST","l":1,"o":1,"i":"SUPPLEMENTARY","r":"SUPPLEMENTARY\\tU+1F680","f":{"auth":"NONE","id":"SUPPLEMENTARY","lit":"\\uD83D\\uDE80","obs":"OBSERVATION_FIELD_NOT_IDENTITY","reg":"TEST","seq":"U+1F680","st":"DRAFT"}}""",
            """{"k":"S","s":"UNICODE-EDGE-TEST","l":2,"o":2,"i":"MALFORMED","r":"MALFORMED\\tU+D800","f":{"auth":"NONE","id":"MALFORMED","lit":"\\uD800","obs":"DIFFERENT_OBSERVATION","reg":"TEST","seq":"U+D800","st":"DRAFT"}}""",
        ).joinToString("\n", postfix = "\n")
        val compressed = java.io.ByteArrayOutputStream().use { bytes ->
            java.util.zip.GZIPOutputStream(bytes).use { gzip ->
                gzip.write(jsonl.toByteArray(Charsets.UTF_8))
            }
            bytes.toByteArray()
        }

        val manifest = RR001HistoricalImporter()
            .importAll(compressed.inputStream())
            .single()

        val supplementary = manifest.recordOccurrences.first { it.recordId == "SUPPLEMENTARY" }
        assertEquals("🚀", supplementary.observedIdentity?.rawLiteral)
        assertEquals(listOf(0x1F680), supplementary.observedIdentity?.observedCodePoints)
        assertEquals(true, supplementary.observedIdentity?.hasSupplementaryCodePoints)
        assertEquals(false, supplementary.observedIdentity?.malformedUtf16)
        assertEquals("OBSERVATION_FIELD_NOT_IDENTITY", supplementary.capturedFields["obs"])
        assertEquals("🚀", supplementary.observedIdentity?.rawLiteral)

        val malformed = manifest.recordOccurrences.first { it.recordId == "MALFORMED" }
        assertEquals(1, malformed.observedIdentity?.rawLiteral?.length)
        assertEquals(0xD800, malformed.observedIdentity?.rawLiteral?.first()?.code)
        assertEquals(true, malformed.observedIdentity?.malformedUtf16)
        assertEquals(SequenceParseStatus.INVALID_SCALAR_VALUE, malformed.recordedSequence?.parseStatus)
        assertEquals("DIFFERENT_OBSERVATION", malformed.capturedFields["obs"])
    }

    @Test
    fun sourceLiteralDuplicateCheckRecognizesLitWithoutRenamingIt() {
        val source = SourceArtifactRef("artifact", "source.txt", "revision", "source.txt:L1")
        fun occurrence(id: String) = SourceRecordOccurrence(
            occurrenceId = "set:L" + id,
            recordId = id,
            snapshotId = "set",
            entryCategory = "SYNTHETIC",
            status = "DRAFT",
            source = source,
            sourceOrdinal = 1,
            rawRecord = id,
            recordedSequence = null,
            observedIdentity = ObservedUnicodeIdentity.capture("✦"),
            capturedFields = mapOf("lit" to "✦"),
        )
        val manifest = RegistrySnapshotManifest(
            snapshotId = "set",
            declaredVersion = null,
            registryState = "NEEDS_EVIDENCE",
            recordOccurrences = listOf(occurrence("A"), occurrence("B")),
            proposalOccurrences = emptyList(),
            countClaims = emptyList(),
        )
        val report = DefaultRegistryValidator().validate(manifest)
        assertTrue(report.discrepancies.any { it.kind == DiscrepancyKind.DUPLICATE_LITERAL_CLAIM })
        assertFalse(report.discrepancies.any { it.kind == DiscrepancyKind.DUPLICATE_CODEPOINT_CLAIM })
    }
}
