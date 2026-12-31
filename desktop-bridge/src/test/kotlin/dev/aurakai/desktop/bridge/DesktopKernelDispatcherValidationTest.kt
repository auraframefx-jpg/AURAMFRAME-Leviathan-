package dev.aurakai.desktop.bridge

import dev.aurakai.kernel.domain.CausalReceipt
import dev.aurakai.kernel.domain.EvidenceRelationship
import dev.aurakai.kernel.domain.FalsificationResult
import dev.aurakai.kernel.domain.RawEvidenceItem
import dev.aurakai.kernel.domain.ResolvedEvidenceItem
import dev.aurakai.kernel.domain.RuntimeReceipt
import dev.aurakai.kernel.engine.CognitiveKernel
import dev.aurakai.kernel.engine.FalsifyEngine
import dev.aurakai.kernel.engine.IndependenceResolver
import dev.aurakai.kernel.engine.L4Store
import dev.aurakai.kernel.engine.ReceiptValidator
import dev.aurakai.kernel.engine.RelationshipClassifier
import dev.aurakai.kernel.engine.VerificationGate
import kotlin.test.Test
import kotlin.test.assertFailsWith

class DesktopKernelDispatcherValidationTest {
    private class TestReceiptValidator : ReceiptValidator {
        override fun validateL4(receipt: RuntimeReceipt) = true
        override fun validateL5(causal: CausalReceipt) = true
    }

    private class TestL4Store : L4Store {
        override fun save(receipt: RuntimeReceipt) {}
        override fun get(receiptId: String): RuntimeReceipt? = null
    }

    private fun dispatcher(): DesktopKernelDispatcher {
        val gate = VerificationGate(TestReceiptValidator(), TestL4Store())
        val kernel = CognitiveKernel(
            relationshipClassifier = object : RelationshipClassifier {
                override fun classifyRelationship(targetClaim: String, item: RawEvidenceItem) = EvidenceRelationship.SUPPORTS
            },
            independenceResolver = object : IndependenceResolver {
                override fun resolveGroup(item: RawEvidenceItem) = "origin-${item.authorId}"
            },
            falsifyEngine = object : FalsifyEngine {
                override fun challenge(claim: String, items: List<ResolvedEvidenceItem>) = FalsificationResult(true, "")
            },
            verificationGate = gate
        )
        return DesktopKernelDispatcher(kernel)
    }

    @Test
    fun `unknown epistemic level is rejected instead of downgraded`() {
        val json = """{"claimId":"c1","claimText":"claim","targetLevel":"NOT_A_LEVEL"}"""
        assertFailsWith<IllegalArgumentException> { dispatcher().dispatchJson(json) }
    }

    @Test
    fun `unknown evidence source is rejected instead of normalized`() {
        val json = """{"claimId":"c1","claimText":"claim","evidenceItems":[{"id":"e1","content":"evidence","authorId":"a1","sourceType":"UNTRUSTED_UNKNOWN"}]}"""
        assertFailsWith<IllegalArgumentException> { dispatcher().dispatchJson(json) }
    }

    @Test
    fun `unknown JSON fields are rejected`() {
        val json = """{"claimId":"c1","claimText":"claim","authority":true}"""
        assertFailsWith<Exception> { dispatcher().dispatchJson(json) }
    }

    @Test
    fun `blank claim is rejected`() {
        val json = """{"claimId":"c1","claimText":"   "}"""
        assertFailsWith<IllegalArgumentException> { dispatcher().dispatchJson(json) }
    }
}
