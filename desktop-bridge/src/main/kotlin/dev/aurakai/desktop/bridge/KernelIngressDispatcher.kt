package dev.aurakai.desktop.bridge

import dev.aurakai.kernel.domain.*
import dev.aurakai.kernel.dsl.evaluate
import dev.aurakai.kernel.engine.CognitiveKernel
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable
data class NexusIngressPayload(
    val claimId: String,
    val claimText: String,
    val targetLevel: String = "L1_DOCUMENTED",
    val evidenceItems: List<IngressEvidence> = emptyList(),
    val falsificationSurvived: Boolean = true,
    val challengeLog: String = "Passed falsification.",
    val runtimeReceipts: List<IngressRuntimeReceipt> = emptyList()
)

@Serializable
data class IngressEvidence(
    val id: String,
    val content: String,
    val authorId: String,
    val sourceType: String,
    val relationshipHint: String = "NONE"
)

@Serializable
data class IngressRuntimeReceipt(
    val receiptId: String,
    val attestationToken: String,
    val verifierId: String
)

@Serializable
data class IngressGateEvaluationResponse(
    val decision: String,
    val persistence: String,
    val hasRuntimeVerification: Boolean,
    val hasCausalVerification: Boolean
)

/**
 * Platform-independent ingress contract. Parsing and validation fail closed:
 * malformed enum values and incomplete claims are rejected, never normalized.
 */
interface KernelIngressChannel {
    fun evaluatePayload(payload: NexusIngressPayload): GateResult
    fun dispatchJson(jsonString: String): String
}

class DesktopKernelDispatcher(
    private val kernel: CognitiveKernel
) : KernelIngressChannel {

    private val jsonMapper = Json {
        ignoreUnknownKeys = false
        isLenient = false
    }

    override fun evaluatePayload(payload: NexusIngressPayload): GateResult {
        require(payload.claimId.isNotBlank()) { "claimId must not be blank." }
        require(payload.claimText.isNotBlank()) { "claimText must not be blank." }
        payload.evidenceItems.forEach { item ->
            require(item.id.isNotBlank() && item.content.isNotBlank() && item.authorId.isNotBlank()) {
                "Evidence id, content, and authorId must not be blank."
            }
        }
        return kernel.evaluate {
            claimId = payload.claimId
            claimText = payload.claimText
            targetLevel = EpistemicLevel.valueOf(payload.targetLevel)

            evidence {
                payload.evidenceItems.forEach { item ->
                    item(
                        id = item.id,
                        content = item.content,
                        authorId = item.authorId,
                        sourceType = SourceType.valueOf(item.sourceType),
                        relationshipHint = RelationshipHint.valueOf(item.relationshipHint)
                    )
                }
            }

            receipts {
                payload.runtimeReceipts.forEach { rcpt ->
                    runtime(
                        receiptId = rcpt.receiptId,
                        attestationToken = rcpt.attestationToken,
                        verifierId = rcpt.verifierId
                    )
                }
            }
        }
    }

    override fun dispatchJson(jsonString: String): String {
        require(jsonString.isNotBlank()) { "Request body must not be blank." }
        val payload = jsonMapper.decodeFromString<NexusIngressPayload>(jsonString)
        val gateResult = evaluatePayload(payload)
        return jsonMapper.encodeToString(
            IngressGateEvaluationResponse(
                decision = gateResult.decision.name,
                persistence = gateResult.persistence.name,
                hasRuntimeVerification = gateResult.effectiveCandidate.hasRuntimeVerification,
                hasCausalVerification = gateResult.effectiveCandidate.hasCausalVerification
            )
        )
    }
}
