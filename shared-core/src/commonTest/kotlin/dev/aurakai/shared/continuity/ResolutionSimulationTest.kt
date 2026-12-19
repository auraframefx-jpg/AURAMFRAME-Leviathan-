package dev.aurakai.shared.continuity

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ResolutionSimulationTest {
    private val provenance = ContinuityId("prov-1")
    private fun record(id: String) = ParticipationRecord(
        id = ContinuityId(id),
        participantId = ContinuityId("person-1"),
        eventId = ContinuityId("event-2024"),
        schoolId = ContinuityId("school-1"),
        eventYear = 2024,
        rawSourceRecord = "raw:$id",
        provenanceId = provenance
    )

    @Test
    fun acceptsExactPartitionWithoutMutatingSourceRecords() {
        val source = listOf(record("r1"), record("r2"), record("r3"))
        val before = source.toList()
        val result = ResolutionSimulator.simulate(
            source,
            RecordPartition(listOf(
                listOf(ContinuityId("r1"), ContinuityId("r2")),
                listOf(ContinuityId("r3"))
            ))
        )
        assertTrue(result.valid)
        assertTrue(result.sourceRecordsPreserved)
        assertEquals(before, source)
        assertEquals("NONE", result.authorityEffect)
    }

    @Test
    fun rejectsMissingRecords() {
        val result = ResolutionSimulator.simulate(
            listOf(record("r1"), record("r2")),
            RecordPartition(listOf(listOf(ContinuityId("r1"))))
        )
        assertFalse(result.valid)
        assertEquals(listOf(ContinuityId("r2")), result.missingRecordIds)
    }

    @Test
    fun rejectsDuplicateAndUnknownAssignments() {
        val result = ResolutionSimulator.simulate(
            listOf(record("r1")),
            RecordPartition(listOf(listOf(
                ContinuityId("r1"),
                ContinuityId("r1"),
                ContinuityId("ghost")
            )))
        )
        assertFalse(result.valid)
        assertEquals(listOf(ContinuityId("r1")), result.duplicateRecordIds)
        assertEquals(listOf(ContinuityId("ghost")), result.unknownRecordIds)
    }

    @Test
    fun rejectsDuplicateSourceIds() {
        val result = ResolutionSimulator.simulate(
            listOf(record("r1"), record("r1")),
            RecordPartition(listOf(listOf(ContinuityId("r1"))))
        )
        assertFalse(result.valid)
    }
}
