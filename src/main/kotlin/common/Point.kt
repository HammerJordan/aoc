package common

enum class Direction(val point: Point) {
    North(Point.Down),
    East(Point.Right),
    South(Point.Up),
    West(Point.Left),
}


fun Direction.rotateCW(): Direction {
    return when (this) {
        Direction.North -> Direction.East
        Direction.East -> Direction.South
        Direction.South -> Direction.West
        Direction.West -> Direction.North
    }
}


data class Point(
    val x: Int,
    val y: Int
) {
    companion object {
        val Zero = Point(0, 0)
        val Up = Point(0, 1)
        val Down = Point(0, -1)
        val Left = Point(-1, 0)
        val Right = Point(1, 0)
        val CardinalDirections = listOf(Up, Down, Left, Right)

        val UpLeft = Point(-1, 1)
        val UpRight = Point(1, 1)
        val DownLeft = Point(-1, -1)
        val DownRight = Point(1, -1)
        val Diagonals = listOf(UpLeft, UpRight, DownLeft, DownRight)
    }

    override fun toString(): String {
        return "($x,$y)"
    }

    operator fun plus(other: Point): Point {
        return Point(x + other.x, y + other.y)
    }

    operator fun minus(other: Point): Point {
        return Point(x - other.x, y - other.y)
    }

    operator fun times(scalar: Int): Point {
        return Point(x * scalar, y * scalar)
    }

    fun normalize(): Point {
        return Point(x.coerceIn(-1..1), y.coerceIn(-1..1))
    }

    fun isWithin(other: Point): Boolean {
        return x <= other.x && y <= other.y && x >= 0 && y >= 0
    }

    fun cardinalNeighbors(): List<Point> {
        return CardinalDirections.map { this + it }
    }


}

fun Point.Companion.getDirections(allowCorners: Boolean = true, removeZero: Boolean = true): List<Point> {
    val result = mutableListOf<Point>()
    for (x in -1..1) {
        for (y in -1..1) {
            result.add(Point(x, y))
        }
    }
    result.remove(Point.Zero)

    if (!allowCorners) {
        return result.filter { it.x == 0 || it.y == 0 }
    }

    return result
}
