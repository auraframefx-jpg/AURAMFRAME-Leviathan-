package dev.aurakai.shared.continuity

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class ContinuityLedgerTest {
    private val subject = ContinuityId("subject-1")
    private val provenance = ContinuityId("provenance-1")

    private fun receipt(id: String, previous: String?) = ContinuityReceipt(
        id = ContinuityId(id),
        subjectId = subject,
        kind = ContinuityReceiptKind.MEMORY_RECORDED,
        occurredAtEpochMs = 100L,
        payloadReference = "fixture://$id",
        payloadDigest = "digest:$id",
        provenanceId = provenance,
        previousReceiptId = previous?.let(::ContinuityId)
    )

    @Test
    fun appendsOnlyToCurrentChainTip() {
        val first = ContinuityLedgerAppender.append(
            ContinuityLedger(),
            receipt("r1", null)
        )
        val ledger = assertIs<AppendReceiptResult.Accepted>(first).ledger
        val second = ContinuityLedgerAppender.append(ledger, receipt("r2", "r1"))
        val updated = assertIs<AppendReceiptResult.Accepted>(second).ledger
        assertEquals(listOf("r1", "r2"), updated.receipts.map { it.id.value })
        assertEquals(1, ledger.receipts.size)
    }

    @Test
    fun rejectsDuplicateReceiptAndBrokenParent() {
        val ledger = ContinuityLedger(listOf(receipt("r1", null)))
        val duplicate = ContinuityLedgerAppender.append(ledger, receipt("r1", null))
        assertEquals("duplicate_receipt_id",
            assertIs<AppendReceiptResult.Rejected>(duplicate).reason)

        val broken = ContinuityLedgerAppender.append(ledger, receipt("r2", null))
        assertEquals("previous_receipt_mismatch",
            assertIs<AppendReceiptResult.Rejected>(broken).reason)
    }
}
