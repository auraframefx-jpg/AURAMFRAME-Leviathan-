package dev.aurakai.language.registry

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.node.JsonNodeFactory
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory
import com.networknt.schema.dialect.Dialects
import com.networknt.schema.SchemaRegistry
import java.math.BigInteger
import java.nio.charset.StandardCharsets
import java.security.MessageDigest

enum class ValidationPass { STRUCTURAL, UNICODE, REGISTRY, SEMANTIC, CONSTITUTIONAL }
enum class FindingSeverity { INFO, WARNING, ERROR, BLOCKER }
enum class ValidationDisposition { ACCEPTED_FOR_REVIEW, ACCEPTED_WITH_FINDINGS, REJECTED }

data class ValidationFinding(
    val id: String,
    val pass: ValidationPass,
    val severity: FindingSeverity,
    val sourcePath: String,
    val observed: String,
    val expected: String,
    val message: String,
    val provenanceRef: String? = null,
    val authorityEffect: String = "NONE",
    val ruleId: String = id,
    val sourceRef: String = provenanceRef ?: "MT-REG-VALIDATOR-001",
    val codepointHex: String = "",
)

data class ValidationReport(
    val specificationId: String,
    val schemaVersion: String?,
    val disposition: ValidationDisposition,
    val findings: List<ValidationFinding>,
    val sourceSha256: String,
    val authorityEffect: String = "NONE",
)

