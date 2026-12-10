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

    private fun replaceYamlList(source: String, field: String, replacement: String): String {
        val block = Regex("(?ms)^    " + Regex.escape(field) + ":\n(?:      - .*\n)+")
        assertTrue(block.containsMatchIn(source), "Expected source list field was not found: $field")
        return source.replaceFirst(block, replacement)
    }

    @Test
    fun dec001GuardCollectionShapeIsReportedWithoutCoercion() {
        val source = registry()
        val cases = listOf(
            "" to "missing",
            "    unicode_case_guards_dec_001: null\n" to "null",
            "    unicode_case_guards_dec_001: \"not-an-array\"\n" to "string",
            "    unicode_case_guards_dec_001: {}\n" to "object",
            "    unicode_case_guards_dec_001: 7\n" to "number",
            "    unicode_case_guards_dec_001: true\n" to "boolean",
        )
        cases.forEach { (replacement, observed) ->
            val malformed = replaceYamlList(source, "unicode_case_guards_dec_001", replacement)
            val finding = validate(malformed).findings.single { it.id == "UNICODE-GUARD-ARRAY-001" }
            assertEquals(observed, finding.observed)
            assertEquals(FindingSeverity.ERROR, finding.severity)
            assertEquals("NONE", finding.authorityEffect)
        }
    }

    @Test
    fun unresolvedCollectionShapeIsReportedWithoutInferringSymbols() {
        val source = registry()
        val cases = listOf(
            "" to "missing",
            "    unresolved_and_proposed_tokens: null\n" to "null",
            "    unresolved_and_proposed_tokens: \"not-an-array\"\n" to "string",
            "    unresolved_and_proposed_tokens: {}\n" to "object",
            "    unresolved_and_proposed_tokens: 7\n" to "number",
            "    unresolved_and_proposed_tokens: true\n" to "boolean",
        )
        cases.forEach { (replacement, observed) ->
            val malformed = replaceYamlList(source, "unresolved_and_proposed_tokens", replacement)
            val finding = validate(malformed).findings.single { it.id == "SEM-UNRESOLVED-SHAPE-001" }
            assertEquals(observed, finding.observed)
            assertEquals(FindingSeverity.ERROR, finding.severity)
            assertEquals("NONE", finding.authorityEffect)
        }
    }

    @Test
    fun malformedUnresolvedRecordsAreNotCoercedIntoSymbolsOrStatuses() {
        val malformed = replaceYamlList(
            registry(),
            "unresolved_and_proposed_tokens",
            """    unresolved_and_proposed_tokens:
      - {token: 123, status: "UNRESOLVED"}
      - {token: "Ò", status: 7}
"""
        )
        val findings = validate(malformed).findings
        assertTrue(findings.any {
            it.id == "SEM-UNRESOLVED-TOKEN-001" && it.observed == "number"
        })
        assertTrue(findings.any {
            it.id == "SEM-UNRESOLVED-STATUS-002" && it.observed == "number"
        })
        assertFalse(findings.any { it.id == "SEM-UNRESOLVED-001" })
    }

    @Test
    fun knownExtensionFieldsRemainAllowedWhileKnownFieldsAreTyped() {
        val extended = registry().replaceFirst(
            "  schema_version: \"1.1-draft\"",
            "  schema_version: \"1.1-draft\"\n  recovery_extension: \"retain-verbatim\""
        )
        val report = validate(extended)
        assertFalse(report.findings.any { it.id.startsWith("STRUCT-SCHEMA-") })
        assertTrue(report.findings.any { it.id == "REG-COUNTERPART-001" })
        assertTrue(report.findings.any { it.id == "SEM-PROVENANCE-001" })
        assertEquals("NONE", report.authorityEffect)
    }


    @Test
    fun provisionalReductionWithoutResultRemainsExplicitAndSchemaValid() {
        val source = registry()
        assertTrue(source.contains("source: \"GRCHNMOILUBA\", status: \"provisional\""))
        val report = validate(source)
        assertFalse(report.findings.any { it.id.startsWith("STRUCT-SCHEMA-") })
        assertTrue(report.findings.any { it.id == "SEM-PROVENANCE-001" })
        assertEquals("NONE", report.authorityEffect)
    }

}
