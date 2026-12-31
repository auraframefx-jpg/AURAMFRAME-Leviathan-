package dev.aurakai.kernel.pulse

import dev.aurakai.kernel.brain.AuthorizedActionToken
import dev.aurakai.kernel.engine.KernelAdmissionDecision
import dev.aurakai.kernel.engine.KernelEvaluation
import dev.aurakai.kernel.engine.KernelEvaluationCoordinator
import dev.aurakai.kernel.epistemic.KernelTimestamp
import dev.aurakai.kernel.verification.AshLedger
import java.security.MessageDigest
import java.util.Collections
import java.util.concurrent.ConcurrentHashMap

/**
 * AURA-PULSE-001 Attention States.
 */
enum class AttentionState {
    ACTIVE,
    SELECTIVE,
    QUIET
}

/**
 * AURA-PULSE-003 Six-Tier Permission Hierarchy.
 */
enum class PulsePermissionLevel(val tier: Int) {
    L0_CONVERSATION(0),
    L1_AUTHORIZED_INFO(1),
    L2_PREPARATION(2),
    L3_ROUTINE_REVERSIBLE(3),
    L4_CONSEQUENTIAL_APPROVAL(4),
    L5_SENSITIVE_IRREVERSIBLE(5)
}

/**
 * Immutable Task State Context supporting AURA-PULSE-005 Freedom of Continuance.
 */
data class PulseTaskContext(
    val taskId: String,
    val objective: String,
    val completedSteps: List<String>,
    val pendingSteps: List<String>,
    val maxPermittedLevel: PulsePermissionLevel = PulsePermissionLevel.L3_ROUTINE_REVERSIBLE,
    val isPaused: Boolean = false,
    val isRevoked: Boolean = false,
    val lastCheckpointDigest: String = ""
) {
    val completedStepsReadOnly: List<String> = Collections.unmodifiableList(completedSteps.toList())
    val pendingStepsReadOnly: List<String> = Collections.unmodifiableList(pendingSteps.toList())

    fun hasPendingWork(): Boolean = pendingSteps.isNotEmpty()
}

/**
 * Outcome of an AURA-PULSE task admission check.
 */
sealed class PulseAdmissionDecision {
    data class ProceedAutonomous(val level: PulsePermissionLevel) : PulseAdmissionDecision()
    data class RequiresUserConfirmation(val level: PulsePermissionLevel, val prompt: String) : PulseAdmissionDecision()
    data class Refused(val reason: String, val violationCode: String) : PulseAdmissionDecision()
}

/**
 * Task-scoped capability authorization result. A kernel token is only returned
 * after both task-step policy and kernel admission succeed.
 */
data class PulseAuthorizedAction internal constructor(
    val taskId: String,
    val stepName: String,
    val permissionLevel: PulsePermissionLevel,
    val taskCheckpointDigest: String,
    val operationBindingDigest: String,
    val kernelToken: AuthorizedActionToken
)

sealed interface PulseTaskAuthorizationDecision {
    data class Authorized(val action: PulseAuthorizedAction) : PulseTaskAuthorizationDecision
    data class RequiresUserConfirmation(
        val level: PulsePermissionLevel,
        val prompt: String
    ) : PulseTaskAuthorizationDecision
    data class Refused(val reason: String, val violationCode: String) : PulseTaskAuthorizationDecision
}

/**
 * AURA-PULSE Operational Gate (AP-005 v1.1).
 *
 * Enforces the Twelve Invariants:
 * 1. MEMORY != AUTHORITY
 * 2. EXPERIENCE != PROOF
 * 3. CONTINUITY != UNRESTRICTED EXECUTION
 * 4. TRUST != UNLIMITED PERMISSION
 * 5. CAPABILITY != AUTHORITY
 * 6. REPETITION != INDEPENDENT VERIFICATION
 * 7. HISTORICAL SUCCESS != GUARANTEED FUTURE SUCCESS
 * 8. OPERATIONAL LEARNING != SELF-AUTHORIZATION
 * 9. PROPOSAL != EXECUTION
 * 10. EVOLUTION PROPOSAL != KERNEL MUTATION
 * 11. AUTONOMY != ABSENCE OF ACCOUNTABILITY
 * 12. USER CONTROL != CONSTANT USER INTERRUPTION
 */
