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
    fun `strict Choreographia and REG-01 schemas accept the complete supplied source shape`() {
        val report = validate()

        assertFalse(report.findings.any { it.id.startsWith("STRUCT-SCHEMA-") })
        assertTrue(report.findings.any { it.id == "SEM-PROVENANCE-001" })
    }

    @Test
    fun `unknown fields are reported without rewriting source or losing source digest`() {
        val original = registry()
        val originalReport = validate(original)
        val mutated = original.replaceFirst(
            "    parent: \"MetaRunisticGlyphography\"",
            "    parent: \"MetaRunisticGlyphography\"\n    unregistered_probe: \"retain-me\""
        )
        assertTrue(mutated != original)
        assertFalse(original.contains("unregistered_probe"))

        val report = validate(mutated)
        val structuralFindings = report.findings.filter { it.id.startsWith("STRUCT-SCHEMA-") }
        assertTrue(structuralFindings.isNotEmpty(), report.findings.toString())
        assertTrue(
            structuralFindings.any { it.observed.contains("unregistered_probe") },
            structuralFindings.toString()
        )
        assertTrue(report.sourceSha256 != originalReport.sourceSha256)
        assertTrue(original.contains("parent: \"MetaRunisticGlyphography\""))
        assertEquals("NONE", report.authorityEffect)
        assertTrue(report.findings.all { it.authorityEffect == "NONE" })
    }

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
    private fun replaceGuardCollection(yaml: String, replacement: String): String =
        yaml.replace(
            Regex("(?ms)^    unicode_case_guards_dec_001:\n(?:      - .*\n)+"),
            replacement
        )

    @Test
    fun `missing DEC-001 guard collection is reported explicitly`() {
        val withoutGuards = replaceGuardCollection(registry(), "")
        assertTrue(withoutGuards != registry())
        val finding = validate(withoutGuards).findings
            .single { it.id == "UNICODE-GUARD-ARRAY-001" }
        assertEquals("missing", finding.observed)
        assertEquals(
            "/specification_registry/reg_02_04_runes_and_operators/unicode_case_guards_dec_001",
            finding.sourcePath
        )
        assertEquals(FindingSeverity.ERROR, finding.severity)
        assertEquals("NONE", finding.authorityEffect)
    }

    @Test
    fun `explicit null DEC-001 guard collection is reported distinctly`() {
        val withNull = replaceGuardCollection(
            registry(),
            "    unicode_case_guards_dec_001: null\n"
        )
        val finding = validate(withNull).findings
            .single { it.id == "UNICODE-GUARD-ARRAY-001" }
        assertEquals("null", finding.observed)
        assertEquals(FindingSeverity.ERROR, finding.severity)
        assertEquals("NONE", finding.authorityEffect)
    }

    @Test
    fun `wrong-type DEC-001 guard collection reports observed node type`() {
        val withWrongType = replaceGuardCollection(
            registry(),
            "    unicode_case_guards_dec_001: wrong-type\n"
        )
        val finding = validate(withWrongType).findings
            .single { it.id == "UNICODE-GUARD-ARRAY-001" }
        assertEquals("type=STRING", finding.observed)
        assertEquals(FindingSeverity.ERROR, finding.severity)
        assertEquals("NONE", finding.authorityEffect)
    }


    private fun replaceUnresolvedCollection(yaml: String, replacement: String): String =
        yaml.replace(
            Regex("""(?ms)^    unresolved_and_proposed_tokens:\n(?:      - .*\n)+"""),
            replacement
        )

    @Test
    fun `unresolved collection shape is reported without coercion`() {
        val yaml = registry()
        val collection = Regex("""(?ms)^    unresolved_and_proposed_tokens:\n(?:      - .*\n)+""")
        assertTrue(collection.containsMatchIn(yaml))
        val cases = listOf(
            "" to "missing",
            "    unresolved_and_proposed_tokens: null\n" to "null",
            "    unresolved_and_proposed_tokens: \"not-an-array\"\n" to "string",
            "    unresolved_and_proposed_tokens: {}\n" to "object",
            "    unresolved_and_proposed_tokens: 7\n" to "number",
            "    unresolved_and_proposed_tokens: true\n" to "boolean",
        )
        cases.forEach { (replacement, observed) ->
            val malformed = yaml.replaceFirst(collection, replacement)
            assertTrue(malformed != yaml)
            val finding = validate(malformed).findings.single { it.id == "SEM-UNRESOLVED-SHAPE-001" }
            assertEquals(observed, finding.observed)
            assertEquals(FindingSeverity.ERROR, finding.severity)
            assertEquals("NONE", finding.authorityEffect)
            assertEquals(
                "/specification_registry/skill_choreographia_001/unresolved_and_proposed_tokens",
                finding.sourcePath
            )
        }
    }

    @Test
    fun `malformed unresolved records are not coerced into symbols or statuses`() {
        val malformed = replaceUnresolvedCollection(
            registry(),
            """    unresolved_and_proposed_tokens:
      - {token: 123, status: "UNRESOLVED"}
      - {token: "Ò", status: 7}
      - "unparsed-record"
"""
        )
        val findings = validate(malformed).findings
        assertTrue(findings.any { it.id == "SEM-UNRESOLVED-TOKEN-001" && it.observed == "number" })
        assertTrue(findings.any { it.id == "SEM-UNRESOLVED-STATUS-002" && it.observed == "number" })
        assertTrue(findings.any { it.id == "SEM-UNRESOLVED-RECORD-003" && it.observed == "string" })
        assertFalse(findings.any { it.id in setOf("SEM-UNRESOLVED-001", "SEM-UNRESOLVED-002", "SEM-UNRESOLVED-003") })
        assertTrue(findings.any { it.id == "SEM-PROVENANCE-001" })
    }

}
