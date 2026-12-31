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
 * Immutable binding between a proposal and the verified snapshot it references.
 *
 * Observation digests are defensively copied on construction and exposed through an
 * unmodifiable view. This prevents caller-owned mutable lists from changing the binding
 * after proposal creation.
 */
class SnapshotBinding(
    val blueprintDigest: String,
    observationDigests: List<String>,
    val falsificationTraceDigest: String,
    val snapshotDigest: String
) {
    private val immutableObservationDigests: List<String> =
        Collections.unmodifiableList(observationDigests.toList())

    val observationDigests: List<String>
        get() = immutableObservationDigests

    /** Compatibility alias retained for callers of the earlier defensive-copy property. */
    val observationDigestsReadOnly: List<String>
        get() = immutableObservationDigests

    init {
        require(blueprintDigest.isNotBlank()) { "Blueprint digest cannot be blank." }
        require(snapshotDigest.isNotBlank()) { "Snapshot digest cannot be blank." }
    }

    operator fun component1(): String = blueprintDigest
    operator fun component2(): List<String> = observationDigests
    operator fun component3(): String = falsificationTraceDigest
    operator fun component4(): String = snapshotDigest

    fun copy(
        blueprintDigest: String = this.blueprintDigest,
        observationDigests: List<String> = this.observationDigests,
        falsificationTraceDigest: String = this.falsificationTraceDigest,
        snapshotDigest: String = this.snapshotDigest
    ): SnapshotBinding = SnapshotBinding(
        blueprintDigest = blueprintDigest,
        observationDigests = observationDigests,
        falsificationTraceDigest = falsificationTraceDigest,
        snapshotDigest = snapshotDigest
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is SnapshotBinding) return false
        return blueprintDigest == other.blueprintDigest &&
            observationDigests == other.observationDigests &&
            falsificationTraceDigest == other.falsificationTraceDigest &&
            snapshotDigest == other.snapshotDigest
    }

    override fun hashCode(): Int {
        var result = blueprintDigest.hashCode()
        result = 31 * result + observationDigests.hashCode()
        result = 31 * result + falsificationTraceDigest.hashCode()
        result = 31 * result + snapshotDigest.hashCode()
        return result
    }

    override fun toString(): String =
        "SnapshotBinding(blueprintDigest=$blueprintDigest, observationDigests=$observationDigests, " +
            "falsificationTraceDigest=$falsificationTraceDigest, snapshotDigest=$snapshotDigest)"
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
