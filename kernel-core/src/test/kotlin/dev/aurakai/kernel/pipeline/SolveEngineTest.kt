package dev.aurakai.kernel.pipeline

import dev.aurakai.kernel.epistemic.KernelTimestamp
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class SolveEngineTest {

    @Test
    fun `source digest uses versioned UTF-16 code-unit serialization`() {
        val record = SolveEngine().solve(
            rawInput = "abc",
            sourceId = "test",
            timestamp = KernelTimestamp(0L)
        )

        assertEquals(
            "203a0ea609c6b216f9c96a227a1c61156acc43e21c3a3d9d7420921fc60bf95a",
            record.provenance.sourceDigest.value
        )
    }

    @Test
    fun `source digest distinguishes malformed surrogate units and valid supplementary text`() {
        val inputs = listOf("\uD800", "\uDC00", "\uD83D\uDE00", "\uFFFD")
        val digests = inputs.mapIndexed { index, input ->
            SolveEngine().solve(input, "source-$index", KernelTimestamp(0L))
                .provenance.sourceDigest.value
        }

        assertEquals(inputs.size, digests.toSet().size)
        inputs.indices.forEach { index ->
            val record = SolveEngine().solve(inputs[index], "preserve-$index", KernelTimestamp(0L))
            assertEquals(inputs[index], record.payload)
            assertEquals(inputs[index], record.provenance.rawOriginalValue)
        }
    }
}
