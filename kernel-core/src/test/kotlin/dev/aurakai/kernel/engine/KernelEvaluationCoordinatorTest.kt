package dev.aurakai.kernel.engine

import dev.aurakai.kernel.brain.*
import dev.aurakai.kernel.domain.*
import dev.aurakai.kernel.epistemic.*
import dev.aurakai.kernel.verification.*
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertTrue

class KernelEvaluationCoordinatorTest {

    private class TestReceiptValidator(private val runtimeReceiptsValid: Boolean) : ReceiptValidator {
        override fun validateL4(receipt: RuntimeReceipt): Boolean = runtimeReceiptsValid
        override fun validateL5(causal: CausalReceipt): Boolean = false
    }

    private class TestL4Store : L4Store {
        private val receipts = mutableMapOf<String, RuntimeReceipt>()
        override fun save(receipt: RuntimeReceipt) { receipts[receipt.receiptId] = receipt }
        override fun get(receiptId: String): RuntimeReceipt? = receipts[receiptId]
    }

    @BeforeTest
    fun resetAdmissionState() {
        EpochNonce.clearConsumedForTesting()
        QuarantineRegistry.resetForTesting()
        AuthoritativeThermalMonitor.resetForTesting()
        AuthoritativeThermalMonitor.updateTelemetry(35.0, 1)
        KernelEpochManager.resetForTesting()
    }

    private fun coordinator(runtimeReceiptsValid: Boolean = true): KernelEvaluationCoordinator {
        val cognitiveKernel = CognitiveKernel(
            relationshipClassifier = object : RelationshipClassifier {
                override fun classifyRelationship(targetClaim: String, item: RawEvidenceItem) =
                    EvidenceRelationship.SUPPORTS
            },
            independenceResolver = object : IndependenceResolver {
                override fun resolveGroup(item: RawEvidenceItem) = "source:" + item.authorId
            },
            falsifyEngine = object : FalsifyEngine {
                override fun challenge(claim: String, items: List<ResolvedEvidenceItem>) =
                    FalsificationResult(survived = true, challengeLog = "No falsifying counterexample survived.")
            },
            verificationGate = VerificationGate(
                TestReceiptValidator(runtimeReceiptsValid),
                TestL4Store()
            )
        )
        return KernelEvaluationCoordinator(cognitiveKernel, VerificationEngine())
    }

    private fun raw(id: String, author: String, content: String, timestamp: Long) =
        RawEvidenceItem(
            id = id,
            rawContent = content,
            authorId = author,
            claimedSourceType = SourceType.EXTERNAL_AUDIT,
            relationshipHint = RelationshipHint.CLAIM_SUPPORTS,
            timestampMs = timestamp
        )

    private fun observation(id: String, author: String, content: String, timestamp: Long) =
        AshRecord(
            id = AshId(id),
            payload = content,
            provenance = Provenance(
                id = ProvenanceId("prov-" + id),
                sourceId = author,
                timestamp = KernelTimestamp(timestamp),
                rawOriginalValue = content,
                sourceUri = "test://" + author + "/" + id,
                methodology = "COORDINATOR_TEST"
            ),
            telemetryType = TelemetryType.AUDIT_EVENT
        )

    private fun request(
        targetLevel: EpistemicLevel = EpistemicLevel.L4_RUNTIME,
        includeRuntimeReceipt: Boolean = true,
        mismatchContent: Boolean = false
    ): KernelEvaluationRequest {
        val claim = "The target system preserves source-linked evidence."
        val rawA = raw("raw-a", "auditor-a", "Evidence A", 100L)
        val rawB = raw("raw-b", "auditor-b", "Evidence B", 200L)
        val observations = listOf(
            observation("ash-a", "auditor-a", if (mismatchContent) "Altered Evidence A" else "Evidence A", 100L),
            observation("ash-b", "auditor-b", "Evidence B", 200L)
        )
        val hypothesis = Hypothesis.create(
            id = HypothesisId("hypothesis-target"),
            statement = claim,
            supportingAshIds = listOf(AshId("ash-a"), AshId("ash-b")),
            evidenceGrade = EvidenceGrade.DIRECT,
            provenanceStatus = ProvenanceStatus.SOURCE_ATTESTED,
            status = HypothesisStatus.SUPPORTED
        )
        val runtimeReceipts = if (includeRuntimeReceipt) {
            listOf(RuntimeReceipt("runtime-1", "code", "input", "environment", "trace", "attestation", "verifier", 300L))
        } else {
            emptyList()
        }
        return KernelEvaluationRequest(
            claimId = "claim-target",
            claimText = claim,
            targetLevel = targetLevel,
            nodeResults = listOf(NodeResult("node-a", "evidence captured", listOf(rawA, rawB), runtimeReceipts)),
            targetHypothesisId = hypothesis.id,
            hypotheses = listOf(hypothesis),
            observations = observations,
            evidenceBindings = mapOf("raw-a" to AshId("ash-a"), "raw-b" to AshId("ash-b")),
            timestamp = KernelTimestamp(400L)
        )
    }

