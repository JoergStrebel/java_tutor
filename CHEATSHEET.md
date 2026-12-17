# Java Syntax Cheatsheet — all ten cards

**How to use this page:** before each new step, pick the *previous* step's card and re-type it
from memory into a scratch file or `jshell`. Then check. Two minutes a day, and the syntax
stops being something you look up.

This is a *recall* aid, not a reference manual. It contains only what the tutorial drills.

---

## 1 — Values, variables, formatting

```java
String  name      = "Ada";        // DOUBLE quotes always
int     age       = 36;
long    big       = 9_000_000_000L;
double  height    = 1.72;
boolean isStudent = true;
char    initial   = 'A';          // SINGLE quotes, exactly one character

var  city  = "Munich";            // inferred, but still fixed forever
final double VAT = 0.19;          // may not be reassigned

"Hello, " + name + "!"
"%.2f".formatted(height)                        // uses the DEFAULT locale
String.format(Locale.ROOT, "%.2f", height)      // locale-independent -- prefer this

"""
Item:  %s
Total: %s
""".formatted(item, total)        // text block

Integer.parseInt("42")            // strict: no spaces, use .strip() first
Double.parseDouble("3.5")
String.valueOf(42)
(int) 9.99                        // TRUNCATES to 9
value.getClass().getSimpleName()  // -> "Integer"
```

Traps: `9 / 5 == 1` (integer division) · `"x" + 1 + 2` is `"x12"` · `%f` uses your locale.

## 2 — Conditionals and switch

```java
if (score >= 90) { ... } else if (score >= 80) { ... } else { ... }

==  !=  <  <=  >  >=        &&  ||  !        %

String label = n == 1 ? "item" : "items";

String kind = switch (day) {
    case "SAT", "SUN" -> "weekend";
    default           -> "unknown";
};

int days = switch (month) {
    case 4, 6, 9, 11 -> 30;
    case 2 -> { yield leap ? 29 : 28; }          // block arm needs yield
    default -> throw new IllegalArgumentException("bad month");
};

if (thing instanceof String s) { ... }           // test + bind

String what = switch (value) {
    case null                 -> "nothing";
    case Integer i when i > 0 -> "positive " + i;   // guard; must precede the plain arm
    case Integer i            -> "zero or negative";
    case String s             -> "text " + s.length();
    default                   -> "something else";
};
```

No truthiness: a condition must be a real `boolean`. `&&`/`||` short-circuit.

## 3 — Loops and arrays

```java
int[]    scores = {90, 72, 85};
int[]    empty  = new int[3];          // all 0
String[] names  = new String[2];       // all null
int[][]  grid   = new int[3][4];

scores.length                          // FIELD, no parentheses (String uses length())

for (int s : scores) { ... }           // values
for (int i = 0; i < scores.length; i++) { ... }   // index
for (int i = 5; i > 0; i--)            for (int i = 0; i < 10; i += 2)

while (cond) { ... }                   // may run zero times
do { ... } while (cond);               // runs at least once
break;      continue;

Arrays.toString(scores)   Arrays.deepToString(grid)
Arrays.sort(scores)       Arrays.copyOf(scores, n)      Arrays.equals(a, b)
```

The accumulator: declare before, update inside, return after.

## 4 — Strings and StringBuilder

```java
a.equals(b)              // SAME TEXT   <- always this
a.equalsIgnoreCase(b)
a == b                   // same OBJECT <- almost never what you want
"yes".equals(input)      // literal first: cannot throw on null

text.length()            text.charAt(0)
text.substring(0, 3)     // second index EXCLUSIVE
text.substring(4)
text.indexOf("x")        // -1 if absent
text.contains(...)  text.startsWith(...)  text.strip()
text.isEmpty()      text.isBlank()
text.toUpperCase()  text.toLowerCase()
text.replace("-", "+")   text.replaceAll("[0-9]+", "#")     // regex
"-".repeat(20)
text.split(",")          text.split("\\s+")
String.join(", ", parts)                                     // separator FIRST

StringBuilder sb = new StringBuilder();
sb.append("x").append(1);   sb.reverse();   sb.toString();
```

Strings are immutable: every method returns a new one. `"".split(",")` has length **1**.

## 5 — Collections and generics

```java
List<String> names = new ArrayList<>();
names.add("Ada");  names.get(0);  names.size();  names.contains("Ada");
List.of("a", "b")                     // IMMUTABLE -- add() throws
new ArrayList<>(List.of("a", "b"))    // a mutable copy

Set<String> tags = new HashSet<>();          // no order
new LinkedHashSet<>(items)                   // insertion order, dedupes
tags.add("x")                                // false if already present

Map<String, Integer> ages = new HashMap<>();
ages.put("Ada", 36);   ages.get("Ada");      // null if absent
ages.getOrDefault("Nobody", 0);
ages.merge(word, 1, Integer::sum);                        // COUNTING idiom
map.computeIfAbsent(key, k -> new ArrayList<>()).add(x);  // GROUPING idiom

for (Map.Entry<String, Integer> e : ages.entrySet()) { e.getKey(); e.getValue(); }

new LinkedHashMap<>()   // insertion order      new TreeMap<>()   // sorted by key

list.sort(Comparator.comparingInt(String::length)
        .thenComparing(Comparator.naturalOrder()));       // sorts IN PLACE
```

