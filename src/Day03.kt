import kotlin.math.max
import kotlin.math.min

fun main() {
    val tree = '#'

    fun part1(input: InputStrings): Any {
        val map = input.filterNot(String::isBlank)
        val width = map.first().length
        val height = map.size

        fun getSquareCount(topLeftX: Int, topLeftY: Int): Int {
            if (map[topLeftY][topLeftX] != tree) {
                return 0
            }
            var squareSize = min(
                width - 1 - topLeftX,
                height - 1 - topLeftY
            )
            var count = 0
            while (squareSize > 0) {
                if (
                //     Top right
                    map[topLeftY][topLeftX + squareSize] == tree
                    // Bottom left
                    && map[topLeftY + squareSize][topLeftX] == tree
                    // Bottom right
                    && map[topLeftY + squareSize][topLeftX + squareSize] == tree
                ) {
                    count++
                }
                squareSize--
            }
            return count
        }

        return (0..<height).sumOf { y ->
            (0..<width).sumOf { x ->
                getSquareCount(x, y)
            }
        }
    }

    fun part2(input: InputStrings): Any {
        val map = input.filterNot(String::isBlank)
        val width = map.first().length
        val height = map.size

        fun getSquareCount(topLeftX: Int, topLeftY: Int): Int {
            if (map[topLeftY][topLeftX] != tree) {
                return 0
            }
            var squareSize = max(
                width - 1 - topLeftX,
                height - 1 - topLeftY
            )
            var count = 0
            while (squareSize > 0) {
                (0..<squareSize).forEach { rotation ->
                    if (
                    //     Top right
                        map.getOrNull(topLeftY + rotation)?.getOrNull(topLeftX + squareSize - rotation) == tree
                        // Bottom left
                        && map.getOrNull(topLeftY + squareSize - rotation)?.getOrNull(topLeftX - rotation) == tree
                        // Bottom right
                        && map.getOrNull(topLeftY + squareSize)?.getOrNull(topLeftX + squareSize - rotation * 2) == tree
                    ) {
                        count++
                    }
                }
                squareSize--
            }
            return count
        }

        return (0..<height).sumOf { y ->
            (0..<width).sumOf { x ->
                getSquareCount(x, y)
            }
        }
    }

    val input =
//        readInput("Day03_test")
        readInput("Day03")

    part1(input).println()
    part2(input).println()
}
