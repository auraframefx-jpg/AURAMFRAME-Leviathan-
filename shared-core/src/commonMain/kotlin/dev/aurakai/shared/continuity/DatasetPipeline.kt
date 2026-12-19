package dev.aurakai.shared.continuity

/**
 * Incremental line framing for decoded text chunks. Byte decoding, charset selection,
 * and source-specific parsing remain platform/source adapters. Line contents are not
 * trimmed, case-folded, normalized, or otherwise rewritten.
 */
class StreamingLineParser {
    private var tail: String = ""

    fun push(chunk: String): List<String> {
        if (chunk.isEmpty()) return emptyList()
        val input = tail + chunk
        val lines = mutableListOf<String>()
        var start = 0
        var end = input.indexOf('\n')
        while (end >= 0) {
            lines += input.substring(start, end)
            start = end + 1
            end = input.indexOf('\n', start)
        }
        tail = input.substring(start)
        return lines
    }

    fun finish(): List<String> {
        if (tail.isEmpty()) return emptyList()
        val finalLine = tail
        tail = ""
        return listOf(finalLine)
    }

    fun reset() {
        tail = ""
    }
}

data class PageRequest(val page: Int = 1, val perPage: Int = 20) {
    init {
        require(page >= 1) { "page must be >= 1" }
        require(perPage in 1..100) { "perPage must be in 1..100" }
    }

    val offset: Int get() = (page - 1) * perPage
}

data class VersionedPage<T>(
    val datasetVersion: String,
    val page: Int,
    val perPage: Int,
    val total: Int,
    val totalPages: Int,
    val items: List<T>
)

object VersionedPager {
    fun <T> page(
        datasetVersion: String,
        allItems: List<T>,
        request: PageRequest
    ): VersionedPage<T> {
        require(datasetVersion.isNotBlank())
        val total = allItems.size
        val totalPages = if (total == 0) 0 else (total + request.perPage - 1) / request.perPage
        val items = allItems.drop(request.offset).take(request.perPage)
        return VersionedPage(
            datasetVersion = datasetVersion,
            page = request.page,
            perPage = request.perPage,
            total = total,
            totalPages = totalPages,
            items = items
        )
    }

    fun requireSameSnapshot(expectedVersion: String, actualVersion: String) {
        require(expectedVersion == actualVersion) {
            "Dataset snapshot changed during query: expected=$expectedVersion actual=$actualVersion"
        }
    }
}
