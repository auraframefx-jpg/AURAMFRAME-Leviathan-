package dev.aurakai.language.registry

import java.io.File

/**
 * Renders every evidence-bearing field without reducing a finding to its message.
 * Values remain literal source/report data; this formatter makes no interpretation.
 */
internal fun renderFinding(finding: ValidationFinding): String = buildString {
    append(finding.severity)
    append(' ')
    append(finding.id)
    append(" [")
    append(finding.pass)
    append("] ")
    append(finding.sourcePath)
    append(": ")
    append(finding.message)
    append(" | observed=")
    append(finding.observed)
    append(" | expected=")
    append(finding.expected)
    append(" | provenanceRef=")
    append(finding.provenanceRef ?: "null")
    append(" | authorityEffect=")
    append(finding.authorityEffect)
}

fun main(args: Array<String>) {
    require(args.size == 2) {
        "Usage: mt-reg-validator <registry.yaml> <schema.json>"
    }
    val yaml = File(args[0]).readText(Charsets.UTF_8)
    val schema = File(args[1]).readText(Charsets.UTF_8)
    val report = MtRegistryValidator().validate(yaml, schema)
    println("specificationId=${report.specificationId}")
    println("schemaVersion=${report.schemaVersion}")
    println("disposition=${report.disposition}")
    println("sourceSha256=${report.sourceSha256}")
    println("authorityEffect=${report.authorityEffect}")
    report.findings.forEach { println(renderFinding(it)) }
    if (report.disposition == ValidationDisposition.REJECTED) {
        throw IllegalStateException("Registry validation rejected; inspect findings above.")
    }
}
