package dev.aurakai.shared

/**
 * Platform-neutral description of the running host.
 *
 * This is descriptive metadata only. It does not grant permissions,
 * establish evidence, or authorize host actions.
 */
enum class HostPlatform {
    WINDOWS,
    MACOS,
    IOS,
    ANDROID,
    LINUX,
    UNKNOWN
}

data class RuntimeDescriptor(
    val productName: String,
    val version: String,
    val hostPlatform: HostPlatform
) {
    init {
        require(productName.isNotBlank()) { "productName must not be blank" }
        require(version.isNotBlank()) { "version must not be blank" }
    }

    fun displayLabel(): String = "$productName $version · $hostPlatform"
}
