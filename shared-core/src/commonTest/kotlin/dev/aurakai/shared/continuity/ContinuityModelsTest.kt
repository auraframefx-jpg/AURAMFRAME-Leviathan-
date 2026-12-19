package dev.aurakai.shared.continuity

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ContinuityModelsTest {
    @Test
    fun preservesExactIdentityAndAliasSpellings() {
        val provenance = ContinuityId("source-1")
        val alias = IdentityAlias(
            id = ContinuityId("alias-1"),
            rawValue = "Я",
            kind = AliasKind.ALTERNATE_SPELLING,
            provenanceId = provenance
        )
        val identity = EntityIdentity(
            id = ContinuityId("entity-1"),
            kind = EntityKind.AGENT,
            canonicalLabel = "aЯ",
            aliases = listOf(alias)
        )

        assertEquals("aЯ", identity.canonicalLabel)
        assertEquals("Я", identity.aliases.single().rawValue)
        assertEquals("aЯ", identity.canonicalLabel)
        assertEquals("Я", alias.rawValue)
    }

    @Test
    fun retainsAnnualRecordsAsSeparateHistoricalObservations() {
        val p = ContinuityId("prov")
        val participant = ContinuityId("person-1")
        val school = ContinuityId("school-1")
        val records = listOf(2023, 2024, 2025).map { year ->
            ParticipationRecord(
                id = ContinuityId("record-$year"),
                participantId = participant,
                eventId = ContinuityId("event-$year"),
                schoolId = school,
                eventYear = year,
                rawSourceRecord = "source-row-$year",
                provenanceId = p
            )
        }

        assertEquals(listOf(2023, 2024, 2025), records.map { it.eventYear })
        assertEquals(3, records.map { it.id }.distinct().size)
        assertEquals(listOf("source-row-2023", "source-row-2024", "source-row-2025"),
            records.map { it.rawSourceRecord })
    }

    @Test
    fun rejectsInvertedAliasAndAffiliationIntervals() {
        assertFailsWith<IllegalArgumentException> {
            IdentityAlias(
                id = ContinuityId("alias"),
                rawValue = "old name",
                kind = AliasKind.HISTORICAL_NAME,
                provenanceId = ContinuityId("prov"),
                validFromEpochMs = 20,
                validToEpochMs = 10
            )
        }
        assertFailsWith<IllegalArgumentException> {
            AffiliationInterval(
                subjectId = ContinuityId("person"),
                organizationId = ContinuityId("school"),
                validFromEpochMs = 20,
                validToEpochMs = 10,
                provenanceId = ContinuityId("prov")
            )
        }
    }
}
