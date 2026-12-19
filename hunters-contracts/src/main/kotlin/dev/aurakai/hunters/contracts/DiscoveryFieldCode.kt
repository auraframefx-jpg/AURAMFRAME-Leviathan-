package dev.aurakai.hunters.contracts

/**
 * Initial allowlist for synthetic business research and consented first-party
 * contact validation. High-risk identifiers and inferred personal attributes
 * are intentionally not representable in this first contract slice.
 */
enum class DiscoveryFieldCode {
    BUSINESS_NAME,
    BUSINESS_DOMAIN,
    BUSINESS_REGISTRY_REFERENCE,
    FIRST_PARTY_CONTACT_NAME,
    FIRST_PARTY_CONTACT_EMAIL,
    FIRST_PARTY_CONTACT_PHONE
}
