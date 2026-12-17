package dev.aurakai.language.reconciliation.rr001

import dev.aurakai.language.source.UnicodeSourceSnapshot
import dev.aurakai.language.source.UnicodeSourceUnitKind
import java.util.Collections

private fun <T> immutableList(values: Collection<T>): List<T> =
    Collections.unmodifiableList(ArrayList(values))

private fun <K, V> immutableMap(values: Map<K, V>): Map<K, V> =
    Collections.unmodifiableMap(LinkedHashMap(values))

/** The only authority effect representable in the RR-001 model. */
enum class AuthorityEffect {
    NONE,
}

enum class SequenceParseStatus {
    PARSED,
    UNSPECIFIED,
    MALFORMED_NOTATION,
    MULTI_ALTERNATIVE,
    INVALID_SCALAR_VALUE,
}

enum class CountScope {
    TOTAL_RECORDS,
    ENTRY_CATEGORY,
}

enum class DiscrepancyKind {
    COUNT_CLAIM_MISMATCH,
    REVISION_LINEAGE_GAP,
    GLYPH_TO_CODEPOINT_MISMATCH,
    DUPLICATE_RECORD_ID,
    DUPLICATE_OCCURRENCE_ID,
    DUPLICATE_CODEPOINT_CLAIM,
    DUPLICATE_LITERAL_CLAIM,
    MALFORMED_UNICODE_SEQUENCE,
    MISSING_PROVENANCE,
    UNRESOLVED_PROPOSAL_PENDING,
    UNRESOLVED_OPERATOR_OR_GLYPH,
}

/**
 * Provenance fields remain nullable so incomplete provenance can be represented honestly.
 * A missing field is a finding, not a reason to fabricate a value.
 */
data class SourceArtifactRef(
    val artifactId: String?,
    val artifactName: String?,
    val revision: String?,
    val sourceLocator: String?,
)

/** Stores the source's notation separately from any parsed interpretation of that notation. */
class RecordedUnicodeSequence(
    val rawNotation: String,
    parsedCodePoints: List<Int>?,
    val parseStatus: SequenceParseStatus,
) {
    val parsedCodePoints: List<Int>? = parsedCodePoints?.let(::immutableList)
}

/**
 * Exact observed UTF-16 source capture. The underlying snapshot preserves supplementary
 * scalars and explicitly classifies unpaired surrogate code units.
 */
class ObservedUnicodeIdentity private constructor(
    val snapshot: UnicodeSourceSnapshot,
) {
    val rawLiteral: String
        get() = snapshot.rawText

    val observedCodePoints: List<Int>
        get() = immutableList(snapshot.units.map { it.rawValue })

    val hasSupplementaryCodePoints: Boolean
        get() = snapshot.units.any {
            it.kind == UnicodeSourceUnitKind.UNICODE_SCALAR &&
                Character.isSupplementaryCodePoint(it.rawValue)
        }

    val malformedUtf16: Boolean
        get() = snapshot.units.any { it.kind != UnicodeSourceUnitKind.UNICODE_SCALAR }

    companion object {
        fun capture(rawLiteral: String): ObservedUnicodeIdentity =
            ObservedUnicodeIdentity(UnicodeSourceSnapshot.capture(rawLiteral))
    }
}

/**
 * One source-row occurrence in one identified snapshot.
 *
 * status, entryCategory, rawRecord, and capturedFields preserve source claims. They are not
 * normalized into a closed semantic enum. The validator never edits this occurrence.
 */
class SourceRecordOccurrence(
    val occurrenceId: String,
    val recordId: String,
    val snapshotId: String,
    val entryCategory: String,
    val status: String,
    val source: SourceArtifactRef?,
    val sourceOrdinal: Int?,
    val rawRecord: String,
    val recordedSequence: RecordedUnicodeSequence?,
    val observedIdentity: ObservedUnicodeIdentity?,
    capturedFields: Map<String, String>,
) {
    val capturedFields: Map<String, String> = immutableMap(capturedFields)
    val authorityEffect: AuthorityEffect = AuthorityEffect.NONE
}