    @Test
    fun `both kernel evaluation paths must pass before upstream checks are satisfied`() {
        val result = coordinator().evaluate(request())

        assertEquals(OuroborosDecision.PROMOTE, result.claimGateResult.decision)
        assertEquals(PersistenceDisposition.COMMIT, result.claimGateResult.persistence)
        assertEquals(VerificationStatus.VERIFIED, result.targetVerificationStatus)
        assertFalse(result.verificationReceipt.vetoExecuted)
        assertTrue(result.upstreamChecksPassed)
    }

    @Test
    fun `L1 knowledge promotion does not satisfy execution admission prerequisites`() {
        val result = coordinator().evaluate(
            request(targetLevel = EpistemicLevel.L1_DOCUMENTED, includeRuntimeReceipt = false)
        )

        assertEquals(OuroborosDecision.PROMOTE, result.claimGateResult.decision)
        assertEquals(PersistenceDisposition.HOLD_AS_L1, result.claimGateResult.persistence)
        assertFalse(result.upstreamChecksPassed)
        assertIs<KernelAdmissionDecision.Held>(coordinator().authorize(result, "ACTION_EXECUTE"))
    }

    @Test
    fun `raw evidence cannot be paired with a different ASH payload`() {
        assertFailsWith<IllegalArgumentException> {
            coordinator().evaluate(request(mismatchContent = true))
        }
    }

    @Test
    fun `explicit counter evidence vetoes the target verification result`() {
        val base = request()
        val rawCounter = raw("raw-c", "auditor-c", "Counter evidence", 250L)
        val counterObservation = observation("ash-c", "auditor-c", "Counter evidence", 250L)
        val originalHypothesis = base.hypotheses.single()
        val contradictedHypothesis = originalHypothesis.copy(
            counterEvidence = listOf(
                CounterEvidence(
                    EvidenceRef(AshId("ash-c"), EvidenceRelation.COUNTERS),
                    CounterAssessment.CONTRADICTORY
                )
            )
        )
        assertEquals(CounterAssessment.CONTRADICTORY, contradictedHypothesis.copy().counterEvidence.single().assessment)
        val contradictedRequest = base.copy(
            nodeResults = listOf(base.nodeResults.single().copy(evidence = base.nodeResults.single().evidence + rawCounter)),
            hypotheses = listOf(contradictedHypothesis),
            observations = base.observations + counterObservation,
            evidenceBindings = base.evidenceBindings + ("raw-c" to AshId("ash-c"))
        )

        val result = coordinator().evaluate(contradictedRequest)

        assertEquals(VerificationStatus.VETOED, result.targetVerificationStatus)
        assertFalse(result.upstreamChecksPassed)
        assertIs<KernelAdmissionDecision.Held>(coordinator().authorize(result, "ACTION_EXECUTE"))
    }

    @Test
    fun `admission token is issued only after both evaluation paths and is single use`() {
        val kernel = coordinator()
        val evaluation = kernel.evaluate(request())

        val first = kernel.authorize(evaluation, "ACTION_EXECUTE")
        val authorized = assertIs<KernelAdmissionDecision.Authorized>(first)
        assertEquals(evaluation.verificationReceipt.payloadDigest, authorized.proposal.payloadDigest)
        assertEquals(evaluation.verificationReceipt.payloadDigest, authorized.token.payloadDigest)
        assertFalse(authorized.proposal.isExecuted)

        val replay = kernel.authorize(evaluation, "ACTION_EXECUTE")
        val denied = assertIs<KernelAdmissionDecision.Denied>(replay)
        assertEquals(KernelRefusalReason.ReplayAttackRejection, denied.refusalReason)
    }
    @Test
    fun `snapshot binding defensively copies observation digests`() {
        val callerOwnedDigests = mutableListOf("digest-a")
        val binding = SnapshotBinding(
            blueprintDigest = "blueprint",
            observationDigests = callerOwnedDigests,
            falsificationTraceDigest = "falsification",
            snapshotDigest = "snapshot"
        )

        callerOwnedDigests.add("digest-b")
        assertEquals(listOf("digest-a"), binding.observationDigests)
        assertEquals(binding, binding.copy())

        assertFailsWith<UnsupportedOperationException> {
            (binding.observationDigests as MutableList<String>).add("digest-c")
        }
    }

}
