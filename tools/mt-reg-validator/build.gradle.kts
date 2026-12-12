plugins {
    kotlin("jvm") version "2.0.21"
    application
}

group = "dev.aurakai.tools"
version = "0.1.0-SNAPSHOT"

repositories { mavenCentral() }

dependencies {
    implementation("com.fasterxml.jackson.core:jackson-databind:2.17.2")
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.17.2")
    implementation("com.networknt:json-schema-validator:1.5.1")
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.3")
}

application {
    mainClass.set("dev.aurakai.language.registry.MainKt")
}

tasks.test {
    useJUnitPlatform()
    // Contract fixtures are repository-relative; keep test execution anchored at the checkout root.
    workingDir = rootProject.projectDir
}
