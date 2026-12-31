package dev.aurakai.homunculus.router

import dev.aurakai.homunculus.authorization.AdmissionDecision
import dev.aurakai.homunculus.authorization.AdmissionEvaluator
import dev.aurakai.homunculus.authorization.AuthorizationContract
import dev.aurakai.homunculus.contracts.*
import dev.aurakai.homunculus.privacy.EgressDecision
import dev.aurakai.homunculus.privacy.EgressFilter
import dev.aurakai.homunculus.privacy.MinimizedContext
import java.time.Instant

data class FallbackTarget(val descriptor: CapabilityDescriptor, val contract: AuthorizationContract?, val requestedScopes: Set<String>, val targetDestination: String, val handler: (CapabilityDescriptor, CapabilityRequest, MinimizedContext) -> String)
sealed interface DispatchAttempt { data class Succeeded(val result: CapabilityResult) : DispatchAttempt; data class Blocked(val reason: String, val auditReference: String, val confirmationRequired: Boolean = false) : DispatchAttempt }

/** Fallback is a second capability request, never an escape hatch. */
class LocalFallbackCoordinator(private val admissionEvaluator: AdmissionEvaluator, private val egressFilter: EgressFilter, private val primaryExecutor: ((CapabilityDescriptor, CapabilityRequest, MinimizedContext) -> String)? = null) {
    fun dispatch(primaryDescriptor: CapabilityDescriptor, primaryRequest: CapabilityRequest, primaryContract: AuthorizationContract?, context: MinimizedContext, fallback: FallbackTarget? = null, now: Instant): CapabilityResult {
        val primary = attempt(primaryDescriptor, primaryRequest, primaryContract, context, primaryExecutor, now)
        if (primary is DispatchAttempt.Succeeded) return primary.result
        primary as DispatchAttempt.Blocked
        if (fallback == null) return denied(primaryRequest, primaryDescriptor, primary.reason, primary.auditReference, now)
        if (fallback.descriptor.locality != ExecutionLocality.LOCAL_ON_DEVICE) return denied(primaryRequest, primaryDescriptor, "${primary.reason} Fallback rejected: it must be on-device.", primary.auditReference, now, fallbackCapability = fallback.descriptor.capabilityId, fallbackReason = "Fallback locality is not LOCAL_ON_DEVICE.")
        val fallbackRequest = CapabilityRequest(requestId = "${primaryRequest.requestId}:fallback", capabilityId = fallback.descriptor.capabilityId, statedPurpose = fallback.descriptor.purpose, requestedScope = fallback.requestedScopes, requestedRiskTier = fallback.descriptor.defaultRiskTier, targetDestination = fallback.targetDestination, createdAt = now)
        val secondary = attempt(fallback.descriptor, fallbackRequest, fallback.contract, context, fallback.handler, now)
        if (secondary is DispatchAttempt.Succeeded) {
            val p = secondary.result.provenance.copy(fallbackTriggered = true, primaryAttemptAuditRef = primary.auditReference, primaryBlockReason = primary.reason)
            return secondary.result.copy(output = "Local fallback used because primary was blocked: ${primary.reason}. ${secondary.result.output}", provenance = p)
        }
        secondary as DispatchAttempt.Blocked
        return denied(primaryRequest, fallback.descriptor, "Primary blocked (${primary.reason}); local fallback blocked (${secondary.reason}).", secondary.auditReference, now, fallbackCapability = fallback.descriptor.capabilityId, fallbackReason = secondary.reason, primaryAudit = primary.auditReference, primaryReason = primary.reason)
    }
    private fun attempt(descriptor: CapabilityDescriptor, request: CapabilityRequest, contract: AuthorizationContract?, context: MinimizedContext, executor: ((CapabilityDescriptor, CapabilityRequest, MinimizedContext) -> String)?, now: Instant): DispatchAttempt {
        when (val admission = admissionEvaluator.evaluate(descriptor, request, contract, now)) {
            is AdmissionDecision.Denied -> return DispatchAttempt.Blocked(admission.reason, admission.auditReference)
            is AdmissionDecision.RequiresConfirmation -> return DispatchAttempt.Blocked(admission.reason, admission.auditReference, true)
            is AdmissionDecision.Admitted -> {
                if (context.classification.rank > descriptor.maxPermittedClassification.rank || context.classification.rank > admission.contract.maxDataClassification.rank) return DispatchAttempt.Blocked("Context exceeds capability or grant classification ceiling.", admission.auditReference)
                var egressRef: String? = null
                var dispatchContext = context
                var dispatchRequest = request
                if (descriptor.locality == ExecutionLocality.EXTERNAL_NETWORK) when (val egress = egressFilter.review(descriptor.locality, descriptor.maxPermittedClassification, admission.contract, context, now)) {
                    is EgressDecision.Blocked -> return DispatchAttempt.Blocked(egress.reason, egress.auditReference)
                    is EgressDecision.Cleared -> {
                        val cleared = egress.payload
                        egressRef = cleared.egressAuditReference
                        // The executor receives only the reviewed payload, never the pre-review context.
                        dispatchContext = context.copy(
                            sanitizedGoal = cleared.sanitizedGoal,
                            sanitizedSnippet = cleared.sanitizedSnippet,
                            classification = cleared.classificationSent
                        )
                        dispatchRequest = request.copy(targetDestination = cleared.destination)
                    }
                }
                val output = executor?.invoke(descriptor, dispatchRequest, dispatchContext) ?: "Capability admitted; execution handler not configured."
                return DispatchAttempt.Succeeded(CapabilityResult(succeeded = executor != null, output = output, provenance = CapabilityProvenance(receiptId = "rcpt:${request.requestId}:${now.toEpochMilli()}", requestId = request.requestId, capabilityId = descriptor.capabilityId, authorizationAuditRef = admission.auditReference, egressAuditRef = egressRef, localityExecuted = descriptor.locality, occurredAt = now)))
            }
        }
    }
    private fun denied(request: CapabilityRequest, descriptor: CapabilityDescriptor, reason: String, audit: String, now: Instant, fallbackCapability: String? = null, fallbackReason: String? = null, primaryAudit: String? = null, primaryReason: String? = null) = CapabilityResult(succeeded = false, output = "Blocked: $reason", provenance = CapabilityProvenance(receiptId = "rcpt:denied:${request.requestId}:${now.toEpochMilli()}", requestId = request.requestId, capabilityId = descriptor.capabilityId, authorizationAuditRef = audit, egressAuditRef = null, localityExecuted = descriptor.locality, occurredAt = now, fallbackTriggered = false, fallbackAttempted = fallbackCapability != null, primaryAttemptAuditRef = primaryAudit, primaryBlockReason = primaryReason, fallbackBlockReason = fallbackReason))
}
