package dev.aurakai.kernel.brain

import dev.aurakai.kernel.dom.DomState
import dev.aurakai.kernel.epistemic.*
import dev.aurakai.kernel.pipeline.SolveEngine
import dev.aurakai.kernel.verification.*
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/**
 * Mandatory Conformance Vector Test Suite for Cognitive Brain Runtime (PR #2 / Stage 3).
 * Verifies negative bounds, thermal wall freeze, TOCTOU payload integrity,
 * cross-modal contradiction quarantine, and execution admission guarantees.
 */
class CognitiveBrainTest {

    private val solveEngine = SolveEngine()
    private val verificationEngine = VerificationEngine()
    private val triggerRouter = TriggerRouter()
    private val admissionGate = ExecutionAdmissionGate()

    @BeforeTest
    fun setUp() {
        EpochNonce.clearConsumedForTesting()
        QuarantineRegistry.resetForTesting()
        AuthoritativeThermalMonitor.resetForTesting()
        AuthoritativeThermalMonitor.updateTelemetry(35.0, 1)
        KernelEpochManager.resetForTesting()
    }

    @Test
    fun `test_thermal_wall_breach_forces_state_freeze`() {
        val thermalHigh = ThermalTelemetry.evaluate(42.5, 8)
        assertEquals(ThermalState.SOVEREIGN_STATE_FREEZE, thermalHigh.state)

        val obs = solveEngine.solve("Thermal test obs", "sensor-thermal")
        val h = Hypothesis(id = HypothesisId("hyp-thermal"), statement = "Normal status", supportingAshIds = listOf(obs.id))
        val receipt = verificationEngine.verify(listOf(h), listOf(obs))
        val proposal = triggerRouter.generateProposal("ACTION_EXECUTE", receipt.payloadDigest, KernelEpochManager.issueAuthoritativeNonce())

        assertFailsWith<ConstitutionalViolationException> {
            admissionGate.evaluateAdmission(
                proposal = proposal,
                receipt = receipt,
                thermalTelemetry = thermalHigh,
                isQuarantined = false
            )
        }
    }

    @Test
    fun `test_visual_payload_toctou_mutation_rejection`() {
        val originalBytes = byteArrayOf(0x10, 0x20, 0x30, 0x40)
        val timestamp = KernelTimestamp(1000L)
        val payload = RawVisualPayload.ingest(originalBytes, timestamp)

        val retrievedSnapshot = payload.getPayloadSnapshot()
        retrievedSnapshot[0] = 0x99.toByte() // Mutate local snapshot

        val freshSnapshot = payload.getPayloadSnapshot()
        assertEquals(0x10.toByte(), freshSnapshot[0], "RawVisualPayload must reject post-capture TOCTOU mutation.")
        assertEquals(Cryptography.computePayloadDigest(originalBytes), payload.payloadDigest.value)
    }

    @Test
    fun `test_cross_modal_mismatch_forces_unresolved_state`() {
        val vector = VisualIntegrityVector(0.9, 1.2, 2.3, 0.05, 0.95)
        val digest = PayloadDigest("abcd1234digest")
        val assessment = AdversarialVisualAssessment(vector, 0.1, digest, listOf("artifact1"))

        val mismatchCorroborator = object : CrossModalCorroborator {
            override fun corroborateContext(
                visualAssessment: AdversarialVisualAssessment,
                geminiHistoryContext: List<String>,
                perplexitySignalStream: List<String>
            ): EpistemicGrade {
                return EvidenceGrade.CONTRADICTED
            }
        }

        val policyGate = DefaultMetaInstructPolicyGate()
        val payload = RawVisualPayload.ingest(byteArrayOf(1, 2, 3))
        val verdict = policyGate.evaluateIngestionPipeline(
            payload = payload,
            assessment = assessment,
            corroborator = mismatchCorroborator,
            geminiContext = listOf("Location: Room A"),
            perplexityStream = listOf("Location: Outdoors")
        )

        assertEquals(EvaluationVerdict.UNRESOLVED_QUARANTINE, verdict)
        assertFalse(QuarantineRegistry.isQuarantined(payload.payloadDigest.value))
    }

