fun main() {
    fun part1(input: InputStrings): Any {
        return input
            .groupingBy(String::toInt)
            .eachCount()
            .toList()
            .sortedByDescending { (_, count) -> count }
            .take(3)
            .fold(1) { result, (id, _) -> result * id}
    }

    fun part2(input: InputStrings): Any {
        return input
            .groupingBy(String::toInt)
            .eachCount()
            .toList()
            .sortedByDescending { (_, count) -> count }
            .takeLast(3)
            .fold(1) { result, (id, _) -> result * id}
    }

    val input =
        readInput("Day01")
//        readInput("Day01_test")

    part1(input).println()
    part2(input).println()
}
