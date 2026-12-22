import org.gradle.api.plugins.JavaPluginExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

plugins {
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.serialization) apply false
}

val javaToolchainFallbacks = providers.gradleProperty("javaToolchainFallback")
    .orNull
    ?.split(",")
    ?.associate { entry ->
        val parts = entry.trim().split(":")
        require(parts.size == 2 && parts[0].isNotBlank() && parts[1] == "25") {
            "Invalid javaToolchainFallback entry '$entry'. Expected <module>:25."
        }
        parts[0] to 25
    }
    .orEmpty()

subprojects {
    repositories {
        google()
        mavenCentral()
    }

    val selectedToolchain = javaToolchainFallbacks[name] ?: 27

    plugins.withId("org.jetbrains.kotlin.jvm") {
        extensions.configure<KotlinJvmProjectExtension> {
            jvmToolchain(selectedToolchain)
        }
    }

    plugins.withId("org.jetbrains.kotlin.multiplatform") {
        extensions.configure<KotlinMultiplatformExtension> {
            jvmToolchain(selectedToolchain)
        }
    }

    plugins.withId("java") {
        extensions.configure<JavaPluginExtension> {
            toolchain.languageVersion.set(JavaLanguageVersion.of(selectedToolchain))
        }
    }
}

gradle.projectsEvaluated {
    val unknownFallbackModules = javaToolchainFallbacks.keys - subprojects.map { it.name }.toSet()
    require(unknownFallbackModules.isEmpty()) {
        "Unknown javaToolchainFallback module(s): ${unknownFallbackModules.joinToString()}"
    }
}
