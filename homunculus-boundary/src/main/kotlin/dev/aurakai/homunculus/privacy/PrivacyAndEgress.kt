package dev.aurakai.homunculus.privacy

import dev.aurakai.homunculus.authorization.AuthorizationContract
import dev.aurakai.homunculus.contracts.DataClassification
import dev.aurakai.homunculus.contracts.ExecutionLocality
import java.time.Instant

data class RawObservation(val observationId: String, val sourcePackage: String?, val rawNodeTexts: List<String>, val containsSensitiveFields: Boolean, val capturedAt: Instant) { init { require(observationId.isNotBlank()) } }
/** Must be minimized/redacted locally before construction; this contract does not perform redaction. */
data class MinimizedContext(val sourceObservationId: String, val sanitizedGoal: String, val sanitizedSnippet: String?, val classification: DataClassification, val redactionsApplied: Int) { init { require(sourceObservationId.isNotBlank()); require(sanitizedGoal.isNotBlank()); require(redactionsApplied >= 0) } }
data class AuthorizedDispatchPayload(val destination: String, val classificationSent: DataClassification, val sanitizedGoal: String, val sanitizedSnippet: String?, val egressAuditReference: String)
sealed interface EgressDecision { data class Cleared(val payload: AuthorizedDispatchPayload) : EgressDecision; data class Blocked(val reason: String, val auditReference: String) : EgressDecision }
class EgressFilter {
    fun review(locality: ExecutionLocality, descriptorMaxClassification: DataClassification, contract: AuthorizationContract, context: MinimizedContext, now: Instant): EgressDecision {
        val audit = "egr:${context.sourceObservationId}:${now.toEpochMilli()}"
        if (locality != ExecutionLocality.EXTERNAL_NETWORK) return EgressDecision.Blocked("Egress review requested for non-external locality.", audit)
        if (context.classification == DataClassification.RAW_SCREEN_SENSITIVE) return EgressDecision.Blocked("Raw sensitive screen data is local-only.", audit)
        if (context.classification.rank > descriptorMaxClassification.rank) return EgressDecision.Blocked("Context exceeds capability classification ceiling.", audit)
        if (context.classification.rank > contract.maxDataClassification.rank) return EgressDecision.Blocked("Context exceeds authorization classification ceiling.", audit)
        val snippet = if (contract.maxDataClassification == DataClassification.PUBLIC_GENERIC) null else context.sanitizedSnippet
        return EgressDecision.Cleared(AuthorizedDispatchPayload(contract.allowedDestination, context.classification, context.sanitizedGoal, snippet, audit))
    }
}
