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
In this case, it's the biggest remaining space after the top left vertex on either X or Y axis (switch `min()` to
`max()`).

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

## [Day 6](https://adventofcode.com/2026/day/6)

For the first part, I just build the grid as a 2D array and then pick a light from the center of it.
To do this, I first find corner lights – those have 2 connections.
Then the side (perimeter) lights – those have 3.
I initialize the first grid row semi-manually: walk from a corner along the perimeter to the next corner,
put visited lights to the first grid row.
The rest of the grid rows are filled with the lights connected to the previous row.

For the second part, I understood that I had to find the required scale and rotation transformations
by comparing the triangle from my grid with the one from the problem. But I struggled to program this,
so instead I solved the second part in Figma!

2 important details that took me too much time to figure out:
1. The coordinate grid of the problem have the Y axis at the bottom.
   So, when working with 2D array indices, `Y = gridSize - arrayY`;
2. **THE ANSWER MUST CONTAIN COMMA**. So, if X=31 and Y=35, the answer is `31,35`, not `3135`.

In Figma, I placed the lights from the problem (filled squares) on a separate frame
with corresponding coordinates. On another frame, I placed the same lights from my grid (outlined squares)
and the 2026 light (multicolor square).
Then I rotated, reflected and moved my frame for the squares to match.
The final placement of the 2026 light was the answer.

<p>
    <img src="day06_2_1.webp" width="400" />
    <img src="day06_2_2.webp" width="400" />
</p>

## [Day 7](https://adventofcode.com/2026/day/7)

For the first part it's enough to correctly parse the instructions and recursively find the position of `SHOVEL`.

It took me an hour to realize the second part is an equation system problem.
This is a great progress, as it took me much longer to realize the same for some of the previous years problems. 
I took my [last year solution with the Z3 solver](https://github.com/Radiokot/aoc-2025/blob/main/README.md#day-10) as a reference
and got the answer.

Caveats:
1. Z3 constants and equations must use real numbers, not integers (found on Reddit);
2. Points have multiple instructions. Do not store instructions as `Map<PointName, Instruction>`.

## [Day 8](https://adventofcode.com/2026/day/8)

Just implement the extension algorithm the problem describes to get the first part answer.

It took me long to understand the proper part 2 solution.
I spent too much time trying to optimize the generation. Of course, you can discard one char at a step
from the beginning of the string, but it grows faster. So I tried to figure out whether after certain step
more data can be discarded. But it only gave me incorrect results.

I understood that each letter at each step can be traced back to the original seed in not so many steps.
Yet "how" didn't click for me for a long time, although I saw great visualizations on Reddit.

Now I understand it. To solve the second part, I kept in mind this property of the password generation:
Each step, for its input, takes letters that once were earlier step output.
I called step input (what step reads) and step output (what it appends) head and tail:

```
abcdeacb
  ^^^        head = indices 2..4 = "cde"
abcdeacbedc
        ^^^  tail = indices 8..10 = "edc"
```

Every letter in a step tail is a letter from this step head. Having that a head is a reversed tail,
if there's a letter index in a step head, it's possible to calculate the index of the same letter in the head.
Do you see where it's going?
I ask "what's the letter at index XXX?". 
A simple loop starts doing extension steps (only tracking length, not the actual content)
and very quickly finds a step which contains index XXX at its tail.
Now it's possible to calculate index YYY of the same letter in the step head.
This index, YYY, is much smaller than XXX, because step head is much closer to the start.
So the answer is "the letter at index XXX is the same as at index YYY".
Now the question can be repeated for the index YYY and so on and so on, until the index in question
points to a letter in the seed. It always does. 

So the answer to the second part is asking for letters from password start index password length times.

## [Day 9](https://adventofcode.com/2026/day/9)

For the first part, considering the 2D experience of previous years,
I decided to build a 3X map from the beginning. Hoped it would pay off in the second part.
I also added border around the map to avoid boundaries checks or `getOrNull()` when querying neighbors.
Took me a while to figure out all the rules for deduction
(where a trace absolutely can go, and where it absolutely can't).
The solution ended up quite bulky.

I skipped the second part for now. As I understood, I must either implement a path finding algorithm
that can revert the path on failure up to the last fork location,
and keep track of confirmed failed trace positions.
I remember doing it in one of the previous years, and I'm very reluctant to do this today.

Roman Elizarov and Reddit members also tell there's some input properties that make the solution easier,
but I don't notice these properties yet.
