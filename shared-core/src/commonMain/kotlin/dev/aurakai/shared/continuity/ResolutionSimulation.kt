package dev.aurakai.shared.continuity

enum class ResolutionAction {
    MERGE_PARTICIPANTS,
    SPLIT_PARTICIPANT_RECORDS,
    ADD_IDENTITY_ALIAS,
    PROMOTE_CANONICAL_LABEL,
    MERGE_SCHOOLS,
    SPLIT_SCHOOL
}

enum class ResolutionProposalStatus {
    PROPOSED,
    VERIFIED,
    REJECTED,
    ADMITTED
}

enum class EvidencePolarity {
    SUPPORTS,
    CONTRADICTS,
    UNRESOLVED
}

data class MatchEvidence(
    val id: ContinuityId,
    val featureCode: String,
    val description: String,
    val polarity: EvidencePolarity,
    val sourceProvenanceIds: List<ContinuityId>,
    val observedValues: List<String> = emptyList()
) {
    init {
        require(featureCode.isNotBlank())
        require(description.isNotBlank())
        require(sourceProvenanceIds.isNotEmpty())
    }
}

/**
 * A proposal describes a possible relationship change. It does not mutate identities,
 * records, aliases, memory, policy, or runtime state.
 */
data class IdentityResolutionProposal(
    val id: ContinuityId,
    val action: ResolutionAction,
    val affectedIdentityIds: List<ContinuityId>,
    val evidence: List<MatchEvidence>,
    val rationale: String,
    val unresolvedConflicts: List<String> = emptyList(),
    val status: ResolutionProposalStatus = ResolutionProposalStatus.PROPOSED,
    val authorityEffect: String = "NONE"
) {
    init {
        require(affectedIdentityIds.isNotEmpty())
        require(rationale.isNotBlank())
        require(authorityEffect == "NONE") {
            "Identity resolution proposals cannot grant authority"
        }
    }
}

data class RecordPartition(val groups: List<List<ContinuityId>>) {
    init { require(groups.none { it.isEmpty() }) { "Partition groups cannot be empty" } }
}

data class PartitionSimulation(
    val valid: Boolean,
    val missingRecordIds: List<ContinuityId>,
    val duplicateRecordIds: List<ContinuityId>,
    val unknownRecordIds: List<ContinuityId>,
    val sourceRecordCount: Int,
    val assignedRecordCount: Int,
    val sourceRecordsPreserved: Boolean,
    val authorityEffect: String = "NONE"
)

/**
 * Validates a proposed grouping against an exact source-record set.
 * It intentionally does not decide whether the grouping is factually correct.
 * That requires domain evidence, independent review, and admission outside this class.
 */
object ResolutionSimulator {
    fun simulate(
        sourceRecords: List<ParticipationRecord>,
        proposedPartition: RecordPartition
    ): PartitionSimulation {
        val sourceIds = sourceRecords.map { it.id }
        val proposedIds = proposedPartition.groups.flatten()
        val sourceSet = sourceIds.toSet()
        val proposedSet = proposedIds.toSet()

        val duplicates = proposedIds.groupingBy { it }.eachCount()
            .filterValues { it > 1 }.keys.toList()
        val missing = sourceSet - proposedSet
        val unknown = proposedSet - sourceSet
        val uniqueSource = sourceIds.size == sourceSet.size
        val valid = uniqueSource && missing.isEmpty() && duplicates.isEmpty() && unknown.isEmpty()

        return PartitionSimulation(
            valid = valid,
            missingRecordIds = missing.toList(),
            duplicateRecordIds = duplicates,
            unknownRecordIds = unknown.toList(),
            sourceRecordCount = sourceRecords.size,
            assignedRecordCount = proposedIds.size,
            sourceRecordsPreserved = true,
            authorityEffect = "NONE"
        )
    }
}
