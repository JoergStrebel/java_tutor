# Step 6 — Methods, Exceptions and Files

You have been writing methods since step 1 — every drill is one. This step formalises them
(overloading, varargs, recursion, and what "pass by value" really means), then pairs them
with the other half of the story: what a method does when it *cannot* return an answer.

## Syntax card

```java
private static int area(int w, int h) { return w * h; }   // modifier, type, name, params
private static void greet(String n) { ... }               // void = returns nothing

String label(int n)          { ... }        // overloading: same name,
String label(String s)       { ... }        // different parameter lists
String label(int n, String x){ ... }        // chosen at COMPILE time by argument types

int sum(int... numbers) { ... }             // varargs: zero or more; an int[] inside
                                            // must be last, and only one per method

throw new IllegalArgumentException("why");  // unchecked -- no throws clause needed
throw new MyException("why");               // checked   -- must be declared

int divide(int a, int b) throws MyException { ... }        // declaring a checked exception

try {
    risky();
} catch (NumberFormatException | NullPointerException e) { // one handler, two types
    e.getMessage();
} finally {
    // always runs, exception or not, even after a return
}

class MyException extends Exception { }          // checked
class MyError     extends RuntimeException { }   // unchecked

Files.readString(path)               // whole file as one String (throws IOException)
Files.readAllLines(path)             // List<String>
Files.writeString(path, text)
Files.exists(path)   Files.deleteIfExists(path)
Path.of("dir", "file.txt")

try (var reader = Files.newBufferedReader(path)) {   // try-with-resources:
    reader.readLine();                               // closed automatically
}
```

## What each piece does

**Overloading is resolved at compile time, by the argument types.** `label(42)` and
`label("x")` call different methods. When overloads share logic, make the short one call the
long one — two copies of the same rule eventually disagree.

**Varargs is an array in disguise.** `sum(1, 2, 3)` and `sum(new int[]{1, 2, 3})` both work,
and `sum()` gives you an *empty* array rather than null, so no special case is needed. It
must be the last parameter, and there can be only one.

**Recursion needs a base case and a step towards it.** Miss either and you get
`StackOverflowError` — note it is an `Error`, not an `Exception`, because it means the JVM
itself has run out of room. Validate arguments *before* recursing so the complaint arrives
once, at the top.

**Java is always pass-by-value — including for objects.** The value copied for an object is
the *reference*. So a method can modify the object the caller passed (`list.add(...)` is
visible outside) but cannot make the caller's variable point at something else
(`list = new ArrayList<>()` is not). Run `Examples.java` and read those three cases
together; this is the single most-misexplained thing in Java.

**Checked versus unchecked.** Anything extending `RuntimeException` is *unchecked*: no
`throws` clause, no compiler enforcement. Everything else extending `Exception` is
*checked*: the compiler forces every caller to catch it or declare it. The working rule:

- **unchecked** for programming mistakes — a negative argument, a null that should not be
  (`IllegalArgumentException`, `IllegalStateException`, `NullPointerException`)
- **checked** for situations a caller can sensibly handle — a missing file, a refused
  connection (`IOException`, and your own `DivisionByZeroException`)

**Catch the narrowest type that does the job.** `catch (Exception e)` swallows bugs you
wanted to hear about. Catch several specific types with one handler using `|`. Order matters:
the most specific first, or the later blocks become unreachable and it will not compile.

**`finally` always runs** — after a `return`, after an exception, on the way out either way.
It is for cleanup, which is exactly why **try-with-resources** replaced it for anything
closeable. Anything opened in the `try (...)` parentheses is closed automatically, in reverse
order, even if the body throws.

**Files in one line.** `Files.readString(path)` reads a whole text file as UTF-8;
`Files.writeString` writes one. Both throw `IOException`, which is checked — the compiler
will not let you forget that a file might not be there.

## Compiler-error decoder

```
error: unreported exception java.io.IOException; must be caught or declared to be thrown
```
The signature of the method you called says it can fail. Either wrap the call in
`try`/`catch`, or add `throws IOException` to your own method. This error is the entire
point of checked exceptions.

```
error: exception java.io.IOException is never thrown in body of corresponding try statement
```
The opposite: you are catching something that cannot happen there. Remove the catch.

```
error: missing return statement
```
Some path through the method reaches the closing brace without returning. Often an
`if` with no `else`.

```
error: variable might not have been initialized
```
A local variable is read on a path where nothing assigned it. Locals, unlike fields, get no
default value.

```
error: exception MyException has already been caught
```
A broader `catch` came first, so this one is unreachable. Reorder: specific before general.

```
error: cannot find symbol: method sum(int,int)
```
Your call does not match any overload — usually the wrong number or type of arguments.

```
Exception in thread "main" java.lang.StackOverflowError
```
Runaway recursion. The base case is missing, or the recursive call is not moving towards it.

```
Exception in thread "main" java.nio.file.NoSuchFileException: data.txt
```
Relative paths are resolved against the directory you ran the command from, not the source
file. Print `Path.of("").toAbsolutePath()` when in doubt.

## Do the drills

```bash
java src/main/java/step06_methods/Examples.java
mvn -q test -Dtest=Step06Test
```

Read `DivisionByZeroException.java` before drill 6 — a custom exception is smaller than you
expect.

## Recall drill

From memory:

1. A `static` method taking varargs that returns how many arguments it got.
2. A `try`/`catch` that turns `Integer.parseInt("abc")` into `0` instead of a crash.
3. A checked exception class of your own, and a method that declares and throws it.

Before starting step 7, re-type step 5's card from `CHEATSHEET.md` without looking.
