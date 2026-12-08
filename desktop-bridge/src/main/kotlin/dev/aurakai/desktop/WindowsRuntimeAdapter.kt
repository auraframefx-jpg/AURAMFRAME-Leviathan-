package dev.aurakai.desktop

import dev.aurakai.shared.HostPlatform
import dev.aurakai.shared.RuntimeDescriptor

/**
 * JVM-side adapter. Platform detection stays at the host boundary;
 * the shared contract receives an explicit, descriptive value.
 */
class WindowsRuntimeAdapter(
    private val productName: String = "A.U.R.A.K.A.I. PHOENIX",
    private val version: String = "0.1.0-alpha"
) {
    fun describeHost(): RuntimeDescriptor {
        val osName = System.getProperty("os.name", "").lowercase()
        val platform = when {
            osName.contains("win") -> HostPlatform.WINDOWS
            osName.contains("mac") || osName.contains("darwin") -> HostPlatform.MACOS
            osName.contains("linux") -> HostPlatform.LINUX
            else -> HostPlatform.UNKNOWN
        }
        return RuntimeDescriptor(productName, version, platform)
    }
}
