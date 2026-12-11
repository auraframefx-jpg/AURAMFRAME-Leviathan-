// Root build.gradle.kts — version-catalog aligned with ReGenesis bleeding-edge baseline
plugins {
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.serialization) apply false
}

subprojects {
    repositories {
        google()
        mavenCentral()
    }
}
