package dev.aurakai.windows

import dev.aurakai.desktop.WindowsRuntimeAdapter
import dev.aurakai.shared.HostPlatform
import kotlin.test.Test
import kotlin.test.assertEquals

class WindowsHostAdapterTest {
    @Test
    fun adapterProducesDescriptiveRuntimeIdentity() {
        val descriptor = WindowsRuntimeAdapter().describeHost()

        assertEquals("A.U.R.A.K.A.I. PHOENIX", descriptor.productName)
        assertEquals("0.1.0-alpha", descriptor.version)
        // The host OS is environment-dependent; this assertion verifies a valid classification.
        kotlin.test.assertTrue(descriptor.hostPlatform in HostPlatform.entries)
    }
}
