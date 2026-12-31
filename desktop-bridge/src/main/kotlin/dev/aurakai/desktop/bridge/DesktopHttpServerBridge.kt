package dev.aurakai.desktop.bridge

import com.sun.net.httpserver.HttpExchange
import com.sun.net.httpserver.HttpServer
import dev.aurakai.kernel.engine.CognitiveKernel
import java.net.InetSocketAddress
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

/**
 * Loopback-only host transport for the platform-independent ingress channel.
 * Requests are bounded and malformed input receives a generic error response.
 */
class DesktopHttpServerBridge(
    private val channel: KernelIngressChannel,
    private val port: Int = 8990
) {
    constructor(kernel: CognitiveKernel, port: Int = 8990) : this(DesktopKernelDispatcher(kernel), port)

    private var server: HttpServer? = null
    private var requestExecutor: ExecutorService? = null

    val isRunning: Boolean
        get() = server != null

    fun start() {
        check(server == null) { "Desktop bridge is already running." }
        val executor = Executors.newFixedThreadPool(4)
        try {
            val candidate = HttpServer.create(InetSocketAddress("127.0.0.1", port), 0)
            candidate.createContext("/kernel/evaluate") { exchange ->
                handleRequest(exchange)
            }
            candidate.executor = executor
            candidate.start()
            requestExecutor = executor
            server = candidate
        } catch (failure: Exception) {
            executor.shutdownNow()
            throw failure
        }
    }

    private fun handleRequest(exchange: HttpExchange) {
        exchange.use {
            if (!exchange.requestMethod.equals("POST", ignoreCase = true)) {
                respond(exchange, 405, """{"error":"method not allowed"}""")
                return
            }
            val contentType = exchange.requestHeaders.getFirst("Content-Type").orEmpty()
            if (!contentType.substringBefore(';').trim().equals("application/json", ignoreCase = true)) {
                respond(exchange, 415, """{"error":"content type must be application/json"}""")
                return
            }
            val declaredLength = exchange.requestHeaders.getFirst("Content-Length")?.toLongOrNull()
            if (declaredLength != null && declaredLength > MAX_REQUEST_BYTES) {
                respond(exchange, 413, """{"error":"request body too large"}""")
                return
            }
            try {
                val bytes = exchange.requestBody.use { it.readNBytes(MAX_REQUEST_BYTES + 1) }
                if (bytes.size > MAX_REQUEST_BYTES) {
                    respond(exchange, 413, """{"error":"request body too large"}""")
                    return
                }
                val response = channel.dispatchJson(bytes.decodeToString())
                respond(exchange, 200, response)
            } catch (_: Exception) {
                respond(exchange, 400, """{"error":"invalid request"}""")
            }
        }
    }

    private fun respond(exchange: HttpExchange, status: Int, body: String) {
        val bytes = body.encodeToByteArray()
        exchange.responseHeaders.set("Content-Type", "application/json; charset=utf-8")
        exchange.sendResponseHeaders(status, bytes.size.toLong())
        exchange.responseBody.use { it.write(bytes) }
    }

    fun stop() {
        server?.stop(0)
        server = null
        requestExecutor?.shutdownNow()
        requestExecutor = null
    }

    private companion object {
        const val MAX_REQUEST_BYTES = 1_048_576
    }
}
