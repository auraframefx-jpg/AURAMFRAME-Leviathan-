package dev.aurakai.hunters.contracts

import java.util.Collections
import java.util.LinkedHashSet

enum class ProviderId {
    SPOKEO,
    MELISSA_PERSONATOR_IDENTITY,
    APIFY
}

enum class ProviderAdmissionState {
    UNVERIFIED,
    DOCUMENTED,
    LICENSED,
    APPROVED_FOR_PURPOSE,
    SUSPENDED,
    RETIRED
}

enum class ProviderOperation {
    DISCOVER,
    CHECK,
    VERIFY,
    SCREEN,
    RUN_ACTOR,
    FETCH_DATASET
}

/**
 * Describes what a provider adapter may do for a declared purpose.
 *
 * This is a policy-bearing descriptor, not a credential, network client, or proof
 * that a provider request occurred. Dispatch is permitted only in the
 * APPROVED_FOR_PURPOSE state and only for the exact operation, purpose, and
 * allowlisted source reference.
 */
class ProviderCapabilityManifest(
    val providerId: ProviderId,
    productId: String,
    val admissionState: ProviderAdmissionState,
    allowedOperations: Set<ProviderOperation>,
    permittedPurposeCodes: Set<String>,
    allowedSourceRefs: Set<String>,
    val providerContractRef: String?,
    val licenseRef: String?,
    val permittedUseReviewRef: String?,
    val retentionPolicyRef: String,
    val maxItemsPerRequest: Int
) {
    val productId: String = productId.requireNonBlank("productId")
    val allowedOperations: Set<ProviderOperation> =
        immutableSet(allowedOperations)
    val permittedPurposeCodes: Set<String> =
        immutableSet(permittedPurposeCodes.map { it.requireNonBlank("purpose code") }.toSet())
    val allowedSourceRefs: Set<String> =
        immutableSet(allowedSourceRefs.map { it.requireNonBlank("source reference") }.toSet())

    init {
        require(maxItemsPerRequest > 0) { "maxItemsPerRequest must be positive" }
        retentionPolicyRef.requireNonBlank("retentionPolicyRef")

        val supported = when (providerId) {
            ProviderId.SPOKEO -> setOf(ProviderOperation.DISCOVER)
            ProviderId.MELISSA_PERSONATOR_IDENTITY -> setOf(
                ProviderOperation.CHECK,
                ProviderOperation.VERIFY,
                ProviderOperation.SCREEN
            )
            ProviderId.APIFY -> setOf(
                ProviderOperation.RUN_ACTOR,
                ProviderOperation.FETCH_DATASET
            )
        }
        require(this.allowedOperations.all { it in supported }) {
            "An operation is not supported by provider $providerId"
        }

        if (admissionState != ProviderAdmissionState.UNVERIFIED) {
            providerContractRef.requireNonBlank("providerContractRef")
        }
        if (providerId == ProviderId.MELISSA_PERSONATOR_IDENTITY &&
            admissionState in setOf(
                ProviderAdmissionState.LICENSED,
                ProviderAdmissionState.APPROVED_FOR_PURPOSE
            )
        ) {
            licenseRef.requireNonBlank("licenseRef")
        }
        if (admissionState == ProviderAdmissionState.APPROVED_FOR_PURPOSE) {
            permittedUseReviewRef.requireNonBlank("permittedUseReviewRef")
            require(this.allowedOperations.isNotEmpty()) {
                "Approved providers must declare at least one operation"
            }
            require(this.permittedPurposeCodes.isNotEmpty()) {
                "Approved providers must declare at least one permitted purpose"
            }
        }
        if (providerId == ProviderId.APIFY &&
            admissionState == ProviderAdmissionState.APPROVED_FOR_PURPOSE
        ) {
            require(this.allowedSourceRefs.isNotEmpty()) {
                "Approved Apify manifests require an Actor/source allowlist"
            }
        }
    }

    fun canDispatch(
        operation: ProviderOperation,
        purposeCode: String,
        sourceRef: String? = null
    ): Boolean {
        if (admissionState != ProviderAdmissionState.APPROVED_FOR_PURPOSE) return false
        if (operation !in allowedOperations) return false
        if (purposeCode !in permittedPurposeCodes) return false

        if (providerId == ProviderId.APIFY && sourceRef == null) return false
        if (allowedSourceRefs.isNotEmpty() && sourceRef !in allowedSourceRefs) return false
        return true
    }

    private fun String?.requireNonBlank(field: String): String {
        require(!this.isNullOrBlank()) { "$field must be non-blank" }
        return this
    }

    companion object {
        private fun <T> immutableSet(values: Collection<T>): Set<T> =
            Collections.unmodifiableSet(LinkedHashSet(values))
    }
}

private fun String.requireNonBlank(field: String): String {
    require(isNotBlank()) { "$field must be non-blank" }
    return this
}
