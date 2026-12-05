fun main() {
    val colors = "roygbv"
    val any = '?'

    fun part1(input: InputStrings): Any {
        val barcodes = input.filter(String::isNotBlank)

        fun anyWorkingInstructions(
            barcode: String,
            instructionAlternatives: Array<CharArray>,
        ): Boolean {
            val firstAlternativeIndex =
                instructionAlternatives.indexOfFirst { it.size > 1 }

            if (firstAlternativeIndex == -1) {
                val instruction =
                    instructionAlternatives.joinToString(
                        separator = "",
                        transform = {
                            it.joinToString(
                                separator = "",
                            )
                        }
                    )
                val output = instruction.repeat(barcode.length / instruction.length + 1)
                return barcode.zip(output).all { (barcodeChar, outputChar) ->
                    barcodeChar == any || barcodeChar == outputChar
                }
            }

            return instructionAlternatives[firstAlternativeIndex].any { alternative ->
                anyWorkingInstructions(
                    barcode = barcode,
                    instructionAlternatives = arrayOf(
                        *instructionAlternatives
                            .take(firstAlternativeIndex)
                            .toTypedArray(),
                        charArrayOf(alternative),
                        *instructionAlternatives
                            .drop(firstAlternativeIndex + 1)
                            .toTypedArray(),
                    )
                )
            }
        }

        return barcodes.sumOf { barcode ->
            (1..barcode.length).first { instructionLength ->
                anyWorkingInstructions(
                    barcode = barcode,
                    instructionAlternatives = Array(instructionLength) { i ->
                        if (barcode[i] == any)
                            colors.toCharArray()
                        else
                            charArrayOf(barcode[i])
                    },
                )
            }
        }
    }

    fun part2(input: InputStrings): Any {
        val barcode =
            input
                .filter(String::isNotBlank)
                .joinToString(
                    separator = "",
                )

        (1..barcode.length).forEach instructionLengthCheck@{ instructionLength ->
            val instruction = barcode.take(instructionLength).toCharArray()

            for (instructionColorIndex in instruction.indices) {
                val barcodeColorsToMatch = mutableSetOf<Char>()
                for (barcodeIndex in instructionColorIndex..<barcode.length step instructionLength) {
                    barcodeColorsToMatch += barcode[barcodeIndex]
                }

                val instructionColor = instruction[instructionColorIndex]
                if (instructionColor == any) {
                    if (barcodeColorsToMatch.size == 1
                        || barcodeColorsToMatch.size == 2 && any in barcodeColorsToMatch
                    ) {
                        // Cool.
                    } else {
                        return@instructionLengthCheck
                    }
                } else {
                    if (barcodeColorsToMatch.size == 1 && instructionColor in barcodeColorsToMatch
                        || barcodeColorsToMatch.size == 2 && any in barcodeColorsToMatch && instructionColor in barcodeColorsToMatch
                    ) {
                        // Cool.
                    } else {
                        return@instructionLengthCheck
                    }
                }
            }

            return instruction.size
        }

        return "fail :("
    }

    val input =
//        readInput("Day04_test")
        readInput("Day04")

    part1(input).println()
    part2(input).println()
}
