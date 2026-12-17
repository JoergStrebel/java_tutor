# Step 3 — Loops and Arrays

Two things at once, because in Java they arrive together: the loop shapes, and the fixed-size
container you will loop over until step 5 gives you a better one. Arrays are worth knowing
even though you will mostly use `List` later — every `main(String[] args)` hands you one, and
the indexing habits transfer unchanged.

## Syntax card

```java
int[]    scores = {90, 72, 85};      // literal
int[]    empty  = new int[3];        // 3 slots, all 0
String[] names  = new String[2];     // 2 slots, both null
int[][]  grid   = new int[3][4];     // 3 rows of 4

scores.length                        // a FIELD -- no parentheses
scores[0]                            // first
scores[scores.length - 1]            // last

for (int s : scores) { ... }         // enhanced for: values only
for (int i = 0; i < scores.length; i++) { ... }   // classic: you get the index
for (int i = 5; i > 0; i--) { ... }               // counting down
for (int i = 0; i < 10; i += 2) { ... }           // stepping

while (condition) { ... }            // may run zero times
do { ... } while (condition);        // always runs at least once

break;                               // leave the loop
continue;                            // skip to the next iteration

Arrays.toString(scores)              // "[90, 72, 85]"
Arrays.deepToString(grid)            // for 2-D
Arrays.sort(scores)                  // sorts IN PLACE
Arrays.copyOf(scores, scores.length) // a copy
Arrays.equals(a, b)                  // contents -- because == compares identity
```

## What each piece does

**Arrays have a fixed length, chosen when they are created.** There is no `add`. If you need
to grow, you make a bigger array and copy — which is precisely what `ArrayList` does for you
in step 5. `length` is a field, not a method: `scores.length`, never `scores.length()`.
Confusingly, `String` does the opposite: `text.length()`. You will type the wrong one for a
while; the compiler will catch it every time.

**The accumulator is the loop shape to memorise.** Declare before, update inside, return
after:

```java
int total = 0;                 // before
for (int n : numbers) {
    total += n;                // inside
}
return total;                  // after
```

Declaring `total` inside the loop would create a fresh one on each iteration and lose the
running result. Nearly every drill in this tutorial is a variation on these four lines.

**Enhanced for when you want values, classic for when you want indices.** `for (int s : scores)`
is shorter and cannot go out of bounds, so prefer it. Reach for the classic form only when
you genuinely need `i` — to report a position, to walk two arrays together, or to write into
a result array.

**`while` tests first, `do-while` tests last.** A `while` body may run zero times; a
`do-while` body always runs at least once. If a `while` loop hangs, something inside it is
failing to change the condition — that is the bug, essentially every time.

**Return early rather than setting a flag.** Inside a search loop, `return i;` the moment you
find the answer. Use `break` when there is still work to do after the loop finishes. The `-1`
for "not found" is a Java-wide convention: `String.indexOf` and `List.indexOf` both use it.

**Printing an array gives you gibberish.** `System.out.println(scores)` prints something like
`[I@6d06d69c` — the type and identity, not the contents. Use `Arrays.toString`, and
`Arrays.deepToString` for 2-D. Likewise `==` on two arrays asks "are these the same object?",
so use `Arrays.equals` to compare contents. This is the same trap as `==` on Strings, which
step 4 takes apart properly.

**A 2-D array is an array of arrays.** `new int[3][4]` builds one outer array of 3 elements,
each holding its own `int[4]`. So `grid[i]` is an `int[]` you can pass around on its own, and
rows need not all be the same length.

## Compiler-error decoder

```
error: cannot find symbol
    scores.length()
      symbol: method length()
```
Arrays use the field `length`; Strings use the method `length()`. You reached for the wrong one.

```
error: array required, but String found
    text[0]
```
Strings are not arrays. Use `text.charAt(0)`, or `text.toCharArray()` first.

```
error: for-each not applicable to expression type
    for (char c : text)
```
Same cause — a `String` is not iterable in Java. `for (char c : text.toCharArray())` works.

```
error: incompatible types: possible lossy conversion from int to char
```
Mixing `char` and `int` arithmetic. `char` really is a number, which is occasionally useful
and frequently surprising.

```
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException:
    Index 4 out of bounds for length 4
```
Valid indices are `0` to `length - 1`. An off-by-one, usually `<=` where you wanted `<`.

```
Exception in thread "main" java.lang.NullPointerException:
    Cannot read the array length because "names[0]" is null
```
`new String[2]` gives you two slots holding `null`, not two empty Strings. Objects in a new
array start as null; only primitives start at 0.

**A loop that never finishes** produces no error at all — the program just sits there. Press
`Ctrl-C` and look for the variable your condition depends on. Something has to change it.

## Do the drills

```bash
java src/main/java/step03_loops/Examples.java
mvn -q test -Dtest=Step03Test
```

## Recall drill

From memory:

1. A loop that sums the numbers in an `int[]` — the accumulator, all four lines.
2. A loop that prints the elements of a `String[]` with their index, as `0: Ada`.
3. Nested loops that print a 3×3 grid of `*` characters.

Before starting step 4, re-type step 2's card from `CHEATSHEET.md` without looking.
