package year2025

import common.Day
import kotlin.math.absoluteValue

fun main() = Day01().run()

class Day01 : Day(1, 2025) {
    companion object {
        fun mapToRotation(line: String): Int {
            return when (line.first()) {
                'L' -> -line.drop(1).toInt()
                'R' -> line.drop(1).toInt()
                else -> throw IllegalArgumentException("Invalid rotation direction: $line")
            }
        }


    }


    override fun partOne(input: String): Any {
        val rotations = input.lines().map { mapToRotation(it) }
        var dial = 50
        var count = 0

        rotations.forEach { rotation ->
            dial += rotation
            while (dial < 0) dial += 100
            while (dial > 99) dial -= 100
            if (dial == 0) count++
        }
        return count
    }

    override fun partTwo(input: String): Any {
        val bumps = input.lines().map { mapToRotation(it) }

        return bumps.fold(50 to 0) { (dial, zeroes), bump ->
            val nextDial = (dial + bump).mod(100)

            val untilNextZero = when {
                dial == 0 -> 100
                bump > 0 -> 100 - dial
                else -> dial
            }

            val nextZeroes = zeroes + when {
                bump.absoluteValue >= untilNextZero -> 1 + (bump.absoluteValue - untilNextZero) / 100
                else -> 0
            }

            nextDial to nextZeroes
        }.second
    }
}