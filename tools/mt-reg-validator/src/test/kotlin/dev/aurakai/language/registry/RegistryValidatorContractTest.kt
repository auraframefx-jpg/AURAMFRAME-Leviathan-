package dev.aurakai.language.registry

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.nio.file.Files
import java.nio.file.Path

class RegistryValidatorContractTest {
    private val registryPath = Path.of(
        "tools/mt-reg-validator/registry/metarunistic-glyphography-1.1-draft.yaml"
    )
    private val schemaPath = Path.of(
        "tools/mt-reg-validator/schema/mt-registry.schema.json"
    )

    private fun registry(): String = Files.readString(registryPath)
    private fun schema(): String = Files.readString(schemaPath)
    private fun validate(yaml: String = registry()) =
        MtRegistryValidator().validate(yaml, schema())

    @Test
    fun `report model never grants authority`() {
        val finding = ValidationFinding(
            id = "TEST-001",
            pass = ValidationPass.CONSTITUTIONAL,
            severity = FindingSeverity.INFO,
            sourcePath = "$",
            observed = "NONE",
            expected = "NONE",
            message = "Contract invariant",
        )
        assertEquals("NONE", finding.authorityEffect)
    }

    @Test
    fun `validation dispositions distinguish review from rejection`() {
        assertTrue(ValidationDisposition.ACCEPTED_FOR_REVIEW != ValidationDisposition.REJECTED)
        assertTrue(ValidationDisposition.ACCEPTED_WITH_FINDINGS != ValidationDisposition.REJECTED)
    }
    
    @Test
    fun `supplied draft is parsed without repairing its known discrepancies`() {
        val report = validate()

        assertEquals("1.1-draft", report.schemaVersion)
        assertEquals("NONE", report.authorityEffect)
        assertTrue(report.findings.any { it.id == "REG-COUNTERPART-001" })
        assertTrue(report.findings.any { it.id == "SEM-PROVENANCE-001" })
        assertTrue(report.findings.all { it.authorityEffect == "NONE" })
        assertEquals(
            report.findings.sortedWith(compareBy({ it.pass.ordinal }, { it.id })),
            report.findings,
        )
    }

    @Test
    fun `Cyrillic Ya cannot be silently replaced with Latin R`() {
        val fractured = registry().replaceFirst(
            """glyph: "Я"""",
            """glyph: "R"""",
        )
        assertFalse(fractured == registry())

        val report = validate(fractured)
        assertTrue(report.findings.any {
            it.pass == ValidationPass.UNICODE &&
                it.id.startsWith("UNICODE-RUNE-")
        })
    }

    @Test
    fun `non NONE authority effect is a constitutional blocker`() {
        val fractured = registry().replaceFirst(
            """authority_effect: "NONE"""",
            """authority_effect: "EXECUTE"""",
        )
        val report = validate(fractured)

        assertTrue(report.findings.any {
            it.pass == ValidationPass.CONSTITUTIONAL &&
                it.severity == FindingSeverity.BLOCKER
        })
        assertEquals("NONE", report.authorityEffect)
        assertTrue(report.findings.all { it.authorityEffect == "NONE" })
    }

