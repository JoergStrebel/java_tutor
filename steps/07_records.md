# Step 7 — Classes, Records and Enums

Now you define your own types. Modern Java gives you three tools, and choosing between them
is most of the skill:

- **`record`** — immutable data. One line gives you constructor, accessors, `toString`,
  `equals` and `hashCode`. Your default choice.
- **`class`** — state that genuinely changes, or behaviour with private internals.
- **`enum`** — a fixed, known set of values, each able to carry its own data.

This step is shaped differently from the others: as well as writing six methods, you declare
the types they use, inside your `Exercises` class.

## Syntax card

```java
record Point(int x, int y) { }                 // that one line generates:
                                               //   new Point(3, 4)
                                               //   p.x()  p.y()          -- no "get"
                                               //   toString -> "Point[x=3, y=4]"
                                               //   equals + hashCode by VALUE

record Point(int x, int y) {
    double distanceTo(Point o) {               // records can have methods
        return Math.hypot(x - o.x, y - o.y);   // components readable directly
    }
}

record Money(String currency, long cents) {
    Money {                                    // COMPACT CONSTRUCTOR: no params, no body
        if (cents < 0) throw new IllegalArgumentException("negative");
    }                                          // runs BEFORE the fields are assigned
}

static class Counter {                         // mutable state
    private int value;                         // private -> reached only via methods
    void increment() { value++; }
    int value() { return value; }
}

enum Weekday {
    MON(false), SAT(true);                     // each constant calls the constructor
    private final boolean weekend;
    Weekday(boolean weekend) { this.weekend = weekend; }   // implicitly private
    boolean isWeekend() { return weekend; }
}

Weekday.values()          // every constant, in order
Weekday.valueOf("SAT")    // by name -- IllegalArgumentException if unknown
day.ordinal()             // position, from 0
day == Weekday.SAT        // == is CORRECT for enums: one object per constant
```

## What each piece does

**A record is a transparent carrier for its components.** `record Point(int x, int y)`
declares two `private final` fields, a constructor taking both, accessors named `x()` and
`y()` (no `get` prefix), plus `toString`, `equals` and `hashCode` computed from the
components. The hand-written equivalent is about forty lines, and the hand-written
`equals`/`hashCode` pair is where bugs traditionally live.

**Value semantics are the point.** Two separately created `Point(1, 2)` objects are
`.equals` and share a `hashCode`, so they collapse to one element in a `HashSet` and work
correctly as `Map` keys. Drill 3 makes you prove this; try it with a plain class and watch
the answer change from 2 to 3.

**Records are immutable.** There is no `setX()`. To "change" one, build a new one:
`new Point(p.x() + 1, p.y())`. That is a feature — an immutable object can be shared freely
and can never be broken behind your back.

**The compact constructor is where a record defends itself.** No parameter list, no field
assignments — just the checks:

```java
record Money(String currency, long cents) {
    Money {
        if (cents < 0) throw new IllegalArgumentException("negative amount: " + cents);
    }
}
```

It runs before the fields are assigned, so an invalid `Money` never comes into existence.
Combined with immutability, one check at construction is enough forever. Put validation
*here*, not in the method that happens to call the constructor, so every path is covered.

**Use a class when state changes.** A counter, a connection, a game board. Keep fields
`private` and let methods be the only way in — that is *encapsulation*, and it means you can
change the internals later without breaking anyone.

**`static` on a nested type versus a field.** `static class Counter` means "this nested class
does not need an enclosing instance" — it is about nesting. A `static` *field* means "one
copy shared by every instance ever", which is almost never what you want for object state.
Drill 5 calls the method twice specifically to catch that mistake.

**Enums are a compile-time guarantee.** You cannot misspell `Weekday.SAT`, but you can
absolutely misspell `"SAT"`. Each constant may carry data via a constructor. `==` is not just
safe for enums but preferred: there is exactly one `SAT` object in the JVM.

**A switch over an enum needs no `default`** when every constant is covered — the compiler
checks. Add a constant later and the switch stops compiling, which is exactly when you want
to hear about it. Step 8 generalises this to your own type hierarchies.

## Compiler-error decoder

```
error: cannot assign a value to final variable x
```
Record components are final. Build a new record instead of modifying this one.

```
error: invalid compact constructor in record Money
    Money(String currency, long cents) { ... }
```
A compact constructor takes **no** parameter list — just `Money {`. With the parameters you
have written a canonical constructor, and then you must assign every field yourself.

```
error: constructor Point in record Point cannot be applied to given types
    required: int,int   found: no arguments
```
Records have no no-argument constructor. Every component must be supplied.

```
error: non-static variable this cannot be referenced from a static context
```
A nested plain `class` used from `main` needs `static`. `record` and `enum` are implicitly
static already, which is why they never show this.

```
error: enum types may not be instantiated
```
`new Weekday(...)` is impossible by design. Use `Weekday.SAT` or `Weekday.valueOf("SAT")`.

```
error: an enum switch case label must be the unqualified name of an enumeration constant
    case Weekday.SAT -> ...
```
Inside a switch on an enum, write `case SAT ->`, not `case Weekday.SAT ->`.

```
Exception in thread "main" java.lang.IllegalArgumentException:
    No enum constant step07_records.Weekday.XYZ
```
`valueOf` got a name that is not a constant. It is case-sensitive: `"mon"` is not `"MON"`.

**The silent one:** your objects behave as distinct when they should be equal — a
`HashSet` that will not deduplicate, a `Map` lookup that always misses. That is a plain class
without `equals`/`hashCode`. Make it a record.

## Do the drills

```bash
java src/main/java/step07_records/Examples.java
mvn -q test -Dtest=Step07Test
```

Declare your types at the bottom of `Exercises.java`, where the marker is.

## Recall drill

From memory:

1. A `record Temperature(String city, double celsius)` with a method `isFreezing()`.
2. The same record with a compact constructor rejecting anything below −273.15.
3. An `enum TrafficLight` with `RED`, `AMBER`, `GREEN`, each carrying how many seconds it
   lasts, and a method returning that.

Before starting step 8, re-type step 6's card from `CHEATSHEET.md` without looking.
