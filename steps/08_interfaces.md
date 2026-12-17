# Step 8 — Interfaces, Sealed Types and Pattern Matching

Step 7 gave you types that hold data. This step connects them: an **interface** is a contract
saying what something can do, and a **sealed** interface adds "…and here is the complete list
of things that do it". That completeness is what lets the compiler check your `switch` for
you — the single best reason to write Java 21 rather than Java 8.

You have been using an interface since step 1 without being told: `Drills`.

## Syntax card

```java
interface Shape {
    double area();                      // abstract: implementations must supply it

    default String summary() {          // default: written once, inherited by all
        return getClass().getSimpleName() + " area " + area();
    }

    static Shape unit() { return new Circle(1); }   // static: called on the interface
}

class Circle implements Shape {
    @Override public double area() { ... }          // must be public
}

sealed interface Shape permits Circle, Rect, Triangle { }   // the complete list
record Circle(double radius) implements Shape { }
// `permits` may be omitted when all implementations are in the same file

switch (shape) {                                    // EXHAUSTIVE: no default needed
    case Circle(double r)          -> Math.PI * r * r;      // record pattern
    case Rect(double w, double h) when w == h -> w * w;     // guarded
    case Rect(double w, double h)  -> w * h;
    case Triangle(double b, double h) -> b * h / 2;
}

case Line(Point(double x1, double y1), Point(double x2, double y2)) -> ...  // nested

record Version(int major, int minor) implements Comparable<Version> {
    public int compareTo(Version o) { return Integer.compare(major, o.major); }
}
list.sort(null);                        // null = natural order = compareTo
```

## What each piece does

**An interface is a contract, not an implementation.** It lists what can be done; classes and
records supply how. Several unrelated types can implement the same interface, and code
written against the interface works with all of them without knowing which it has. That is
**polymorphism** — and `JavaTutor.load(new Exercises(), new Solutions())` has been doing it
to you since step 1.

**`default` methods have a body.** They let an interface ship shared behaviour so every
implementation does not repeat it. `summary()` in this step's drills is written once and
inherited by all three shapes.

**Implementations must be `public`.** Interface methods are implicitly public, and an
implementation may never narrow visibility. Forgetting this is the most common step 8
compile error.

**`sealed` closes the hierarchy.** Normally anyone can implement your interface, so the
compiler can never know the full set. `sealed ... permits Circle, Rect, Triangle` says these
three and no others. Now the compiler knows, and a `switch` covering all three is
**exhaustive** — no `default` arm required.

**Leaving out `default` is the point, not laziness.** With `default`, adding a fourth shape
compiles fine and silently takes the fallback branch, everywhere, forever. Without it, adding
a fourth shape *breaks the build at every switch that needs updating*. The compiler becomes a
to-do list. This is the single most valuable habit in this step.

**Record patterns destructure while they match.** `case Circle(double r)` tests the type and
pulls the component out in one step, and nested patterns reach further:
`case Line(Point(double x1, double y1), Point(double x2, double y2))` binds four values from
two levels down.

**Guards do not count towards exhaustiveness.** A `when` arm might never match, and the
compiler cannot know, so an unguarded arm for that type is still required. Guarded arms must
come *first* — the first match wins, so a general arm written earlier makes the specific one
unreachable, which is a compile error.

**Implementing a library interface joins a contract everyone knows.** Implement `Comparable`
and your type immediately works with `list.sort(null)`, `TreeMap`, `Collections.max` and
`Comparator.naturalOrder()`. In `compareTo`, use `Integer.compare(a, b)` rather than `a - b`:
subtraction overflows for large values and silently returns the wrong sign.

## Two styles, and when to use which

This step deliberately solves the same problem twice.

|  | Interface method (drill 3) | Switch over sealed type (drills 1, 2) |
|---|---|---|
| Behaviour lives | on each type | at the call site |
| Adding a new **type** | costs nothing elsewhere | breaks every switch (on purpose) |
| Adding a new **operation** | touches every type | costs nothing elsewhere |
| Good for | behaviour intrinsic to the thing | rendering, exporting, one report of many |

Neither is "the right one". Choose by which you expect to add more often — new shapes, or new
things to do with shapes. Classic object-oriented Java only had the left column; Java 21 gives
you both.

## Compiler-error decoder

```
error: area() in Circle cannot implement area() in Shape
       attempting to assign weaker access privileges; was public
```
Add `public` to the implementing method. Interface methods are always public.

```
error: Circle is not allowed in the sealed hierarchy
```
A type tried to implement a sealed interface without being in its `permits` list.

```
error: the switch expression does not cover all possible input values
```
A sealed type is missing an arm — or every arm you wrote is guarded, and guards never
establish exhaustiveness. Add the unguarded case.

```
error: this case label is dominated by a preceding case label
```
An earlier arm already matches everything this one would. Move the guarded arm above the
general one.

```
error: class is not abstract and does not override abstract method area()
```
You implemented the interface but did not supply all of its methods.

```
error: record pattern should be applied to a record type
```
`case Foo(var x)` only works when `Foo` is a record. A plain class has no components to
destructure.

```
error: incompatible types: Shape cannot be converted to Circle
```
You need a pattern (`case Circle c`) or `instanceof Circle c`, not a cast.

## Do the drills

```bash
java src/main/java/step08_interfaces/Examples.java
mvn -q test -Dtest=Step08Test
```

Declare your types at the bottom of `Exercises.java`. All three shape drills share one small
helper that turns a kind plus two numbers into a `Shape` — write it once.

Then, as an experiment: add a fourth shape to `Solutions.java` and try to compile. The errors
you get are the feature.

## Recall drill

From memory:

1. A `sealed interface Payment permits Card, Cash`, both as records, and an exhaustive
   `switch` returning a fee — with no `default`.
2. An interface with one abstract method and one `default` method that uses it.
3. A record implementing `Comparable`, and the `Integer.compare` line that makes it sort.

Before starting step 9, re-type step 7's card from `CHEATSHEET.md` without looking.
