# Advent of Code 2026 in Kotlin

## [Day 1](https://adventofcode.com/2026/day/1/)

An easy hash map problem that is very convenient to solve with Kotlin standard library functions.
Group, count, sort, take, fold.

## [Day 2](https://adventofcode.com/2026/day/2/)

At first, I didn't even understand the problem. If my test data is a program, where's the road?
Apparently, the road is an infinitely repeating sequence of `roygbv`.

So for the first part I made the robot travel to the next waypoint of the program,
with an index wrap-around (`index = (index + 1) % road.length`).

For the second part, I first counted all the instructions in the program.
Then, on each step I select preferred next waypoint and check
if there's a corresponding instruction left in the program.
If so, move and decrease the instruction count. If not, pick less preferable waypoint.
The preferred waypoint (to travel the longest distance) is initially the one the robot is standing at,
but if it can't be taken, a less preferable waypoint is next to the left and so on.
Movement continues until there are no instructions left in the program.
