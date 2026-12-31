package dev.aurakai.kernel.engine

import dev.aurakai.kernel.domain.*

/**
 * Cognitive evaluation coordinator.
 *
 * Evidence classification, provenance hashing, weighting and independence
 * grouping are delegated to EvidencePipeline so the same evidence rules are
 * not reimplemented in multiple places.
 */
open class CognitiveKernel(
    private val relationshipClassifier: RelationshipClassifier,
    private val independenceResolver: IndependenceResolver,
    private val falsifyEngine: FalsifyEngine,
    private val verificationGate: VerificationGate
) {
    private val evidencePipeline = EvidencePipeline(
        classifier = relationshipClassifier,
        resolver = independenceResolver
    )

    fun ingest(
        targetClaimId: String,
        targetClaimText: String,
        targetLevel: EpistemicLevel,
        untrustedNodeResults: List<NodeResult>
    ): GateResult {
        // Flattening preserves each original evidence item and its source fields.
        val rawEvidencePool = untrustedNodeResults.flatMap { it.evidence }

        // One implementation owns classification, lineage grouping, weighting and digesting.
        val resolvedItems = evidencePipeline.processEvidence(targetClaimText, rawEvidencePool)

        val groupedRepresentatives = resolvedItems
            .groupBy { it.independenceGroupId }
            .values
            .map { group -> group.maxBy { it.effectiveWeight } }

        val supporting = groupedRepresentatives.filter {
            it.relationship == EvidenceRelationship.SUPPORTS
        }
        val contradicting = groupedRepresentatives.filter {
            it.relationship == EvidenceRelationship.CONTRADICTS
        }

        val falsificationResult = falsifyEngine.challenge(
            claim = targetClaimText,
            items = resolvedItems
        )

        val candidate = EvaluatedClaim(
            claimId = targetClaimId,
            claimText = targetClaimText,
            targetLevel = targetLevel,
            // Independent support means two or more distinct groups actually support the claim.
            // Contradictory or unresolved groups cannot satisfy this condition.
            hasIndependentEvidence = supporting.size >= 2,
            hasIndependentContradiction = contradicting.isNotEmpty(),
            reliesSolelyOnCanon = resolvedItems.isNotEmpty() &&
                resolvedItems.all { it.rawItem.claimedSourceType == SourceType.CANON },
            falsificationResult = falsificationResult,
            runtimeReceipts = untrustedNodeResults.flatMap { it.runtimeReceipts },
            causalReceipts = untrustedNodeResults.flatMap { it.causalReceipts }
        )

        return verificationGate.evaluate(candidate)
    }
}

interface RelationshipClassifier {
    fun classifyRelationship(targetClaim: String, item: RawEvidenceItem): EvidenceRelationship
}

interface IndependenceResolver {
    fun resolveGroup(item: RawEvidenceItem): String
}

interface FalsifyEngine {
    fun challenge(claim: String, items: List<ResolvedEvidenceItem>): FalsificationResult
}
