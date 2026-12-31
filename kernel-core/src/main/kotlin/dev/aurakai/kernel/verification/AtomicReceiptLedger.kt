package dev.aurakai.kernel.verification

import dev.aurakai.kernel.epistemic.ConstitutionalViolationException
import dev.aurakai.kernel.epistemic.KernelTimestamp
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong

/**
 * Immutable audit record marking single-use consumption of an authoritative verification receipt.
 */
data class ReceiptConsumptionRecord(
    val receiptId: ReceiptId,
    val nonceValue: String,
    val epoch: EpochId,
    val sequenceNumber: Long,
    val timestamp: KernelTimestamp
)

/**
 * Thread-safe in-process receipt and nonce consumption ledger.
 *
 * The ledger serializes check-and-consume operations within this instance and cross-checks
 * the EpochNonce registry. This is an in-memory, process-local guarantee; it is not durable
 * across process restart and does not guarantee exactly-once external side effects.
 */
class AtomicReceiptLedger private constructor() {

    private val consumedReceipts = ConcurrentHashMap<ReceiptId, ReceiptConsumptionRecord>()
    private val consumedNonces = ConcurrentHashMap<String, ReceiptId>()
    private val monotonicSequence = AtomicLong(0L)

    /**
     * Atomically consumes a receipt and its nonce within this ledger.
     *
     * @return [ReceiptConsumptionRecord] if consumption succeeded.
     * @throws ConstitutionalViolationException if the receipt or nonce was previously consumed,
     * including when the nonce registry reports prior consumption outside this ledger.
     */
    @Synchronized
    fun consume(
        receiptId: ReceiptId,
        epochNonce: EpochNonce,
        timestamp: KernelTimestamp = KernelTimestamp(System.currentTimeMillis())
    ): ReceiptConsumptionRecord {
        consumedReceipts[receiptId]?.let { existing ->
            throw ConstitutionalViolationException(
                "RECEIPT REPLAY DETECTED: Receipt ${receiptId.value} was already consumed in sequence ${existing.sequenceNumber}."
            )
        }

        consumedNonces[epochNonce.nonceValue]?.let { boundReceipt ->
            throw ConstitutionalViolationException(
                "NONCE REPLAY DETECTED: EpochNonce ${epochNonce.nonceValue} was already consumed by Receipt ${boundReceipt.value}."
            )
        }

        // The companion registry is a second in-process replay boundary. Its Boolean result
        // is authoritative: never record a receipt if the nonce was already consumed there.
        if (!EpochNonce.consume(epochNonce.nonceValue)) {
            throw ConstitutionalViolationException(
                "NONCE REPLAY DETECTED: EpochNonce ${epochNonce.nonceValue} was already consumed outside this ledger."
            )
        }

        val seq = monotonicSequence.incrementAndGet()
        val record = ReceiptConsumptionRecord(
            receiptId = receiptId,
            nonceValue = epochNonce.nonceValue,
            epoch = epochNonce.epoch,
            sequenceNumber = seq,
            timestamp = timestamp
        )

        consumedReceipts[receiptId] = record
        consumedNonces[epochNonce.nonceValue] = receiptId
        return record
    }

    fun isReceiptConsumed(receiptId: ReceiptId): Boolean = consumedReceipts.containsKey(receiptId)

    fun isNonceConsumed(nonceValue: String): Boolean = consumedNonces.containsKey(nonceValue)

    fun getConsumptionRecord(receiptId: ReceiptId): ReceiptConsumptionRecord? = consumedReceipts[receiptId]

    fun totalConsumedCount(): Int = consumedReceipts.size

    companion object {
        private val INSTANCE = AtomicReceiptLedger()

        fun getInstance(): AtomicReceiptLedger = INSTANCE

        /** Creates an isolated in-memory ledger instance for concurrency and replay tests. */
        fun createIsolated(): AtomicReceiptLedger = AtomicReceiptLedger()

        fun resetForTesting() {
            INSTANCE.consumedReceipts.clear()
            INSTANCE.consumedNonces.clear()
            INSTANCE.monotonicSequence.set(0L)
        }
    }
}