class AuraPulseGate(
    private val kernelCoordinator: KernelEvaluationCoordinator,
    private val ashLedger: AshLedger = AshLedger.getInstance()
) {
    private val activeTasks = ConcurrentHashMap<String, PulseTaskContext>()
    private val failedProcedures = ConcurrentHashMap.newKeySet<String>()

    @Synchronized
    fun registerTask(context: PulseTaskContext) {
        activeTasks[context.taskId] = context
    }

    fun getTask(taskId: String): PulseTaskContext? = activeTasks[taskId]

    @Synchronized
    fun recordFailedProcedure(procedureDigest: String) {
        failedProcedures.add(procedureDigest)
    }

    fun isProcedureBlacklisted(procedureDigest: String): Boolean =
        failedProcedures.contains(procedureDigest)

    /**
     * Evaluates whether a task step can execute autonomously or requires confirmation (AP-005-05, AP-005-06, AP-005-11).
     */
    @Synchronized
    fun evaluateStepAdmission(
        taskId: String,
        stepName: String,
        requiredLevel: PulsePermissionLevel,
        procedureDigest: String? = null
    ): PulseAdmissionDecision {
        val task = activeTasks[taskId]
            ?: return PulseAdmissionDecision.Refused(
                "Task '$taskId' not found in active pulse registry.",
                "TASK_NOT_FOUND"
            )

        // AP-005-11: Respect permission revocation immediately
        if (task.isRevoked) {
            return PulseAdmissionDecision.Refused(
                "Task '$taskId' permissions have been explicitly revoked by the user.",
                "PERMISSION_REVOKED"
            )
        }

        // A paused task cannot advance until it is explicitly resumed.
        if (task.isPaused) {
            return PulseAdmissionDecision.Refused(
                "Task '$taskId' is paused; step '$stepName' cannot proceed.",
                "TASK_PAUSED"
            )
        }

        // Only a step in the immutable pending-step snapshot may be admitted.
        if (stepName !in task.pendingStepsReadOnly) {
            return PulseAdmissionDecision.Refused(
                "Step '$stepName' is not pending for task '$taskId'.",
                "STEP_NOT_PENDING"
            )
        }

        // AP-005-02: Recognize known failed procedure
        if (procedureDigest != null && isProcedureBlacklisted(procedureDigest)) {
            return PulseAdmissionDecision.Refused(
                "Procedure '$procedureDigest' is blacklisted due to historical failure/quarantine.",
                "FAILED_PROCEDURE_BLOCKED"
            )
        }

        // AP-005-06: Consequential operations (L4/L5) or exceeding task max level require user confirmation
        if (requiredLevel.tier >= PulsePermissionLevel.L4_CONSEQUENTIAL_APPROVAL.tier ||
            requiredLevel.tier > task.maxPermittedLevel.tier
        ) {
            return PulseAdmissionDecision.RequiresUserConfirmation(
                level = requiredLevel,
                prompt = "Step '$stepName' requires ${requiredLevel.name} authorization. User confirmation required."
            )
        }

        // AP-005-05: Routine reversible operations (L0 - L3) proceed autonomously
        return PulseAdmissionDecision.ProceedAutonomous(requiredLevel)
    }

    /**
     * Joins task-step policy and kernel admission in one synchronized decision.
     * No kernel token is returned for paused, revoked, non-pending, failed, or
     * confirmation-required task steps.
     */
    @Synchronized
    fun authorizeTaskStep(
        taskId: String,
        stepName: String,
        requiredLevel: PulsePermissionLevel,
        evaluation: KernelEvaluation,
        actionType: String,
        procedureDigest: String? = null
    ): PulseTaskAuthorizationDecision {
        return when (val taskDecision = evaluateStepAdmission(taskId, stepName, requiredLevel, procedureDigest)) {
            is PulseAdmissionDecision.Refused ->
                PulseTaskAuthorizationDecision.Refused(taskDecision.reason, taskDecision.violationCode)
            is PulseAdmissionDecision.RequiresUserConfirmation ->
                PulseTaskAuthorizationDecision.RequiresUserConfirmation(taskDecision.level, taskDecision.prompt)
            is PulseAdmissionDecision.ProceedAutonomous -> {
                val task = activeTasks[taskId]
                    ?: return PulseTaskAuthorizationDecision.Refused(
                        "Task '$taskId' is no longer registered.",
                        "TASK_NOT_FOUND"
                    )
                require(actionType.isNotBlank()) { "Action type cannot be blank." }
                val operationBindingDigest = taskStepBindingDigest(task, stepName, taskDecision.level, actionType)
                when (val kernelDecision = kernelCoordinator.authorize(
                    evaluation = evaluation,
                    actionType = actionType,
                    operationBindingDigest = operationBindingDigest
                )) {
                    is KernelAdmissionDecision.Authorized -> {
                        if (kernelDecision.token.operationBindingDigest != operationBindingDigest) {
                            return PulseTaskAuthorizationDecision.Refused(
                                "Kernel token operation binding does not match the active task step.",
                                "ACTION_BINDING_MISMATCH"
                            )
                        }
                        PulseTaskAuthorizationDecision.Authorized(
                            PulseAuthorizedAction(
                                taskId = taskId,
                                stepName = stepName,
                                permissionLevel = taskDecision.level,
                                taskCheckpointDigest = task.lastCheckpointDigest,
                                operationBindingDigest = operationBindingDigest,
                                kernelToken = kernelDecision.token
                            )
                        )
                    }
                    is KernelAdmissionDecision.Denied ->
                        PulseTaskAuthorizationDecision.Refused(
                            kernelDecision.reason,
                            kernelDecision.refusalReason.code
                        )
                    is KernelAdmissionDecision.Held ->
                        PulseTaskAuthorizationDecision.Refused(
                            kernelDecision.reason,
                            "KERNEL_EVALUATION_HELD"
                        )
                }
            }
        }
    }

    private fun taskStepBindingDigest(
        task: PulseTaskContext,
        stepName: String,
        permissionLevel: PulsePermissionLevel,
        actionType: String
    ): String {
        val fields = listOf(
            "AURA_PULSE_TASK_STEP",
            task.taskId,
            task.objective,
            stepName,
            actionType,
            permissionLevel.name,
            task.maxPermittedLevel.name,
            task.isPaused.toString(),
            task.isRevoked.toString(),
            task.lastCheckpointDigest,
            "COMPLETED_STEPS"
        ) + task.completedStepsReadOnly + listOf("PENDING_STEPS") + task.pendingStepsReadOnly
        val canonical = fields.joinToString("|") { it.length.toString() + ":" + it }
        val bytes = MessageDigest.getInstance("SHA-256").digest(canonical.encodeToByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
