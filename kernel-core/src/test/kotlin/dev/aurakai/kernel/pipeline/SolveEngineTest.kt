package dev.aurakai.kernel.pipeline

import dev.aurakai.kernel.epistemic.KernelTimestamp
import kotlin.test.Test
import kotlin.test.assertEquals

class SolveEngineTest {

    @Test
    fun `source digest uses SHA-256 over exact UTF-8 input`() {
        val record = SolveEngine().solve(
            rawInput = "abc",
            sourceId = "test",
            timestamp = KernelTimestamp(0L)
        )

        assertEquals(
            "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
            record.provenance.sourceDigest.value
        )
    }
}
