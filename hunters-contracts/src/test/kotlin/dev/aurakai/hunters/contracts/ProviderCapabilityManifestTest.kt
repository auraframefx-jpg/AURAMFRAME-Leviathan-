package dev.aurakai.hunters.contracts

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlin.test.assertFailsWith

class ProviderCapabilityManifestTest {
    @Test
    fun unverifiedSpokeoCannotDispatchEvenWhenDiscoveryIsListed() {
        val manifest = ProviderCapabilityManifest(
            providerId = ProviderId.SPOKEO,
            productId = "spokeo-people-search",
            admissionState = ProviderAdmissionState.UNVERIFIED,
            allowedOperations = setOf(ProviderOperation.DISCOVER),
            permittedPurposeCodes = setOf("CONSENTED_CONTACT_RESEARCH"),
            allowedSourceRefs = emptySet(),
            providerContractRef = null,
            licenseRef = null,
            permittedUseReviewRef = null,
            retentionPolicyRef = "retention:30d",
            maxItemsPerRequest = 10
        )

        assertFalse(
            manifest.canDispatch(
                ProviderOperation.DISCOVER,
                "CONSENTED_CONTACT_RESEARCH"
            )
        )
    }

    @Test
    fun melissaCheckAndVerifyAreDistinctAndScreenRemainsBlocked() {
        val manifest = ProviderCapabilityManifest(
            providerId = ProviderId.MELISSA_PERSONATOR_IDENTITY,
            productId = "personator-identity",
            admissionState = ProviderAdmissionState.APPROVED_FOR_PURPOSE,
            allowedOperations = setOf(ProviderOperation.CHECK, ProviderOperation.VERIFY),
            permittedPurposeCodes = setOf("CONSENTED_FIRST_PARTY_VALIDATION"),
            allowedSourceRefs = emptySet(),
            providerContractRef = "contract:melissa-v1",
            licenseRef = "license:secret-manager-ref",
            permittedUseReviewRef = "review:privacy-001",
            retentionPolicyRef = "retention:30d",
            maxItemsPerRequest = 25
        )

        assertTrue(
            manifest.canDispatch(
                ProviderOperation.CHECK,
                "CONSENTED_FIRST_PARTY_VALIDATION"
            )
        )
        assertTrue(
            manifest.canDispatch(
                ProviderOperation.VERIFY,
                "CONSENTED_FIRST_PARTY_VALIDATION"
            )
        )
        assertFalse(
            manifest.canDispatch(
                ProviderOperation.SCREEN,
                "CONSENTED_FIRST_PARTY_VALIDATION"
            )
        )
    }

    @Test
    fun apifyRequiresAnAllowlistedActorOrSourceReference() {
        val manifest = ProviderCapabilityManifest(
            providerId = ProviderId.APIFY,
            productId = "apify-api-v2",
            admissionState = ProviderAdmissionState.APPROVED_FOR_PURPOSE,
            allowedOperations = setOf(ProviderOperation.RUN_ACTOR),
            permittedPurposeCodes = setOf("APPROVED_BUSINESS_RESEARCH"),
            allowedSourceRefs = setOf("actor:approved-example-v1"),
            providerContractRef = "contract:apify-v2",
            licenseRef = null,
            permittedUseReviewRef = "review:source-allowlist-001",
            retentionPolicyRef = "retention:7d",
            maxItemsPerRequest = 100
        )

        assertTrue(
            manifest.canDispatch(
                ProviderOperation.RUN_ACTOR,
                "APPROVED_BUSINESS_RESEARCH",
                "actor:approved-example-v1"
            )
        )
        assertFalse(
            manifest.canDispatch(
                ProviderOperation.RUN_ACTOR,
                "APPROVED_BUSINESS_RESEARCH",
                "actor:unreviewed"
            )
        )
        assertFalse(
            manifest.canDispatch(
                ProviderOperation.RUN_ACTOR,
                "APPROVED_BUSINESS_RESEARCH"
            )
        )
    }

    @Test
    fun approvedManifestRequiresPurposeReviewAndMelissaLicense() {
        assertFailsWith<IllegalArgumentException> {
            ProviderCapabilityManifest(
                providerId = ProviderId.SPOKEO,
                productId = "spokeo",
                admissionState = ProviderAdmissionState.APPROVED_FOR_PURPOSE,
                allowedOperations = setOf(ProviderOperation.DISCOVER),
                permittedPurposeCodes = setOf("PURPOSE"),
                allowedSourceRefs = emptySet(),
                providerContractRef = "contract:spokeo",
                licenseRef = null,
                permittedUseReviewRef = null,
                retentionPolicyRef = "retention:7d",
                maxItemsPerRequest = 10
            )
        }

        assertFailsWith<IllegalArgumentException> {
            ProviderCapabilityManifest(
                providerId = ProviderId.MELISSA_PERSONATOR_IDENTITY,
                productId = "personator-identity",
                admissionState = ProviderAdmissionState.APPROVED_FOR_PURPOSE,
                allowedOperations = setOf(ProviderOperation.CHECK),
                permittedPurposeCodes = setOf("PURPOSE"),
                allowedSourceRefs = emptySet(),
                providerContractRef = "contract:melissa",
                licenseRef = null,
                permittedUseReviewRef = "review:001",
                retentionPolicyRef = "retention:7d",
                maxItemsPerRequest = 10
            )
        }
    }


    @Test
    fun manifestCollectionsAreDefensivelyCopiedAndUnmodifiable() {
        val operations = linkedSetOf(ProviderOperation.RUN_ACTOR)
        val purposes = linkedSetOf("APPROVED_BUSINESS_RESEARCH")
        val sources = linkedSetOf("actor:approved-example-v1")
        val manifest = ProviderCapabilityManifest(
            providerId = ProviderId.APIFY,
            productId = "apify-api-v2",
            admissionState = ProviderAdmissionState.APPROVED_FOR_PURPOSE,
            allowedOperations = operations,
            permittedPurposeCodes = purposes,
            allowedSourceRefs = sources,
            providerContractRef = "contract:apify-v2",
            licenseRef = null,
            permittedUseReviewRef = "review:fixture",
            retentionPolicyRef = "retention:7d",
            maxItemsPerRequest = 10
        )
        operations.clear()
        purposes.clear()
        sources.clear()

        assertTrue(manifest.allowedOperations.contains(ProviderOperation.RUN_ACTOR))
        assertTrue(manifest.permittedPurposeCodes.contains("APPROVED_BUSINESS_RESEARCH"))
        assertTrue(manifest.allowedSourceRefs.contains("actor:approved-example-v1"))
        assertFailsWith<UnsupportedOperationException> {
            (manifest.allowedSourceRefs as MutableSet<String>).add("actor:unreviewed")
        }
    }

    @Test
    fun operationMustBeSupportedByTheProvider() {
        assertFailsWith<IllegalArgumentException> {
            ProviderCapabilityManifest(
                providerId = ProviderId.APIFY,
                productId = "apify-api-v2",
                admissionState = ProviderAdmissionState.DOCUMENTED,
                allowedOperations = setOf(ProviderOperation.VERIFY),
                permittedPurposeCodes = emptySet(),
                allowedSourceRefs = emptySet(),
                providerContractRef = "docs:apify-v2",
                licenseRef = null,
                permittedUseReviewRef = null,
                retentionPolicyRef = "retention:7d",
                maxItemsPerRequest = 10
            )
        }
    }
}
