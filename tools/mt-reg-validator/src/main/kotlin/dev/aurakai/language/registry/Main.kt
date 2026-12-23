package dev.aurakai.language.registry

import java.io.File
import com.fasterxml.jackson.databind.ObjectMapper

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
    val mapper = ObjectMapper()
    report.findings.forEach { finding ->
        val envelope = linkedMapOf(
            "rule_id" to finding.ruleId,
            "observed" to finding.observed,
            "expected" to finding.expected,
            "source_ref" to finding.sourceRef,
            "codepoint_hex" to finding.codepointHex,
            "severity" to finding.severity.name,
        )
        println(mapper.writeValueAsString(envelope))
    }
    if (report.disposition == ValidationDisposition.REJECTED) {
        throw IllegalStateException("Registry validation rejected; inspect findings above.")
    }
}
