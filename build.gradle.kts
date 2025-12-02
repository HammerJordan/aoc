@file:OptIn(ExperimentalKotlinGradlePluginApi::class)

import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi

plugins {
    kotlin("jvm") version "2.2.20"
    id("org.jetbrains.kotlin.plugin.power-assert") version "2.2.0"

}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

powerAssert {
    functions = listOf("io.kotest.matchers.shouldBe")
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("io.kotest:kotest-assertions-core:6.0.3")
    testImplementation("io.kotest:kotest-runner-junit5:6.0.3")
    testImplementation("io.kotest:kotest-property:6.0.3")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(17)
}

tasks.register<DefaultTask>("addDay") {
    val mainDir = "src/main/kotlin/"
    val resourceDir = "src/main/resources/"
    val testDir = "src/test/kotlin/"

    val day = project.properties["day"] as String? ?: throw GradleException("Must provide -Pday")
    val year = project.properties["year"] as String? ?: throw GradleException("Must provide -Pyear")

    val packageName = "year$year"

    val targetDir = project.layout.projectDirectory.dir(mainDir + packageName)

    if (targetDir.asFile.mkdirs()) {
        println("New Year creating packages $packageName")
        project.layout.projectDirectory.dir(resourceDir + packageName).asFile.mkdirs()
        project.layout.projectDirectory.dir(testDir + packageName).asFile.mkdirs()

    }


}