`list.remove(1)` removes by **index**; `list.remove(Integer.valueOf(1))` by **value**.

## 6 — Methods, exceptions, files

```java
private static int area(int w, int h) { return w * h; }
private static void greet(String n) { ... }               // void

String label(int n)  /  String label(String s)            // overloading
int sum(int... numbers)                                   // varargs: last, only one

throw new IllegalArgumentException("why");                // unchecked
int divide(int a, int b) throws MyException { ... }       // checked: must declare

try {
    risky();
} catch (NumberFormatException | NullPointerException e) {
    e.getMessage();
} finally {
    // always runs, even after a return
}

class MyException extends Exception { }          // checked
class MyError     extends RuntimeException { }   // unchecked

Files.readString(path)     Files.readAllLines(path)     Files.writeString(path, s)
Files.exists(path)         Path.of("dir", "f.txt")

try (var reader = Files.newBufferedReader(path)) { ... }  // closed automatically
```

Java is always pass-by-**value** — for objects, the value copied is the reference.

## 7 — Records, classes, enums

```java
record Point(int x, int y) { }        // constructor, x(), y(), toString, equals, hashCode

record Point(int x, int y) {
    double distanceTo(Point o) { return Math.hypot(x - o.x, y - o.y); }
}

record Money(String currency, long cents) {
    Money {                                        // COMPACT constructor: no params
        if (cents < 0) throw new IllegalArgumentException("negative");
    }                                              // runs BEFORE the fields are set
}

static class Counter {                             // mutable state
    private int value;
    void increment() { value++; }
    int value() { return value; }
}

enum Weekday {
    MON(false), SAT(true);
    private final boolean weekend;
    Weekday(boolean weekend) { this.weekend = weekend; }
    boolean isWeekend() { return weekend; }
}

Weekday.values()   Weekday.valueOf("SAT")   day.ordinal()   day == Weekday.SAT
```

Records are immutable and compare by **value** — so they work in `HashSet` and as map keys.

## 8 — Interfaces, sealed types, patterns

```java
interface Shape {
    double area();                                  // abstract
    default String summary() { return "" + area(); } // default: shared body
    static Shape unit() { return new Circle(1); }    // static
}

record Circle(double radius) implements Shape {
    @Override public double area() { ... }           // must be public
}

sealed interface Shape permits Circle, Rect { }      // the complete list
// permits may be omitted when all implementations are in the same file

switch (shape) {                                     // EXHAUSTIVE: no default
    case Circle(double r)                     -> Math.PI * r * r;
    case Rect(double w, double h) when w == h -> w * w;      // guarded arms FIRST
    case Rect(double w, double h)             -> w * h;
}

case Line(Point(double x1, double y1), Point(double x2, double y2)) -> ...   // nested

record Version(int major, int minor) implements Comparable<Version> {
    public int compareTo(Version o) { return Integer.compare(major, o.major); }
}
list.sort(null);                                     // null = natural order
```

Omitting `default` is the feature: a new subtype then breaks every switch that needs updating.

## 9 — Optional

```java
Optional.of(value)          // must NOT be null
Optional.ofNullable(value)  // null -> empty        <- wrapping old APIs
Optional.empty()

opt.map(String::toUpperCase)        // apply if present
opt.filter(s -> s.length() > 3)     // keep if the test passes
opt.flatMap(s -> lookup(s))         // when the function ITSELF returns an Optional

opt.orElse("fallback")              // always evaluates its argument
opt.orElseGet(() -> compute())      // only when needed
opt.or(() -> Optional.of("x"))
opt.orElseThrow(() -> new NoSuchElementException("no user " + id))

opt.ifPresent(v -> print(v));
opt.ifPresentOrElse(v -> print(v), () -> print("none"));
```

**Never** `get()`. **Never** `isPresent()` + `get()` — that is
`map(...).orElse(...)`. Optional is a **return** type: not a field, not a parameter.

## 10 — Lambdas and streams

```java
w -> w.length() > 3        (a, b) -> a + b        () -> "hello"
w -> { var t = w.strip(); return t; }             // body needs braces and return

String::toUpperCase    Integer::parseInt    System.out::println    Point::new

Predicate<String>  .test(x)      Function<String,Integer>  .apply(x)
Supplier<String>   .get()        Consumer<String>          .accept(x)

list.stream()                          // SOURCE
     .filter(w -> w.length() > 3)      // INTERMEDIATE -- lazy, nothing runs yet
     .map(String::toUpperCase)
     .flatMap(List::stream)
     .distinct()  .sorted()  .sorted(cmp)  .limit(3)  .skip(2)
     .toList();                        // TERMINAL -- now it runs, once

.count()  .forEach(...)  .reduce(0, Integer::sum)
.anyMatch(p)  .allMatch(p)  .noneMatch(p)
.findFirst()  .max(cmp)  .min(cmp)                    // -> Optional

.collect(Collectors.joining(", "))
.collect(Collectors.groupingBy(w -> w, Collectors.counting()))   // -> Map<T, Long>
.collect(Collectors.toMap(w -> w, String::length))
.collect(Collectors.partitioningBy(p))

.mapToInt(String::length).sum()   .average()          // -> OptionalDouble
```

A stream is **one shot**. Use a loop when you need an index, must modify outside state, or
want to break out early.
