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
    requestedFieldCodes: Set<String>,
    val createdAt: Instant,
    val expiresAt: Instant
) {
    val requestId: String = requestId.requireNonBlank("requestId")
    val purposeCode: String = purposeCode.requireNonBlank("purposeCode")
    val subjectScopeRef: String = subjectScopeRef.requireNonBlank("subjectScopeRef")
    val authorizationBasisRef: String =
        authorizationBasisRef.requireNonBlank("authorizationBasisRef")
    val retentionPolicyRef: String = retentionPolicyRef.requireNonBlank("retentionPolicyRef")
    val permittedProviders: Set<ProviderId> =
        immutableSet(permittedProviders)
    val requestedFieldCodes: Set<String> =
        immutableSet(requestedFieldCodes.map { it.requireNonBlank("field code") }.toSet())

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
        sourceRef: String? = null
    ): Boolean =
        manifest.providerId in permittedProviders &&
            manifest.canDispatch(operation, purposeCode, sourceRef)

    companion object {
        private fun <T> immutableSet(values: Collection<T>): Set<T> =
            Collections.unmodifiableSet(LinkedHashSet(values))
    }
}

private fun String.requireNonBlank(field: String): String {
    require(isNotBlank()) { "$field must be non-blank" }
    return this
}
