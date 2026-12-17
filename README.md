# Java in 10 Steps — a Muscle-Memory Tutorial

Ten steps, sixty drills, one capstone. The aim is not to *know about* Java's core constructs
but to type them without thinking — so that when you have an idea, the syntax is not in the
way.

Modern Java throughout: records, sealed types, pattern matching, `Optional` and streams are
core material here, not an advanced appendix. Everything targets **JDK 21+**.

## Setup

```bash
cd java_tutor
java --version      # 21 or newer
mvn --version       # any Maven 3.6+
```

The first `mvn test` downloads JUnit and a couple of Maven plugins, once. After that it runs
offline (`mvn -o test`).

Run every command from this directory.

## The study loop

The method matters as much as the material. For each step:

1. **Read the syntax card** at the top of the step's page in [`steps/`](steps/). Then close it.
2. **Run the examples** and read the output alongside the source:
   ```bash
   java src/main/java/step01_values/Examples.java
   ```
   No build needed — the JDK compiles and runs a single file directly. Change a value, run it
   again, see what happens. Break it on purpose.
3. **Fill in `Exercises.java`**, one drill at a time. Replace each
   `throw new UnsupportedOperationException(...)` with real code. Type it out; do not paste.
4. **Run the tests** until they are green:
   ```bash
   mvn -q test -Dtest=Step01Test
   ```
   Read the failure messages — they name the drill and say what was expected.
5. **Compare with `Solutions.java`.** Not to check whether you were right (the tests did
   that) but to see whether there was a shorter way to say it.
6. **Do the recall drill** at the bottom of the step page, from memory, in a scratch file or
   in `jshell`.
7. **The next day, before starting the new step**, re-type the previous step's syntax card
   from [`CHEATSHEET.md`](CHEATSHEET.md) without looking. This spacing is what turns
   recognition into recall. It takes two minutes and it is the highest-value part of the
   whole tutorial.

One step per session is a good pace. Two is fine. Ten in a weekend will not stick, because
muscle memory is built by spacing, not by volume.

## The ten steps

| # | Step | What you drill |
|---|------|----------------|
| 1 | [Values](steps/01_values.md) | Types, `var`, `final`, text blocks, `String.format`, parsing, casting |
| 2 | [Conditionals](steps/02_conditionals.md) | `if`/`else if`, `&&`/`\|\|`, ternary, **switch expressions**, pattern matching, `when` |
| 3 | [Loops & arrays](steps/03_loops.md) | `for`, enhanced `for`, `while`, `do-while`, `break`/`continue`, arrays, `Arrays` |
| 4 | [Strings](steps/04_strings.md) | **`==` vs `.equals`**, immutability, `split`/`join`/`substring`, `StringBuilder` |
| 5 | [Collections](steps/05_collections.md) | `List`, `Map`, `Set`, generics, `merge`, `computeIfAbsent`, `Comparator` |
| 6 | [Methods & exceptions](steps/06_methods.md) | Overloading, varargs, recursion, pass-by-value, `try`/`catch`, files |
| 7 | [Records & enums](steps/07_records.md) | `class` vs `record`, compact constructors, value semantics, `enum` |
| 8 | [Interfaces & sealed types](steps/08_interfaces.md) | `interface`, `default`, **`sealed`**, record patterns, exhaustive switch |
| 9 | [Optional](steps/09_optional.md) | `ofNullable`, `map`/`flatMap`/`filter`, `orElse*`, and the anti-patterns |
| 10 | [Streams](steps/10_streams.md) | Lambdas, method refs, `filter`/`map`/`collect`, `groupingBy`, `flatMap` |

Then: **[`CAPSTONE.md`](CAPSTONE.md)** — one program that uses all ten at once.
And optionally: **[the appendix](steps/11_modern.md)** — virtual threads, sequenced
collections, gatherers, compact source files.

The order is deliberate. Strings come before collections so that indexing is learned on text
you can see. Methods are formalised at 6 even though every drill from step 1 *is* one — by
then their shape is already familiar. Records come before interfaces because sealed
hierarchies are built out of records. And `Optional` comes immediately before streams,
because `findFirst`, `max` and `average` all return one — step 10 opens by cashing in step 9.

## Files in each step

| File | What it is |
|------|-----------|
| `steps/NN_name.md` | The lesson: syntax card, explanation, compiler-error decoder, recall drill |
| `Examples.java` | Runnable annotated demonstrations. Read the output next to the code |
| `Exercises.java` | **The file you edit.** Six drills as method stubs |
| `Solutions.java` | Reference answers with comments explaining the *why* |
| `Drills.java` | Plumbing: the interface tying the three together. Ignore it until step 8 |
| `src/test/java/.../StepNNTest.java` | The checks. You need not edit these, but do read them |

## Useful commands

```bash
mvn -q test                              # every step at once
mvn -q test -Dtest=Step04Test            # one step
mvn -q test -Dtest=Step04Test#drill3*    # one drill
mvn -q test -Djtutor.solutions=true      # check the reference answers pass too
mvn -o -q test                           # offline, after the first run

java src/main/java/step04_strings/Examples.java   # run examples, no build
jshell                                            # the REPL -- try anything, instantly
```

`jshell` is worth the two minutes it takes to get used to. Paste any snippet from a syntax
card straight into it and see the result immediately.

## If you get stuck

- **Read the first compile error, not the last.** Java reports knock-on errors after the real
  one, and fixing the first often clears five. Every step page has a
  **compiler-error decoder** listing the errors that step tends to produce and what they
  actually mean.
- **Print the thing.** `System.out.println(x.getClass().getSimpleName() + ": " + x)` answers
  "what have I actually got here?", which is the question behind most beginner bugs.
- **Try it in `jshell`.** There is no faster feedback loop.
- **Peek at the solution, then close it and retype the drill from scratch.** Reading a
  solution teaches you very little; reproducing it teaches you a lot.

## Two things that will confuse you early

**Everything must compile, including drills you have not started.** Java compiles the whole
project at once, so a syntax error in step 7 stops step 1's tests from running. That is why
every unfinished drill throws `UnsupportedOperationException` rather than being left empty —
a stub that *throws* still compiles. Leave those lines in place until you replace them with
real code.

**`implements Drills` in every `Exercises.java`** is the plumbing that lets the tests run
against either your work or the reference answers. It also means the compiler checks your
method signatures for you, so a typo in a drill name is a build error rather than a confusing
test failure. Step 8 explains what an interface actually is; ignore the line until then.

## A note on the tests

Tests check *behaviour*, not implementation. If a drill says "practise `computeIfAbsent`" and
you solve it with a loop and a null check, the test will still pass — but you will have
skipped the rep. The drills are suggestions your fingers benefit from following.

`jtutor/JavaTutor.java` is one method's worth of plumbing wrapped in explanatory comments.
You can ignore it; come back after step 8, when generics and interfaces will both make sense.
