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
            admissionState = RequestAdmissionState.APPROVED_FOR_PURPOSE,
            admissionReviewRef = "review:request-approved",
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
                at = created.plusSeconds(30),
                sourceRef = "actor:approved-fixture"
            )
        )
        assertFalse(
            request.permits(
                manifest,
                ProviderOperation.RUN_ACTOR,
                at = created.plusSeconds(30),
                sourceRef = "actor:not-allowlisted"
            )
        )
        val melissaManifest = ProviderCapabilityManifest(
            providerId = ProviderId.MELISSA_PERSONATOR_IDENTITY,
            productId = "personator-identity",
            admissionState = ProviderAdmissionState.APPROVED_FOR_PURPOSE,
            allowedOperations = setOf(ProviderOperation.CHECK),
            permittedPurposeCodes = setOf("APPROVED_BUSINESS_RESEARCH"),
            allowedSourceRefs = emptySet(),
            providerContractRef = "contract:melissa",
            licenseRef = "license:fixture",
            permittedUseReviewRef = "review:fixture",
            retentionPolicyRef = "retention:7d",
            maxItemsPerRequest = 10
        )
        assertFalse(request.permits(melissaManifest, ProviderOperation.CHECK, at = created.plusSeconds(30)))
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
            (request.requestedFieldCodes as MutableSet<DiscoveryFieldCode>).add(DiscoveryFieldCode.BUSINESS_DOMAIN)
        }
    }


    @Test
    fun expiredRequestCannotPermitDispatch() {
        val request = DiscoveryRequest(
            requestId = "req-005",
            purposeCode = "APPROVED_BUSINESS_RESEARCH",
            subjectScopeRef = "scope:synthetic",
            authorizationBasisRef = "basis:fixture",
            retentionPolicyRef = "retention:7d",
            permittedProviders = setOf(ProviderId.APIFY),
            requestedFieldCodes = setOf(DiscoveryFieldCode.BUSINESS_NAME),
            admissionState = RequestAdmissionState.APPROVED_FOR_PURPOSE,
            admissionReviewRef = "review:request-approved",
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

        assertFalse(
            request.permits(
                manifest,
                ProviderOperation.RUN_ACTOR,
                at = expires,
                sourceRef = "actor:approved-fixture"
            )
        )
    }


    @Test
    fun pendingRequestCannotPermitDispatch() {
        val request = DiscoveryRequest(
            requestId = "req-006",
            purposeCode = "APPROVED_BUSINESS_RESEARCH",
            subjectScopeRef = "scope:synthetic",
            authorizationBasisRef = "basis:fixture",
            retentionPolicyRef = "retention:7d",
            permittedProviders = setOf(ProviderId.APIFY),
            requestedFieldCodes = setOf(DiscoveryFieldCode.BUSINESS_NAME),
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

        assertFalse(
            request.permits(
                manifest,
                ProviderOperation.RUN_ACTOR,
                at = created.plusSeconds(30),
                sourceRef = "actor:approved-fixture"
            )
        )
    }

    @Test
    fun requestCannotExceedProviderItemLimit() {
        val request = DiscoveryRequest(
            requestId = "req-007",
            purposeCode = "APPROVED_BUSINESS_RESEARCH",
            subjectScopeRef = "scope:synthetic",
            authorizationBasisRef = "basis:fixture",
            retentionPolicyRef = "retention:7d",
            permittedProviders = setOf(ProviderId.APIFY),
            requestedFieldCodes = setOf(DiscoveryFieldCode.BUSINESS_NAME),
            requestedItemCount = 11,
            admissionState = RequestAdmissionState.APPROVED_FOR_PURPOSE,
            admissionReviewRef = "review:request-approved",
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

        assertFalse(
            request.permits(
                manifest,
                ProviderOperation.RUN_ACTOR,
                at = created.plusSeconds(30),
                sourceRef = "actor:approved-fixture"
            )
        )
    }

    @Test
    fun approvedRequestRequiresAnExternalReviewReference() {
        assertFailsWith<IllegalArgumentException> {
            DiscoveryRequest(
                requestId = "req-008",
                purposeCode = "APPROVED_BUSINESS_RESEARCH",
                subjectScopeRef = "scope:synthetic",
                authorizationBasisRef = "basis:fixture",
                retentionPolicyRef = "retention:7d",
                permittedProviders = setOf(ProviderId.APIFY),
                requestedFieldCodes = setOf(DiscoveryFieldCode.BUSINESS_NAME),
                admissionState = RequestAdmissionState.APPROVED_FOR_PURPOSE,
                createdAt = created,
                expiresAt = expires
            )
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
                requestedFieldCodes = setOf(DiscoveryFieldCode.BUSINESS_NAME),
                createdAt = expires,
                expiresAt = created
            )
        }
    }
}
