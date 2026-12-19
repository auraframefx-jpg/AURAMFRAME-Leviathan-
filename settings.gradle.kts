// settings.gradle.kts — Windows + Kotlin Multiplatform dual-build foundation
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "aurakai-cognitive-kernel"
include("kernel-core")
include("language-core")
include("shared-core")
include("desktop-bridge")
include("windows-host")
include("hunters-contracts")
include(":tools:mt-reg-validator")
