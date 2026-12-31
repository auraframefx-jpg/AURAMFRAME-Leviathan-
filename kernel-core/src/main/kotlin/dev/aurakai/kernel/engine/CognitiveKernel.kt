package dev.aurakai.kernel.engine

import dev.aurakai.kernel.domain.*

open class CognitiveKernel(
    private val relationshipClassifier: RelationshipClassifier,
    private val independenceResolver: IndependenceResolver,
    private val falsifyEngine: FalsifyEngine,
    private val verificationGate: VerificationGate
) {
    private val evidencePipeline = EvidencePipeline(relationshipClassifier, independenceResolver)

    fun ingest(
        targetClaimId: String,
        targetClaimText: String,
        targetLevel: EpistemicLevel,
        untrustedNodeResults: List<NodeResult>
    ): GateResult {

        // 1. Flatten raw evidence while preserving each source item.
        val rawEvidencePool = untrustedNodeResults.flatMap { it.evidence }

        // 2. Use the shared evidence-resolution path for relationship, lineage,
        //    source weighting, and content-derived provenance.
        val resolvedItems = evidencePipeline.processEvidence(targetClaimText, rawEvidencePool)

        // 3. Group by independence without allowing a weighted representative
        //    to erase a contradiction elsewhere in the same group.
        val groupedByIndependence = resolvedItems.groupBy { it.independenceGroupId }
        val groupedRepresentatives = groupedByIndependence.values
            .map { group -> group.maxBy { it.effectiveWeight } }

        val supportingGroups = groupedByIndependence.values.filter { group ->
            group.any { it.relationship == EvidenceRelationship.SUPPORTS }
        }
        val contradictingGroups = groupedByIndependence.values.filter { group ->
            group.any { it.relationship == EvidenceRelationship.CONTRADICTS }
        }

        // 4. Run adversarial falsification challenge over the same resolved evidence.
        val falsificationResult = falsifyEngine.challenge(
            claim = targetClaimText,
            items = resolvedItems
        )

        // 5. Construct the candidate from the shared evidence result.
        val candidate = EvaluatedClaim(
            claimId = targetClaimId,
            claimText = targetClaimText,
            targetLevel = targetLevel,
            hasIndependentEvidence = supportingGroups.size >= 2,
            hasIndependentContradiction = contradictingGroups.isNotEmpty(),
            reliesSolelyOnCanon = groupedRepresentatives.all {
                it.independenceGroupId == "origin-internal-canon-consensus"
            },
            falsificationResult = falsificationResult,
            runtimeReceipts = untrustedNodeResults.flatMap { it.runtimeReceipts },
            causalReceipts = untrustedNodeResults.flatMap { it.causalReceipts }
        )

        // 6. The gate remains the single state-commit decision point.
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
