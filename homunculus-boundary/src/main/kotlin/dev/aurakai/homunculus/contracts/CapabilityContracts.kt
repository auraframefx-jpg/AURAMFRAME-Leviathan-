package dev.aurakai.homunculus.contracts

import java.time.Instant

enum class ActionRiskTier(val level: Int) { TIER_0_OBSERVE(0), TIER_1_ASSIST(1), TIER_2_REVERSIBLE(2), TIER_3_CONSEQUENTIAL(3), TIER_4_RESTRICTED(4) }
enum class ExecutionLocality { LOCAL_ON_DEVICE, LOCAL_LAN_OWNED, EXTERNAL_NETWORK }
enum class MaturityState { HYPOTHESIZED, PROTOTYPED, DEMONSTRATED, INTEGRATED, RETIRED }
enum class DataClassification(val rank: Int) { PUBLIC_GENERIC(0), MINIMIZED_INTENT(1), DEVICE_OPERATIONAL(2), PERSONAL_CONTEXT(3), RAW_SCREEN_SENSITIVE(4) }

data class CapabilityDescriptor(val capabilityId: String, val purpose: String, val locality: ExecutionLocality, val defaultRiskTier: ActionRiskTier, val maturityState: MaturityState, val sourceDigest: String, val maxPermittedClassification: DataClassification, val knownLimitations: List<String> = emptyList()) {
    init { require(capabilityId.isNotBlank()); require(purpose.isNotBlank()); require(sourceDigest.isNotBlank()) }
}
data class CapabilityRequest(val requestId: String, val capabilityId: String, val statedPurpose: String, val requestedScope: Set<String>, val requestedRiskTier: ActionRiskTier, val targetDestination: String, val createdAt: Instant) {
    init { require(requestId.isNotBlank()); require(capabilityId.isNotBlank()); require(statedPurpose.isNotBlank()); require(requestedScope.none(String::isBlank)); require(targetDestination.isNotBlank()) }
}
data class CapabilityProvenance(val receiptId: String, val requestId: String, val capabilityId: String, val authorizationAuditRef: String, val egressAuditRef: String?, val localityExecuted: ExecutionLocality, val occurredAt: Instant, val fallbackTriggered: Boolean = false, val fallbackAttempted: Boolean = false, val primaryAttemptAuditRef: String? = null, val primaryBlockReason: String? = null, val fallbackBlockReason: String? = null)
data class CapabilityResult(val succeeded: Boolean, val output: String, val provenance: CapabilityProvenance)
