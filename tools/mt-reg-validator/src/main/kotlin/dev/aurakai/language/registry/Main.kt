package dev.aurakai.language.registry

import java.io.File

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
    report.findings.forEach {
        println("${it.severity} ${it.id} [${it.pass}] ${it.sourcePath}: ${it.message}")
    }
    if (report.disposition == ValidationDisposition.REJECTED) {
        throw IllegalStateException("Registry validation rejected; inspect findings above.")
    }
}
