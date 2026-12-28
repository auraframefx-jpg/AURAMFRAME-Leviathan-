package dev.aurakai.kernel.engine

import dev.aurakai.kernel.domain.*
import dev.aurakai.kernel.epistemic.*
import dev.aurakai.kernel.verification.VerificationEngine
import dev.aurakai.kernel.verification.VerificationReceipt
import dev.aurakai.kernel.verification.VerificationStatus

/**
 * Coordinates the two existing kernel evaluation paths without conflating
 * their distinct evidence models or treating either result as execution authority.
 *
 * Raw Nexus evidence must be explicitly bound to the corresponding ASH observation
 * before either evaluation path is allowed to run.
 */
data class KernelEvaluationRequest(
    val claimId: String,
    val claimText: String,
    val targetLevel: EpistemicLevel,
    val nodeResults: List<NodeResult>,
    val targetHypothesisId: HypothesisId,
    val hypotheses: List<Hypothesis>,
    val observations: List<AshRecord>,
    val evidenceBindings: Map<String, AshId>,
    val timestamp: KernelTimestamp
)

/**
 * Combined result of cognitive evidence evaluation and observation-bound verification.
 * This object is not an admission token and does not prove a host side effect occurred.
 */
class KernelEvaluation internal constructor(
    val claimId: String,
    val targetHypothesisId: HypothesisId,
    val targetLevel: EpistemicLevel,
    val claimGateResult: GateResult,
    val verificationReceipt: VerificationReceipt,
    val targetVerificationStatus: VerificationStatus
) {
    /**
     * True only when both independent evaluation paths support the target claim
     * at L4+ and the claim gate permits runtime persistence. A separate admission
     * decision and host-side invocation boundary are still required.
     */
    val upstreamChecksPassed: Boolean =
        targetLevel.rank >= EpistemicLevel.L4_RUNTIME.rank &&
            claimGateResult.decision == OuroborosDecision.PROMOTE &&
            claimGateResult.persistence == PersistenceDisposition.COMMIT &&
            !verificationReceipt.vetoExecuted &&
            targetVerificationStatus == VerificationStatus.VERIFIED
}

class KernelEvaluationCoordinator(
    private val cognitiveKernel: CognitiveKernel,
    private val verificationEngine: VerificationEngine
) {

    fun evaluate(request: KernelEvaluationRequest): KernelEvaluation {
        require(request.claimId.isNotBlank()) { "Claim ID cannot be blank." }
        require(request.claimText.isNotBlank()) { "Claim text cannot be blank." }

        // Snapshot caller-owned collections before validating their relationships.
        val nodeResults = request.nodeResults.map { node ->
            node.copy(
                evidence = node.evidence.toList(),
                runtimeReceipts = node.runtimeReceipts.toList(),
                causalReceipts = node.causalReceipts.toList()
            )
        }
        val hypotheses = request.hypotheses.map { it.copy() }
        val observations = request.observations.map { observation ->
            observation.copy(
                provenance = observation.provenance.copy(
                    parentGraph = observation.provenance.parents
                )
            )
        }
        val evidenceBindings = request.evidenceBindings.toMap()

        validateEvidenceBindings(
            nodeResults = nodeResults,
            hypotheses = hypotheses,
            observations = observations,
            evidenceBindings = evidenceBindings
        )

        val targetHypothesis = hypotheses.singleOrNull { it.id == request.targetHypothesisId }
            ?: throw IllegalArgumentException(
                "Exactly one target hypothesis must exist for " + request.targetHypothesisId.value + "."
            )
        require(targetHypothesis.statement == request.claimText) {
            "Target hypothesis statement must exactly match the cognitive claim text."
        }

        // Both evaluators consume the same captured request and explicitly linked evidence.
        val claimGateResult = cognitiveKernel.ingest(
            targetClaimId = request.claimId,
            targetClaimText = request.claimText,
            targetLevel = request.targetLevel,
            untrustedNodeResults = nodeResults
        )
        val verificationReceipt = verificationEngine.verify(
            hypotheses = hypotheses,
            observations = observations,
            timestamp = request.timestamp
        )
        val targetStatus = verificationReceipt.results[request.targetHypothesisId]
            ?: throw IllegalStateException("Verification receipt omitted the target hypothesis result.")

        return KernelEvaluation(
            claimId = request.claimId,
            targetHypothesisId = request.targetHypothesisId,
            targetLevel = request.targetLevel,
            claimGateResult = claimGateResult,
            verificationReceipt = verificationReceipt,
            targetVerificationStatus = targetStatus
        )
    }

    private fun validateEvidenceBindings(
        nodeResults: List<NodeResult>,
        hypotheses: List<Hypothesis>,
        observations: List<AshRecord>,
        evidenceBindings: Map<String, AshId>
    ) {
        val rawItems = nodeResults.flatMap { it.evidence }
        val rawIds = rawItems.map { it.id }
        require(rawIds.distinct().size == rawIds.size) {
            "Raw evidence IDs must be unique across all node results."
        }
        require(evidenceBindings.keys == rawIds.toSet()) {
            "Every raw evidence item must have exactly one explicit ASH observation binding."
        }
        require(evidenceBindings.values.distinct().size == evidenceBindings.size) {
            "Raw evidence bindings must be one-to-one; multiple raw items cannot alias one ASH observation."
        }

        val observationsById = observations.associateBy { it.id }
        require(observationsById.size == observations.size) {
            "ASH observation IDs must be unique."
        }

        val referencedObservationIds = hypotheses.flatMap { hypothesis ->
            hypothesis.supportingAshIds +
                hypothesis.counterEvidenceAshIds +
                hypothesis.supportingEvidence.map { it.ashId } +
                hypothesis.counterEvidence.map { it.evidence.ashId }
        }.toSet()
        require(evidenceBindings.values.all { it in referencedObservationIds }) {
            "Every ingested raw evidence item must be referenced by at least one hypothesis."
        }

        rawItems.forEach { raw ->
            val ashId = evidenceBindings.getValue(raw.id)
            val observation = observationsById[ashId]
                ?: throw IllegalArgumentException("Missing ASH observation for raw evidence " + raw.id + ".")
            require(observation.payload == raw.rawContent) {
                "Raw evidence content does not match its bound ASH observation: " + raw.id + "."
            }
            require(observation.provenance.rawOriginalValue == raw.rawContent) {
                "ASH provenance does not preserve the exact raw evidence value: " + raw.id + "."
            }
            require(observation.provenance.sourceId == raw.authorId) {
                "Raw evidence author does not match ASH provenance source: " + raw.id + "."
            }
            require(observation.provenance.timestamp.epochMillis == raw.timestampMs) {
                "Raw evidence timestamp does not match ASH provenance timestamp: " + raw.id + "."
            }
        }
    }
}
