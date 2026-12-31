package dev.aurakai.kernel.verification

import dev.aurakai.kernel.epistemic.KernelTimestamp
import java.security.SecureRandom
import java.util.Collections
import java.util.concurrent.ConcurrentHashMap

@JvmInline
value class EpochId(val value: Long)

/** Kernel-owned single-use Epoch Nonce for anti-replay enforcement. */
@ConsistentCopyVisibility
data class EpochNonce private constructor(
    val epoch: EpochId,
    val nonceValue: String,
    val timestamp: KernelTimestamp
) {
    companion object {
        private val consumedNonces = ConcurrentHashMap.newKeySet<String>()
        private val secureRandom = SecureRandom()

        internal fun generate(epoch: EpochId = EpochId(1L), timestamp: KernelTimestamp = KernelTimestamp(System.currentTimeMillis())): EpochNonce {
            val randomBytes = ByteArray(32).also(secureRandom::nextBytes)
            val nonceHex = randomBytes.joinToString("") { "%02x".format(it) }
            return EpochNonce(epoch, nonceHex, timestamp)
        }

        fun isConsumed(nonceHex: String): Boolean = consumedNonces.contains(nonceHex)

        internal fun consume(nonceHex: String): Boolean = consumedNonces.add(nonceHex)

        fun clearConsumedForTesting() {
            consumedNonces.clear()
            AtomicReceiptLedger.resetForTesting()
        }
    }
}

/**
 * Immutable binding linking an action proposal to the verified blueprint snapshot.
 * The observation collection is copied before it becomes externally readable.
 */
class SnapshotBinding(
    val blueprintDigest: String,
    observationDigests: List<String>,
    val falsificationTraceDigest: String,
    val snapshotDigest: String
) {
    val observationDigests: List<String> =
        Collections.unmodifiableList(observationDigests.toList())

    val observationDigestsReadOnly: List<String>
        get() = observationDigests

    init {
        require(blueprintDigest.isNotBlank()) { "Blueprint digest cannot be blank." }
        require(snapshotDigest.isNotBlank()) { "Snapshot digest cannot be blank." }
    }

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

    operator fun component1(): String = blueprintDigest
    operator fun component2(): List<String> = observationDigests
    operator fun component3(): String = falsificationTraceDigest
    operator fun component4(): String = snapshotDigest

    override fun equals(other: Any?): Boolean =
        this === other || (
            other is SnapshotBinding &&
                blueprintDigest == other.blueprintDigest &&
                observationDigests == other.observationDigests &&
                falsificationTraceDigest == other.falsificationTraceDigest &&
                snapshotDigest == other.snapshotDigest
            )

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

/** Immutable rejection record retaining the state transition evidence. */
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
