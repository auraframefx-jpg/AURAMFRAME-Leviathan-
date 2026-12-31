package dev.aurakai.kernel.engine

import dev.aurakai.kernel.domain.*
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertEquals

class CognitiveKernelEvidenceTest {

    @Test
    fun `contradictory or unresolved groups do not count as independent support`() {
        val gate = VerificationGate(
            validator = object : ReceiptValidator {
                override fun validateL4(receipt: RuntimeReceipt) = false
                override fun validateL5(causal: CausalReceipt) = false
            },
            l4Store = object : L4Store {
                override fun save(receipt: RuntimeReceipt) = Unit
                override fun get(receiptId: String): RuntimeReceipt? = null
            }
        )
        val kernel = CognitiveKernel(
            relationshipClassifier = object : RelationshipClassifier {
                override fun classifyRelationship(
                    targetClaim: String,
                    item: RawEvidenceItem
                ) = when (item.relationshipHint) {
                    RelationshipHint.CLAIM_SUPPORTS -> EvidenceRelationship.SUPPORTS
                    RelationshipHint.CLAIM_CONTRADICTS -> EvidenceRelationship.CONTRADICTS
                    RelationshipHint.NONE -> EvidenceRelationship.UNRESOLVED
                }
            },
            independenceResolver = object : IndependenceResolver {
                override fun resolveGroup(item: RawEvidenceItem) = "same-origin"
            },
            falsifyEngine = object : FalsifyEngine {
                override fun challenge(
                    claim: String,
                    items: List<ResolvedEvidenceItem>
                ) = FalsificationResult(survived = true, challengeLog = "test")
            },
            verificationGate = gate
        )

        val result = kernel.ingest(
            targetClaimId = "claim-1",
            targetClaimText = "claim",
            targetLevel = EpistemicLevel.L1_DOCUMENTED,
            untrustedNodeResults = listOf(
                NodeResult(
                    nodeId = "node-1",
                    output = "candidate",
                    evidence = listOf(
                        RawEvidenceItem(
                            id = "e1",
                            rawContent = "support",
                            authorId = "a",
                            claimedSourceType = SourceType.EXTERNAL_AUDIT,
                            relationshipHint = RelationshipHint.CLAIM_SUPPORTS,
                            timestampMs = 1L
                        ),
                        RawEvidenceItem(
                            id = "e2",
                            rawContent = "contradiction",
                            authorId = "b",
                            claimedSourceType = SourceType.EXTERNAL_AUDIT,
                            relationshipHint = RelationshipHint.CLAIM_CONTRADICTS,
                            timestampMs = 2L
                        )
                    )
                )
            )
        )

        assertFalse(result.effectiveCandidate.hasIndependentEvidence)
        assertEquals(true, result.effectiveCandidate.hasIndependentContradiction)
    }
}
