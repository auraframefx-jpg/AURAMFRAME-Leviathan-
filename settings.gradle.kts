// settings.gradle.kts — platform-independent kernel and host adapter modules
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
include("homunculus-boundary")
include(":tools:mt-reg-validator")
