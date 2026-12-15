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
class DiscoveryRequest(
    requestId: String,
    purposeCode: String,
    subjectScopeRef: String,
    authorizationBasisRef: String,
    retentionPolicyRef: String,
    permittedProviders: Set<ProviderId>,
    requestedFieldCodes: Set<DiscoveryFieldCode>,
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

    init {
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

    fun permits(
        manifest: ProviderCapabilityManifest,
        operation: ProviderOperation,
        at: Instant,
        sourceRef: String? = null
    ): Boolean =
        !at.isBefore(createdAt) &&
            at.isBefore(expiresAt) &&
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
