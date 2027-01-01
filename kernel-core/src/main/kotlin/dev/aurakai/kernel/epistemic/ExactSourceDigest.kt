package dev.aurakai.kernel.epistemic

import java.security.MessageDigest

/**
 * Versioned, lossless digest of JVM UTF-16 code units.
 *
 * This preserves unpaired surrogates exactly; it does not claim the input is valid
 * Unicode scalar text. The digest is integrity metadata, not authenticity or truth.
 */
internal object ExactSourceDigest {
    private val domain = "AURAKAI-UTF16BE-v1\u0000".toByteArray(Charsets.US_ASCII)

    fun sha256(value: String): String {
        val bytes = ByteArray(domain.size + value.length * 2)
        domain.copyInto(bytes)
        var offset = domain.size
        for (unit in value) {
            val codeUnit = unit.code
            bytes[offset++] = (codeUnit ushr 8).toByte()
            bytes[offset++] = codeUnit.toByte()
        }
        val digest = MessageDigest.getInstance("SHA-256").digest(bytes)
        return digest.joinToString("") { byte -> "%02x".format(byte) }
    }
}
