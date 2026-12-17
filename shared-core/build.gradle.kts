plugins {
    id("org.jetbrains.kotlin.multiplatform")
}

group = "dev.aurakai.shared"
version = "0.1.0-alpha"

kotlin {
    jvm()
    iosArm64()
    iosSimulatorArm64()
    iosX64()

    jvmToolchain(21)

    sourceSets {
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
