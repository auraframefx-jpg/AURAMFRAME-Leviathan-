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


    private fun sourceYaml(): String = Files.readString(Path.of(
        "tools/mt-reg-validator/registry/metarunistic-glyphography-1.1-draft.yaml"
    ))

    private fun sourceSchema(): String = Files.readString(Path.of(
        "tools/mt-reg-validator/schema/mt-registry.schema.json"
    ))

    private fun replaceUnresolvedBlock(replacement: String): String {
        val yaml = sourceYaml()
        val block = Regex("(?ms)^    unresolved_and_proposed_tokens:\\n(?:      - .*\\n)+")
        return yaml.replace(block, replacement).also {
            require(it != yaml) { "Unresolved token fixture block was not found" }
        }
    }

    @Test
    fun `unresolved collection shape is reported for missing null scalar and object values`() {
        val missing = sourceYaml().replace(
            Regex("(?ms)^    unresolved_and_proposed_tokens:\\n(?:      - .*\\n)+"),
            ""
        )
        val variants = listOf(
            "missing" to missing,
            "null" to replaceUnresolvedBlock("    unresolved_and_proposed_tokens: null\\n"),
            "string" to replaceUnresolvedBlock("    unresolved_and_proposed_tokens: unresolved\\n"),
            "object" to replaceUnresolvedBlock(
                "    unresolved_and_proposed_tokens:\\n      token: \"Ò\"\\n      status: \"UNRESOLVED\"\\n"
            ),
        )

        variants.forEach { (expected, yaml) ->
            val finding = MtRegistryValidator().validate(yaml, sourceSchema()).findings
                .single { it.id == "SEM-UNRESOLVED-ARRAY-001" }
            assertEquals(expected, finding.observed)
            assertEquals(
                "/specification_registry/skill_choreographia_001/unresolved_and_proposed_tokens",
                finding.sourcePath
            )
            assertEquals(FindingSeverity.ERROR, finding.severity)
        }
    }

    @Test
    fun `non object unresolved entry is reported without dropping its source position`() {
        val yaml = replaceUnresolvedBlock(
            "    unresolved_and_proposed_tokens:\\n      - \"Ò\"\\n"
        )
        val finding = MtRegistryValidator().validate(yaml, sourceSchema()).findings
            .single { it.id == "SEM-TOKEN-SHAPE-001" }

        assertEquals(
            "/specification_registry/skill_choreographia_001/unresolved_and_proposed_tokens/0",
            finding.sourcePath
        )
        assertEquals("string", finding.observed)
        assertEquals(FindingSeverity.ERROR, finding.severity)
    }

    @Test
    fun `missing null and non textual statuses are not silently accepted`() {
        val variants = listOf(
            "missing" to "      - {token: \"Ò\"}\\n",
            "null" to "      - {token: \"Ò\", status: null}\\n",
            "number" to "      - {token: \"Ò\", status: 7}\\n",
        )

        variants.forEach { (expected, entry) ->
            val yaml = replaceUnresolvedBlock("    unresolved_and_proposed_tokens:\\n$entry")
            val finding = MtRegistryValidator().validate(yaml, sourceSchema()).findings
                .single { it.id == "SEM-TOKEN-STATUS-001" }
            assertEquals(expected, finding.observed)
            assertEquals(FindingSeverity.ERROR, finding.severity)
        }
    }

    @Test
    fun `non textual token identity is reported independently of status`() {
        val yaml = replaceUnresolvedBlock(
            "    unresolved_and_proposed_tokens:\\n      - {token: 42, status: \"UNRESOLVED\"}\\n"
        )
        val finding = MtRegistryValidator().validate(yaml, sourceSchema()).findings
            .single { it.id == "SEM-TOKEN-VALUE-001" }

        assertEquals("number", finding.observed)
        assertEquals(
            "/specification_registry/skill_choreographia_001/unresolved_and_proposed_tokens/0/token",
            finding.sourcePath
        )
    }

}