class CorrectionProposalOccurrence(
    val occurrenceId: String,
    val proposalId: String,
    val targetRecordId: String?,
    val rawRecord: String,
    val alternativeA: String?,
    val alternativeB: String?,
    val reviewChoice: String?,
    val source: SourceArtifactRef?,
    val snapshotId: String? = null,
    val sourceOrdinal: Int? = null,
    capturedFields: Map<String, String> = emptyMap(),
) {
    val capturedFields: Map<String, String> = immutableMap(capturedFields)
    val authorityEffect: AuthorityEffect = AuthorityEffect.NONE
}

data class RegistryCountClaim(
    val claimId: String,
    val scope: CountScope,
    val declaredCount: Int,
    val entryCategory: String? = null,
    val source: SourceArtifactRef?,
)

class RegistrySnapshotManifest(
    val snapshotId: String,
    val declaredVersion: String?,
    val registryState: String,
    recordOccurrences: List<SourceRecordOccurrence>,
    proposalOccurrences: List<CorrectionProposalOccurrence>,
    countClaims: List<RegistryCountClaim>,
) {
    val recordOccurrences: List<SourceRecordOccurrence> = immutableList(recordOccurrences)
    val proposalOccurrences: List<CorrectionProposalOccurrence> = immutableList(proposalOccurrences)
    val countClaims: List<RegistryCountClaim> = immutableList(countClaims)
    val authorityEffect: AuthorityEffect = AuthorityEffect.NONE
}

class RegistryDiscrepancy(
    val discrepancyId: String,
    val kind: DiscrepancyKind,
    val snapshotId: String?,
    affectedRecordIds: List<String>,
    affectedOccurrenceIds: List<String>,
    val detail: String,
    provenance: List<SourceArtifactRef>,
) {
    val affectedRecordIds: List<String> = immutableList(affectedRecordIds)
    val affectedOccurrenceIds: List<String> = immutableList(affectedOccurrenceIds)
    val provenance: List<SourceArtifactRef> = immutableList(provenance)
    val authorityEffect: AuthorityEffect = AuthorityEffect.NONE
}

class ProvenanceGap(
    val occurrenceId: String,
    missingFields: List<String>,
) {
    val missingFields: List<String> = immutableList(missingFields)
}

class ProvenanceCompletenessReport(
    val snapshotId: String,
    val totalOccurrences: Int,
    val completeProvenanceCount: Int,
    gaps: List<ProvenanceGap>,
) {
    val gaps: List<ProvenanceGap> = immutableList(gaps)
    val authorityEffect: AuthorityEffect = AuthorityEffect.NONE
}

class ReconciliationReport(
    val snapshotId: String,
    val totalRecordOccurrences: Int,
    val totalProposalOccurrences: Int,
    discrepancies: List<RegistryDiscrepancy>,
    val provenanceReport: ProvenanceCompletenessReport,
) {
    val discrepancies: List<RegistryDiscrepancy> = immutableList(discrepancies)
    val authorityEffect: AuthorityEffect = AuthorityEffect.NONE
}

fun interface RegistryValidator {
    fun validate(manifest: RegistrySnapshotManifest): ReconciliationReport
}

/**
 * Deterministic, read-only validator. It reports source inconsistencies; it does not repair,
 * normalize, promote, admit, execute, or mutate source records.
 */
