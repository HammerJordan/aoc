@file:OptIn(ExperimentalKotlinGradlePluginApi::class)

import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.gradle.api.tasks.Exec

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

    val targetDir = project.layout.projectDirectory.dir(mainDir + packageName).asFile
    val targetTestDir = project.layout.projectDirectory.dir(testDir + packageName).asFile
    val targetResourceDir = project.layout.projectDirectory.dir(resourceDir + packageName).asFile

    if (targetDir.mkdirs()) {
        println("New Year creating packages $packageName")
        targetTestDir.mkdirs()
        targetResourceDir.mkdirs()
    }

    val dayName = "Day${day.padStart(2, '0')}"

    run {
        val dayTemplateFile = project.layout.projectDirectory.dir(mainDir + "common/DayTemplate.kt").asFile

        val dayTemplateContent = dayTemplateFile.readText()

        val updatedDayTemplateContent = dayTemplateContent
            .replace("package common", "package $packageName")
            .replace("DayTemplate().run()", "$dayName().run()")
            .replace("DayTemplate: Day(0, 0)", "$dayName: Day($day, $year)")

        val targetFile = File(targetDir, "$dayName.kt")

        if(targetFile.exists()) throw GradleException("A file with name $dayName already exists in $targetDir/$dayName.kt")


        targetFile.writeText(updatedDayTemplateContent)
    }

    run {
        val dayTestTemplateFile = project.layout.projectDirectory.dir(testDir + "common/DayTestTemplate.kt").asFile

        val dayTestTemplateContent = dayTestTemplateFile.readText()

        val updatedTestContent = dayTestTemplateContent
            .replace("package common", "package $packageName")
            .replace("DayTestTemplate", "${dayName}Test")
            .replace("DayTemplate()", "$dayName()")

        val targetFile = File(targetTestDir, "${dayName}Test.kt")
        targetFile.writeText(updatedTestContent)
    }


    val targetFile = File(targetResourceDir, "$dayName.txt")
    targetFile.createNewFile()

    finalizedBy("downloadInput")



}

tasks.register<Exec>("downloadInput") {
    val day = project.properties["day"] as String? ?: throw GradleException("Must provide -Pday")
    val year = project.properties["year"] as String? ?: throw GradleException("Must provide -Pyear")


    val path = "src/main/resources/year$year/Day${day.padStart(2, '0')}.txt"


    val cookie = "53616c7465645f5f62020b0fede6b6627df7755e1a4c2b6795eda9e0c2ff4de3abcec8b1eef4493e4e4645052c886beab26e99f24d9bd8cc491b14ff10e1e614"
    val url = "https://adventofcode.com/$year/day/$day/input"
    val session = "session=$cookie"

    commandLine(
        "curl.exe",
        "--cookie",session,
        url,
        "-o", path
    )

    outputs.file(path)

}
