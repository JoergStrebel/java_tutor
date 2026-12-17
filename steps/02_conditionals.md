# Step 2 — Conditionals and Switch Expressions

Branching in Java looks much like branching anywhere else, with two differences worth
learning properly: there is **no truthiness** — a condition must be a real `boolean` — and
`switch` has been rebuilt into something genuinely good. The modern `switch` is an
*expression* that produces a value, does not fall through, and since Java 21 can match on
types and shapes. It is one of the best reasons to be writing modern Java.

## Syntax card

```java
if (score >= 90) {
    ...
} else if (score >= 80) {         // only reached if the test above failed
    ...
} else {
    ...
}

==   !=   <   <=   >   >=         // comparison
&&   ||   !                       // and, or, not -- && and || short-circuit
%                                 // remainder:  9 % 5 == 4

String label = n == 1 ? "item" : "items";      // conditional operator

String kind = switch (day) {                   // switch as an EXPRESSION
    case "SAT", "SUN" -> "weekend";            // several labels, one arm
    case "MON", "TUE" -> "weekday";
    default           -> "unknown";
};

int days = switch (month) {
    case 4, 6, 9, 11 -> 30;
    case 2 -> {                                // a block arm...
        yield leapYear ? 29 : 28;              // ...produces its value with yield
    }
    default -> throw new IllegalArgumentException("bad month");
};

if (thing instanceof String s) { ... }         // test + bind, no cast

String what = switch (value) {                 // pattern matching for switch (Java 21)
    case null                  -> "nothing";
    case Integer i when i > 0  -> "positive " + i;   // `when` = guard
    case Integer i             -> "zero or negative";
    case String s              -> "text of length " + s.length();
    default                    -> "something else";
};
```

## What each piece does

**A condition must be a `boolean`.** `if (name)` does not compile, ever. There is no list
of falsy values to memorise, which is one fewer thing to get wrong. The flip side is that
you must say what you mean: `if (!name.isEmpty())`, `if (count != 0)`.

**`&&` and `||` short-circuit.** If the left operand decides the answer, the right one is
never evaluated. This is not an optimisation detail, it is a tool:

```java
if (name != null && name.length() > 3)     // safe
if (name.length() > 3 && name != null)     // throws NullPointerException
```

**Return the boolean, do not branch on it.** `return (year % 4 == 0 && ...);` is a complete
answer. `if (cond) return true; else return false;` says the same thing in four more lines.

**The arrow switch does not fall through.** The old `case X:` form ran on into the next case
unless you wrote `break`, and forgetting that `break` was a genuine, common bug. `case X ->`
runs exactly one arm. Use the arrow form; there is no reason to write the old one.

**A switch used as an expression must be exhaustive.** Because the whole `switch` has to
produce a value for every possible input, the compiler insists you cover everything —
usually with `default`. Step 8 shows the case where you can leave `default` out and let the
compiler prove exhaustiveness for you, which is better still.

**`yield` returns a value from a block arm.** `case 2 -> 28;` needs nothing extra, but as
soon as an arm needs braces, the value has to be produced explicitly with `yield`. An arm
may also `throw`, which ends the method rather than producing a value.

**Patterns test and bind in one step.** `case Integer i` means "if it is an `Integer`, call
it `i` from here on". No `instanceof` followed by a cast, so no chance of the cast and the
test drifting apart.

**`when` adds a guard, and order matters.** The first arm that matches *and* passes its
guard wins, so guarded arms must be written before the unguarded arm for the same type.
Write them the other way round and the compiler tells you the later arm is unreachable —
a nice example of a bug caught at build time.

**`case null` is opt-in.** A `switch` over an object throws `NullPointerException` on null
unless you write `case null`. That default is deliberate: it stops null from quietly
falling into `default` and being treated as a normal value.

## Compiler-error decoder

```
error: incompatible types: String cannot be converted to boolean
    if (name) {
```
No truthiness. Say what the test actually is: `if (!name.isEmpty())`.

```
error: bad operand types for binary operator '&&'
```
You applied `&&` to something that is not a boolean — often a `&` typo, or comparing
before you meant to.

```
error: the switch expression does not cover all possible input values
```
A `switch` used as an expression must handle everything. Add a `default` arm.

```
error: this case label is dominated by a preceding case label
    case Integer i -> ...;
```
An earlier arm already matches everything this one would. Usually the unguarded
`case Integer i` was written before the `case Integer i when ...` arms — swap them.

```
error: variable days might not have been initialized
```
One branch assigns it and another does not. Either give it a value up front, or restructure
as a `switch` expression, which forces every path to produce a value.

```
Exception in thread "main" java.lang.NullPointerException
```
At a `switch`: you handed it null and there is no `case null`. Everywhere else: Java's
message names the exact variable that was null — read it, it is unusually good.

## Do the drills

```bash
java src/main/java/step02_conditionals/Examples.java
mvn -q test -Dtest=Step02Test
```

## Recall drill

From memory, in a scratch file or `jshell`:

1. An `if / else if / else` chain that turns a temperature into `"hot"`, `"mild"` or
   `"cold"`.
2. A switch **expression** that maps `"RED"`, `"AMBER"`, `"GREEN"` to `"stop"`, `"wait"`,
   `"go"`, and anything else to `"broken"`.
3. A switch over an `Object` that answers `"empty text"` for a `String` of length 0,
   `"text"` for any other `String`, and `"not text"` for everything else — including null,
   without throwing.

Before starting step 3, re-type step 1's card from `CHEATSHEET.md` without looking.