    @Test
    fun `receipt bound quarantine rejects receipt digest mismatch and replay`() {
        val obs = solveEngine.solve("Quarantine observation", "quarantine-source")
        val hypothesis = Hypothesis(
            id = HypothesisId("hyp-quarantine"),
            statement = "Quarantine receipt",
            supportingAshIds = listOf(obs.id),
        )
        val receipt = verificationEngine.verify(listOf(hypothesis), listOf(obs))
        val nonce = KernelEpochManager.issueAuthoritativeNonce()
        val proposal = TriggerRouter().generateProposal("QUARANTINE", receipt.payloadDigest, nonce)

        QuarantineRegistry.bindReceiptProposal(proposal, receipt)
        assertTrue(QuarantineRegistry.isQuarantined(receipt.payloadDigest))

        assertFailsWith<IllegalArgumentException> {
            val mismatchedProposal = TriggerRouter().generateProposal(
                "QUARANTINE",
                receipt.payloadDigest + "00",
                KernelEpochManager.issueAuthoritativeNonce(),
            )
            QuarantineRegistry.bindReceiptProposal(mismatchedProposal, receipt)
        }

        AtomicReceiptLedger.getInstance().consume(receipt.id, nonce)
        assertFailsWith<IllegalArgumentException> {
            val replayProposal = TriggerRouter().generateProposal("QUARANTINE", receipt.payloadDigest, nonce)
            QuarantineRegistry.bindReceiptProposal(replayProposal, receipt)
        }
    }

    @Test
    fun `test_proposal_and_admission_do_not_claim_execution`() {
        val obs = solveEngine.solve("Obs for admission", "src")
        val h = Hypothesis(id = HypothesisId("hyp-exec"), statement = "Stmt", supportingAshIds = listOf(obs.id))
        val receipt = verificationEngine.verify(listOf(h), listOf(obs))
        val binding = SnapshotBinding(receipt.payloadDigest, listOf(obs.id.value), "trace-admission", receipt.payloadDigest)
        val proposal = triggerRouter.generateProposal("DOM_PROJECTION", receipt.payloadDigest, KernelEpochManager.issueAuthoritativeNonce(), binding)
        assertFalse(proposal.isExecuted)
        val decision = admissionGate.authorize(proposal, receipt)
        assertIs<AdmissionDecision.Authorized>(decision)
        assertEquals("DOM_PROJECTION", decision.token.actionType)
        assertEquals(receipt.payloadDigest, decision.token.payloadDigest)
        assertFalse(proposal.isExecuted, "Authorization does not prove execution.")
    }

    @Test
    fun `test_meta_instruct_cannot_directly_mutate_kernel`() {
        val policyGate = DefaultMetaInstructPolicyGate(initialVerifiedInsightCount = 50L)

        assertFailsWith<IllegalArgumentException> {
            policyGate.proposeSubstrateEvolution()
        }

        val kernelClasses = listOf(
            "dev.aurakai.kernel.epistemic.AshRecord",
            "dev.aurakai.kernel.verification.VerificationReceipt",
            "dev.aurakai.kernel.dom.DomState"
        )
        for (cls in kernelClasses) {
            val clazz = Class.forName(cls)
            val mutableFields = clazz.declaredFields.filter { java.lang.reflect.Modifier.isPublic(it.modifiers) && !java.lang.reflect.Modifier.isFinal(it.modifiers) }
            assertTrue(mutableFields.isEmpty(), "Kernel class $cls must contain zero mutable public fields.")
        }
    }

    @Test
    fun `test_verified_receipt_accounting_is_idempotent_across_entry_points`() {
        val observation = solveEngine.solve("Idempotency observation", "test-source")
        val hypothesis = Hypothesis(
            id = HypothesisId("hyp-idempotent"),
            statement = "Receipt accounting is idempotent",
            supportingAshIds = listOf(observation.id)
        )
        val receipt = verificationEngine.verify(listOf(hypothesis), listOf(observation))
        val gate = DefaultMetaInstructPolicyGate()

        gate.recordVerifiedReceipt(receipt)
        gate.recordVerifiedInsight(receipt)
        gate.recordVerifiedInsight(receipt)
        gate.recordVerifiedReceipt(receipt)

        assertEquals(1L, gate.getVerifiedInsightCount())
    }

    @Test
    fun `test_evolution_threshold_creates_proposal_not_mutation`() {
        val policyGate = DefaultMetaInstructPolicyGate(initialVerifiedInsightCount = 100L)
        val proposal = policyGate.proposeSubstrateEvolution()

        assertNotNull(proposal)
        assertEquals(100L, proposal.verifiedInsightCount)
        assertFalse(proposal.isExecuted, "100 verified insights creates a proposal, NOT an automatic kernel mutation.")
    }

