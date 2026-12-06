# Advent of Code 2026 in Kotlin

## [Day 1](https://adventofcode.com/2026/day/1)

An easy hash map problem that is very convenient to solve with Kotlin standard library functions.
Group, count, sort, take, fold.

## [Day 2](https://adventofcode.com/2026/day/2)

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

## [Day 3](https://adventofcode.com/2026/day/3)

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

## [Day 4](https://adventofcode.com/2026/day/4)

1. For a barcode, a working instruction is the shortest substring of the barcode from the left,
that, if repeated, matches the barcode colors;
2. The problem doesn't actually ask for an instruction, just for its length.

Usually, first parts can be solved with bruteforce, and I solved the first part this way.
For every possible instruction length, starting from 1 to barcode length,
I check every possible instruction bruteforcing all the `?`s (6 possible colors).
So, if the instruction (barcode substring) is `??r?`, my program checks up to 6x6x6 instructions, and so on.
There are not many `?`s in first part barcodes, to the answer is produced instantly.

As for the second part – again, usually bruteforce doesn't work for second parts. 
Even on the example, my first part solution runs for a minute or so to find the 16-color instruction.
But the thing is, in order to check if a supposed instruction (barcode substring) works,
you don't have to actually substitute all the `?`s in it. And it is not needed for the answer either,
as the only thing that matters is the instruction length.

An instruction works if every color in it matches colors in the barcode at the same position
when the instruction is repeated (the step is the instruction length):
- Concrete color in an instruction matches itself or `?` in the barcode.
  Let's say you check instruction color `r` – it matches if at its positions 
  the barcode only has `r`s, or only `r`s and `?`s;
- Unknown color in an instruction matches any single color or `?` in the barcode.
  So it matches if at its positions the barcode only has `?`s,
  or only `?`s and one single color (doesn't matter which).

This check is very fast. Mine instruction was 1613 colors long.

## [Day 5](https://adventofcode.com/2026/day/5)

Is this a graph problem? DFS BFS ♂ finger in ass ♂? Anyway...

At first, I implemented the button logic. Decided to start with `Long` numbers,
but was ready to jump into `BitInteger`s in case of overflows.

For the first part, I made a recursive function that presses buttons and adds unique result values into a set.
The function calls itself with every new value after a button press, increasing the button press count.
Recursion ends when the button press count (passed as an argument) reaches 3.

I was worried that for the second part the recursion would choke.
But actually, it worked with very little modifications.
Instead of ending by the button press count, it now checks if a new value (clamped) after a button press
is already known (`MutableSet.add()` returns false). If so, no further recursive calls are made for this value.
Works very fast.

`Long` capacity for numbers turned out to be sufficient.
