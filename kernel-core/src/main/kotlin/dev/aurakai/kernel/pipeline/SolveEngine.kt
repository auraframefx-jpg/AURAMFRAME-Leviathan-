package dev.aurakai.kernel.pipeline

import dev.aurakai.kernel.epistemic.*
import java.security.MessageDigest
import java.util.concurrent.atomic.AtomicLong

/**
 * SOLVE Engine Implementation.
 * Breaks external boundary into immutable ASH observations.
 */
class SolveEngine {

    companion object {
        private val sequence = AtomicLong(0)
    }

    fun solve(
        rawInput: String,
        sourceId: String,
        timestamp: KernelTimestamp = KernelTimestamp(System.currentTimeMillis()),
        telemetryType: TelemetryType = TelemetryType.UNCLASSIFIED
    ): AshRecord {
        require(rawInput.isNotBlank()) {
            "Blank or whitespace-only input rejected by SOLVE engine."
        }

        val seq = sequence.incrementAndGet()
        val sourceDigest = digest(rawInput)
        val provId = ProvenanceId("prov-$sourceId-${timestamp.epochMillis}-$seq")

        val provenance = Provenance(
            id = provId,
            sourceId = sourceId,
            timestamp = timestamp,
            rawOriginalValue = rawInput,
            sourceUri = "uri://kernel/$sourceId",
            methodology = "SOULSCRIPT_SOLVE",
            parentGraph = emptyList(),
            sourceDigest = Digest(sourceDigest)
        )

        val id = AshId("ash-$sourceDigest-$sourceId-${timestamp.epochMillis}-$seq")

        return AshRecord(
            id = id,
            payload = rawInput,
            provenance = provenance,
            telemetryType = telemetryType
        )
    }

    /**
     * SHA-256 over the exact UTF-8 input bytes. This is an integrity digest,
     * not proof that the source or its contents are authentic or true.
     */
    private fun digest(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256")
            .digest(input.toByteArray(Charsets.UTF_8))
        return bytes.joinToString("") { byte -> "%02x".format(byte) }
    }
}