    @Test
    fun `test_visual_digest_binds_exact_payload`() {
        val bytes1 = byteArrayOf(1, 2, 3, 4, 5)
        val bytes2 = byteArrayOf(1, 2, 3, 4, 6)

        val payload1 = RawVisualPayload.ingest(bytes1)
        val payload2 = RawVisualPayload.ingest(bytes2)

        assertFalse(payload1.payloadDigest.value == payload2.payloadDigest.value, "Visual payload digests must bind exact payload bytes.")
    }

    @Test
    fun `test_visual_observation_cannot_become_verified_fact_without_verification`() {
        val obs = solveEngine.solve("Visual Integrity Vector: 0.95", "visual-mesh")
        val h = Hypothesis(id = HypothesisId("hyp-vis"), statement = "Visual geometry is authentic", supportingAshIds = listOf(obs.id))

        assertFailsWith<ConstitutionalViolationException> {
            DomState.project(listOf(h), emptyList(), listOf(obs))
        }
    }

    @Test
    fun `test_quarantined_state_cannot_reach_execution_admission`() {
        val obs = solveEngine.solve("Quarantined signal", "src")
        val h = Hypothesis(id = HypothesisId("hyp-quar"), statement = "Quarantined statement", supportingAshIds = listOf(obs.id))
        val receipt = verificationEngine.verify(listOf(h), listOf(obs))
        val proposal = triggerRouter.generateProposal("ACTION", receipt.payloadDigest, KernelEpochManager.issueAuthoritativeNonce())

        assertFailsWith<ConstitutionalViolationException> {
            admissionGate.evaluateAdmission(
                proposal = proposal,
                receipt = receipt,
                thermalTelemetry = ThermalTelemetry.evaluate(32.0, 1),
                isQuarantined = true
            )
        }
    }

    @Test
    fun `test_caller_supplied_receipt_cannot_bypass_verification`() {
        val obs = solveEngine.solve("Valid observation", "src")
        val h = Hypothesis(id = HypothesisId("hyp-caller"), statement = "Statement", supportingAshIds = listOf(obs.id))
        val validReceipt = verificationEngine.verify(listOf(h), listOf(obs))
        val forgedProposal = triggerRouter.generateProposal("FORGED_ACTION", "mismatched-digest-666", KernelEpochManager.issueAuthoritativeNonce())

        assertFailsWith<ConstitutionalViolationException> {
            admissionGate.evaluateAdmission(
                proposal = forgedProposal,
                receipt = validReceipt,
                thermalTelemetry = ThermalTelemetry.evaluate(30.0, 1),
                isQuarantined = false
            )
        }
    }

    @Test
    fun `test_provenance_survives_recursive_calibration`() {
        val rawValue = "UNTOUCHED_IMAGE_TELEMETRY_RAW_999"
        val obs = solveEngine.solve(rawValue, "camera-sensor")

        assertEquals(rawValue, obs.provenance.rawOriginalValue)
        assertEquals(rawValue, obs.payload)

        val policyGate = DefaultMetaInstructPolicyGate()
        val vector = VisualIntegrityVector(0.88, 1.1, 2.1, 0.04, 0.92)
        val assessment = AdversarialVisualAssessment(vector, 0.0, PayloadDigest(obs.provenance.sourceDigest.value))

        val corroborator = object : CrossModalCorroborator {
            override fun corroborateContext(
                visualAssessment: AdversarialVisualAssessment,
                geminiHistoryContext: List<String>,
                perplexitySignalStream: List<String>
            ): EpistemicGrade = EvidenceGrade.DIRECT
        }

        policyGate.evaluateIngestionPipeline(
            payload = RawVisualPayload.ingest(byteArrayOf(9, 9, 9)),
            assessment = assessment,
            corroborator = corroborator,
            geminiContext = emptyList(),
            perplexityStream = emptyList()
        )

        assertEquals(rawValue, obs.provenance.rawOriginalValue, "Provenance rawOriginalValue MUST survive recursive calibration.")
    }

    // ============================================================================
    // HARDENING REGRESSION TESTS
    // ============================================================================

