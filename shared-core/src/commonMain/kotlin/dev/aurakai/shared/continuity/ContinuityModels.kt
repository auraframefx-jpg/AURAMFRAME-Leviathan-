package dev.aurakai.shared.continuity

import kotlin.jvm.JvmInline

/**
 * Stable identifiers are opaque. Their spelling is never normalized by this domain layer.
 */
@JvmInline
value class ContinuityId(val value: String) {
    init { require(value.isNotBlank()) { "ContinuityId must not be blank" } }
}

enum class EntityKind {
    HUMAN_PARTICIPANT,
    SCHOOL,
    ORGANIZATION,
    EVENT,
    AGENT,
    PROJECT,
    CATALYST
}

enum class AliasKind {
    HISTORICAL_NAME,
    ALTERNATE_SPELLING,
    TRANSLITERATION,
    FORMER_CANONICAL_NAME,
    EXTERNAL_IDENTIFIER,
    USER_SUPPLIED
}

/**
 * Exact source spelling is retained. Search keys, if needed, belong in a separately
 * versioned index and must never replace rawValue.
 */
data class IdentityAlias(
    val id: ContinuityId,
    val rawValue: String,
    val kind: AliasKind,
    val provenanceId: ContinuityId,
    val validFromEpochMs: Long? = null,
    val validToEpochMs: Long? = null
) {
    init {
        require(rawValue.isNotEmpty()) { "Alias rawValue must not be empty" }
        require(validFromEpochMs == null || validToEpochMs == null ||
            validFromEpochMs <= validToEpochMs) { "Alias validity interval is inverted" }
    }
}

data class EntityIdentity(
    val id: ContinuityId,
    val kind: EntityKind,
    val canonicalLabel: String,
    val aliases: List<IdentityAlias> = emptyList(),
    val provenanceIds: List<ContinuityId> = emptyList()
) {
    init { require(canonicalLabel.isNotEmpty()) { "canonicalLabel must not be empty" } }
}

data class AnnualEvent(
    val id: ContinuityId,
    val name: String,
    val year: Int,
    val category: String,
    val season: String? = null,
    val sourceProvenanceId: ContinuityId
) {
    init {
        require(name.isNotEmpty())
        require(year in 1..9999)
        require(category.isNotEmpty())
    }
}

/**
 * One observed participation/result. The pair (eventId, participantId) may be used
 * as a domain-specific natural key only where the source contract guarantees uniqueness.
 * The original record snapshot remains attached and is never rewritten by resolution.
 */
data class ParticipationRecord(
    val id: ContinuityId,
    val participantId: ContinuityId,
    val eventId: ContinuityId,
    val schoolId: ContinuityId?,
    val eventYear: Int,
    val gradeCode: String? = null,
    val score: String? = null,
    val rank: Int? = null,
    val awardCode: String? = null,
    val regionCode: String? = null,
    val attributes: Map<String, String> = emptyMap(),
    val rawSourceRecord: String,
    val provenanceId: ContinuityId
) {
    init {
        require(eventYear in 1..9999)
        require(rawSourceRecord.isNotEmpty())
        require(rank == null || rank >= 0)
    }
}

data class AffiliationInterval(
    val subjectId: ContinuityId,
    val organizationId: ContinuityId,
    val validFromEpochMs: Long,
    val validToEpochMs: Long? = null,
    val provenanceId: ContinuityId
) {
    init {
        require(validToEpochMs == null || validFromEpochMs <= validToEpochMs) {
            "Affiliation interval is inverted"
        }
    }
}

/**
 * Provenance is data, not authority. digest is supplied by a trusted platform adapter;
 * commonMain deliberately does not select a cryptographic provider.
 */
data class SourceProvenance(
    val id: ContinuityId,
    val sourceId: String,
    val sourceUri: String? = null,
    val observedAtEpochMs: Long,
    val sourceVersion: String? = null,
    val rawPayloadDigest: String,
    val rawOriginalValue: String,
    val parentIds: List<ContinuityId> = emptyList()
) {
    init {
        require(sourceId.isNotBlank())
        require(rawPayloadDigest.isNotBlank())
    }
}

data class DatasetManifest(
    val version: String,
    val sourceDigest: String,
    val generatedAtEpochMs: Long,
    val participantCount: Int,
    val schoolCount: Int,
    val eventCount: Int,
    val recordCount: Int
) {
    init {
        require(version.isNotBlank())
        require(sourceDigest.isNotBlank())
        require(listOf(participantCount, schoolCount, eventCount, recordCount).all { it >= 0 })
    }
}

/** Time-indexed profile state; a new observation supersedes nothing in the history. */
data class IdentityProfileSnapshot(
    val identityId: ContinuityId,
    val observedAtEpochMs: Long,
    val traits: Map<String, Double> = emptyMap(),
    val stateLabels: List<String> = emptyList(),
    val provenanceId: ContinuityId
) {
    init { require(traits.values.all { it.isFinite() }) }
}
