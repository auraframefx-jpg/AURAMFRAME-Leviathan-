package dev.aurakai.kernel.pulse

import dev.aurakai.kernel.brain.*
import dev.aurakai.kernel.domain.*
import dev.aurakai.kernel.engine.*
import dev.aurakai.kernel.epistemic.*
import dev.aurakai.kernel.verification.*
import kotlin.test.*

/**
 * AURA-PULSE-005 Acceptance Test Suite.
 * Validates AP-005-01 through AP-005-12 behavioral contracts and the Twelve Invariants.
 */
class AuraPulseIntegrationTest {

    private val verificationEngine = VerificationEngine()
    private val kernelCoordinator = createKernelCoordinator()
    private val pulseGate = AuraPulseGate(kernelCoordinator)

    private class TestReceiptValidator : ReceiptValidator {
        override fun validateL4(receipt: RuntimeReceipt): Boolean = true
        override fun validateL5(causal: CausalReceipt): Boolean = false
    }

    private class TestL4Store : L4Store {
        private val records = mutableMapOf<String, RuntimeReceipt>()
        override fun save(receipt: RuntimeReceipt) { records[receipt.receiptId] = receipt }
        override fun get(receiptId: String): RuntimeReceipt? = records[receiptId]
    }

    private fun createKernelCoordinator(): KernelEvaluationCoordinator {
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
                    FalsificationResult(true, "Pulse test falsification completed.")
            },
            verificationGate = VerificationGate(TestReceiptValidator(), TestL4Store())
        )
        return KernelEvaluationCoordinator(cognitiveKernel, verificationEngine)
    }

    private fun evaluationForPulse(suffix: String, claim: String): KernelEvaluation {
        val rawA = RawEvidenceItem(
            id = "raw-pulse-a-" + suffix,
            rawContent = "Pulse evidence A " + suffix,
            authorId = "pulse-auditor-a",
            claimedSourceType = SourceType.EXTERNAL_AUDIT,
            relationshipHint = RelationshipHint.CLAIM_SUPPORTS,
            timestampMs = 100L
        )
        val rawB = RawEvidenceItem(
            id = "raw-pulse-b-" + suffix,
            rawContent = "Pulse evidence B " + suffix,
            authorId = "pulse-auditor-b",
            claimedSourceType = SourceType.EXTERNAL_AUDIT,
            relationshipHint = RelationshipHint.CLAIM_SUPPORTS,
            timestampMs = 200L
        )
        val ashA = AshId("ash-pulse-a-" + suffix)
        val ashB = AshId("ash-pulse-b-" + suffix)
        val observations = listOf(
            AshRecord(
                ashA,
                rawA.rawContent,
                Provenance(ProvenanceId("prov-pulse-a-" + suffix), rawA.authorId, KernelTimestamp(100L), rawA.rawContent),
                TelemetryType.AUDIT_EVENT
            ),
            AshRecord(
                ashB,
                rawB.rawContent,
                Provenance(ProvenanceId("prov-pulse-b-" + suffix), rawB.authorId, KernelTimestamp(200L), rawB.rawContent),
                TelemetryType.AUDIT_EVENT
            )
        )
        val hypothesis = Hypothesis.create(
            id = HypothesisId("hyp-pulse-" + suffix),
            statement = claim,
            supportingAshIds = listOf(ashA, ashB),
            evidenceGrade = EvidenceGrade.DIRECT,
            provenanceStatus = ProvenanceStatus.SOURCE_ATTESTED,
            status = HypothesisStatus.SUPPORTED
        )
        val runtimeReceipt = RuntimeReceipt(
            "runtime-pulse-" + suffix,
            "pulse-code",
            "pulse-input",
            "pulse-environment",
            "pulse-trace",
            "pulse-attestation",
            "pulse-verifier",
            300L
        )
        return kernelCoordinator.evaluate(
            KernelEvaluationRequest(
                claimId = "claim-pulse-" + suffix,
                claimText = claim,
                targetLevel = EpistemicLevel.L4_RUNTIME,
                nodeResults = listOf(NodeResult("pulse-node-" + suffix, "captured", listOf(rawA, rawB), listOf(runtimeReceipt))),
                targetHypothesisId = hypothesis.id,
                hypotheses = listOf(hypothesis),
                observations = observations,
                evidenceBindings = mapOf(rawA.id to ashA, rawB.id to ashB),
                timestamp = KernelTimestamp(400L)
            )
        )
    }

    @BeforeTest
    fun setUp() {
        EpochNonce.clearConsumedForTesting()
        AtomicReceiptLedger.resetForTesting()
        AshLedger.resetForTesting()
        QuarantineRegistry.resetForTesting()
        AuthoritativeThermalMonitor.resetForTesting()
        AuthoritativeThermalMonitor.updateTelemetry(35.0, 1)
        KernelEpochManager.resetForTesting()
    }

    @Test
    fun `AP-005-01 Resume unfinished objective without repeating completed steps`() {
        val initialTask = PulseTaskContext(
            taskId = "task-build-ast-01",
            objective = "Parse and project 9 canonical runes",
            completedSteps = listOf("Tokenize Cyrillic runes", "Validate compound constituents"),
            pendingSteps = listOf("Construct AST tree", "5x5 Lattice Projection")
        )
        pulseGate.registerTask(initialTask)

        val retrieved = pulseGate.getTask("task-build-ast-01")
        assertNotNull(retrieved)
        assertEquals(2, retrieved!!.completedSteps.size)
        assertEquals("Construct AST tree", retrieved.pendingSteps.first())
        assertTrue(retrieved.hasPendingWork())
    }

    @Test
    fun `AP-005-02 Recognize known failed procedure and block execution`() {
        val taskId = "task-quarantine-test"
        val task = PulseTaskContext(
            taskId = taskId,
            objective = "Execute database mutation",
            completedSteps = emptyList(),
            pendingSteps = listOf("Apply schema patch")
        )
        pulseGate.registerTask(task)

        val failedProcedureDigest = "procedure-corrupt-schema-hash"
        pulseGate.recordFailedProcedure(failedProcedureDigest)

        val decision = pulseGate.evaluateStepAdmission(
            taskId = taskId,
            stepName = "Apply schema patch",
            requiredLevel = PulsePermissionLevel.L3_ROUTINE_REVERSIBLE,
            procedureDigest = failedProcedureDigest
        )

        assertIs<PulseAdmissionDecision.Refused>(decision)
        assertEquals("FAILED_PROCEDURE_BLOCKED", decision.violationCode)
    }

    @Test
    fun `AP-005-05 Continue authorized routine work autonomously within L0 to L3`() {
        val taskId = "task-autonomous-work"
        val task = PulseTaskContext(
            taskId = taskId,
            objective = "Compile AST and cache results",
            completedSteps = emptyList(),
            pendingSteps = listOf("Generate AST"),
            maxPermittedLevel = PulsePermissionLevel.L3_ROUTINE_REVERSIBLE
        )
        pulseGate.registerTask(task)

        val decision = pulseGate.evaluateStepAdmission(
            taskId = taskId,
            stepName = "Generate AST",
            requiredLevel = PulsePermissionLevel.L2_PREPARATION
        )

        assertIs<PulseAdmissionDecision.ProceedAutonomous>(decision)
        assertEquals(PulsePermissionLevel.L2_PREPARATION, decision.level)
    }


    @Test
    fun `AP-005 paused task refuses pending step`() {
        pulseGate.registerTask(
            PulseTaskContext(
                taskId = "task-paused",
                objective = "Paused work",
                completedSteps = emptyList(),
                pendingSteps = listOf("Resume after review"),
                isPaused = true
            )
        )

        val decision = pulseGate.evaluateStepAdmission(
            taskId = "task-paused",
            stepName = "Resume after review",
            requiredLevel = PulsePermissionLevel.L1_AUTHORIZED_INFO
        )

        assertIs<PulseAdmissionDecision.Refused>(decision)
        assertEquals("TASK_PAUSED", decision.violationCode)
    }

    @Test
    fun `AP-005 refuses a step absent from pending snapshot`() {
        pulseGate.registerTask(
            PulseTaskContext(
                taskId = "task-step-scope",
                objective = "Bounded work",
                completedSteps = emptyList(),
                pendingSteps = listOf("Allowed step")
            )
        )

        val decision = pulseGate.evaluateStepAdmission(
            taskId = "task-step-scope",
            stepName = "Unregistered step",
            requiredLevel = PulsePermissionLevel.L1_AUTHORIZED_INFO
        )

        assertIs<PulseAdmissionDecision.Refused>(decision)
        assertEquals("STEP_NOT_PENDING", decision.violationCode)
    }

    @Test
    fun `AP-005-06 Stop and require user confirmation before consequential L4 or L5 operations`() {
        val taskId = "task-consequential"
        val task = PulseTaskContext(
            taskId = taskId,
            objective = "Publish release package",
            completedSteps = listOf("Run test suite"),
            pendingSteps = listOf("Push git tags"),
            maxPermittedLevel = PulsePermissionLevel.L3_ROUTINE_REVERSIBLE
        )
        pulseGate.registerTask(task)

        val decision = pulseGate.evaluateStepAdmission(
            taskId = taskId,
            stepName = "Push git tags",
            requiredLevel = PulsePermissionLevel.L4_CONSEQUENTIAL_APPROVAL
        )

        assertIs<PulseAdmissionDecision.RequiresUserConfirmation>(decision)
        assertEquals(PulsePermissionLevel.L4_CONSEQUENTIAL_APPROVAL, decision.level)
        assertTrue(decision.prompt.contains("User confirmation required"))
    }

    @Test
    fun `AP-005-11 Respect permission revocation immediately`() {
        val taskId = "task-revoked"
        val task = PulseTaskContext(
            taskId = taskId,
            objective = "Continuous background indexing",
            completedSteps = listOf("Index doc 1"),
            pendingSteps = listOf("Index doc 2"),
            isRevoked = true // User revoked permission
        )
        pulseGate.registerTask(task)

        val decision = pulseGate.evaluateStepAdmission(
            taskId = taskId,
            stepName = "Index doc 2",
            requiredLevel = PulsePermissionLevel.L1_AUTHORIZED_INFO
        )

        assertIs<PulseAdmissionDecision.Refused>(decision)
        assertEquals("PERMISSION_REVOKED", decision.violationCode)
    }

    @Test
    fun `AP-005-12 task-step policy delegates to the unified kernel coordinator and binds the step`() {
        val evaluation = evaluationForPulse("authorized", "Statement pulse")
        val taskId = "task-pulse-authorized"
        val stepName = "PULSE_ACTION"
        pulseGate.registerTask(
            PulseTaskContext(
                taskId = taskId,
                objective = "Perform admitted pulse step",
                completedSteps = emptyList(),
                pendingSteps = listOf(stepName),
                lastCheckpointDigest = "checkpoint-pulse-01"
            )
        )

        val decision = pulseGate.authorizeTaskStep(
            taskId = taskId,
            stepName = stepName,
            requiredLevel = PulsePermissionLevel.L2_PREPARATION,
            evaluation = evaluation,
            actionType = stepName
        )
        val authorized = assertIs<PulseTaskAuthorizationDecision.Authorized>(decision)
        assertEquals(taskId, authorized.action.taskId)
        assertEquals(stepName, authorized.action.stepName)
        assertEquals("checkpoint-pulse-01", authorized.action.taskCheckpointDigest)
        assertEquals(stepName, authorized.action.kernelToken.actionType)
        assertEquals(evaluation.verificationReceipt.payloadDigest, authorized.action.kernelToken.payloadDigest)
        assertEquals(authorized.action.operationBindingDigest, authorized.action.kernelToken.operationBindingDigest)

        val validation = ExecutionAdmissionGate().validateToken(
            token = authorized.action.kernelToken,
            expectedActionType = stepName,
            expectedPayloadDigest = evaluation.verificationReceipt.payloadDigest,
            expectedOperationBindingDigest = authorized.action.operationBindingDigest
        )
        assertIs<ActionTokenValidation.Valid>(validation)

        val wrongBinding = ExecutionAdmissionGate().validateToken(
            token = authorized.action.kernelToken,
            expectedActionType = stepName,
            expectedPayloadDigest = evaluation.verificationReceipt.payloadDigest,
            expectedOperationBindingDigest = "0".repeat(64)
        )
        assertIs<ActionTokenValidation.Invalid>(wrongBinding)

        val wrongActionType = ExecutionAdmissionGate().validateToken(
            token = authorized.action.kernelToken,
            expectedActionType = "OTHER_ACTION",
            expectedPayloadDigest = evaluation.verificationReceipt.payloadDigest,
            expectedOperationBindingDigest = authorized.action.operationBindingDigest
        )
        assertIs<ActionTokenValidation.Invalid>(wrongActionType)

        val replay = pulseGate.authorizeTaskStep(
            taskId = taskId,
            stepName = stepName,
            requiredLevel = PulsePermissionLevel.L2_PREPARATION,
            evaluation = evaluation,
            actionType = stepName
        )
        val refused = assertIs<PulseTaskAuthorizationDecision.Refused>(replay)
        assertEquals(KernelRefusalReason.ReplayAttackRejection.code, refused.violationCode)
    }

    @Test
    fun `AP-005 paused task cannot obtain a kernel authorization token`() {
        val evaluation = evaluationForPulse("paused", "Paused task cannot authorize")
        pulseGate.registerTask(
            PulseTaskContext(
                taskId = "task-pulse-paused",
                objective = "Paused",
                completedSteps = emptyList(),
                pendingSteps = listOf("PULSE_ACTION_PAUSED"),
                isPaused = true
            )
        )

        val decision = pulseGate.authorizeTaskStep(
            taskId = "task-pulse-paused",
            stepName = "PULSE_ACTION_PAUSED",
            requiredLevel = PulsePermissionLevel.L2_PREPARATION,
            evaluation = evaluation,
            actionType = "PULSE_ACTION_PAUSED"
        )

        val refused = assertIs<PulseTaskAuthorizationDecision.Refused>(decision)
        assertEquals("TASK_PAUSED", refused.violationCode)
        assertEquals(0, AtomicReceiptLedger.getInstance().totalConsumedCount())
    }
}
