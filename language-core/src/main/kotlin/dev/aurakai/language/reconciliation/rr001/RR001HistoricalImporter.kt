package dev.aurakai.language.reconciliation.rr001

import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets
import java.util.LinkedHashMap
import java.util.zip.GZIPInputStream

/**
 * Read-only decoder for the captured RR-001 historical JSONL resource.
 * The compact envelope and every captured field key/value are retained. "obs" is not used
 * to construct either the recorded notation or the observed literal identity.
 */
class RR001HistoricalImporter {
    fun importAll(compressedJsonl: InputStream): List<RegistrySnapshotManifest> {
        val grouped = LinkedHashMap<String, MutableSet>()
        GZIPInputStream(compressedJsonl).use { gzip ->
            BufferedReader(InputStreamReader(gzip, StandardCharsets.UTF_8)).use { reader ->
                var lineNumber = 0
                while (true) {
                    val line = reader.readLine() ?: break
                    lineNumber++
                    if (line.isBlank()) continue
                    val envelope = JsonValueParser(line).parse() as? Map<*, *>
                        ?: error("RR-001 line " + lineNumber + " is not a JSON object")
                    val kind = envelope.requiredString("k")
                    val setId = envelope.requiredString("s")
                    val sourceLine = envelope.requiredInt("l")
                    val ordinal = envelope.requiredInt("o")
                    val itemId = envelope.requiredString("i")
                    val rawRecord = envelope.requiredString("r")
                    val fields = envelope.requiredStringMap("f")
                    require(sourceLine > 0) { "Source line must be 1-based" }
                    require(ordinal > 0) { "Set ordinal must be 1-based" }

                    val set = grouped.getOrPut(setId) { MutableSet(setId) }
                    val occurrenceId = setId + ":L" + sourceLine + ":O" + ordinal
                    val source = SourceArtifactRef(
                        artifactId = SOURCE_ARTIFACT_ID,
                        artifactName = SOURCE_ARTIFACT_NAME,
                        revision = SOURCE_SHA256,
                        sourceLocator = SOURCE_ARTIFACT_NAME + ":L" + sourceLine,
                    )

                    when (kind) {
                        "S", "A", "X", "G" -> {
                            require(fields["id"] == itemId) {
                                "Envelope ID and captured f.id differ at source line " + sourceLine
                            }
                            val literal = fields["lit"]
                                ?: error("Missing captured f.lit at source line " + sourceLine)
                            val status = fields["st"]
                                ?: error("Missing captured f.st at source line " + sourceLine)
                            val category = fields["reg"]
                                ?: error("Missing captured f.reg at source line " + sourceLine)
                            val sequence = fields["seq"]
                                ?: error("Missing captured f.seq at source line " + sourceLine)
                            set.records += SourceRecordOccurrence(
                                occurrenceId = occurrenceId,
                                recordId = itemId,
                                snapshotId = setId,
                                entryCategory = category,
                                status = status,
                                source = source,
                                sourceOrdinal = ordinal,
                                rawRecord = rawRecord,
                                recordedSequence = parseRecordedSequence(sequence),
                                observedIdentity = ObservedUnicodeIdentity.capture(literal),
                                capturedFields = fields,
                            )
                        }
                        "P" -> {
                            require(fields["pid"] == itemId) {
                                "Envelope ID and captured f.pid differ at source line " + sourceLine
                            }
                            set.proposals += CorrectionProposalOccurrence(
                                occurrenceId = occurrenceId,
                                proposalId = itemId,
                                targetRecordId = fields["target"],
                                rawRecord = rawRecord,
                                alternativeA = fields["a"],
                                alternativeB = fields["b"],
                                reviewChoice = fields["choice"],
                                source = source,
                                snapshotId = setId,
                                sourceOrdinal = ordinal,
                                capturedFields = fields,
                            )
                        }
                        else -> error("Unsupported RR-001 occurrence kind '" + kind + "'")
                    }
                }
            }
        }

        return grouped.values.map { set ->
            RegistrySnapshotManifest(
                snapshotId = set.id,
                declaredVersion = null,
                registryState = "NEEDS_EVIDENCE",
                recordOccurrences = set.records,
                proposalOccurrences = set.proposals,
                countClaims = emptyList(),
            )
        }
    }

    private fun parseRecordedSequence(raw: String): RecordedUnicodeSequence {
        if (raw.isBlank()) {
            return RecordedUnicodeSequence(raw, null, SequenceParseStatus.UNSPECIFIED)
        }
        if (raw.contains(" vs.") || raw.contains(" vs ") || raw.contains("/")) {
            return RecordedUnicodeSequence(raw, null, SequenceParseStatus.MULTI_ALTERNATIVE)
        }
        val tokenPattern = Regex("U\\+([0-9A-Fa-f]{1,6})")
        val matches = tokenPattern.findAll(raw).toList()
        val remainder = tokenPattern.replace(raw, "").trim()
        if (matches.isEmpty() || remainder.isNotEmpty()) {
            return RecordedUnicodeSequence(raw, null, SequenceParseStatus.MALFORMED_NOTATION)
        }
        val values = matches.map { it.groupValues[1].toInt(16) }
        if (values.any { it > 0x10FFFF || it in 0xD800..0xDFFF }) {
            return RecordedUnicodeSequence(raw, null, SequenceParseStatus.INVALID_SCALAR_VALUE)
        }
        return RecordedUnicodeSequence(raw, values, SequenceParseStatus.PARSED)
    }

