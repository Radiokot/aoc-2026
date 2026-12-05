fun main() {
    fun part1(input: InputStrings): Any {
        val road = "roygbv"
        val program = input.first()
        var index = 0
        var distance = 0
        program.forEach { nextWaypoint ->
            do {
                distance++
                index = (index + 1) % road.length
            } while (road[index] != nextWaypoint)
        }
        return distance
    }

    fun part2(input: InputStrings): Any {
        val road = "roygbv"
        val program = input.first()
        val instructionCount: MutableMap<Char, Int> =
            program
                .groupingBy { it }
                .eachCountTo(mutableMapOf())
        var index = 0
        var distance = 0
        do {
            var compromise = 0
            do {
                val preferredNextWaypoint = road[(road.length + index - compromise) % road.length]
                if (instructionCount.getOrDefault(preferredNextWaypoint, 0) > 0) {
                    instructionCount[preferredNextWaypoint] =
                        instructionCount[preferredNextWaypoint]!! - 1
                    do {
                        distance++
                        index = (index + 1) % road.length
                    } while (road[index] != preferredNextWaypoint)
                    break
                }
                compromise++
            } while (true)
        } while (instructionCount.values.sum() > 0)
        return distance
    }

    val input =
//        readInput("Day02_test")
        readInput("Day02")

    part1(input).println()
    part2(input).println()
}
