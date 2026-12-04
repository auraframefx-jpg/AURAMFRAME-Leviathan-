plugins {
    id("org.jetbrains.kotlin.jvm")
}

group = "dev.aurakai.homunculus"
version = "0.1.0-alpha"

kotlin { jvmToolchain(21) }

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.0")
}

tasks.test { useJUnitPlatform() }
