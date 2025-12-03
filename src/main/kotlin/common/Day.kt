package common

import kotlin.time.measureTime

//yearxxxx/Dayxx.kt
//Res//yearxxxx/Dayxx.txt

abstract class Day(private val day: Int, private val year: Int) {
    private val path: String get() = "/year$year/Day${day.toString().padStart(2, '0')}.txt"


//    private val dayString get() = day.toString().padStart(2, '0')
//    private val path: String get() = "src/main/kotlin/Y2025/day$dayString/input.txt"

    abstract fun partOne(input: String): Any
    abstract fun partTwo(input: String): Any

    fun getInputText(): String =
        this::class.java.getResource(path)?.readText() ?: throw Error("Could not find input file")

    fun run() {
        val data = getInputText().trimEnd()
        println("Part 1:")

        try {
            var result: Any
            val time = measureTime {
                result = partOne(data)
            }

            println(result)
            println("Took: $time")

        } catch (e: Error) {
            println(e)
        }
        println("-------------------")
        println("Part 2:")
        try {
            var result: Any
            val time = measureTime {
                result = partTwo(data)
            }
            println(result)
            println("Took: $time")
        } catch (e: Error) {
            println(e)
        }

    }
}