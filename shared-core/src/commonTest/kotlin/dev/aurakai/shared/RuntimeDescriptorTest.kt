package dev.aurakai.shared

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class RuntimeDescriptorTest {
    @Test
    fun preservesHostIdentityWithoutInferringAuthority() {
        val descriptor = RuntimeDescriptor(
            productName = "A.U.R.A.K.A.I. PHOENIX",
            version = "0.1.0-alpha",
            hostPlatform = HostPlatform.WINDOWS
        )

        assertEquals("A.U.R.A.K.A.I. PHOENIX 0.1.0-alpha · WINDOWS", descriptor.displayLabel())
        assertEquals(HostPlatform.WINDOWS, descriptor.hostPlatform)
    }

    @Test
    fun rejectsBlankProductName() {
        assertFailsWith<IllegalArgumentException> {
            RuntimeDescriptor("", "0.1.0-alpha", HostPlatform.UNKNOWN)
        }
    }

    @Test
    fun rejectsBlankVersion() {
        assertFailsWith<IllegalArgumentException> {
            RuntimeDescriptor("A.U.R.A.K.A.I.", " ", HostPlatform.UNKNOWN)
        }
    }
}
