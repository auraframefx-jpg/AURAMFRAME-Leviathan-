package dev.aurakai.homunculus.authorization

import dev.aurakai.homunculus.contracts.*
import java.time.Instant

enum class PermissionSource { EXPLICIT_USER_GRANT, SYSTEM_POLICY, PLATFORM_PERMISSION, NONE }
data class ExecutionConstraints(val maxInvocations: Int = 1, val timeoutMillis: Long = 10_000, val requireOwnedHardwareVerification: Boolean = false) { init { require(maxInvocations > 0); require(timeoutMillis > 0) } }
/** Bounded grant only; never carries reusable user confirmation. */
data class AuthorizationContract(val capabilityId: String, val permittedPurpose: String, val allowedScopes: Set<String>, val maxDataClassification: DataClassification, val allowedDestination: String, val permissionSource: PermissionSource, val expiresAt: Instant?, val maxRiskTier: ActionRiskTier, val constraints: ExecutionConstraints = ExecutionConstraints(), val auditReference: String) {
    init { require(capabilityId.isNotBlank()); require(permittedPurpose.isNotBlank()); require(allowedScopes.none(String::isBlank)); require(allowedDestination.isNotBlank()); require(auditReference.isNotBlank()) }
}
sealed interface AdmissionDecision {
    data class Admitted(val contract: AuthorizationContract, val auditReference: String) : AdmissionDecision
    data class RequiresConfirmation(val requestId: String, val capabilityId: String, val riskTier: ActionRiskTier, val reason: String, val auditReference: String) : AdmissionDecision
    data class Denied(val capabilityId: String, val reason: String, val auditReference: String) : AdmissionDecision
}
fun interface ConfirmationVerifier { fun isConfirmed(requestId: String, contractAuditReference: String): Boolean }
class AdmissionEvaluator(private val confirmationVerifier: ConfirmationVerifier = ConfirmationVerifier { _, _ -> false }) {
    fun evaluate(descriptor: CapabilityDescriptor, request: CapabilityRequest, contract: AuthorizationContract?, now: Instant): AdmissionDecision {
        val audit = "adm:${request.requestId}:${now.toEpochMilli()}"
        if (descriptor.capabilityId != request.capabilityId) return denied(request, "Descriptor/request capability identity mismatch.", audit)
        if (descriptor.maturityState == MaturityState.HYPOTHESIZED || descriptor.maturityState == MaturityState.RETIRED) return denied(request, "Capability is not eligible at its current maturity.", audit)
        if (request.requestedRiskTier == ActionRiskTier.TIER_4_RESTRICTED || descriptor.defaultRiskTier == ActionRiskTier.TIER_4_RESTRICTED) return denied(request, "Tier 4 restricted actions are denied.", audit)
        if (contract == null || contract.permissionSource == PermissionSource.NONE) return denied(request, "No active authorization grant.", audit)
        if (contract.capabilityId != request.capabilityId) return denied(request, "Authorization capability identity mismatch.", audit)
        if (contract.permittedPurpose != request.statedPurpose) return denied(request, "Purpose does not match the grant.", audit)
        if (contract.expiresAt != null && !now.isBefore(contract.expiresAt)) return denied(request, "Authorization grant expired.", audit)
        if (contract.allowedDestination != request.targetDestination) return denied(request, "Destination does not match pinned grant.", audit)
        if (!contract.allowedScopes.containsAll(request.requestedScope)) return denied(request, "Requested scopes exceed granted scope.", audit)
        if (request.requestedRiskTier.level > contract.maxRiskTier.level) return denied(request, "Requested risk exceeds grant ceiling.", audit)
        if (request.requestedRiskTier.level < descriptor.defaultRiskTier.level) return denied(request, "Request understates declared capability risk.", audit)
        if (request.requestedRiskTier == ActionRiskTier.TIER_3_CONSEQUENTIAL && !confirmationVerifier.isConfirmed(request.requestId, contract.auditReference)) return AdmissionDecision.RequiresConfirmation(request.requestId, request.capabilityId, request.requestedRiskTier, "Tier 3 requires request-bound explicit confirmation.", audit)
        return AdmissionDecision.Admitted(contract, audit)
    }
    private fun denied(request: CapabilityRequest, reason: String, audit: String) = AdmissionDecision.Denied(request.capabilityId, reason, audit)
}
