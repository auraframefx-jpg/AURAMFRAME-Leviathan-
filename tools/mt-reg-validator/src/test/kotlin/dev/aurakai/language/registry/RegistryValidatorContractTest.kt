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

 
    @Test
    fun `unresolved collection shape is explicitly reported as missing null or wrong type`() {
        val yaml = Files.readString(Path.of(
            "tools/mt-reg-validator/registry/metarunistic-glyphography-1.1-draft.yaml"
        ))
        val schema = Files.readString(Path.of(
            "tools/mt-reg-validator/schema/mt-registry.schema.json"
        ))
        val collection = Regex("(?ms)^    unresolved_and_proposed_tokens:\\n(?:      - .*\\n)+")
        assertTrue(collection.containsMatchIn(yaml))

        val cases = listOf(
            "" to "missing",
            "    unresolved_and_proposed_tokens: null\\n" to "null",
            "    unresolved_and_proposed_tokens: \"not-an-array\"\\n" to "string",
        )
        cases.forEach { (replacement, observed) ->
            val malformed = yaml.replaceFirst(collection, replacement)
            assertTrue(malformed != yaml)
            val report = MtRegistryValidator().validate(malformed, schema)
            val finding = report.findings.single { it.id == "SEM-UNRESOLVED-SHAPE-001" }
            assertEquals(observed, finding.observed)
            assertEquals(FindingSeverity.ERROR, finding.severity)
            assertEquals("NONE", finding.authorityEffect)
            assertEquals(
                "/specification_registry/skill_choreographia_001/unresolved_and_proposed_tokens",
                finding.sourcePath
            )
        }
    }

}