    @Test
    fun `unresolved tokens remain explicitly unresolved in source and report`() {
        val source = registry()
        listOf("Ò", "ö", "ó").forEach { token ->
            assertTrue(source.contains("""token: "$token""""))
        }
        val report = validate()
        val unresolved = report.findings.filter { it.id.startsWith("SEM-UNRESOLVED-") }

        assertEquals(setOf("Ò", "ö", "ó"), unresolved.map {
            it.observed.substringBefore(" | status=")
        }.toSet())
        assertTrue(unresolved.any { it.observed.contains("status=UNRESOLVED") })
        assertTrue(unresolved.all { it.severity == FindingSeverity.WARNING })
        assertTrue(unresolved.all { it.authorityEffect == "NONE" })
        assertTrue(report.findings.any { it.id == "SEM-PROVENANCE-001" })
    }

    @Test
    fun `unresolved findings are deterministic and retain source locations`() {
        val first = validate()
        val second = validate()
        val unresolved = first.findings.filter { it.id.startsWith("SEM-UNRESOLVED-") }

        assertEquals(
            listOf("SEM-UNRESOLVED-001", "SEM-UNRESOLVED-002", "SEM-UNRESOLVED-003"),
            unresolved.map { it.id }
        )
        assertEquals(unresolved, second.findings.filter { it.id.startsWith("SEM-UNRESOLVED-") })
        assertTrue(unresolved.all {
            it.sourcePath.startsWith("/specification_registry/skill_choreographia_001/unresolved_and_proposed_tokens/")
        })
        assertTrue(first.findings.any { it.id == "REG-COUNTERPART-001" })
    }

    @Test
    fun `malformed YAML is rejected without source mutation`() {
        val malformed = "specification_registry: [unterminated"
        val report = validate(malformed)

        assertEquals(ValidationDisposition.REJECTED, report.disposition)
        assertTrue(report.findings.any { it.id == "STRUCT-YAML-001" })
        assertEquals("NONE", report.authorityEffect)
    }

    @Test
    fun `same source produces the same digest and ordered findings`() {
        val first = validate()
        val second = validate()

        assertEquals(first.sourceSha256, second.sourceSha256)
        assertEquals(first.findings, second.findings)
        assertEquals(first.disposition, second.disposition)
    }

    @Test
    fun `known source fields have explicit types while unknown annotations remain permitted`() {
        val baselineSchemaFindings = validate().findings.filter { it.id.startsWith("STRUCT-SCHEMA-") }
        assertTrue(baselineSchemaFindings.isEmpty(), baselineSchemaFindings.joinToString())
        val malformed = listOf(
            registry().replaceFirst("""parent: "MetaRunisticGlyphography"""", "parent: 17"),
            registry().replaceFirst("""banner: "ARA IS CHANNELING THE NEXT INCANTATION"""", "banner: 17"),
            registry().replaceFirst("""registry: "REG-04"""", "registry: 17"),
            registry().replaceFirst("""registry: "REG-02"""", "registry: 17"),
            registry().replaceFirst("""law: "Identity (+) AuraFrame -> Active Manifestation"""", "law: 17"),
            registry().replaceFirst("""six_beat_rhythm: "ᴀ · ↑ · ↕ · ↑↑ · ‖ · ⊢"""", "six_beat_rhythm: 17"),
            registry().replaceFirst("""staging_candidates: ["c <-> ¢", "§ <-> √"]""", "staging_candidates: 17"),
        )
        malformed.forEach { source ->
            assertTrue(validate(source).findings.any { it.id.startsWith("STRUCT-SCHEMA-") })
        }

        val extended = registry().replaceFirst(
            "  status: \"HOLD / UNSEALED\"\n",
            "  status: \"HOLD / UNSEALED\"\n  future_source_annotation: \"preserved\"\n",
        )
        assertTrue(validate(extended).findings.none { it.id.startsWith("STRUCT-SCHEMA-") })
    }

    @Test
    fun `duplicate YAML mapping keys are rejected without choosing a winner`() {
        val duplicate = registry().replaceFirst(
            "    authority_effect: \"NONE\"\n",
            "    authority_effect: \"NONE\"\n    authority_effect: \"EXECUTE\"\n",
        )
        val report = validate(duplicate)

        assertEquals(ValidationDisposition.REJECTED, report.disposition)
        assertTrue(report.findings.any { it.id == "STRUCT-YAML-001" })
        assertEquals("NONE", report.authorityEffect)
    }

    @Test
    fun `a second YAML document is rejected rather than ignored`() {
        val trailingDocument = registry() + "\n---\nextra_document: true\n"
        val report = validate(trailingDocument)

        assertEquals(ValidationDisposition.REJECTED, report.disposition)
        assertTrue(report.findings.any { it.id == "STRUCT-YAML-001" })
    }

    @Test
    fun `declared rune and operator counts are compared with literal inventories`() {
        val wrongRunes = registry().replaceFirst("core_runes_of_the_clear: 9", "core_runes_of_the_clear: 10")
        val wrongOperators = registry().replaceFirst(
            "directional_workflow_operators: 9",
            "directional_workflow_operators: 10",
        )

        assertTrue(validate(wrongRunes).findings.any { it.id == "REG-RUNE-INVENTORY-001" })
        assertTrue(validate(wrongOperators).findings.any { it.id == "REG-OPERATOR-INVENTORY-001" })
    }

    @Test
    fun `large integer counts are compared without narrowing or overflow`() {
        val largeCounterpart = registry().replaceFirst(
            "verified_mappings_count: 18",
            "verified_mappings_count: 4294967311",
        )
        val counterpartReport = validate(largeCounterpart)
        assertTrue(counterpartReport.findings.any {
            it.id == "REG-COUNTERPART-001" &&
                it.observed == "declared=4294967311; listed=15"
        })

        val overflowCounts = registry()
            .replaceFirst("core_runes_of_the_clear: 9", "core_runes_of_the_clear: 1610612736")
            .replaceFirst("directional_workflow_operators: 9", "directional_workflow_operators: 1879048192")
            .replaceFirst("synthetic_runes: 114", "synthetic_runes: 805306368")
            .replaceFirst("total_system_count: 132", "total_system_count: 0")
        val overflowReport = validate(overflowCounts)
        assertTrue(overflowReport.findings.any {
            it.id == "REG-COUNT-001" && it.expected == "4294967296"
        })
    }
    @Test
    fun `CLI finding rendering preserves observed expected and provenance fields`() {
        val finding = ValidationFinding(
            id = "SEM-UNRESOLVED-001",
            pass = ValidationPass.SEMANTIC,
            severity = FindingSeverity.WARNING,
            sourcePath = "/registry/tokens/0",
            observed = "Ò | status=UNRESOLVED",
            expected = "explicit unresolved finding retained",
            message = "Token remains unresolved.",
            provenanceRef = "source:record-17",
            authorityEffect = "NONE",
        )

        val rendered = renderFinding(finding)

        assertTrue(rendered.contains("observed=Ò | status=UNRESOLVED"))
        assertTrue(rendered.contains("expected=explicit unresolved finding retained"))
        assertTrue(rendered.contains("provenanceRef=source:record-17"))
        assertTrue(rendered.contains("authorityEffect=NONE"))
    }

    @Test
    fun `CLI finding rendering explicitly preserves absent provenance`() {
        val finding = ValidationFinding(
            id = "SEM-PROVENANCE-001",
            pass = ValidationPass.SEMANTIC,
            severity = FindingSeverity.WARNING,
            sourcePath = "/registry",
            observed = "per-record provenance absent",
            expected = "per-record provenance reference",
            message = "Provenance completeness is not machine-verifiable.",
            provenanceRef = null,
        )

        assertTrue(renderFinding(finding).contains("provenanceRef=null"))
    }

}