    private class MutableSet(val id: String) {
        val records = mutableListOf<SourceRecordOccurrence>()
        val proposals = mutableListOf<CorrectionProposalOccurrence>()
    }

    private fun Map<*, *>.requiredString(key: String): String =
        this[key] as? String ?: error("Missing or non-string JSON field '" + key + "'")

    private fun Map<*, *>.requiredInt(key: String): Int =
        (this[key] as? Number)?.toInt() ?: error("Missing or non-integer JSON field '" + key + "'")

    private fun Map<*, *>.requiredStringMap(key: String): Map<String, String> {
        val value = this[key] as? Map<*, *> ?: error("Missing JSON object '" + key + "'")
        val result = LinkedHashMap<String, String>()
        value.forEach { (fieldKey, fieldValue) ->
            require(fieldKey is String && fieldValue is String) {
                "Captured field keys and values must be JSON strings"
            }
            result[fieldKey] = fieldValue
        }
        return result
    }

    private companion object {
        const val SOURCE_ARTIFACT_ID = "RR-SRC-HIST-001"
        const val SOURCE_ARTIFACT_NAME = "Pasted text.txt"
        const val SOURCE_SHA256 = "b8f116bd8d5249bc38563125b257f525bb4e308f0a762875338e1b51fd14591c"
    }
}

/** Small strict JSON value parser; avoids adding a runtime JSON dependency to language-core. */
private class JsonValueParser(private val source: String) {
    private var offset = 0

    fun parse(): Any? {
        val value = parseValue()
        skipWhitespace()
        require(offset == source.length) { "Trailing JSON content at offset " + offset }
        return value
    }

    private fun parseValue(): Any? {
        skipWhitespace()
        require(offset < source.length) { "Unexpected end of JSON" }
        return when (source[offset]) {
            '{' -> parseObject()
            '[' -> parseArray()
            '"' -> parseString()
            't' -> parseKeyword("true", true)
            'f' -> parseKeyword("false", false)
            'n' -> parseKeyword("null", null)
            else -> parseNumber()
        }
    }

    private fun parseObject(): Map<String, Any?> {
        expect('{')
        skipWhitespace()
        val result = LinkedHashMap<String, Any?>()
        if (consume('}')) return result
        while (true) {
            skipWhitespace()
            val key = parseString()
            skipWhitespace()
            expect(':')
            result[key] = parseValue()
            skipWhitespace()
            if (consume('}')) return result
            expect(',')
        }
    }

    private fun parseArray(): List<Any?> {
        expect('[')
        skipWhitespace()
        val result = mutableListOf<Any?>()
        if (consume(']')) return result
        while (true) {
            result += parseValue()
            skipWhitespace()
            if (consume(']')) return result
            expect(',')
        }
    }

    private fun parseString(): String {
        expect('"')
        val result = StringBuilder()
        while (offset < source.length) {
            val current = source[offset++]
            when (current) {
                '"' -> return result.toString()
                '\\' -> {
                    require(offset < source.length) { "Incomplete JSON escape" }
                    when (val escaped = source[offset++]) {
                        '"' -> result.append('"')
                        '\\' -> result.append('\\')
                        '/' -> result.append('/')
                        'b' -> result.append('\b')
                        'f' -> result.append('\u000C')
                        'n' -> result.append('\n')
                        'r' -> result.append('\r')
                        't' -> result.append('\t')
                        'u' -> {
                            require(offset + 4 <= source.length) { "Incomplete Unicode escape" }
                            val codeUnit = source.substring(offset, offset + 4).toInt(16)
                            result.append(codeUnit.toChar())
                            offset += 4
                        }
                        else -> error("Unsupported JSON escape '" + escaped + "'")
                    }
                }
                else -> {
                    require(current.code >= 0x20) { "Unescaped control character in JSON string" }
                    result.append(current)
                }
            }
        }
        error("Unterminated JSON string")
    }

    private fun parseNumber(): Number {
        val start = offset
        if (consume('-')) Unit
        while (offset < source.length && source[offset].isDigit()) offset++
        require(offset > start) { "Invalid JSON value at offset " + start }
        return source.substring(start, offset).toLong()
    }

    private fun parseKeyword(keyword: String, value: Any?): Any? {
        require(source.startsWith(keyword, offset)) { "Invalid JSON token at offset " + offset }
        offset += keyword.length
        return value
    }

    private fun skipWhitespace() {
        while (offset < source.length && source[offset].isWhitespace()) offset++
    }

    private fun expect(character: Char) {
        require(offset < source.length && source[offset] == character) {
            "Expected '" + character + "' at offset " + offset
        }
        offset++
    }

    private fun consume(character: Char): Boolean {
        if (offset < source.length && source[offset] == character) {
            offset++
            return true
        }
        return false
    }
}
