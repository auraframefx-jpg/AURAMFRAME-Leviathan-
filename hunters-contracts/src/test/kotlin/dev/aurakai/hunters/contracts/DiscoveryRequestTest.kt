package dev.aurakai.hunters.contracts

import java.time.Instant
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class DiscoveryRequestTest {
    private val created = Instant.parse("2026-12-14T12:00:00Z")
    private val expires = Instant.parse("2026-12-14T12:15:00Z")

    @Test
    fun requestMustDeclarePurposeScopeAuthorizationRetentionAndProviders() {
        assertFailsWith<IllegalArgumentException> {
            DiscoveryRequest(
                requestId = "req-001",
                purposeCode = " ",
                subjectScopeRef = "scope:synthetic",
                authorizationBasisRef = "basis:synthetic",
                retentionPolicyRef = "retention:7d",
                permittedProviders = setOf(ProviderId.APIFY),
                requestedFieldCodes = setOf(DiscoveryFieldCode.BUSINESS_NAME),
                createdAt = created,
                expiresAt = expires
            )
        }
    }

    @Test
    fun requestOnlyPermitsProvidersAndPurposesDeclaredByBothSides() {
        val request = DiscoveryRequest(
            requestId = "req-002",
            purposeCode = "APPROVED_BUSINESS_RESEARCH",
            subjectScopeRef = "scope:synthetic-business-fixture",
            authorizationBasisRef = "basis:approved-fixture",
            retentionPolicyRef = "retention:7d",
            permittedProviders = setOf(ProviderId.APIFY),
            requestedFieldCodes = setOf(DiscoveryFieldCode.BUSINESS_NAME, DiscoveryFieldCode.BUSINESS_DOMAIN),
            createdAt = created,
            expiresAt = expires
        )
        val manifest = ProviderCapabilityManifest(
            providerId = ProviderId.APIFY,
            productId = "apify-api-v2",
            admissionState = ProviderAdmissionState.APPROVED_FOR_PURPOSE,
            allowedOperations = setOf(ProviderOperation.RUN_ACTOR),
            permittedPurposeCodes = setOf("APPROVED_BUSINESS_RESEARCH"),
            allowedSourceRefs = setOf("actor:approved-fixture"),
            providerContractRef = "contract:apify-v2",
            licenseRef = null,
            permittedUseReviewRef = "review:fixture",
            retentionPolicyRef = "retention:7d",
            maxItemsPerRequest = 10
        )

        assertTrue(
            request.permits(
                manifest,
                ProviderOperation.RUN_ACTOR,
                "actor:approved-fixture"
            )
        )
        assertFalse(
            request.permits(
                manifest,
                ProviderOperation.RUN_ACTOR,
                "actor:not-allowlisted"
            )
        )
        assertFalse(
            request.permits(
                manifest.copyForTest(providerId = ProviderId.MELISSA_PERSONATOR_IDENTITY),
                ProviderOperation.CHECK
            )
        )
    }

    @Test
    fun collectionsAreDefensivelyCopiedAndUnmodifiable() {
        val providers = linkedSetOf(ProviderId.APIFY)
        val fields = linkedSetOf(DiscoveryFieldCode.BUSINESS_NAME)
        val request = DiscoveryRequest(
            requestId = "req-003",
            purposeCode = "APPROVED_BUSINESS_RESEARCH",
            subjectScopeRef = "scope:synthetic",
            authorizationBasisRef = "basis:fixture",
            retentionPolicyRef = "retention:7d",
            permittedProviders = providers,
            requestedFieldCodes = fields,
            createdAt = created,
            expiresAt = expires
        )
        providers.clear()
        fields.add(DiscoveryFieldCode.BUSINESS_DOMAIN)

        assertTrue(request.permittedProviders.contains(ProviderId.APIFY))
        assertFalse(request.requestedFieldCodes.contains(DiscoveryFieldCode.BUSINESS_DOMAIN))
        assertFailsWith<UnsupportedOperationException> {
            (request.requestedFieldCodes as MutableSet<String>).add(DiscoveryFieldCode.BUSINESS_DOMAIN)
        }
    }

    @Test
    fun expirationMustFollowCreation() {
        assertFailsWith<IllegalArgumentException> {
            DiscoveryRequest(
                requestId = "req-004",
                purposeCode = "APPROVED_BUSINESS_RESEARCH",
                subjectScopeRef = "scope:synthetic",
                authorizationBasisRef = "basis:fixture",
                retentionPolicyRef = "retention:7d",
                permittedProviders = setOf(ProviderId.APIFY),
                requestedFieldCodes = setOf("business.name"),
                createdAt = expires,
                expiresAt = created
            )
        }
    }
}

private fun ProviderCapabilityManifest.copyForTest(
    providerId: ProviderId
): ProviderCapabilityManifest =
    ProviderCapabilityManifest(
        providerId = providerId,
        productId = productId,
        admissionState = admissionState,
        allowedOperations = if (providerId == ProviderId.MELISSA_PERSONATOR_IDENTITY) {
            setOf(ProviderOperation.CHECK)
        } else {
            allowedOperations
        },
        permittedPurposeCodes = permittedPurposeCodes,
        allowedSourceRefs = allowedSourceRefs,
        providerContractRef = providerContractRef,
        licenseRef = if (providerId == ProviderId.MELISSA_PERSONATOR_IDENTITY) "license:fixture" else licenseRef,
        permittedUseReviewRef = permittedUseReviewRef,
        retentionPolicyRef = retentionPolicyRef,
        maxItemsPerRequest = maxItemsPerRequest
    )
