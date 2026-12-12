package dev.aurakai.language.registry

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.nio.file.Files
import java.nio.file.Path

class RegistryValidatorContractTest {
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
    fun `unresolved source tokens produce explicit findings without inferred mappings`() {
        val yaml = Files.readString(Path.of(
            "tools/mt-reg-validator/registry/metarunistic-glyphography-1.1-draft.yaml"
        ))
        val schema = Files.readString(Path.of(
            "tools/mt-reg-validator/schema/mt-registry.schema.json"
        ))
        val report = MtRegistryValidator().validate(yaml, schema)
        val unresolved = report.findings.filter { it.id.startsWith("SEM-UNRESOLVED-") }

        assertEquals(setOf("Ò", "ö", "ó"), unresolved.map {
            it.observed.substringBefore(" | status=")
        }.toSet())
        assertTrue(unresolved.any { it.observed.contains("status=UNRESOLVED") })
        assertTrue(unresolved.all { it.severity == FindingSeverity.WARNING })
        assertTrue(unresolved.all { it.authorityEffect == "NONE" })
    }

    @Test
    fun `missing DEC-001 guard array produces an identity finding`() {
        val yaml = Files.readString(Path.of(
            "tools/mt-reg-validator/registry/metarunistic-glyphography-1.1-draft.yaml"
        ))
        val schema = Files.readString(Path.of(
            "tools/mt-reg-validator/schema/mt-registry.schema.json"
        ))
        val withoutGuards = yaml.replace(
            Regex("(?ms)^    unicode_case_guards_dec_001:\\n(?:      - .*\\n)+"),
            ""
        )
        assertTrue(withoutGuards != yaml)

        val report = MtRegistryValidator().validate(withoutGuards, schema)
        val finding = report.findings.single { it.id == "UNICODE-GUARD-ARRAY-001" }
        assertEquals(
            "/specification_registry/reg_02_04_runes_and_operators/unicode_case_guards_dec_001",
            finding.sourcePath
        )
        assertEquals("missing", finding.observed)
        assertEquals(FindingSeverity.ERROR, finding.severity)
    }

    private fun replaceGuardCollection(yaml: String, replacement: String): String =
        yaml.replace(
            Regex("(?ms)^    unicode_case_guards_dec_001:\\n(?:      - .*\\n)+"),
            replacement
        )

    @Test
    fun `explicit null DEC-001 guard collection is reported distinctly`() {
        val yaml = Files.readString(Path.of(
            "tools/mt-reg-validator/registry/metarunistic-glyphography-1.1-draft.yaml"
        ))
        val schema = Files.readString(Path.of(
            "tools/mt-reg-validator/schema/mt-registry.schema.json"
        ))
        val withNull = replaceGuardCollection(yaml, "    unicode_case_guards_dec_001: null\\n")

        val finding = MtRegistryValidator().validate(withNull, schema).findings
            .single { it.id == "UNICODE-GUARD-ARRAY-001" }
        assertEquals("null", finding.observed)
        assertEquals(
            "/specification_registry/reg_02_04_runes_and_operators/unicode_case_guards_dec_001",
            finding.sourcePath
        )
        assertEquals(FindingSeverity.ERROR, finding.severity)
        assertEquals("NONE", finding.authorityEffect)
    }

    @Test
    fun `wrong-type DEC-001 guard collection reports its observed node type`() {
        val yaml = Files.readString(Path.of(
            "tools/mt-reg-validator/registry/metarunistic-glyphography-1.1-draft.yaml"
        ))
        val schema = Files.readString(Path.of(
            "tools/mt-reg-validator/schema/mt-registry.schema.json"
        ))
        val withWrongType = replaceGuardCollection(yaml, "    unicode_case_guards_dec_001: wrong-type\\n")

        val finding = MtRegistryValidator().validate(withWrongType, schema).findings
            .single { it.id == "UNICODE-GUARD-ARRAY-001" }
        assertEquals("type=STRING", finding.observed)
        assertEquals(
            "/specification_registry/reg_02_04_runes_and_operators/unicode_case_guards_dec_001",
            finding.sourcePath
        )
        assertEquals(FindingSeverity.ERROR, finding.severity)
        assertEquals("NONE", finding.authorityEffect)
    }

}

