plugins {
    id("org.jetbrains.kotlin.jvm")
    application
}

group = "dev.aurakai.windows"
version = "0.1.0-alpha"

dependencies {
    implementation(project(":desktop-bridge"))
    implementation(project(":shared-core"))
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

application {
    mainClass.set("dev.aurakai.windows.MainKt")
}

tasks.test {
    useJUnitPlatform()
}
