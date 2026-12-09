import java.util.*

fun main() {
    fun part1(input: InputStrings): Any {
        val seed = input[0].substringAfter(": ")
        val passwordStart = input[1].substringAfter(": ").toInt()
        val passwordLength = input[2].substringAfter(": ").toInt()

        val extended = LinkedList(seed.toMutableList())
        var extendedLength = extended.size
        var step = 1
        while (extendedLength < passwordStart + passwordLength - 1) {
            extended += extended.take(step).reversed()
            extended.removeFirst()
            extendedLength += step
            ++step
        }
        return extended
            .drop(passwordStart - step)
            .take(passwordLength)
            .joinToString("")
    }

    fun part2(input: InputStrings): Any {
        val seed = input[0].substringAfter(": ")
        val scary =
//            0L
//        1000000000L
            100000000000000L
        val passwordStart = scary + input[1].substringAfter(": ").toInt()
        val passwordLength = input[2].substringAfter(": ").toInt()

        fun letterAt(index: Long): Char {
            if (index < seed.length) {
                return seed[index.toInt()]
            }

            var extendedLength: Long = seed.length.toLong()
            var step = 1
            var stepTailStartIndex = 0L
            var stepTailEndIndex = 0L

            // I repeat steps until the letter index is in the step tail.
            // Step tail is the letters it added to the end of the sequence.
            // Only count extended length, without storing the actual content.
            while (index !in stepTailStartIndex..stepTailEndIndex) {
                stepTailStartIndex = extendedLength
                extendedLength += step
                stepTailEndIndex = extendedLength - 1
                ++step
            }
            --step

            // Step head is the letters it read and reversed.
            val stepHeadStartIndex = step - 1
            val stepHeadEndIndex = stepHeadStartIndex + step - 1

            // The letter in the tail has its index in the head,
            // it's just counted backwards (not added to the start but subtracted from the end).
            val indexInStepTail = index - stepTailStartIndex
            val indexInStepHead = stepHeadEndIndex - indexInStepTail

            // The index in step head was once index in much earlier step tail.
            // And it points to the same letter!
            // Now the search can repeat but with much smaller index.
            // Eventually it will point to a letter in the seed.
            return letterAt(indexInStepHead)
        }

        return ((passwordStart - 1)..<(passwordStart + passwordLength - 1))
            .map(::letterAt)
            .joinToString("")
    }

    val input =
//        readInput("Day08_test")
        readInput("Day08")

    part1(input).println()
    part2(input).println()
}
