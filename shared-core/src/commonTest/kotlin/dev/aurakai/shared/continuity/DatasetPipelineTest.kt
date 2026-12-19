package dev.aurakai.shared.continuity

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class DatasetPipelineTest {
    @Test
    fun preservesLinesAcrossArbitraryTextChunks() {
        val parser = StreamingLineParser()
        val lines = parser.push("alpha\nbet") +
            parser.push("a\ngamma") +
            parser.finish()
        assertEquals(listOf("alpha", "beta", "gamma"), lines)
    }

    @Test
    fun preservesWhitespaceAndUnicodeExactly() {
        val parser = StreamingLineParser()
        val lines = parser.push(" Я ≠ R \n")
        assertEquals(listOf(" Я ≠ R "), lines)
    }

    @Test
    fun pagesAreBoundToDatasetVersion() {
        val page = VersionedPager.page(
            datasetVersion = "sha256:fixture",
            allItems = (1..7).toList(),
            request = PageRequest(page = 2, perPage = 3)
        )
        assertEquals(listOf(4, 5, 6), page.items)
        assertEquals(3, page.totalPages)
        VersionedPager.requireSameSnapshot("sha256:fixture", page.datasetVersion)
        assertFailsWith<IllegalArgumentException> {
            VersionedPager.requireSameSnapshot("old", "new")
        }
    }
}
