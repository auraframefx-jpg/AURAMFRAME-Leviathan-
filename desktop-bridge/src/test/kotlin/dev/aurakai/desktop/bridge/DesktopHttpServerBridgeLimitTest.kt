package dev.aurakai.desktop.bridge

import dev.aurakai.kernel.domain.GateResult
import java.net.ServerSocket
import java.net.Socket
import java.nio.charset.StandardCharsets
import kotlin.test.Test
import kotlin.test.assertEquals

class DesktopHttpServerBridgeLimitTest {
    private fun createBridge(port: Int): DesktopHttpServerBridge {
        val channel = object : KernelIngressChannel {
            override fun evaluatePayload(payload: NexusIngressPayload): GateResult =
                error("Oversized request must not reach evaluation.")

            override fun dispatchJson(jsonString: String): String =
                error("Oversized request must not reach dispatch.")
        }
        return DesktopHttpServerBridge(channel, port)
    }

    private fun sendRequest(port: Int, headers: String, body: ByteArray? = null): Int =
        Socket("127.0.0.1", port).use { socket ->
            socket.soTimeout = 5_000
            val output = socket.getOutputStream()
            output.write(headers.toByteArray(StandardCharsets.US_ASCII))
            if (body != null) {
                output.write(body.size.toString(16).uppercase().toByteArray(StandardCharsets.US_ASCII))
                output.write("\r\n".toByteArray(StandardCharsets.US_ASCII))
                output.write(body)
                output.write("\r\n0\r\n\r\n".toByteArray(StandardCharsets.US_ASCII))
            }
            output.flush()
            val statusLine = socket.getInputStream()
                .bufferedReader(StandardCharsets.ISO_8859_1)
                .readLine()
                ?: error("Server closed without an HTTP response.")
            statusLine.split(' ').getOrNull(1)?.toInt()
                ?: error("Invalid HTTP status line: $statusLine")
        }

    @Test
    fun `declared content length above one mebibyte is rejected before body read`() {
        val port = ServerSocket(0).use { it.localPort }
        val bridge = createBridge(port)
        bridge.start()
        try {
            val headers = "POST /kernel/evaluate HTTP/1.1\r\n" +
                "Host: 127.0.0.1:$port\r\n" +
                "Content-Type: application/json\r\n" +
                "Content-Length: 1048577\r\n" +
                "Connection: close\r\n\r\n"
            assertEquals(413, sendRequest(port, headers))
        } finally {
            bridge.stop()
        }
    }

    @Test
    fun `chunked body above one mebibyte is rejected after bounded read`() {
        val port = ServerSocket(0).use { it.localPort }
        val bridge = createBridge(port)
        bridge.start()
        try {
            val headers = "POST /kernel/evaluate HTTP/1.1\r\n" +
                "Host: 127.0.0.1:$port\r\n" +
                "Content-Type: application/json\r\n" +
                "Transfer-Encoding: chunked\r\n" +
                "Connection: close\r\n\r\n"
            val body = ByteArray(1_048_577) { 0x20 }
            assertEquals(413, sendRequest(port, headers, body))
        } finally {
            bridge.stop()
        }
    }
}
