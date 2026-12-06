fun main() {

    fun getGrid(
        input: InputStrings,
    ): Array<IntArray> {
        val connections: MutableMap<Int, MutableSet<Int>> = mutableMapOf()

        input.filter(String::isNotBlank).forEach { line ->
            val source = line
                .substringBefore('-')
                .toInt()
            val destinations =
                line
                    .substringAfter('-')
                    .split(',')
                    .map(String::toInt)

            destinations.forEach { destination ->
                connections
                    .getOrPut(source, ::mutableSetOf)
                    .add(destination)
                connections
                    .getOrPut(destination, ::mutableSetOf)
                    .add(source)
            }
        }

        val corners =
            connections
                .filter { (_, destinations) -> destinations.size == 2 }
                .keys

        val perimeter =
            connections
                .filter { (_, destinations) -> destinations.size == 3 }
                .keys

        val gridSize =
            (perimeter.size + corners.size * 2) / 4

        val grid: Array<IntArray> = Array(gridSize) { IntArray(gridSize) }

        // First row initialization.
        val gridSet = mutableSetOf<Int>()
        grid[0][0] = corners.first()
        gridSet += grid[0][0]
        (1..<gridSize).forEach { x ->
            val light = connections[grid[0][x - 1]]!!.first {
                (it in perimeter || it in corners) && it !in gridSet
            }
            grid[0][x] = light
            gridSet += light
        }

        // Rest of the rows.
        (1..<gridSize).forEach { y ->
            (0..<gridSize).forEach { x ->
                val light = connections[grid[y - 1][x]]!!.first {
                    it !in gridSet
                }
                grid[y][x] = light
                gridSet += light
            }
        }

        return grid
    }

    fun part1(input: InputStrings): Any {
        val grid = getGrid(input)
        val gridSize = grid.size
        return grid[gridSize / 2][gridSize / 2]
    }

    fun part2(input: InputStrings): Any {
        val grid = getGrid(input)
        val gridSize = grid.size

        val targetTriangleXy = arrayOf(
            intArrayOf(47, 30),
            intArrayOf(29, 59),
            intArrayOf(56, 35),
        )

        val triangleXY = Array(3) { IntArray(2) }
        val goalXY = IntArray(2)
        grid.indices.forEach { y ->
            grid.indices.forEach { x ->
                when (grid[y][x]) {
                    1 -> {
                        triangleXY[0][0] = x
                        triangleXY[0][1] = gridSize - y
                    }

                    2 -> {
                        triangleXY[1][0] = x
                        triangleXY[1][1] = gridSize - y
                    }

                    3 -> {
                        triangleXY[2][0] = x
                        triangleXY[2][1] = gridSize - y
                    }

                    2026 -> {
                        goalXY[0] = x
                        goalXY[1] = gridSize - y
                    }
                }
            }
        }

        println("My 1: ${triangleXY[0][0]},${triangleXY[0][1]}")
        println("My 2: ${triangleXY[1][0]},${triangleXY[1][1]}")
        println("My 3: ${triangleXY[2][0]},${triangleXY[2][1]}")
        println("My 2026: ${goalXY[0]},${goalXY[1]}")

        return 0
    }

    val input =
//        readInput("Day06_test")
        readInput("Day06")

    part1(input).println()
    part2(input).println()
}
