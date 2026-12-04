package dev.aurakai.kernel.verification

import dev.aurakai.kernel.epistemic.KernelTimestamp
import java.security.MessageDigest
import java.util.Collections
import java.util.concurrent.ConcurrentHashMap

@JvmInline
value class EpochId(val value: Long)

/**
 * Kernel-owned single-use Epoch Nonce for anti-replay enforcement.
 */
@ConsistentCopyVisibility
data class EpochNonce private constructor(
    val epoch: EpochId,
    val nonceValue: String,
    val timestamp: KernelTimestamp
) {
    companion object {
        private val consumedNonces = ConcurrentHashMap.newKeySet<String>()

        internal fun generate(epoch: EpochId = EpochId(1L), timestamp: KernelTimestamp = KernelTimestamp(System.currentTimeMillis())): EpochNonce {
            val digestBytes = MessageDigest.getInstance("SHA-256").digest(
                "${epoch.value}:${timestamp.epochMillis}:${System.nanoTime()}".toByteArray()
            )
            val nonceHex = digestBytes.joinToString("") { "%02x".format(it) }
            return EpochNonce(epoch, nonceHex, timestamp)
        }

        fun isConsumed(nonceHex: String): Boolean = consumedNonces.contains(nonceHex)

        internal fun consume(nonceHex: String): Boolean {
            return consumedNonces.add(nonceHex)
        }

        fun clearConsumedForTesting() {
            consumedNonces.clear()
            AtomicReceiptLedger.resetForTesting()
        }
    }
}

/**
 * Immutable structural binding to the observations covered by a VerificationReceipt.
 *
 * Observation IDs are identifiers, not per-observation content digests. The falsification
 * trace value is a structural reference only; this model does not authenticate that trace.
 */
class SnapshotBinding(
    val blueprintDigest: String,
    observationIds: List<String>,
    val falsificationTraceDigest: String,
    val snapshotDigest: String
) {
    val observationIds: List<String> = Collections.unmodifiableList(observationIds.toList())

    init {
        require(blueprintDigest.isNotBlank()) { "Blueprint digest cannot be blank." }
        require(snapshotDigest.isNotBlank()) { "Snapshot digest cannot be blank." }
        require(this.observationIds.isNotEmpty()) { "Observation IDs cannot be empty." }
        require(this.observationIds.all { it.isNotBlank() }) { "Observation IDs cannot contain blank values." }
        require(this.observationIds.distinct().size == this.observationIds.size) { "Observation IDs must be unique." }
    }

    override fun equals(other: Any?): Boolean =
        this === other || (other is SnapshotBinding &&
            blueprintDigest == other.blueprintDigest &&
            observationIds == other.observationIds &&
            falsificationTraceDigest == other.falsificationTraceDigest &&
            snapshotDigest == other.snapshotDigest)

    override fun hashCode(): Int {
        var result = blueprintDigest.hashCode()
        result = 31 * result + observationIds.hashCode()
        result = 31 * result + falsificationTraceDigest.hashCode()
        result = 31 * result + snapshotDigest.hashCode()
        return result
    }

    override fun toString(): String =
        "SnapshotBinding(blueprintDigest='$blueprintDigest', observationIds=$observationIds, " +
            "falsificationTraceDigest='$falsificationTraceDigest', snapshotDigest='$snapshotDigest')"
}

/**
 * Immutable Quarantine Scar recording state rejection into permanent Ouroboros lineage.
 */
data class QuarantineScar(
    val scarId: String,
    val fromEpoch: EpochId,
    val contradictionDigest: String,
    val falsificationArtifactDigest: String,
    val previousStateDigest: String,
    val newStateDigest: String,
    val reasonCode: String,
    val timestamp: KernelTimestamp
)
