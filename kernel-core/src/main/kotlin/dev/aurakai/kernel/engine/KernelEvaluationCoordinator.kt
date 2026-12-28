package dev.aurakai.kernel.engine

import dev.aurakai.kernel.brain.AdmissionDecision
import dev.aurakai.kernel.brain.AuthorizedActionToken
import dev.aurakai.kernel.brain.ExecutionAdmissionGate
import dev.aurakai.kernel.brain.KernelEpochManager
import dev.aurakai.kernel.brain.TriggerProposal
import dev.aurakai.kernel.brain.TriggerRouter
import dev.aurakai.kernel.domain.*
import dev.aurakai.kernel.epistemic.*
import dev.aurakai.kernel.verification.SnapshotBinding
import dev.aurakai.kernel.verification.VerificationEngine
import dev.aurakai.kernel.verification.VerificationReceipt
import dev.aurakai.kernel.verification.VerificationStatus
import java.security.MessageDigest
import java.util.Collections

/**
 * Coordinates the existing kernel evaluation paths without conflating their
 * evidence models or treating evaluation results as execution authority.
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

/** Combined result of cognitive evaluation and observation-bound verification. */
class KernelEvaluation internal constructor(
    val claimId: String,
    val targetHypothesisId: HypothesisId,
    val targetLevel: EpistemicLevel,
    val claimGateResult: GateResult,
    val verificationReceipt: VerificationReceipt,
    val targetVerificationStatus: VerificationStatus,
    observationDigests: List<String>,
    val falsificationTraceDigest: String
) {
    val observationDigests: List<String> =
        Collections.unmodifiableList(observationDigests.toList())

    /**
     * A prerequisite summary only. A separate admission decision is required,
     * and this value does not prove that any host side effect occurred.
     */
    val upstreamChecksPassed: Boolean =
        targetLevel.rank >= EpistemicLevel.L4_RUNTIME.rank &&
            claimGateResult.decision == OuroborosDecision.PROMOTE &&
            claimGateResult.persistence == PersistenceDisposition.COMMIT &&
            !verificationReceipt.vetoExecuted &&
            targetVerificationStatus == VerificationStatus.VERIFIED
}

sealed interface KernelAdmissionDecision {
    data class Authorized(
        val proposal: TriggerProposal,
        val token: AuthorizedActionToken
    ) : KernelAdmissionDecision

    data class Denied(
        val reason: String,
        val refusalReason: KernelRefusalReason
    ) : KernelAdmissionDecision

    data class Held(val reason: String) : KernelAdmissionDecision
}

class KernelEvaluationCoordinator(
    private val cognitiveKernel: CognitiveKernel,
    private val verificationEngine: VerificationEngine,
    private val admissionGate: ExecutionAdmissionGate = ExecutionAdmissionGate(),
    private val triggerRouter: TriggerRouter = TriggerRouter()
) {

    fun evaluate(request: KernelEvaluationRequest): KernelEvaluation {
        require(request.claimId.isNotBlank()) { "Claim ID cannot be blank." }
        require(request.claimText.isNotBlank()) { "Claim text cannot be blank." }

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

        validateEvidenceBindings(nodeResults, hypotheses, observations, evidenceBindings)

        val targetHypothesis = hypotheses.singleOrNull { it.id == request.targetHypothesisId }
            ?: throw IllegalArgumentException(
                "Exactly one target hypothesis must exist for " + request.targetHypothesisId.value + "."
            )
        require(targetHypothesis.statement == request.claimText) {
            "Target hypothesis statement must exactly match the cognitive claim text."
        }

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
        val trace = claimGateResult.effectiveCandidate.falsificationResult
        val traceDigest = sha256(trace.survived.toString() + "|" + trace.challengeLog)
        val observationDigests = observations
            .sortedBy { it.id.value }
            .map(::digestObservation)

        return KernelEvaluation(
            claimId = request.claimId,
            targetHypothesisId = request.targetHypothesisId,
            targetLevel = request.targetLevel,
            claimGateResult = claimGateResult,
            verificationReceipt = verificationReceipt,
            targetVerificationStatus = targetStatus,
            observationDigests = observationDigests,
            falsificationTraceDigest = traceDigest
        )
    }

    /**
     * Runs the kernel admission gate only after both evaluation paths pass.
     * The returned token is not a host invocation receipt; host adapters must
     * still bind and validate their exact operation, destination, and payload.
     */
    fun authorize(
        evaluation: KernelEvaluation,
        actionType: String,
        operationBindingDigest: String? = null
    ): KernelAdmissionDecision {
        require(actionType.isNotBlank()) { "Action type cannot be blank." }
        require(operationBindingDigest == null || operationBindingDigest.matches(Regex("^[0-9a-f]{64}$"))) {
            "Operation binding digest must be a SHA-256 value when supplied."
        }
        if (!evaluation.upstreamChecksPassed) {
            return KernelAdmissionDecision.Held(
                "Kernel evaluation did not pass both evidence and verification prerequisites."
            )
        }

        val receipt = evaluation.verificationReceipt
        val binding = SnapshotBinding(
            blueprintDigest = receipt.payloadDigest,
            observationDigests = evaluation.observationDigests,
            falsificationTraceDigest = evaluation.falsificationTraceDigest,
            snapshotDigest = receipt.payloadDigest
        )
        val proposal = triggerRouter.generateProposal(
            actionType = actionType,
            payloadDigest = receipt.payloadDigest,
            epochNonce = KernelEpochManager.issueAuthoritativeNonce(),
            snapshotBinding = binding,
            operationBindingDigest = operationBindingDigest
        )

        return when (val decision = admissionGate.authorize(proposal, receipt)) {
            is AdmissionDecision.Authorized ->
                KernelAdmissionDecision.Authorized(proposal, decision.token)
            is AdmissionDecision.Denied ->
                KernelAdmissionDecision.Denied(decision.reason, decision.refusalReason)
        }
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

    private fun digestObservation(observation: AshRecord): String {
        val fields = listOf(
            observation.id.value,
            observation.payload,
            observation.provenance.computeDigest(),
            observation.telemetryType.name
        )
        val canonical = fields.joinToString("|") { it.length.toString() + ":" + it }
        return sha256(canonical)
    }

    private fun sha256(value: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(value.encodeToByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
