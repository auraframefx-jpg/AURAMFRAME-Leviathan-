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
        val unresolved = report.findings.filter { it.id.matches(Regex("SEM-UNRESOLVED-\\d{3}")) }

        assertEquals(setOf("Ò", "ö", "ó"), unresolved.map {
            it.observed.substringBefore(" | status=")
        }.toSet())
        assertEquals(listOf(0x00D2, 0x00F6, 0x00F3), unresolved.map {
            it.observed.substringBefore(" | status=").codePointAt(0)
        })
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

    private fun replaceGuardCollection(replacement: String): String =
        registry().replace(
            Regex("(?ms)^    unicode_case_guards_dec_001:\n(?:      - .*\n)+"),
            replacement
        )

    private fun replaceUnresolvedCollection(replacement: String): String =
        registry().replace(
            Regex("(?ms)^    unresolved_and_proposed_tokens:\n(?:      - .*\n)+"),
            replacement
        )

    @Test
    fun `missing DEC-001 guard collection is reported`() {
        val report = validate(replaceGuardCollection(""))
        val finding = report.findings.single { it.id == "UNICODE-GUARD-ARRAY-001" }
        assertEquals("/specification_registry/reg_02_04_runes_and_operators/unicode_case_guards_dec_001", finding.sourcePath)
        assertEquals("missing", finding.observed)
        assertEquals(FindingSeverity.ERROR, finding.severity)
        assertEquals("NONE", finding.authorityEffect)
    }

    @Test
    fun `null DEC-001 guard collection is reported`() {
        val report = validate(replaceGuardCollection("    unicode_case_guards_dec_001: null\n"))
        assertEquals("null", report.findings.single { it.id == "UNICODE-GUARD-ARRAY-001" }.observed)
    }

    @Test
    fun `non-array DEC-001 guard collection shapes are distinguished`() {
        val cases = listOf(
            "    unicode_case_guards_dec_001: wrong-type\n" to "string",
            "    unicode_case_guards_dec_001: {}\n" to "object",
            "    unicode_case_guards_dec_001: 7\n" to "number",
            "    unicode_case_guards_dec_001: true\n" to "boolean",
        )
        cases.forEach { (replacement, observed) ->
            val report = validate(replaceGuardCollection(replacement))
            assertEquals(observed, report.findings.single { it.id == "UNICODE-GUARD-ARRAY-001" }.observed)
        }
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
            first.findings.single { it.id == "UNICODE-GUARD-ARRAY-001" },
            second.findings.single { it.id == "UNICODE-GUARD-ARRAY-001" }
        )
    }

    @Test
    fun `unresolved collection shape is explicitly reported as missing null or wrong type`() {
        val yaml = registry()
        val collection = Regex("(?ms)^    unresolved_and_proposed_tokens:\n(?:      - .*\n)+")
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
            val report = validate(malformed)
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

    @Test
    fun `unresolved findings are deterministic and retain source locations`() {
        val first = validate()
        val second = validate()
        val unresolved = first.findings.filter { it.id.matches(Regex("SEM-UNRESOLVED-\\d{3}")) }

        assertEquals(
            listOf("SEM-UNRESOLVED-001", "SEM-UNRESOLVED-002", "SEM-UNRESOLVED-003"),
            unresolved.map { it.id }
        )
        assertEquals(unresolved, second.findings.filter { it.id.matches(Regex("SEM-UNRESOLVED-\\d{3}")) })
        assertTrue(unresolved.all {
            it.sourcePath.startsWith("/specification_registry/skill_choreographia_001/unresolved_and_proposed_tokens/")
        })
        assertTrue(first.findings.any { it.id == "REG-COUNTERPART-001" })
    }

    @Test
    fun `unknown specification registry root field is rejected by schema`() {
        val yaml = registry()
        val schemaText = schema()
        val validator = MtRegistryValidator()

        val baseline = validator.validate(yaml, schemaText)
        assertTrue(baseline.findings.none { it.pass == ValidationPass.STRUCTURAL })

        val fractured = yaml.replaceFirst(
            Regex("(?m)^  schema_version:"),
            "  unexpected_registry_field: true\n  schema_version:"
        )
        assertTrue(fractured != yaml)

        val report = validator.validate(fractured, schemaText)
        val rejection = report.findings.single {
            it.pass == ValidationPass.STRUCTURAL
        }
        assertTrue(rejection.sourcePath.contains("specification_registry"))
        assertEquals("NONE", report.authorityEffect)
    }


    @Test
    fun malformedUnresolvedRecordsAreNotCoercedIntoSymbolsOrStatuses() {
        val malformed = replaceUnresolvedCollection(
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
    fun nestedExtensionFieldsRemainAllowedWhileRegistryRootRemainsClosed() {
        val extended = registry().replaceFirst(
            "  skill_choreographia_001:\n",
            "  skill_choreographia_001:\n    future_source_extension: \"retain-verbatim\"\n"
        )
        val report = validate(extended)
        assertFalse(report.findings.any { it.id.startsWith("STRUCT-SCHEMA-") })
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
    fun `integral decimal mapping counts compare exactly`() {
        val mismatched = registry().replaceFirst(
            "verified_mappings_count: 18",
            "verified_mappings_count: 18.0",
        )
        val mismatchReport = validate(mismatched)
        assertTrue(mismatchReport.findings.any {
            it.id == "REG-COUNTERPART-001" &&
                it.observed == "declared=18; listed=15"
        })
        assertFalse(mismatchReport.findings.any { it.id.startsWith("STRUCT-SCHEMA-") })

        val matching = registry().replaceFirst(
            "verified_mappings_count: 18",
            "verified_mappings_count: 15.0",
        )
        val matchingReport = validate(matching)
        assertFalse(matchingReport.findings.any { it.id == "REG-COUNTERPART-001" })
        assertFalse(matchingReport.findings.any { it.id.startsWith("STRUCT-SCHEMA-") })
    }

    @Test
    fun `integral decimal system counts compare exactly`() {
        val matching = registry()
            .replaceFirst("core_runes_of_the_clear: 9", "core_runes_of_the_clear: 9.0")
            .replaceFirst("directional_workflow_operators: 9", "directional_workflow_operators: 9.0")
            .replaceFirst("synthetic_runes: 114", "synthetic_runes: 114.0")
            .replaceFirst("total_system_count: 132", "total_system_count: 132.0")
        val matchingReport = validate(matching)
        assertFalse(matchingReport.findings.any {
            it.id in setOf("REG-COUNT-001", "REG-RUNE-INVENTORY-001", "REG-OPERATOR-INVENTORY-001")
        })
        assertFalse(matchingReport.findings.any { it.id.startsWith("STRUCT-SCHEMA-") })

        val mismatched = matching
            .replaceFirst("core_runes_of_the_clear: 9.0", "core_runes_of_the_clear: 10.0")
            .replaceFirst("total_system_count: 132.0", "total_system_count: 133.0")
        val mismatchReport = validate(mismatched)
        assertTrue(mismatchReport.findings.any {
            it.id == "REG-RUNE-INVENTORY-001" &&
                it.observed == "10" && it.expected == "9"
        })
        assertFalse(mismatchReport.findings.any { it.id.startsWith("STRUCT-SCHEMA-") })
    }

    @Test
    fun `yaml decimal counts retain precision beyond binary floating point`() {
        val fractured = registry().replaceFirst(
            "verified_mappings_count: 18",
            "verified_mappings_count: 9007199254740993.0",
        )
        val report = validate(fractured)
        assertTrue(report.findings.any {
            it.id == "REG-COUNTERPART-001" &&
                it.observed == "declared=9007199254740993; listed=15"
        })
    }

    @Test
    fun `fractional YAML counts are rejected without rounding`() {
        val fractured = registry().replaceFirst(
            "verified_mappings_count: 18",
            "verified_mappings_count: 15.0000000000000001",
        )
        val report = validate(fractured)
        assertTrue(report.findings.any {
            it.id == "REG-COUNTERPART-COUNT-INTEGRAL-001" &&
                it.observed == "15.0000000000000001"
        })
        assertFalse(report.findings.any {
            it.id == "REG-COUNTERPART-001" &&
                it.observed == "declared=15; listed=15"
        })
    }

    @Test
    fun `schema compilation failures produce a rejecting report`() {
        val report = MtRegistryValidator().validate(registry(), """{"pattern":"["}""")
        assertTrue(report.findings.any {
            it.id == "STRUCT-SCHEMA-001" &&
                it.severity == FindingSeverity.BLOCKER
        })
        assertEquals("NONE", report.authorityEffect)
    }

    @Test
    fun comboSkillIdsWithoutExplicitGalleryIdsRemainUnresolved() {
        val report = validate()
        val unresolved = report.findings.filter { it.id.startsWith("SEM-UNRESOLVED-REF-") }

        assertEquals(
            setOf("ENCHANTMENT_BURST", "HARMONIC_ACCELERATION"),
            unresolved.map { it.observed }.toSet(),
        )
        assertTrue(unresolved.all { it.severity == FindingSeverity.WARNING })
        assertTrue(unresolved.all { it.sourcePath.contains("/combo_rotations/") })
        assertTrue(unresolved.all { it.expected == "exact match to an explicit gallery id" })
        assertTrue(unresolved.all { it.authorityEffect == "NONE" })
    }

    @Test
    fun `required non collapse pairs remain explicit`() {
        val source = registry()
        val report = validate(source)
        val guardLines = source.lineSequence()
            .dropWhile { it.trim() != "unicode_case_guards_dec_001:" }
            .drop(1)
            .takeWhile { it.startsWith("      - ") }
        val sourceGuards = guardLines
            .map { it.trim().removePrefix("- ").removeSurrounding("\"") }
            .toSet()

        listOf(
            "COAGULA != CGL",
            "SOLVEN != DOLVEN",
            "CALCINOR != COAGULOR",
            "SIGL != SIGIL",
            "A (U+0041) != a (U+0061)",
            "Я (U+042F) != R (U+0052)",
            "aЯa (U+0430/042F/0430) != aYa (U+0061/0059/0061)",
            "A (U+0041) != a (U+0061) != ᴀ (U+1D00)",
            "Ø (U+00D8) != O (U+004F) != 0 (U+0030)",
            "U+267E U+FE0F != U+221E",
        ).forEach { pair ->
            val presentInSource = pair in sourceGuards
            val reportedMissing = report.findings.any {
                it.id.startsWith("UNICODE-GUARD-") &&
                    it.observed == "missing: $pair"
            }
            assertEquals(
                presentInSource,
                !reportedMissing,
                "Guard must be present in the source or explicitly reported missing: $pair",
            )
        }
    }

    @Test
    fun `trailing odd backslash in source text is rejected`() {
        val fractured = registry().replaceFirst(
            "role: \"Primal Vessel\"",
            "role: Primal Vessel\\",
        )
        val report = validate(fractured)

        assertEquals(ValidationDisposition.REJECTED, report.disposition)
        assertTrue(report.findings.any {
            it.id.contains("UNICODE-ESCAPE-ODD-BACKSLASH") &&
                it.severity == FindingSeverity.ERROR
        })
    }

    @Test
    fun `every finding has structured provenance fields`() {
        val report = validate()
        assertTrue(report.findings.all {
            it.ruleId.isNotBlank() &&
                it.sourceRef.isNotBlank() &&
                it.authorityEffect == "NONE"
        })
    }

    @Test
    fun `known nested registry fields reject wrong types while source extensions remain open`() {
        val source = registry()
        val malformedCases = listOf(
            source.replaceFirst(
                "parent: \"MetaRunisticGlyphography\"",
                "parent: null"
            ),
            source.replaceFirst(
                "banner: \"ARA IS CHANNELING THE NEXT INCANTATION\"",
                "banner: 7"
            ),
            source.replaceFirst("registry: \"REG-04\"", "registry: 4"),
            source.replaceFirst("registry: \"REG-02\"", "registry: false"),
            source.replaceFirst(
                "staging_candidates: [\"c <-> ¢\", \"§ <-> √\"]",
                "staging_candidates: [7]"
            ),
            source.replaceFirst("grid: \"5x5\"", "grid: 5")
        )

        malformedCases.forEach { malformed ->
            assertFalse(malformed == source)
            val report = validate(malformed)
            assertTrue(
                report.findings.any { it.pass == ValidationPass.STRUCTURAL },
                "Expected a structural schema finding for malformed known field"
            )
        }

        val annotated = source.replaceFirst(
            "  skill_choreographia_001:\\n",
            "  skill_choreographia_001:\\n    source_annotation: \"preserved\"\\n"
        )
        assertFalse(annotated == source)
        assertFalse(
            validate(annotated).findings.any { it.pass == ValidationPass.STRUCTURAL },
            "Unknown nested source annotations remain an open extension point"
        )
    }

}
