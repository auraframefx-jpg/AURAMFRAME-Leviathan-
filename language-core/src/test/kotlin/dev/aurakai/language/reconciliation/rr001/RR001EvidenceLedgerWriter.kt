package dev.aurakai.language.reconciliation.rr001

import java.io.File
import java.security.MessageDigest

/**
 * Emits deterministic, non-authoritative validation outputs for CI artifact capture.
 * This writer does not modify source occurrences or the canonical manifest.
 */
internal object RR001EvidenceLedgerWriter {
    fun write(manifests: List<RegistrySnapshotManifest>, outputDirectory: File) {
        outputDirectory.mkdirs()
        val fileEntries = mutableListOf<String>()
        var totalRecords = 0
        var totalProposals = 0

        manifests.sortedBy { it.snapshotId }.forEach { manifest ->
            val report = DefaultRegistryValidator().validate(manifest)
            totalRecords += report.totalRecordOccurrences
            totalProposals += report.totalProposalOccurrences
            val slug = manifest.snapshotId.lowercase()

            val discrepancyName = slug + "-discrepancies.json"
            val discrepancyFile = File(outputDirectory, discrepancyName)
            discrepancyFile.writeText(discrepancyJson(report), Charsets.UTF_8)

            val provenanceName = slug + "-provenance-completeness.json"
            val provenanceFile = File(outputDirectory, provenanceName)
            provenanceFile.writeText(provenanceJson(report), Charsets.UTF_8)

            fileEntries += "{" +
                "\"setId\":" + quote(manifest.snapshotId) + "," +
                "\"discrepancyLedger\":" + quote(discrepancyName) + "," +
                "\"discrepancyLedgerSha256\":" + quote(sha256(discrepancyFile)) + "," +
                "\"provenanceReport\":" + quote(provenanceName) + "," +
                "\"provenanceReportSha256\":" + quote(sha256(provenanceFile)) +
                "}"
        }

        val index = "{" +
            "\"schema\":\"RR-001-EVIDENCE-INDEX-001\"," +
            "\"sourceArtifactSha256\":\"b8f116bd8d5249bc38563125b257f525bb4e308f0a762875338e1b51fd14591c\"," +
            "\"authorityEffect\":\"NONE\"," +
            "\"setCount\":" + manifests.size + "," +
            "\"recordOccurrenceCount\":" + totalRecords + "," +
            "\"proposalOccurrenceCount\":" + totalProposals + "," +
            "\"totalOccurrenceCount\":" + (totalRecords + totalProposals) + "," +
            "\"files\":[" + fileEntries.joinToString(",") + "]" +
            "}"
        File(outputDirectory, "rr001-evidence-index.json").writeText(index, Charsets.UTF_8)
    }

    private fun discrepancyJson(report: ReconciliationReport): String {
        val findings = report.discrepancies.joinToString(",") { finding ->
            val provenance = finding.provenance.joinToString(",") { sourceJson(it) }
            "{" +
                "\"discrepancyId\":" + quote(finding.discrepancyId) + "," +
                "\"kind\":" + quote(finding.kind.name) + "," +
                "\"snapshotId\":" + nullable(finding.snapshotId) + "," +
                "\"affectedRecordIds\":" + stringArray(finding.affectedRecordIds) + "," +
                "\"affectedOccurrenceIds\":" + stringArray(finding.affectedOccurrenceIds) + "," +
                "\"detail\":" + quote(finding.detail) + "," +
                "\"provenance\":[" + provenance + "]," +
                "\"authorityEffect\":\"NONE\"" +
                "}"
        }
        return "{" +
            "\"schema\":\"RR-001-DISCREPANCY-LEDGER-001\"," +
            "\"snapshotId\":" + quote(report.snapshotId) + "," +
            "\"totalRecordOccurrences\":" + report.totalRecordOccurrences + "," +
            "\"totalProposalOccurrences\":" + report.totalProposalOccurrences + "," +
            "\"authorityEffect\":\"NONE\"," +
            "\"discrepancies\":[" + findings + "]" +
            "}"
    }

    private fun provenanceJson(report: ReconciliationReport): String {
        val gaps = report.provenanceReport.gaps.joinToString(",") { gap ->
            "{" +
                "\"occurrenceId\":" + quote(gap.occurrenceId) + "," +
                "\"missingFields\":" + stringArray(gap.missingFields) +
                "}"
        }
        return "{" +
            "\"schema\":\"RR-001-PROVENANCE-COMPLETENESS-001\"," +
            "\"snapshotId\":" + quote(report.snapshotId) + "," +
            "\"totalOccurrences\":" + report.provenanceReport.totalOccurrences + "," +
            "\"completeProvenanceCount\":" + report.provenanceReport.completeProvenanceCount + "," +
            "\"gapCount\":" + report.provenanceReport.gaps.size + "," +
            "\"gaps\":[" + gaps + "]," +
            "\"authorityEffect\":\"NONE\"" +
            "}"
    }

    private fun sourceJson(source: SourceArtifactRef): String =
        "{" +
            "\"artifactId\":" + nullable(source.artifactId) + "," +
            "\"artifactName\":" + nullable(source.artifactName) + "," +
            "\"revision\":" + nullable(source.revision) + "," +
            "\"sourceLocator\":" + nullable(source.sourceLocator) +
            "}"

    private fun stringArray(values: List<String>): String =
        "[" + values.joinToString(",") { quote(it) } + "]"

    private fun nullable(value: String?): String = value?.let(::quote) ?: "null"

    private fun quote(value: String): String {
        val escaped = buildString {
            value.forEach { character ->
                when (character) {
                    '"' -> append("\\\"")
                    '\\' -> append("\\\\")
                    '\b' -> append("\\b")
                    '\u000C' -> append("\\f")
                    '\n' -> append("\\n")
                    '\r' -> append("\\r")
                    '\t' -> append("\\t")
                    else -> if (character.code < 0x20) {
                        append("\\u")
                        append(character.code.toString(16).padStart(4, '0'))
                    } else {
                        append(character)
                    }
                }
            }
        }
        return "\"" + escaped + "\""
    }

    private fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(file.readBytes())
        return digest.joinToString("") { byte -> "%02x".format(byte) }
    }
}
