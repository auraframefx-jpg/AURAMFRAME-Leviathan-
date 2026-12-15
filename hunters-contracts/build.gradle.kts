plugins {
    kotlin("jvm")
}

group = "dev.aurakai.hunters"
version = "0.1.0-alpha"

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.0")
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}
