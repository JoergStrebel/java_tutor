# Step 10 — Lambdas and the Stream API

The last step, and the one that changes how the previous nine read. A stream is a
**pipeline**: a source, some lazy intermediate steps, and one terminal operation that runs
the whole thing. Written well, the code stops saying *how* to walk the data and starts
saying *what you want out of it*.

## Syntax card

```java
w -> w.length() > 3                  // lambda: parameter -> expression
(a, b) -> a + b                      // two parameters
() -> "hello"                        // none
w -> { var t = w.strip(); return t; } // a body needs braces and return

String::toUpperCase                  // call on each element
Integer::parseInt                    // static method
System.out::println                  // call on one particular object
Point::new                           // constructor

Predicate<String>            // String -> boolean      .test(x)
Function<String, Integer>    // String -> Integer      .apply(x)
Supplier<String>             // ()     -> String       .get()
Consumer<String>             // String -> void         .accept(x)

list.stream()                        // SOURCE
Stream.of("a", "b")   IntStream.range(0, 5)

     .filter(w -> w.length() > 3)    // INTERMEDIATE -- all lazy,
     .map(String::toUpperCase)       //   nothing runs yet
     .flatMap(List::stream)
     .distinct()  .sorted()  .sorted(cmp)  .limit(3)  .skip(2)

     .toList();                      // TERMINAL -- now it runs, once
     .count()  .forEach(...)  .reduce(0, Integer::sum)
     .anyMatch(p)  .allMatch(p)  .noneMatch(p)
     .findFirst()  .max(cmp)  .min(cmp)      // -> Optional

     .collect(Collectors.toSet())
     .collect(Collectors.joining(", "))
     .collect(Collectors.groupingBy(w -> w, Collectors.counting()))   // -> Map<T, Long>
     .collect(Collectors.toMap(w -> w, String::length))
     .collect(Collectors.partitioningBy(p))                           // -> Map<Boolean, List<T>>

     .mapToInt(String::length).sum()      .average()   // -> OptionalDouble
                              .max()      .summaryStatistics()
```

## What each piece does

**A lambda is a function without a name.** `w -> w.length() > 3` fits anywhere a
*functional interface* — an interface with exactly one abstract method — is expected. The
compiler infers the parameter types from the context, which is why you never write them.
`Drills` in step 8 was an interface with six methods; `Predicate` has one, and that is the
whole difference.

**Method references say only what matters.** When a lambda would do nothing but forward its
argument, `String::toUpperCase` beats `w -> w.toUpperCase()`. When there is real work in the
body, keep the lambda.

**Intermediate operations are lazy.** `filter`, `map`, `sorted` and friends build up a
description and run nothing. Only a terminal operation triggers the traversal, and then the
data is walked *once* with all the steps applied per element — not once per operation.
`Examples.java` proves this with `peek`.

**A stream is one-shot.** After a terminal operation the stream is spent; using it again
throws `IllegalStateException`. Streams are pipelines, not collections — if you need the
result twice, store it in a `List`.

**`groupingBy` replaces the counting loop.** Step 5's three-line `merge` loop becomes:

```java
words.stream().collect(Collectors.groupingBy(w -> w, Collectors.counting()));
```

Note the result is `Map<String, Long>` — `counting()` returns `long`, because a stream may
be longer than an `int` can count. This surprises people, so this step's signature says
`Long` deliberately.

**Sorting with a chained comparator, and why the tie-break matters.**

```java
Map.Entry.<String, Long>comparingByValue().reversed()
        .thenComparing(Map.Entry.comparingByKey())
```

`reversed()` applies to the comparator built *so far*, so counts descend while the tie-break
stays ascending. Without a tie-break, equal counts come out in whatever order the map felt
like — the same flakiness step 5 warned about.

**Primitive streams avoid boxing and add arithmetic.** `mapToInt` turns `Stream<String>` into
`IntStream`, which has `sum()`, `average()`, `max()` and `summaryStatistics()`. `average()`
returns `OptionalDouble`, because the average of nothing does not exist.

**Streams hand you Optionals constantly** — `findFirst`, `findAny`, `max`, `min`, `average`,
`reduce` without an identity. Step 9 was not a detour; it was the preparation.

**`flatMap` is step 9's `flatMap`, one level up.** Each element becomes a whole *stream*, and
they are all run together flat. `map(List::stream)` would give you `Stream<Stream<String>>` —
the same box-in-a-box mistake in different clothes.

**`toList()` versus `collect(Collectors.toList())`.** `toList()` (Java 16+) is shorter and
returns an *unmodifiable* list. Use it unless you need to change the result afterwards.

## When NOT to use a stream

This matters as much as the syntax. Use a plain loop when you:

- **need the index** — streams have no natural one
- **must modify something outside** the pipeline (a stream that mutates external state is
  a bug waiting for the day someone adds `.parallel()`)
- **want to break out early** with cleanup, or
- **are just doing one simple thing** — `for (String w : words) System.out.println(w);` is
  clearer than a stream, and always will be

And skip `.parallel()` entirely. It helps only for genuinely large data with genuinely
independent work, and it makes small jobs slower and unordered results surprising.

## Compiler-error decoder

```
error: incompatible types: cannot infer type-variable(s) R
    (argument mismatch; bad return type in lambda expression)
```
The lambda returns the wrong type for the operation. Often `map` where `filter` was meant,
or a missing `return` in a braced lambda body.

```
error: incompatible types: Stream<Stream<String>> cannot be converted to Stream<String>
```
`map` where `flatMap` was needed.

```
error: incompatible types: Object cannot be converted to String
```
Type inference lost the thread — usually a raw `List` rather than `List<String>` upstream.

```
error: local variables referenced from a lambda expression must be final
       or effectively final
```
A lambda may only read local variables that never change after assignment. This is exactly
why you cannot accumulate into a local counter inside a stream — use `count()`, `reduce`, or
a collector instead. It is a guard rail, not an obstacle.

```
error: incompatible types: bad return type in method reference
    String::length
```
The method reference does not fit the expected functional interface. Check what the operation
wants: `mapToInt` needs a `ToIntFunction`, `map` needs a `Function`.

```
Exception in thread "main" java.lang.IllegalStateException:
    stream has already been operated upon or closed
```
You reused a spent stream. Build a fresh one, or keep the result in a `List`.

```
Exception in thread "main" java.lang.IllegalStateException: Duplicate key x
```
`Collectors.toMap` met the same key twice. Supply a merge function as the third argument, or
use `groupingBy`.

```
Exception in thread "main" java.lang.NullPointerException
    at java.util.stream...
```
`Collectors.toMap` will not tolerate a null value, and `groupingBy` will not tolerate a null
key. Filter nulls out first.

## Do the drills

```bash
java src/main/java/step10_streams/Examples.java
mvn -q test -Dtest=Step10Test
```

`Examples.java` is long. The laziness demonstration and the loop-versus-stream comparison at
the end are the two parts worth sitting with.

Drill 4, `topN`, is the capstone's ranking step almost verbatim — get it clean here and you
will paste the idea straight in.

## Recall drill

From memory:

1. A pipeline that takes `List<String>`, keeps the words containing `"a"`, upper-cases them,
   and collects to a list.
2. The one-line `groupingBy` that counts occurrences, and the exact type of what it returns.
3. A pipeline that finds the longest word, returning an `Optional<String>`.

Then: **[the capstone](../CAPSTONE.md)** — one program that uses all ten steps at once.