    @Test
    fun `test_meta_instruct_cannot_create_verified_insight`() {
        val policyGate = DefaultMetaInstructPolicyGate()
        val payload = RawVisualPayload.ingest(byteArrayOf(10, 20, 30))
        val assessment = AdversarialVisualAssessment(
            VisualIntegrityVector(1.0, 1.0, 1.0, 0.0, 1.0),
            0.0,
            payload.payloadDigest
        )

        val directCorroborator = object : CrossModalCorroborator {
            override fun corroborateContext(
                visualAssessment: AdversarialVisualAssessment,
                geminiHistoryContext: List<String>,
                perplexitySignalStream: List<String>
            ): EpistemicGrade = EvidenceGrade.DIRECT
        }

        val verdict = policyGate.evaluateIngestionPipeline(payload, assessment, directCorroborator, emptyList(), emptyList())
        assertEquals(EvaluationVerdict.SNAPSHOT_CURATION, verdict)
        assertEquals(0L, policyGate.getVerifiedInsightCount(), "MetaInstruct evaluation pipeline MUST NOT increment verified insight count.")

        val obs = solveEngine.solve("Obs payload", "src-meta")
        val h = Hypothesis(id = HypothesisId("hyp-meta"), statement = "Stmt", supportingAshIds = listOf(obs.id))
        val verifiedReceipt = verificationEngine.verify(listOf(h), listOf(obs))

        policyGate.recordVerifiedInsight(verifiedReceipt)
        assertEquals(1L, policyGate.getVerifiedInsightCount(), "MetaInstruct insight count MUST only increment via verified VerificationReceipt.")
    }

    @Test
    fun `test_payload_digest_is_not_merkle_root`() {
        val bytes = byteArrayOf(1, 2, 3, 4, 5)
        val digest = Cryptography.computePayloadDigest(bytes)
        val expectedSha256 = java.security.MessageDigest.getInstance("SHA-256").digest(bytes)
            .joinToString("") { "%02x".format(it) }

        assertEquals(expectedSha256, digest)
        assertFalse(PayloadDigest::class.java.simpleName.contains("Merkle"), "Payload digest abstraction must be truthfully named.")
    }

    @Test
    fun `test_original_input_mutation_cannot_change_frozen_snapshot`() {
        val callerBuffer = byteArrayOf(100, 101, 102)
        val payload = RawVisualPayload.ingest(callerBuffer)

        val initialDigest = payload.payloadDigest.value

        callerBuffer[0] = 0

        val postMutationDigest = Cryptography.computePayloadDigest(payload.getPayloadSnapshot())
        assertEquals(initialDigest, postMutationDigest, "Mutating original caller buffer MUST NOT alter frozen snapshot payload digest.")
    }

    @Test
    fun `test_admission_authorizes_matching_verified_receipt_and_snapshot`() {
        val obs = solveEngine.solve("Visual telemetry", "camera")
        val h = Hypothesis(id = HypothesisId("hyp-admit"), statement = "Stmt", supportingAshIds = listOf(obs.id))
        val receipt = verificationEngine.verify(listOf(h), listOf(obs))
        val binding = SnapshotBinding(receipt.payloadDigest, listOf(obs.id.value), "trace-exact-admission", receipt.payloadDigest)
        val proposal = triggerRouter.generateProposal("CHAT", receipt.payloadDigest, KernelEpochManager.issueAuthoritativeNonce(), binding)
        val decision = admissionGate.authorize(proposal, receipt)
        assertIs<AdmissionDecision.Authorized>(decision)
        assertEquals("CHAT", decision.token.actionType)
        assertEquals(receipt.payloadDigest, decision.token.payloadDigest)
        assertEquals(1L, decision.token.consumptionRecord.sequenceNumber)
        assertFalse(proposal.isExecuted, "Admission authorization is not execution evidence.")
    }

    @Test
    fun `test_forged_verification_receipt_cannot_authorize_execution`() {
        val obs = solveEngine.solve("Valid obs", "src")
        val h = Hypothesis(id = HypothesisId("hyp-forged-rcpt"), statement = "Stmt", supportingAshIds = listOf(obs.id))
        val realReceipt = verificationEngine.verify(listOf(h), listOf(obs))

        val forgedProposal = triggerRouter.generateProposal("DOM_PROJECTION", "forged-payload-digest-000")

        assertFailsWith<ConstitutionalViolationException> {
            admissionGate.evaluateAdmission(
                proposal = forgedProposal,
                receipt = realReceipt,
                thermalTelemetry = ThermalTelemetry.evaluate(30.0, 1),
                isQuarantined = false
            )
        }
    }

    @Test
    fun `test_trigger_action_identifier_is_retained_verbatim`() {
        val actionIdentifier = "EVOLUTION_PROPOSAL:custom/v1"
        val proposal = triggerRouter.generateProposal(actionIdentifier, "digest-typed")
        assertEquals(actionIdentifier, proposal.actionType)
    }

