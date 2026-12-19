package dev.aurakai.shared.continuity

/**
 * Read-side contract for versioned identity and annual-record projections.
 * Implementations own persistence, indexing, cancellation, and platform resources.
 */
interface ContinuityReadRepository {
    suspend fun datasetManifest(): DatasetManifest?
    suspend fun entity(identityId: ContinuityId): EntityIdentity?
    suspend fun annualEvent(eventId: ContinuityId): AnnualEvent?
    suspend fun participationForParticipant(
        participantId: ContinuityId,
        request: PageRequest = PageRequest()
    ): VersionedPage<ParticipationRecord>
    suspend fun participationForSchool(
        schoolId: ContinuityId,
        request: PageRequest = PageRequest()
    ): VersionedPage<ParticipationRecord>
    suspend fun searchEntities(
        rawQuery: String,
        kind: EntityKind? = null,
        request: PageRequest = PageRequest()
    ): VersionedPage<EntityIdentity>
}

/**
 * Proposal persistence is deliberately separate from the read model and from
 * admission. Implementations may append proposals but cannot apply them implicitly.
 */
interface ResolutionProposalRepository {
    suspend fun recordProposal(proposal: IdentityResolutionProposal): ContinuityReceipt
}
