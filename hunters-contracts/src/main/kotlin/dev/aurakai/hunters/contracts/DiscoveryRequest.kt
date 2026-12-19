package dev.aurakai.hunters.contracts

import java.time.Instant
import java.util.Collections
import java.util.LinkedHashSet

/**
 * A request envelope containing references and field codes only.
 *
 * Raw names, addresses, phone numbers, emails, credentials, and provider payloads
 * do not belong in this contract.
 */
enum class RequestAdmissionState {
    PENDING,
    APPROVED_FOR_PURPOSE,
    REJECTED,
    EXPIRED
}

class DiscoveryRequest(
    requestId: String,
    purposeCode: String,
    subjectScopeRef: String,
    authorizationBasisRef: String,
    retentionPolicyRef: String,
    permittedProviders: Set<ProviderId>,
    requestedFieldCodes: Set<DiscoveryFieldCode>,
    val requestedItemCount: Int = 1,
    val admissionState: RequestAdmissionState = RequestAdmissionState.PENDING,
    admissionReviewRef: String? = null,
    val createdAt: Instant,
    val expiresAt: Instant
) {
    val requestId: String = requireNonBlank(requestId, "requestId")
    val purposeCode: String = requireNonBlank(purposeCode, "purposeCode")
    val subjectScopeRef: String = requireNonBlank(subjectScopeRef, "subjectScopeRef")
    val authorizationBasisRef: String =
        requireNonBlank(authorizationBasisRef, "authorizationBasisRef")
    val retentionPolicyRef: String = requireNonBlank(retentionPolicyRef, "retentionPolicyRef")
    val permittedProviders: Set<ProviderId> =
        immutableSet(permittedProviders)
    val requestedFieldCodes: Set<DiscoveryFieldCode> =
        immutableSet(requestedFieldCodes)
    val admissionReviewRef: String? =
        admissionReviewRef?.let { requireNonBlank(it, "admissionReviewRef") }

    init {
        require(requestedItemCount > 0) { "requestedItemCount must be positive" }
        if (admissionState == RequestAdmissionState.APPROVED_FOR_PURPOSE) {
            requireNonBlank(this.admissionReviewRef, "admissionReviewRef")
        }
        require(this.permittedProviders.isNotEmpty()) {
            "At least one provider must be explicitly permitted"
        }
        require(this.requestedFieldCodes.isNotEmpty()) {
            "At least one field code must be explicitly requested"
        }
        require(expiresAt.isAfter(createdAt)) {
            "expiresAt must be later than createdAt"
        }
    }

    /**
     * Checks local request/manifest eligibility only. It does not independently
     * verify the referenced authorization record or execute a provider call.
     */
    fun permits(
        manifest: ProviderCapabilityManifest,
        operation: ProviderOperation,
        at: Instant,
        sourceRef: String? = null
    ): Boolean =
        admissionState == RequestAdmissionState.APPROVED_FOR_PURPOSE &&
            !admissionReviewRef.isNullOrBlank() &&
            !at.isBefore(createdAt) &&
            at.isBefore(expiresAt) &&
            requestedItemCount <= manifest.maxItemsPerRequest &&
            manifest.providerId in permittedProviders &&
            manifest.canDispatch(operation, purposeCode, sourceRef)

    companion object {
        private fun <T> immutableSet(values: Collection<T>): Set<T> =
            Collections.unmodifiableSet(LinkedHashSet(values))
    }
}

private fun requireNonBlank(value: String?, field: String): String {
    require(!value.isNullOrBlank()) { "$field must be non-blank" }
    return value
}
