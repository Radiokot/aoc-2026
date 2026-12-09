fun main() {
    fun part1(input: InputStrings): Any {
        val m = buildList {
            add("#".repeat(input.first().length + 2).toCharArray())
            addAll(
                input
                    .filter(String::isNotEmpty)
                    .map { "#$it#".toCharArray() }
            )
            add("#".repeat(input.first().length + 2).toCharArray())
        }

        val m3x: Array<CharArray> = Array(m.size * 3) {
            CharArray(m[0].size * 3) { ' ' }
        }

        fun vertical3x(x: Int, y: Int) {
            //  █
            //  █
            //  █
            m3x[y - 1][x - 1] = ' '; m3x[y - 1][x] = '█'; m3x[y - 1][x + 1] = ' '
            m3x[y][x - 1] = ' '; m3x[y][x] = '█'; m3x[y][x + 1] = ' '
            m3x[y + 1][x - 1] = ' '; m3x[y + 1][x] = '█'; m3x[y + 1][x + 1] = ' '
        }

        fun horizontal3x(x: Int, y: Int) {
            //
            // ███
            //
            m3x[y - 1][x - 1] = ' '; m3x[y - 1][x] = ' '; m3x[y - 1][x + 1] = ' '
            m3x[y][x - 1] = '█'; m3x[y][x] = '█'; m3x[y][x + 1] = '█'
            m3x[y + 1][x - 1] = ' '; m3x[y + 1][x] = ' '; m3x[y + 1][x + 1] = ' '
        }

        fun bottomRight3x(x: Int, y: Int) {
            //
            //  ██
            //  █
            m3x[y - 1][x - 1] = ' '; m3x[y - 1][x] = ' '; m3x[y - 1][x + 1] = ' '
            m3x[y][x - 1] = ' '; m3x[y][x] = '█'; m3x[y][x + 1] = '█'
            m3x[y + 1][x - 1] = ' '; m3x[y + 1][x] = '█'; m3x[y + 1][x + 1] = ' '
        }

        fun bottomLeft3x(x: Int, y: Int) {
            //
            // ██
            //  █
            m3x[y - 1][x - 1] = ' '; m3x[y - 1][x] = ' '; m3x[y - 1][x + 1] = ' '
            m3x[y][x - 1] = '█'; m3x[y][x] = '█'; m3x[y][x + 1] = ' '
            m3x[y + 1][x - 1] = ' '; m3x[y + 1][x] = '█'; m3x[y + 1][x + 1] = ' '
        }

        fun topRight3x(x: Int, y: Int) {
            //  █
            //  ██
            //
            m3x[y - 1][x - 1] = ' '; m3x[y - 1][x] = '█'; m3x[y - 1][x + 1] = ' '
            m3x[y][x - 1] = ' '; m3x[y][x] = '█'; m3x[y][x + 1] = '█'
            m3x[y + 1][x - 1] = ' '; m3x[y + 1][x] = ' '; m3x[y + 1][x + 1] = ' '
        }

        fun topLeft3x(x: Int, y: Int) {
            //  █
            // ██
            //
            m3x[y - 1][x - 1] = ' '; m3x[y - 1][x] = '█'; m3x[y - 1][x + 1] = ' '
            m3x[y][x - 1] = '█'; m3x[y][x] = '█'; m3x[y][x + 1] = ' '
            m3x[y + 1][x - 1] = ' '; m3x[y + 1][x] = ' '; m3x[y + 1][x + 1] = ' '
        }

        fun unknown3x(x: Int, y: Int) {
            // □□□
            // □□□
            // □□□
            m3x[y - 1][x - 1] = '□'; m3x[y - 1][x] = '□'; m3x[y - 1][x + 1] = '□'
            m3x[y][x - 1] = '□'; m3x[y][x] = '□'; m3x[y][x + 1] = '□'
            m3x[y + 1][x - 1] = '□'; m3x[y + 1][x] = '□'; m3x[y + 1][x + 1] = '□'
        }

        (1..<m3x.size step 3).forEach { y ->
            (1..<m3x[y].size step 3).forEach { x ->
                when (m[y / 3][x / 3]) {
                    '#' -> {
                        // ###
                        // ###
                        // ###
                        m3x[y - 1][x - 1] = '#'; m3x[y - 1][x] = '#'; m3x[y - 1][x + 1] = '#'
                        m3x[y][x - 1] = '#'; m3x[y][x] = '#'; m3x[y][x + 1] = '#'
                        m3x[y + 1][x - 1] = '#'; m3x[y + 1][x] = '#'; m3x[y + 1][x + 1] = '#'
                    }

                    '.' -> {
                        unknown3x(x, y)
                    }

                    '|' -> {
                        vertical3x(x, y)
                    }

                    '-' -> {
                        horizontal3x(x, y)
                    }

                    'F' -> {
                        bottomRight3x(x, y)
                    }

                    '7' -> {
                        bottomLeft3x(x, y)
                    }

                    'L' -> {
                        topRight3x(x, y)
                    }

                    'J' -> {
                        topLeft3x(x, y)
                    }
                }
            }
        }

        val height = m.size - 2
        val width = m[0].size - 2

        do {
            var anyChanges = false
            (0..height).map { it * 3 + 1 }.forEach { y ->
                (0..width).map { it * 3 + 1 }.forEach { x ->
                    if (m3x[y][x] != '□') {
                        return@forEach
                    }

                    val above = m3x[y - 2][x]
                    val below = m3x[y + 2][x]
                    val left = m3x[y][x - 2]
                    val right = m3x[y][x + 2]

                    val cantConnectAbove = above == ' ' || above == '#'
                    val canConnectAbove = above == '█'
                    val cantConnectBelow = below == ' ' || below == '#'
                    val canConnectBelow = below == '█'
                    val cantConnectLeft = left == ' ' || left == '#'
                    val canConnectLeft = left == '█'
                    val cantConnectRight = right == ' ' || right == '#'
                    val canConnectRight = right == '█'

                    when {
                        canConnectAbove && canConnectBelow -> {
                            vertical3x(x, y)
                            anyChanges = true
                        }

                        canConnectLeft && canConnectRight -> {
                            horizontal3x(x, y)
                            anyChanges = true
                        }

                        canConnectAbove && canConnectLeft
                                || cantConnectBelow && cantConnectRight -> {
                            topLeft3x(x, y)
                            anyChanges = true
                        }

                        canConnectAbove && canConnectRight
                                || cantConnectBelow && cantConnectLeft -> {
                            topRight3x(x, y)
                            anyChanges = true
                        }

                        canConnectBelow && canConnectLeft
                                || cantConnectAbove && cantConnectRight -> {
                            bottomLeft3x(x, y)
                            anyChanges = true
                        }

                        canConnectBelow && canConnectRight
                                || cantConnectAbove && cantConnectLeft -> {
                            bottomRight3x(x, y)
                            anyChanges = true
                        }

                        cantConnectLeft && cantConnectRight -> {
                            vertical3x(x, y)
                            anyChanges = true
                        }

                        cantConnectAbove && cantConnectBelow -> {
                            horizontal3x(x, y)
                            anyChanges = true
                        }
                    }
                }
            }
        } while (anyChanges)

        var totalMicrosecondsToPrint = 0L
        (0..height).map { it * 3 + 1 }.forEach { y ->
            (0..width).map { it * 3 + 1 }.forEach { x ->
                if (m3x[y][x] != '█') {
                    return@forEach
                }

                var microsecondsToPrint = when {
                    m3x[y - 1][x] == '█' && m3x[y + 1][x] == '█' -> 2
                    m3x[y][x - 1] == '█' && m3x[y][x + 1] == '█' -> 3
                    m3x[y + 1][x] == '█' && m3x[y][x + 1] == '█' -> 5
                    m3x[y + 1][x] == '█' && m3x[y][x - 1] == '█' -> 7
                    m3x[y - 1][x] == '█' && m3x[y][x + 1] == '█' -> 11
                    m3x[y - 1][x] == '█' && m3x[y][x - 1] == '█' -> 13
                    else -> error("Oops")
                }
                val positionFactor = 1 + 1000 * ((x - 3) / 3) + ((y - 3) / 3)
                microsecondsToPrint *= positionFactor

                totalMicrosecondsToPrint += microsecondsToPrint
            }
        }
//
//        map.forEach { it.concatToString().println()}

        m3x.forEach {
            println(it.concatToString())
        }

        return totalMicrosecondsToPrint
    }

    fun part2(input: InputStrings): Any {
        return input.size
    }

    val input =
//        readInput("Day09_test")
        readInput("Day09")

    part1(input).println()
    part2(input).println()
}
