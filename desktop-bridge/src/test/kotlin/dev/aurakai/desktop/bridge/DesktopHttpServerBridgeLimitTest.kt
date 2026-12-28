package dev.aurakai.desktop.bridge

import dev.aurakai.kernel.domain.GateResult
import java.net.HttpURLConnection
import java.net.ServerSocket
import java.net.URI
import kotlin.test.Test
import kotlin.test.assertEquals

class DesktopHttpServerBridgeLimitTest {
    @Test
    fun `request body larger than one mebibyte is rejected`() {
        val port = ServerSocket(0).use { it.localPort }
        val channel = object : KernelIngressChannel {
            override fun evaluatePayload(payload: NexusIngressPayload): GateResult =
                error("Oversized request must not reach evaluation.")

            override fun dispatchJson(jsonString: String): String =
                error("Oversized request must not reach dispatch.")
        }
        val bridge = DesktopHttpServerBridge(channel, port)
        bridge.start()
        try {
            val connection = URI("http://127.0.0.1:$port/kernel/evaluate").toURL()
                .openConnection() as HttpURLConnection
            connection.requestMethod = "POST"
            connection.doOutput = true
            connection.setRequestProperty("Content-Type", "application/json")
            connection.setFixedLengthStreamingMode(1_048_577)
            connection.outputStream.use { it.write(ByteArray(1_048_577) { 0x20 }) }
            assertEquals(413, connection.responseCode)
            connection.disconnect()
        } finally {
            bridge.stop()
        }
    }
}
