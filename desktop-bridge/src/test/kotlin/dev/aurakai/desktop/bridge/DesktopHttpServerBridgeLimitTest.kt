package dev.aurakai.desktop.bridge

import dev.aurakai.kernel.domain.GateResult
import java.net.ServerSocket
import java.net.Socket
import java.nio.charset.StandardCharsets
import kotlin.test.Test
import kotlin.test.assertEquals

class DesktopHttpServerBridgeLimitTest {
    @Test
    fun `declared content length above one mebibyte is rejected before upload`() {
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
            Socket("127.0.0.1", port).use { socket ->
                socket.soTimeout = 5_000
                val request = buildString {
                    append("POST /kernel/evaluate HTTP/1.1\r\n")
                    append("Host: 127.0.0.1:$port\r\n")
                    append("Content-Type: application/json\r\n")
                    append("Content-Length: 1048577\r\n")
                    append("Connection: close\r\n")
                    append("\r\n")
                }
                socket.getOutputStream().apply {
                    write(request.toByteArray(StandardCharsets.US_ASCII))
                    flush()
                }

                val statusLine = socket.getInputStream()
                    .bufferedReader(StandardCharsets.ISO_8859_1)
                    .readLine()
                val statusCode = statusLine
                    ?.split(' ')
                    ?.getOrNull(1)
                    ?.toIntOrNull()
                assertEquals(413, statusCode)
            }
        } finally {
            bridge.stop()
        }
    }
}