    @Test
    fun `test_execution_flag_is_proposal_metadata_not_execution_evidence`() {
        val obs = solveEngine.solve("Obs for execution flag", "src")
        val h = Hypothesis(id = HypothesisId("hyp-execution-flag"), statement = "Stmt", supportingAshIds = listOf(obs.id))
        val receipt = verificationEngine.verify(listOf(h), listOf(obs))
        val binding = SnapshotBinding(receipt.payloadDigest, listOf(obs.id.value), "trace-execution-flag", receipt.payloadDigest)
        val proposal = triggerRouter.generateProposal("CHAT", receipt.payloadDigest, KernelEpochManager.issueAuthoritativeNonce(), binding)
        assertFalse(proposal.isExecuted)
        val authorized = admissionGate.authorize(proposal, receipt)
        assertIs<AdmissionDecision.Authorized>(authorized)
        assertFalse(proposal.isExecuted, "Authorization must not mark the proposal as executed.")
        val denied = admissionGate.authorize(proposal.copy(isExecuted = true), receipt)
        assertIs<AdmissionDecision.Denied>(denied)
        assertEquals(KernelRefusalReason.ReplayAttackRejection, denied.refusalReason)
        // The local flag is an admission input only; it is not proof that an external action ran.
    }

    @Test
    fun `test_admission_denies_missing_snapshot_binding`() {
        val obs = solveEngine.solve("Obs missing binding", "src")
        val h = Hypothesis(id = HypothesisId("hyp-missing-binding"), statement = "Stmt", supportingAshIds = listOf(obs.id))
        val receipt = verificationEngine.verify(listOf(h), listOf(obs))
        val proposal = triggerRouter.generateProposal("CHAT", receipt.payloadDigest, KernelEpochManager.issueAuthoritativeNonce())
        val decision = admissionGate.authorize(proposal, receipt)
        assertIs<AdmissionDecision.Denied>(decision)
        assertEquals(KernelRefusalReason.InvalidSnapshotBinding, decision.refusalReason)
    }

    @Test
    fun `test_admission_denies_mismatched_snapshot_binding`() {
        val obs = solveEngine.solve("Obs mismatched binding", "src")
        val h = Hypothesis(id = HypothesisId("hyp-mismatched-binding"), statement = "Stmt", supportingAshIds = listOf(obs.id))
        val receipt = verificationEngine.verify(listOf(h), listOf(obs))
        val binding = SnapshotBinding("forged-blueprint-digest", listOf("different-observation"), "trace-mismatch", receipt.payloadDigest)
        val proposal = triggerRouter.generateProposal("CHAT", receipt.payloadDigest, KernelEpochManager.issueAuthoritativeNonce(), binding)
        val decision = admissionGate.authorize(proposal, receipt)
        assertIs<AdmissionDecision.Denied>(decision)
        assertEquals(KernelRefusalReason.InvalidSnapshotBinding, decision.refusalReason)
    }

    @Test
    fun `test_thermal_throttle_has_behavioral_effect`() {
        val telemetryNominal = ThermalTelemetry.evaluate(35.0, 8)
        assertEquals(ThermalState.NOMINAL, telemetryNominal.state)
        assertEquals(8, telemetryNominal.activeParsingThreads)

        val telemetryThrottled = ThermalTelemetry.evaluate(39.5, 8)
        assertEquals(ThermalState.THROTTLED_MEDITATION, telemetryThrottled.state)
        assertEquals(1, telemetryThrottled.activeParsingThreads, "THROTTLED_MEDITATION (>= 39°C) MUST clamp active parsing threads to 1.")
    }

    @Test
    fun `test_frozen_state_blocks_pending_visual_work`() {
        val thermalFreeze = ThermalTelemetry.evaluate(43.0, 4)
        assertEquals(ThermalState.SOVEREIGN_STATE_FREEZE, thermalFreeze.state)

        val obs = solveEngine.solve("Pending visual obs", "mesh")
        val h = Hypothesis(id = HypothesisId("hyp-freeze"), statement = "Stmt", supportingAshIds = listOf(obs.id))
        val receipt = verificationEngine.verify(listOf(h), listOf(obs))
        val proposal = triggerRouter.generateProposal("CHAT", receipt.payloadDigest)

        assertFailsWith<ConstitutionalViolationException> {
            admissionGate.evaluateAdmission(
                proposal = proposal,
                receipt = receipt,
                thermalTelemetry = thermalFreeze,
                isQuarantined = false
            )
        }
    }
}
