package common

fun <T> List<List<T>>.printGrid(includeSize: Boolean = false, cellSize: Int = 1) {
    val xMax = this[0].size
    val yMax = this.size
    val padding = " ".repeat(cellSize)
    if (includeSize) {
        println("Grid of size $xMax x $yMax:")
    }
    if (includeSize) {
        for (x in 0 until xMax) {
            print("$x$padding")
        }
        println()
    }

    for (y in 0 until yMax) {
        for (x in 0 until xMax) {
            print("${this[y][x]}$padding")
        }
        if (includeSize) {
            println("| $y")
        } else
            println()
    }
    println()
}

fun <T> List<List<T>>.printGridUnevenSizes() {
    val maxWidth = this.maxOf { it.size }

    for (x in 0 until maxWidth) {
        val line = StringBuilder()
        for (y in indices) {
            if (x < this@printGridUnevenSizes[y].size) {
                line.append("${this@printGridUnevenSizes[y][x]} ")
            } else {
                line.append("  ") // spacing for uneven rows
            }
        }
        println(line.trimEnd())
    }
}

fun printDebugGrid(
    bounds: Point,
    emptyIndicator: String = ".",
    paddingBetween: Int = 1,
    drawCell: (Point) -> String = { "#" },
    hasCellAt: (Point) -> Boolean
) {
    val padding = " ".repeat(paddingBetween)
    for (y in 0 until bounds.y) {
        for (x in 0 until bounds.x) {
            if (hasCellAt(Point(x, y))) {
                print(drawCell(Point(x, y)) + padding)
            } else
                print(emptyIndicator + padding)
        }
        println()
    }
}


fun <T> List<List<T>>.hasCellAt(point: Point) = point.y in 0 until size && point.x in 0 until this[0].size

fun <T> List<List<T>>.getCellValue(point: Point): T = this[point.y][point.x]

val <T> List<List<T>>.bounds: Point
    get() = Point(this[0].size, this.size)


fun <T> List<List<T>>.getAdjacentCells(
    point: Point,
    includeDiagonals: Boolean = false
): List<Point> {
    val adjacent = mutableListOf<Point>()
    val directions = Point.CardinalDirections + if (includeDiagonals) Point.Diagonals else emptyList()
    for (direction in directions) {
        val neighbor = point + direction
        if (hasCellAt(neighbor)) adjacent.add(neighbor)
    }
    return adjacent
}