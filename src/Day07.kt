import io.ksmt.KContext
import io.ksmt.expr.KApp
import io.ksmt.solver.KSolverStatus
import io.ksmt.solver.z3.KZ3Solver
import io.ksmt.sort.KRealSort
import kotlin.time.Duration.Companion.seconds

fun main() {

    fun part1(input: InputStrings): Any {

        fun getPosition(point: String): IntArray {
            val instruction =
                input
                    .first { it.startsWith("$point is") }
                    .substringAfter(" is ")

            return when {
                // X is at 123,456 means that location X is at coordinates 123,456.
                instruction.startsWith("at") -> {
                    instruction.substringAfter("at ").split(',').map(String::toInt).toIntArray()
                }

                // Y is -2,+8 from X means that location Y's coordinates can be found
                // by starting at location X and then going -2,+8 from there.
                instruction.contains("from ") -> {
                    val (dX, dY) = instruction.substringBefore(" from ").split(',').map(String::toInt)
                    val startPoint = instruction.substringAfter("from ")
                    val startPosition = getPosition(startPoint)
                    intArrayOf(
                        startPosition[0] + dX,
                        startPosition[1] + dY,
                    )
                }

                // Z is between X and Y means that location Z is exactly halfway between locations X and Y.
                instruction.contains("between") -> {
                    val (pointA, pointB) = instruction.substringAfter("between ").split(" and ")
                    val positionA = getPosition(pointA)
                    val positionB = getPosition(pointB)
                    intArrayOf(
                        (positionA[0] + positionB[0]) / 2,
                        (positionA[1] + positionB[1]) / 2,
                    )
                }

                else -> error("Oops $instruction")
            }
        }

        return getPosition("SHOVEL").joinToString(",")
    }

    fun part2(input: InputStrings): Any {
        val mathContext = KContext()
        KZ3Solver(mathContext).use { solver ->
            val pointConstants = mutableMapOf<String, Array<KApp<KRealSort, *>>>()
            with(mathContext) {
                fun ensurePointConstants(point: String) {
                    if (point in pointConstants) {
                        return
                    }

                    pointConstants[point] = arrayOf(
                        mkConst("${point}X", mkRealSort()),
                        mkConst("${point}Y", mkRealSort()),
                    )
                }

                input.filter(String::isNotEmpty).forEach { line ->
                    val (point, instruction) = line.split(" is ")
                    ensurePointConstants(point)

                    when {
                        instruction.startsWith("at") -> {
                            val position =
                                instruction.substringAfter("at ").split(',').map(String::toInt).toIntArray()

                            solver.assert(
                                mkEq(
                                    pointConstants[point]!![0],
                                    mkRealNum(position[0]),
                                )
                            )
                            solver.assert(
                                mkEq(
                                    pointConstants[point]!![1],
                                    mkRealNum(position[1]),
                                )
                            )
                        }

                        instruction.contains("from ") -> {
                            val (dX, dY) = instruction.substringBefore(" from ").split(',').map(String::toInt)
                            val startPoint = instruction.substringAfter("from ")

                            ensurePointConstants(startPoint)

                            solver.assert(
                                mkEq(
                                    mkArithAdd(
                                        pointConstants[startPoint]!![0],
                                        mkRealNum(dX),
                                    ),
                                    pointConstants[point]!![0],
                                )
                            )
                            solver.assert(
                                mkEq(
                                    mkArithAdd(
                                        pointConstants[startPoint]!![1],
                                        mkRealNum(dY),
                                    ),
                                    pointConstants[point]!![1],
                                )
                            )
                        }

                        instruction.contains("between") -> {
                            val (pointA, pointB) = instruction.substringAfter("between ").split(" and ")

                            ensurePointConstants(pointA)
                            ensurePointConstants(pointB)

                            solver.assert(
                                mkEq(
                                    mkArithAdd(
                                        pointConstants[pointA]!![0],
                                        pointConstants[pointB]!![0],
                                    ), mkArithMul(
                                        mkRealNum(2),
                                        pointConstants[point]!![0],
                                    )
                                )
                            )
                            solver.assert(
                                mkEq(
                                    mkArithAdd(
                                        pointConstants[pointA]!![1],
                                        pointConstants[pointB]!![1],
                                    ), mkArithMul(
                                        mkRealNum(2),
                                        pointConstants[point]!![1],
                                    )
                                )
                            )
                        }

                        else -> error("Oops $instruction")
                    }
                }

                assert(solver.check(10.seconds) == KSolverStatus.SAT)
            }

            return solver.model().run {
                "${eval(pointConstants["X"]!![0])},${eval(pointConstants["X"]!![1])}"
            }
        }
    }

    val input =
//        readInput("Day07_test")
        readInput("Day07")

    part1(input).println()
    part2(input).println()
}