class MtRegistryValidator(
    private val schemaMapper: ObjectMapper = ObjectMapper(),
    private val yamlMapper: ObjectMapper = ObjectMapper(YAMLFactory()),
) {
    init {
        yamlMapper.enable(JsonParser.Feature.STRICT_DUPLICATE_DETECTION)
        yamlMapper.enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)
        yamlMapper.enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)
        yamlMapper.setNodeFactory(JsonNodeFactory.withExactBigDecimals(true))
    }

    fun validate(yamlText: String, schemaText: String): ValidationReport {
        val sourceDigest = sha256(yamlText.toByteArray(StandardCharsets.UTF_8))
        val findings = mutableListOf<ValidationFinding>()
        val root = try {
            yamlMapper.readTree(yamlText)
        } catch (e: Exception) {
            findings += finding(
                "STRUCT-YAML-001", ValidationPass.STRUCTURAL, FindingSeverity.BLOCKER,
                "$", "YAML parse failure: ${e.message ?: e.javaClass.simpleName}",
                "valid YAML document", "Input could not be parsed; original source was not modified."
            )
            return report(null, findings, sourceDigest)
        }

        val schema = try {
            schemaMapper.readTree(schemaText)
        } catch (e: Exception) {
            findings += finding(
                "STRUCT-SCHEMA-001", ValidationPass.STRUCTURAL, FindingSeverity.BLOCKER,
                "schema", "JSON Schema parse failure: ${e.message ?: e.javaClass.simpleName}",
                "valid JSON Schema", "Validator schema itself is invalid."
            )
            return report(root, findings, sourceDigest)
        }

        try {
            val jsonSchema = SchemaRegistry.withDialect(Dialects.getDraft202012())
                .getSchema(schema)
            jsonSchema.validate(root).forEachIndexed { index, message ->
                findings += finding(
                    "STRUCT-SCHEMA-${(index + 1).toString().padStart(3, '0')}",
                    ValidationPass.STRUCTURAL, FindingSeverity.ERROR,
                    message.instanceLocation.toString(), message.message,
                    "schema-conformant value", "JSON Schema validation finding."
                )
            }
        } catch (e: Exception) {
            findings += finding(
                "STRUCT-SCHEMA-001", ValidationPass.STRUCTURAL, FindingSeverity.BLOCKER,
                "schema", "JSON Schema compilation/evaluation failure: ${e.message ?: e.javaClass.simpleName}",
                "compilable Draft 2020-12 schema",
                "Schema processing failed; source was not mutated and no validation pass was promoted."
            )
            return report(root, findings, sourceDigest)
        }

        validateUnicode(root, findings)
        validateRegistry(root, findings)
        validateSemantic(root, findings)
        validateConstitution(root, findings)

        return report(root, findings, sourceDigest)
    }

    private fun validateUnicode(root: JsonNode, findings: MutableList<ValidationFinding>) {
        validateSafeEscapeSequences(root, findings)

        val itemsPath = "/specification_registry/reg_02_04_runes_and_operators/runes_of_the_clear/items"
        val items = root.at(itemsPath)
        if (!items.isArray) {
            findings += finding(
                "UNICODE-RUNE-ARRAY-001", ValidationPass.UNICODE, FindingSeverity.ERROR,
                itemsPath, nodeKind(items), "array of rune records",
                "Rune inventory is absent or has an invalid shape; no glyph records were inferred."
            )
        } else {
            items.forEachIndexed { index, item ->
                val glyphNode = item.path("glyph")
                val glyph = if (glyphNode.isTextual) glyphNode.asText() else ""
                val declared = item.path("codepoints")
                val actual = glyph.codePoints().toArray().map { "U+%04X".format(it) }
                val expected = if (declared.isArray) declared.filter { it.isTextual }.map { it.asText() } else emptyList()
                if (actual != expected) {
                    findings += finding(
                        "UNICODE-RUNE-${(index + 1).toString().padStart(3, '0')}",
                        ValidationPass.UNICODE, FindingSeverity.ERROR,
                        "$itemsPath/$index/codepoints",
                        expected.joinToString(","), actual.joinToString(","),
                        "Declared code points do not exactly match the literal glyph."
                    )
                }
            }
        }

        val guardsPath = "/specification_registry/reg_02_04_runes_and_operators/unicode_case_guards_dec_001"
        val guards = root.at(guardsPath)
        if (!guards.isArray) {
            findings += finding(
                "UNICODE-GUARD-ARRAY-001", ValidationPass.UNICODE, FindingSeverity.ERROR,
                guardsPath, nodeKind(guards), "array of exact DEC-001 guard strings",
                "DEC-001 guard collection is absent or has an invalid shape; source value was preserved."
            )
        } else {
            val required = listOf(
                "A (U+0041) != a (U+0061)",
                "Я (U+042F) != R (U+0052)",
                "aЯa (U+0430/042F/0430) != aYa (U+0061/0059/0061)",
                "A (U+0041) != a (U+0061) != ᴀ (U+1D00)",
                "Ø (U+00D8) != O (U+004F) != 0 (U+0030)",
                "I != lowercase l",
                "G != 6",
                "aЯ != Яa",
                "Ia != IA",
                "ᴀ (U+1D00) distinct from ASCII/Latin forms",
                "COAGULA != CGL",
                "SOLVEN != DOLVEN",
                "CALCINOR != COAGULOR",
                "SIGL != SIGIL",
                "U+267E U+FE0F != U+221E",
            )
            required.filterNot { expected ->
                guards.any { it.isTextual && it.asText() == expected }
            }.forEach { missing ->
                findings += finding(
                    "UNICODE-GUARD-${stableId(missing)}", ValidationPass.UNICODE,
                    FindingSeverity.ERROR, guardsPath,
                    "missing: $missing", "all DEC-001 identity guards retained",
                    "A required exact-identity guard is missing."
                )
            }
        }
    }

    private fun validateSafeEscapeSequences(root: JsonNode, findings: MutableList<ValidationFinding>) {
        val base = "/specification_registry/reg_02_04_runes_and_operators"
        val operators = root.at("$base/workflow_operators")
        if (operators.isArray) {
            operators.forEachIndexed { index, operator ->
                val text = operator.path("operator").takeIf { it.isTextual }?.asText() ?: ""
                val trailingBackslashes = text.length - text.trimEnd('\\').length
                if (trailingBackslashes % 2 == 1) {
                    findings += finding(
                        "UNICODE-ESCAPE-ODD-BACKSLASH-${index + 1}",
                        ValidationPass.UNICODE,
                        FindingSeverity.ERROR,
                        "$base/workflow_operators/$index/operator",
                        text,
                        "a complete escape sequence without a trailing odd backslash",
                        "An operator ends with an unsafe trailing odd backslash."
                    )
                }
            }
        }

        fun walk(node: JsonNode, path: String) {
            if (node.isTextual) {
                val text = node.asText()
                val trailingBackslashes = text.length - text.trimEnd('\\').length
                if (trailingBackslashes % 2 == 1) {
                    findings += finding(
                        "UNICODE-ESCAPE-ODD-BACKSLASH-${stableId(path)}",
                        ValidationPass.UNICODE,
                        FindingSeverity.ERROR,
                        path,
                        text,
                        "complete escape sequences only",
                        "A source string has an unsafe trailing odd backslash."
                    )
                }
            } else if (node.isObject) {
                val fields = node.fields()
                while (fields.hasNext()) {
                    val entry = fields.next()
                    walk(entry.value, "$path/${entry.key}")
                }
            } else if (node.isArray) {
                node.forEachIndexed { index, child -> walk(child, "$path/$index") }
            }
        }
        walk(root, "")
    }

    private fun validateRegistry(root: JsonNode, findings: MutableList<ValidationFinding>) {
        val base = "/specification_registry/reg_02_04_runes_and_operators"
        val counts = root.at("$base/system_count")
        fun exactCount(node: JsonNode, path: String, findingId: String): BigInteger? {
            val value = exactInteger(node)
            if (node.isNumber && value == null) findings += finding(
                findingId, ValidationPass.REGISTRY, FindingSeverity.ERROR,
                path, node.toString(), "an exact integral JSON number",
                "Fractional count was not rounded or coerced."
            )
            return value
        }
        val core = exactCount(counts.path("core_runes_of_the_clear"), "$base/system_count/core_runes_of_the_clear", "REG-CORE-COUNT-INTEGRAL-001")
        val operators = exactCount(counts.path("directional_workflow_operators"), "$base/system_count/directional_workflow_operators", "REG-OPERATOR-COUNT-INTEGRAL-001")
        val synthetic = exactCount(counts.path("synthetic_runes"), "$base/system_count/synthetic_runes", "REG-SYNTHETIC-COUNT-INTEGRAL-001")
        val total = exactCount(counts.path("total_system_count"), "$base/system_count/total_system_count", "REG-TOTAL-COUNT-INTEGRAL-001")
        if (core != null && operators != null && synthetic != null && total != null) {
            val expectedTotal = core.add(operators).add(synthetic)
            if (total != expectedTotal) {
                findings += finding(
                    "REG-COUNT-001", ValidationPass.REGISTRY, FindingSeverity.ERROR,
                    "$base/system_count/total_system_count", total.toString(),
                    expectedTotal.toString(),
                    "Declared system count does not equal the exact sum of component counts."
                )
            }
        }

        val runeItems = root.at("$base/runes_of_the_clear/items")
        if (core != null && runeItems.isArray) {
            val listed = BigInteger.valueOf(runeItems.size().toLong())
            if (core != listed) findings += finding(
                "REG-RUNE-INVENTORY-001", ValidationPass.REGISTRY, FindingSeverity.ERROR,
                "$base/system_count/core_runes_of_the_clear", core.toString(), listed.toString(),
                "Declared core-rune count does not match the literal rune inventory."
            )
        }

        val operatorItems = root.at("$base/workflow_operators")
        if (operators != null && operatorItems.isArray) {
            val listed = BigInteger.valueOf(operatorItems.size().toLong())
            if (operators != listed) findings += finding(
                "REG-OPERATOR-INVENTORY-001", ValidationPass.REGISTRY, FindingSeverity.ERROR,
                "$base/system_count/directional_workflow_operators", operators.toString(), listed.toString(),
                "Declared workflow-operator count does not match the literal operator inventory."
            )
        }

        val counterpart = root.at("$base/counterpart_registry")
        val declared = exactCount(
            counterpart.path("verified_mappings_count"),
            "$base/counterpart_registry/verified_mappings_count",
            "REG-COUNTERPART-COUNT-INTEGRAL-001"
        )
        val mappings = counterpart.path("mappings")
        if (declared != null && mappings.isArray) {
            val actual = BigInteger.valueOf(mappings.size().toLong())
            if (declared != actual) {
                findings += finding(
                    "REG-COUNTERPART-001", ValidationPass.REGISTRY, FindingSeverity.ERROR,
                    "$base/counterpart_registry", "declared=$declared; listed=$actual",
                    "declared count reconciled with listed entries",
                    "Counterpart count mismatch; no mappings were inferred or inserted."
                )
            }
        }

        val range = counterpart.path("quarantined_slots").path("range").asText("")
        if (range.isNotBlank()) {
            findings += finding(
                "REG-COUNTERPART-002", ValidationPass.REGISTRY, FindingSeverity.WARNING,
                "$base/counterpart_registry/quarantined_slots/range", range,
                "documented slot-indexing and capacity semantics",
                "Quarantine slot range requires an explicit indexing contract."
            )
        }

        val gallery = root.at("/specification_registry/skill_choreographia_001/gallery_six")
        if (!gallery.isArray || gallery.size() != 6) {
            findings += finding(
                "REG-GALLERY-001", ValidationPass.REGISTRY, FindingSeverity.ERROR,
                "/specification_registry/skill_choreographia_001/gallery_six",
                if (gallery.isArray) gallery.size().toString() else "not-array",
                "exactly six entries", "Trigger gallery cardinality is invalid."
            )
        } else {
            val slots = gallery.map { it.path("slot").asText("") }
            val expected = listOf("01", "02", "03", "04", "05", "06")
            if (slots != expected) findings += finding(
                "REG-GALLERY-002", ValidationPass.REGISTRY, FindingSeverity.ERROR,
                "/specification_registry/skill_choreographia_001/gallery_six",
                slots.joinToString(","), expected.joinToString(","),
                "Gallery slots must be unique and ordered."
            )
            // Only an explicit stable gallery id can resolve a skill_id reference.
            // Display names are not silently case-folded or converted into identifiers.
            val explicitGalleryIds = gallery
                .filter { it.path("id").isTextual }
                .map { it.path("id").asText() }
                .toSet()
            val comboRefs = root.at("/specification_registry/skill_choreographia_001/combo_rotations")
            if (comboRefs.isArray) comboRefs.forEachIndexed { comboIndex, combo ->
                val sequence = combo.path("sequence")
                if (sequence.isArray) sequence.forEachIndexed { stepIndex, step ->
                    val skillNode = step.path("skill_id")
                    val skillId = if (skillNode.isTextual) skillNode.asText() else ""
                    val referencePath = "/specification_registry/skill_choreographia_001/combo_rotations/$comboIndex/sequence/$stepIndex/skill_id"
                    if (skillId.isEmpty()) {
                        findings += finding(
                            "SEM-REFERENCE-MALFORMED-${comboIndex + 1}-${stepIndex + 1}",
                            ValidationPass.SEMANTIC, FindingSeverity.ERROR,
                            referencePath, nodeKind(skillNode), "non-empty literal skill_id",
                            "Combo reference is malformed; no symbol identity was inferred."
                        )
                    } else if (skillId !in explicitGalleryIds) {
                        findings += finding(
                            "REG-COMBO-${comboIndex + 1}-${stepIndex + 1}",
                            ValidationPass.REGISTRY, FindingSeverity.WARNING,
                            referencePath, skillId, "reference to an explicitly identified gallery skill",
                            "Combo reference is not reconciled with an explicit gallery identifier."
                        )
                        findings += finding(
                            "SEM-UNRESOLVED-REF-${comboIndex + 1}-${stepIndex + 1}",
                            ValidationPass.SEMANTIC, FindingSeverity.WARNING,
                            referencePath, skillId, "exact match to an explicit gallery id",
                            "Combo symbol remains unresolved; display-name similarity is not an identity mapping."
                        )
                    }
                }
            }
        }
    }

    private fun validateSemantic(root: JsonNode, findings: MutableList<ValidationFinding>) {
        val unresolvedPath = "/specification_registry/skill_choreographia_001/unresolved_and_proposed_tokens"
        val unresolved = root.at(unresolvedPath)
        if (!unresolved.isArray) {
            findings += finding(
                "SEM-UNRESOLVED-SHAPE-001", ValidationPass.SEMANTIC, FindingSeverity.ERROR,
                unresolvedPath, nodeKind(unresolved), "array of source token records",
                "Unresolved-token collection is absent or has an invalid shape; no symbols were inferred or discarded."
            )
        } else {
            unresolved.forEachIndexed { index, record ->
                val recordPath = "$unresolvedPath/$index"
                if (!record.isObject) {
                    findings += finding(
                        "SEM-UNRESOLVED-RECORD-${(index + 1).toString().padStart(3, '0')}",
                        ValidationPass.SEMANTIC, FindingSeverity.ERROR,
                        recordPath, nodeKind(record), "object with textual token and status",
                        "Unresolved-token record is not an object; no token identity or status was inferred."
                    )
                } else {
                    val tokenNode = record.get("token")
                    val statusNode = record.get("status")
                    val tokenText = if (tokenNode?.isTextual == true) tokenNode.asText() else ""
                    val status = if (statusNode?.isTextual == true) statusNode.asText() else ""
                    val tokenObserved = if (tokenNode?.isTextual == true && tokenText.isEmpty()) "empty-string" else nodeKind(tokenNode)
                    val statusObserved = if (statusNode?.isTextual == true && status.isEmpty()) "empty-string" else nodeKind(statusNode)

                    if (tokenText.isEmpty()) {
                        findings += finding(
                            "SEM-UNRESOLVED-TOKEN-${(index + 1).toString().padStart(3, '0')}",
                            ValidationPass.SEMANTIC, FindingSeverity.ERROR,
                            "$recordPath/token", tokenObserved, "non-empty literal token string",
                            "Token identity is missing or is not a non-empty string; no token was inferred."
                        )
                    }
                    if (status.isEmpty()) {
                        findings += finding(
                            "SEM-UNRESOLVED-STATUS-${(index + 1).toString().padStart(3, '0')}",
                            ValidationPass.SEMANTIC, FindingSeverity.ERROR,
                            "$recordPath/status", statusObserved, "non-empty epistemic status string",
                            "Token status is missing or is not a non-empty string; no status was inferred."
                        )
                    }
                    if (tokenText.isNotEmpty() && status.isNotEmpty() && status.startsWith("UNRESOLVED")) {
                        findings += finding(
                            "SEM-UNRESOLVED-${(index + 1).toString().padStart(3, '0')}",
                            ValidationPass.SEMANTIC, FindingSeverity.WARNING,
                            recordPath, "$tokenText | status=$status",
                            "explicit unresolved finding retained without an inferred mapping",
                            "Token is explicitly unresolved; source identity and status are preserved without semantic promotion."
                        )
                    }
                }
            }
        }

        // The current supplied YAML has no per-record provenance fields. Report this limitation;
        // do not fabricate provenance or mistake a registry-level source label for record lineage.
        findings += finding(
            "SEM-PROVENANCE-001", ValidationPass.SEMANTIC, FindingSeverity.WARNING,
            "/specification_registry", "per-record provenance fields absent",
            "source/provenance reference on each promotable registry record",
            "Provenance completeness is not yet machine-verifiable for this draft registry."
        )
    }

    private fun validateConstitution(root: JsonNode, findings: MutableList<ValidationFinding>) {
        fun walk(node: JsonNode, path: String) {
            if (node.isObject) {
                val fields = node.fields()
                while (fields.hasNext()) {
                    val entry = fields.next()
                    val childPath = "$path/${entry.key}"
                    if (entry.key == "authority_effect" && entry.value.asText() != "NONE") {
                        findings += finding(
                            "CONST-AUTH-${stableId(childPath)}", ValidationPass.CONSTITUTIONAL,
                            FindingSeverity.BLOCKER, childPath, entry.value.asText(), "NONE",
                            "Every authority_effect field must remain NONE."
                        )
                    }
                    walk(entry.value, childPath)
                }
            } else if (node.isArray) {
                node.forEachIndexed { index, child -> walk(child, "$path/$index") }
            }
        }
        walk(root, "")
        val authority = root.at("/specification_registry/authority_effect").asText("MISSING")
        if (authority != "NONE" && findings.none { it.id == "CONST-AUTH-001" }) {
            findings += finding(
                "CONST-AUTH-001", ValidationPass.CONSTITUTIONAL, FindingSeverity.BLOCKER,
                "/specification_registry/authority_effect", authority, "NONE",
                "Registry authority effect must remain NONE."
            )
        }
    }

    /** Convert schema-valid integral JSON numbers exactly, without narrowing large values. */
    private fun exactInteger(node: JsonNode): BigInteger? = when {
        node.isIntegralNumber -> node.bigIntegerValue()
        node.isFloatingPointNumber -> try {
            node.decimalValue().toBigIntegerExact()
        } catch (_: ArithmeticException) {
            null
        }
        else -> null
    }

    private fun nodeKind(node: JsonNode?): String = when {
        node == null || node.isMissingNode -> "missing"
        node.isNull -> "null"
        node.isArray -> "array"
        node.isObject -> "object"
        node.isTextual -> "string"
        node.isNumber -> "number"
        node.isBoolean -> "boolean"
        else -> "other"
    }

    private fun report(root: JsonNode?, findings: List<ValidationFinding>, digest: String): ValidationReport {
        val blockers = findings.any { it.severity == FindingSeverity.BLOCKER }
        val errors = findings.any { it.severity == FindingSeverity.ERROR }
        val disposition = when {
            blockers || errors -> ValidationDisposition.REJECTED
            findings.isNotEmpty() -> ValidationDisposition.ACCEPTED_WITH_FINDINGS
            else -> ValidationDisposition.ACCEPTED_FOR_REVIEW
        }
        return ValidationReport(
            specificationId = root?.at("/specification_registry/skill_choreographia_001/id")?.asText("MT-REGISTRY") ?: "MT-REGISTRY",
            schemaVersion = root?.at("/specification_registry/schema_version")?.asText(null),
            disposition = disposition,
            findings = findings.sortedWith(compareBy({ it.pass.ordinal }, { it.id })),
            sourceSha256 = digest,
        )
    }

    private fun finding(
        id: String, pass: ValidationPass, severity: FindingSeverity,
        path: String, observed: String, expected: String, message: String,
    ) = ValidationFinding(
        id,
        pass,
        severity,
        path,
        observed,
        expected,
        message,
        "MT-REG-VALIDATOR-001",
        codepointHex = codepointHex(observed),
        ruleId = id,
        sourceRef = path,
    )

    private fun codepointHex(value: String): String =
        value.codePoints()
            .toArray()
            .joinToString(" ") { "U+%04X".format(it) }
            .takeIf { it.isNotBlank() } ?: ""

    private fun stableId(value: String): String =
        sha256(value.toByteArray(StandardCharsets.UTF_8)).take(10).uppercase()

    private fun sha256(bytes: ByteArray): String =
        MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { "%02x".format(it) }
}
