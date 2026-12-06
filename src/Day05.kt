fun main() {

    fun pressButton(
        button: String,
        value: String,
    ): String = when {
        // [A]: When pressed, appends A to the displayed value.
        button.length == 1 -> {
            val digit = button
            if (value == "0") digit else value + digit
        }

        // [*A]: When pressed, multiplies the displayed value by A.
        button.startsWith('*') -> {
            val digit = button.drop(1).toLong()
            (value.toLong() * digit).toString()
        }

        // [/A]: When pressed, divides the displayed value by A, rounded down.
        button.startsWith('/') -> {
            val digit = button.drop(1).toLong()
            (value.toLong() / digit).toString()
        }

        // [A->B]: When pressed, replaces all instances of A in the displayed value with B.
        button.contains("->") -> {
            val toReplace = button.first()
            val replacement = button.last()
            value.replace(toReplace, replacement)
        }

        // [oct]: When pressed, replaces the displayed value with the digits of its octal representation.
        button == "oct" -> {
            value.toLong().toString(
                radix = 8,
            )
        }

        // [bksp]: When pressed, removes the rightmost digit of the displayed value.
        button == "bksp" -> {
            if (value.length > 1) value.dropLast(1) else "0"
        }

        else -> error("Unhandled button $button")
    }

    fun part1(input: InputStrings): Any {
        val buttons =
            input
                .filterNot(String::isBlank)
                .first()
                .split(' ')
                .map { it.trim('[', ']') }

        fun findNumbers(
            pressedButtonCount: Int,
            value: String,
            outNumbers: MutableSet<String>,
        ) {
            if (pressedButtonCount == 3) {
                return
            }

            buttons.forEach { button ->
                val newValue = pressButton(
                    button = button,
                    value = value,
                )
                outNumbers += newValue
                findNumbers(
                    pressedButtonCount = pressedButtonCount + 1,
                    value = newValue,
                    outNumbers = outNumbers,
                )
            }
        }

        val numbers = mutableSetOf<String>()
        findNumbers(
            pressedButtonCount = 0,
            value = "0",
            outNumbers = numbers,
        )

        return numbers.sumOf(String::toLong)
    }

    fun part2(input: InputStrings): Any {
        val buttons =
            input
                .filterNot(String::isBlank)
                .first()
                .split(' ')
                .map { it.trim('[', ']') }

        fun findNumbers(
            value: String,
            outNumbers: MutableSet<String>,
        ) {
            buttons.forEach { button ->
                var newValue = pressButton(
                    button = button,
                    value = value,
                )
                if (newValue.length > 4) {
                    newValue = value
                }
                if (outNumbers.add(newValue)) {
                    findNumbers(
                        value = newValue,
                        outNumbers = outNumbers,
                    )
                }
            }
        }

        val numbers = mutableSetOf<String>()
        findNumbers(
            value = "0",
            outNumbers = numbers,
        )

        return numbers.sumOf(String::toLong)
    }

    val input =
//        readInput("Day05_test")
        readInput("Day05")

    part1(input).println()
    part2(input).println()
}
