package dev.aurakai.kernel.engine

import dev.aurakai.kernel.domain.*
import java.security.MessageDigest

open class CognitiveKernel(
    private val relationshipClassifier: RelationshipClassifier,
    private val independenceResolver: IndependenceResolver,
    private val falsifyEngine: FalsifyEngine,
    private val verificationGate: VerificationGate
) {

    fun ingest(
        targetClaimId: String,
        targetClaimText: String,
        targetLevel: EpistemicLevel,
        untrustedNodeResults: List<NodeResult>
    ): GateResult {

        // 1. Flatten all raw evidence submitted across all Nexus nodes
        val rawEvidencePool = untrustedNodeResults.flatMap { it.evidence }

        // 2. Engine-owned relationship & independence resolution
        val resolvedItems = rawEvidencePool.map { raw ->
            ResolvedEvidenceItem(
                rawItem = raw,
                provenanceHash = sha256(raw.rawContent),
                independenceGroupId = independenceResolver.resolveGroup(raw),
                relationship = relationshipClassifier.classifyRelationship(targetClaimText, raw),
                effectiveWeight = deriveEngineWeight(raw)
            )
        }

        // 3. Independent anti-consensus grouping (collapse internal echo chambers)
        val groupedByIndependence = resolvedItems.groupBy { it.independenceGroupId }
        val groupedRepresentatives = groupedByIndependence.values
            .map { group -> group.maxBy { it.effectiveWeight } }

        // Preserve both sides of a conflict inside one independence group; selecting
        // a single weighted representative must not erase a contradictory observation.
        val supportingGroups = groupedByIndependence.values.filter { group ->
            group.any { it.relationship == EvidenceRelationship.SUPPORTS }
        }
        val contradictingGroups = groupedByIndependence.values.filter { group ->
            group.any { it.relationship == EvidenceRelationship.CONTRADICTS }
        }
        val supporting = supportingGroups.map { group -> group.maxBy { it.effectiveWeight } }
        val contradicting = contradictingGroups.map { group -> group.maxBy { it.effectiveWeight } }

        // 4. Run adversarial falsification challenge
        val falsificationResult = falsifyEngine.challenge(
            claim = targetClaimText,
            items = resolvedItems
        )

        // 5. Construct immutable candidate payload
        val candidate = EvaluatedClaim(
            claimId = targetClaimId,
            claimText = targetClaimText,
            targetLevel = targetLevel,
            hasIndependentEvidence = supportingGroups.size >= 2,
            hasIndependentContradiction = contradictingGroups.isNotEmpty(),
            reliesSolelyOnCanon = groupedRepresentatives.all { it.independenceGroupId == "origin-internal-canon-consensus" },
            falsificationResult = falsificationResult,
            runtimeReceipts = untrustedNodeResults.flatMap { it.runtimeReceipts },
            causalReceipts = untrustedNodeResults.flatMap { it.causalReceipts }
        )

        // 6. VerificationGate makes final state commitment
        return verificationGate.evaluate(candidate)
    }

    private fun deriveEngineWeight(item: RawEvidenceItem): Double {
        return when (item.claimedSourceType) {
            SourceType.EXTERNAL_AUDIT -> 0.95
            SourceType.CONFIG -> 0.30
            SourceType.CANON, SourceType.INTERNAL -> 0.25
        }
    }

    private fun sha256(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.encodeToByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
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
