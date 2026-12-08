// Root build.gradle.kts — shared Kotlin/JVM/Multiplatform toolchain
plugins {
    id("org.jetbrains.kotlin.jvm") version "2.0.21" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.0.21" apply false
    id("org.jetbrains.kotlin.multiplatform") version "2.0.21" apply false
}

subprojects {
    repositories {
        google()
        mavenCentral()
    }
}
