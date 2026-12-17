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
    fun `DEC-001 missing collection is reported distinctly`() {
        val fractured = registry().replace(
            Regex("(?m)^    unicode_case_guards_dec_001:\n(?:      - .*\n)+"),
            ""
        )
        val report = validate(fractured)
        val finding = report.findings.single { it.id == "UNICODE-GUARD-ARRAY-MISSING-001" }
        assertEquals("missing", finding.observed)
        assertEquals(
            "/specification_registry/reg_02_04_runes_and_operators/unicode_case_guards_dec_001",
            finding.sourcePath
        )
    }

    @Test
    fun `DEC-001 explicit null is not conflated with missing`() {
        val fractured = registry().replace(
            Regex("(?m)^    unicode_case_guards_dec_001:\n(?:      - .*\n)+"),
            "    unicode_case_guards_dec_001: null\n"
        )
        val report = validate(fractured)
        val finding = report.findings.single { it.id == "UNICODE-GUARD-ARRAY-NULL-001" }
        assertEquals("null", finding.observed)
    }

    @Test
    fun `DEC-001 wrong type is reported with observed type`() {
        val fractured = registry().replace(
            Regex("(?m)^    unicode_case_guards_dec_001:\n(?:      - .*\n)+"),
            "    unicode_case_guards_dec_001: false\n"
        )
        val report = validate(fractured)
        val finding = report.findings.single { it.id == "UNICODE-GUARD-ARRAY-TYPE-001" }
        assertTrue(finding.observed.startsWith("wrong-type:BOOLEAN"))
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

    private fun replaceGuardCollection(replacement: String): String =
        registry().replace(
            Regex("(?ms)^    unicode_case_guards_dec_001:\\n(?:      - .*\\n)+"),
            replacement
        )

    @Test
    fun `missing DEC-001 guard collection is reported`() {
        val report = validate(replaceGuardCollection(""))
        val finding = report.findings.single { it.id == "UNICODE-GUARD-ARRAY-MISSING-001" }
        assertEquals("/specification_registry/reg_02_04_runes_and_operators/unicode_case_guards_dec_001", finding.sourcePath)
        assertEquals("missing", finding.observed)
        assertEquals(FindingSeverity.ERROR, finding.severity)
        assertEquals("NONE", finding.authorityEffect)
    }

    @Test
    fun `null DEC-001 guard collection is reported`() {
        val report = validate(replaceGuardCollection("    unicode_case_guards_dec_001: null\n"))
        assertEquals("null", report.findings.single { it.id == "UNICODE-GUARD-ARRAY-NULL-001" }.observed)
    }

    @Test
    fun `non-array DEC-001 guard collection is reported`() {
        val report = validate(replaceGuardCollection("    unicode_case_guards_dec_001: wrong-type\\n"))
        assertEquals("wrong-type:STRING", report.findings.single { it.id == "UNICODE-GUARD-ARRAY-TYPE-001" }.observed)
    }


    @Test
    fun `missing guard finding is deterministic and source remains unchanged`() {
        val original = registry()
        val fractured = replaceGuardCollection("")
        val first = validate(fractured)
        val second = validate(fractured)

        assertEquals(original, registry())
        assertEquals(first.sourceSha256, second.sourceSha256)
        assertEquals(first.findings, second.findings)
        assertEquals(
            first.findings.single { it.id == "UNICODE-GUARD-ARRAY-MISSING-001" },
            second.findings.single { it.id == "UNICODE-GUARD-ARRAY-MISSING-001" }
        )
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
            .single { it.id == "UNICODE-GUARD-ARRAY-MISSING-001" }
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
            .single { it.id == "UNICODE-GUARD-ARRAY-NULL-001" }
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
            .single { it.id == "UNICODE-GUARD-ARRAY-TYPE-001" }
        assertEquals("wrong-type:STRING", finding.observed)
        assertEquals(FindingSeverity.ERROR, finding.severity)
        assertEquals("NONE", finding.authorityEffect)
    }

}
