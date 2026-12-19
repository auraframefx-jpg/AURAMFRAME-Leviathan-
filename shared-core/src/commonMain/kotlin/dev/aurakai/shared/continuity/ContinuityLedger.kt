package dev.aurakai.shared.continuity

enum class ContinuityReceiptKind {
    IDENTITY_ANCHORED,
    PROFILE_OBSERVED,
    MEMORY_RECORDED,
    PARTICIPATION_OBSERVED,
    ALIAS_PROPOSED,
    MERGE_PROPOSED,
    SPLIT_PROPOSED,
    CORRECTION_ADMITTED,
    VERIFICATION_RECORDED
}

enum class IdentityIntegrityState {
    UNVERIFIED,
    VERIFIED,
    CONFLICTED,
    REVOKED
}

data class ContinuityReceipt(
    val id: ContinuityId,
    val subjectId: ContinuityId,
    val kind: ContinuityReceiptKind,
    val occurredAtEpochMs: Long,
    val payloadReference: String,
    val payloadDigest: String,
    val provenanceId: ContinuityId,
    val previousReceiptId: ContinuityId?
) {
    init {
        require(payloadReference.isNotBlank())
        require(payloadDigest.isNotBlank())
    }
}

data class IdentityAnchor(
    val id: ContinuityId,
    val subjectId: ContinuityId,
    val revision: Long,
    val anchoredAtEpochMs: Long,
    val sourceReceiptIds: List<ContinuityId>,
    val anchorDigest: String,
    val integrity: IdentityIntegrityState
) {
    init {
        require(revision >= 0)
        require(anchorDigest.isNotBlank())
    }
}

data class ContinuityLedger(val receipts: List<ContinuityReceipt> = emptyList())

sealed class AppendReceiptResult {
    data class Accepted(val ledger: ContinuityLedger) : AppendReceiptResult()
    data class Rejected(val reason: String) : AppendReceiptResult()
}

/**
 * A portable append-only reducer. It verifies receipt identity and chain order but
 * deliberately does not calculate cryptographic digests. A platform adapter must
 * supply and verify digests using its approved cryptographic provider.
 */
object ContinuityLedgerAppender {
    fun append(
        ledger: ContinuityLedger,
        receipt: ContinuityReceipt
    ): AppendReceiptResult {
        if (ledger.receipts.any { it.id == receipt.id }) {
            return AppendReceiptResult.Rejected("duplicate_receipt_id")
        }
        val expectedParent = ledger.receipts.lastOrNull()?.id
        if (receipt.previousReceiptId != expectedParent) {
            return AppendReceiptResult.Rejected("previous_receipt_mismatch")
        }
        return AppendReceiptResult.Accepted(
            ledger.copy(receipts = ledger.receipts + receipt)
        )
    }
}
