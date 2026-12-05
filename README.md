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

## [Day 3](https://adventofcode.com/2026/day/3/)

For the first part, I created a function returning a square count for a top left vertex.
The function checks all the possible square sizes.
The max square size in this case is the remaining space after the top left vertex 
on either X or Y axis, whichever is smaller.
To check if there's a square at given size, the function checks top left, top right,
bottom left and bottom right corners all have trees in them.

For the second part, I decided to also add clockwise rotation around the supposed square top left vertex.
Rotation in this case is an integer value that goes from 0 (0°) to max square size (90°),
but of course there's no point in checking the 90° rotation as it's equal to an unrotated square.

Max square size for the second part is larger than for the first one, which took me a while to figure out.
In this case, it's the biggest remaining space after the top left vertex on either X or Y axis
(switch `min()` to `max()`).

During the rotation, the top left vertex keeps its position, while other vertices drift.
Somewhat counterintuitive to me is that the top right and the bottom left vertices
move across both X and Y by the rotation value, but the bottom right one stays at the same Y
yet moves twice as much across X. It's weird but if you look at the 4x4 square rotation from the example,
that's exactly what happens.
