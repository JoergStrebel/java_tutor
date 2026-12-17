# Step 1 — Values, Variables and Formatting

Java makes you name the type of everything you store. That is the deal Java offers: you
type a little more, and in exchange the compiler catches a whole category of mistakes
before your program ever runs. This step drills the handful of types you will touch every
day and the two ways of building text that are worth having in your fingers.

## Syntax card

Re-type this from memory before you start the drills.

```java
String  name      = "Ada";        // text, DOUBLE quotes always
int     age       = 36;           // whole number
long    big       = 9_000_000_000L;  // bigger whole number, note the L
double  height    = 1.72;         // number with a decimal point
boolean isStudent = true;         // true or false, lower case
char    initial   = 'A';          // exactly one character, SINGLE quotes

var  city  = "Munich";            // compiler infers the type; still fixed forever
final double VAT = 0.19;          // final = may not be reassigned

"Hello, " + name + "!"            // concatenation
"%.2f".formatted(height)          // format spec -- uses the DEFAULT locale
String.format(Locale.ROOT, "%.2f", height)   // locale-independent -- prefer this

"""
Item:  %s
Total: %s
""".formatted(item, total)        // text block: multi-line, keeps the newlines

Integer.parseInt("42")            // String -> int   (strict: no spaces!)
Double.parseDouble("3.5")         // String -> double
String.valueOf(42)                // int -> String
(int) 9.99                        // double -> int, TRUNCATES to 9
value.getClass().getSimpleName()  // -> "Integer"
```

## What each piece does

**Declaration states a type.** `int age = 36;` says "make a slot called `age` that holds an
`int`, and put 36 in it". The type is fixed for the life of the variable. You cannot later
put a `String` in `age` — that is a compile error, not a runtime surprise, and this is the
single biggest day-to-day difference from Python.

**`var` is not dynamic typing.** `var city = "Munich";` still produces a variable of type
`String`. `var` only means "compiler, work the type out from the right-hand side so I do
not have to write it twice". `var x;` with no initialiser does not compile, because there
would be nothing to infer from.

**`+` builds strings, but watch the parentheses.** `+` evaluates left to right, so:

```java
"age " + 36 + 1     // "age 361"   -- the 1 is concatenated
"age " + (36 + 1)   // "age 37"    -- the addition happens first
```

**Integer division truncates.** `9 / 5` is `1`, not `1.8`, because both operands are `int`.
Java does not warn you. If either side is a `double` you get real division: `9 / 5.0` is
`1.8`. This is why `celsius * 9 / 5` is safe in drill 2 but `9 / 5 * celsius` is not.

**Formatting has a locale.** `"%.2f".formatted(3.5)` asks the machine's default locale how
to write a decimal point. On a German system that is a comma, so you get `"3,50"`. Whenever
the exact characters matter — a file format, a test, a protocol — say which locale you mean:

```java
String.format(Locale.ROOT, "%.2f", 3.5)   // "3.50", on every machine on earth
```

`Locale.ROOT` means "the neutral locale". Run `Examples.java` to see the difference on
your own machine.

**Text blocks** start and end with `"""` on their own lines. Java strips the common leading
indentation, measured against the least-indented line, so you can indent the block to match
your code without those spaces ending up in the string. The closing `"""` on its own line
means the string ends with a newline.

**Parsing is strict.** `Integer.parseInt` accepts digits and an optional sign, nothing else.
No surrounding spaces, no `"3.5"`, no `"twelve"`. Python's `int()` quietly tolerates
whitespace; Java's does not. Call `.strip()` yourself.

## Compiler-error decoder

Java reports most mistakes before running anything. Read them from the top: the first error
is usually the real one, and the rest are its aftershocks.

```
error: incompatible types: String cannot be converted to int
    int age = "36";
```
You put a value of one type into a slot of another. Either fix the literal (`36`) or convert
it (`Integer.parseInt("36")`).

```
error: cannot find symbol
    System.out.println(nmae);
      symbol:   variable nmae
```
A typo, or a variable used outside the `{ }` block it was declared in. Read the name in the
`symbol:` line character by character.

```
error: ';' expected
```
A missing semicolon — usually at the end of the line *above* the one being pointed at.

```
error: incompatible types: possible lossy conversion from double to int
    int n = 9.99;
```
Java will not silently throw away your decimals. Say you meant it: `int n = (int) 9.99;`

```
Exception in thread "main" java.lang.NumberFormatException: For input string: "  7  "
```
Runtime, not compile time. `Integer.parseInt` got something that is not a plain integer.
Fix: `Integer.parseInt(text.strip())`.

```
Exception in thread "main" java.lang.UnsupportedOperationException: greet
```
That is a drill you have not filled in yet. Expected — it is the starting state.

## Do the drills

```bash
java src/main/java/step01_values/Examples.java   # 1. read the worked examples
                                                 # 2. fill in Exercises.java
mvn -q test -Dtest=Step01Test                    # 3. until green
```

One drill at a time. Type the code out; do not paste it.

When you are green, open `Solutions.java` and compare — not to find out whether you were
right, but to see whether there was a shorter way to say it.

## Recall drill

Close this file and write from memory, in a scratch file or in `jshell`:

1. Three declarations: your name as a `String`, your age as an `int`, your height as a
   `double`. Then one line that prints `Ada is 36 years old and 1.72 m tall.`
2. A line that formats `2.0 / 3` to exactly three decimal places **with a dot**, on any
   machine.
3. Two lines that turn the text `"  17 "` into a number and then add 3 to it.

Tomorrow, before you start step 2, re-type this step's syntax card from `CHEATSHEET.md`
without looking. Two minutes. That repetition is what turns recognition into recall.