class DefaultRegistryValidator : RegistryValidator {
    override fun validate(manifest: RegistrySnapshotManifest): ReconciliationReport {
        val findings = mutableListOf<RegistryDiscrepancy>()

        fun addFinding(
            kind: DiscrepancyKind,
            records: List<SourceRecordOccurrence>,
            detail: String,
        ) {
            val occurrenceIds = records.map { it.occurrenceId }.distinct().sorted()
            val recordIds = records.map { it.recordId }.distinct().sorted()
            val provenance = records.mapNotNull { it.source }.distinct()
            val id = "${kind.name}:${manifest.snapshotId}:${occurrenceIds.joinToString(",")}"
            findings += RegistryDiscrepancy(
                discrepancyId = id,
                kind = kind,
                snapshotId = manifest.snapshotId,
                affectedRecordIds = recordIds,
                affectedOccurrenceIds = occurrenceIds,
                detail = detail,
                provenance = provenance,
            )
        }

        manifest.recordOccurrences
            .groupBy { it.occurrenceId }
            .filterValues { it.size > 1 }
            .values
            .forEach { addFinding(DiscrepancyKind.DUPLICATE_OCCURRENCE_ID, it, "Occurrence ID is repeated within the snapshot.") }

        manifest.recordOccurrences
            .groupBy { it.recordId }
            .filterValues { it.size > 1 }
            .values
            .forEach { addFinding(DiscrepancyKind.DUPLICATE_RECORD_ID, it, "Record ID occurs more than once within the snapshot.") }

        manifest.recordOccurrences.forEach { record ->
            val recorded = record.recordedSequence
            val observed = record.observedIdentity

            if (observed?.malformedUtf16 == true ||
                recorded?.parseStatus == SequenceParseStatus.MALFORMED_NOTATION ||
                recorded?.parseStatus == SequenceParseStatus.INVALID_SCALAR_VALUE
            ) {
                addFinding(
                    DiscrepancyKind.MALFORMED_UNICODE_SEQUENCE,
                    listOf(record),
                    "Malformed UTF-16 or invalid/unparseable recorded Unicode notation was preserved without repair.",
                )
            } else if (
                recorded?.parseStatus == SequenceParseStatus.PARSED &&
                recorded.parsedCodePoints != null &&
                observed != null &&
                recorded.parsedCodePoints != observed.observedCodePoints
            ) {
                addFinding(
                    DiscrepancyKind.GLYPH_TO_CODEPOINT_MISMATCH,
                    listOf(record),
                    "Recorded code-point sequence differs from the observed literal sequence.",
                )
            }
        }

        manifest.recordOccurrences
            .filter {
                it.recordedSequence?.parseStatus == SequenceParseStatus.PARSED &&
                    it.recordedSequence.parsedCodePoints != null
            }
            .groupBy { it.recordedSequence!!.parsedCodePoints!! }
            .values
            .filter { group -> group.map { it.recordId }.distinct().size > 1 }
            .forEach {
                addFinding(
                    DiscrepancyKind.DUPLICATE_CODEPOINT_CLAIM,
                    it,
                    "Distinct record IDs claim the same exact recorded Unicode sequence.",
                )
            }

        manifest.recordOccurrences
            .mapNotNull { record ->
                (record.capturedFields["lit"] ?: record.capturedFields["literal"])?.takeIf { it.isNotEmpty() }?.let { it to record }
            }
            .groupBy({ it.first }, { it.second })
            .values
            .filter { group -> group.map { it.recordId }.distinct().size > 1 }
            .forEach {
                addFinding(
                    DiscrepancyKind.DUPLICATE_LITERAL_CLAIM,
                    it,
                    "Distinct record IDs reuse the exact captured literal field.",
                )
            }

        manifest.recordOccurrences
            .filter { it.status.contains("UNRESOLVED", ignoreCase = true) ||
                it.status.contains("UNVERIFIED", ignoreCase = true) }
            .forEach {
                addFinding(
                    DiscrepancyKind.UNRESOLVED_OPERATOR_OR_GLYPH,
                    listOf(it),
                    "Source status explicitly retains an unresolved or unverified state.",
                )
            }

        manifest.proposalOccurrences
            .filter {
                it.reviewChoice.isNullOrBlank() ||
                    it.reviewChoice.equals("UNSPECIFIED_PENDING_REVIEW", ignoreCase = true)
            }
            .forEach { proposal ->
                val source = proposal.source?.let(::listOf).orEmpty()
                findings += RegistryDiscrepancy(
                    discrepancyId = "${DiscrepancyKind.UNRESOLVED_PROPOSAL_PENDING.name}:${manifest.snapshotId}:${proposal.occurrenceId}",
                    kind = DiscrepancyKind.UNRESOLVED_PROPOSAL_PENDING,
                    snapshotId = manifest.snapshotId,
                    affectedRecordIds = listOfNotNull(proposal.targetRecordId),
                    affectedOccurrenceIds = listOf(proposal.occurrenceId),
                    detail = "Correction proposal remains pending; neither alternative is selected.",
                    provenance = source,
                )
            }

        manifest.countClaims.forEach { claim ->
            val actual = when (claim.scope) {
                CountScope.TOTAL_RECORDS -> manifest.recordOccurrences.size
                CountScope.ENTRY_CATEGORY -> manifest.recordOccurrences.count {
                    it.entryCategory == claim.entryCategory
                }
            }
            if (actual != claim.declaredCount) {
                findings += RegistryDiscrepancy(
                    discrepancyId = "${DiscrepancyKind.COUNT_CLAIM_MISMATCH.name}:${manifest.snapshotId}:${claim.claimId}",
                    kind = DiscrepancyKind.COUNT_CLAIM_MISMATCH,
                    snapshotId = manifest.snapshotId,
                    affectedRecordIds = emptyList(),
                    affectedOccurrenceIds = manifest.recordOccurrences.map { it.occurrenceId },
                    detail = "Count claim '${claim.claimId}' declares ${claim.declaredCount}; indexed occurrences yield $actual.",
                    provenance = listOfNotNull(claim.source),
                )
            }
        }

        val allProvenance = buildList {
            manifest.recordOccurrences.forEach { add(it.occurrenceId to it.source) }
            manifest.proposalOccurrences.forEach { add(it.occurrenceId to it.source) }
        }
        val gaps = allProvenance.mapNotNull { (occurrenceId, source) ->
            val missing = buildList {
                if (source?.artifactId.isNullOrBlank()) add("artifactId")
                if (source?.artifactName.isNullOrBlank()) add("artifactName")
                if (source?.revision.isNullOrBlank()) add("revision")
                if (source?.sourceLocator.isNullOrBlank()) add("sourceLocator")
            }
            missing.takeIf { it.isNotEmpty() }?.let { ProvenanceGap(occurrenceId, it) }
        }

        if (gaps.isNotEmpty()) {
            gaps.forEach { gap ->
                val record = manifest.recordOccurrences.firstOrNull { it.occurrenceId == gap.occurrenceId }
                if (record != null) {
                    addFinding(
                        DiscrepancyKind.MISSING_PROVENANCE,
                        listOf(record),
                        "Missing provenance fields: ${gap.missingFields.joinToString(", ")}.",
                    )
                } else {
                    val proposal = manifest.proposalOccurrences.first { it.occurrenceId == gap.occurrenceId }
                    findings += RegistryDiscrepancy(
                        discrepancyId = "${DiscrepancyKind.MISSING_PROVENANCE.name}:${manifest.snapshotId}:${gap.occurrenceId}",
                        kind = DiscrepancyKind.MISSING_PROVENANCE,
                        snapshotId = manifest.snapshotId,
                        affectedRecordIds = listOfNotNull(proposal.targetRecordId),
                        affectedOccurrenceIds = listOf(gap.occurrenceId),
                        detail = "Missing provenance fields: ${gap.missingFields.joinToString(", ")}.",
                        provenance = listOfNotNull(proposal.source),
                    )
                }
            }
        }

        val provenanceReport = ProvenanceCompletenessReport(
            snapshotId = manifest.snapshotId,
            totalOccurrences = allProvenance.size,
            completeProvenanceCount = allProvenance.size - gaps.size,
            gaps = gaps,
        )

        return ReconciliationReport(
            snapshotId = manifest.snapshotId,
            totalRecordOccurrences = manifest.recordOccurrences.size,
            totalProposalOccurrences = manifest.proposalOccurrences.size,
            discrepancies = findings,
            provenanceReport = provenanceReport,
        )
    }
}
