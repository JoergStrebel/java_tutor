# Step 5 — Lists, Maps, Sets and Generics

Arrays have a fixed size and no useful methods. Almost all real Java code uses the
collections instead: `List` when order matters, `Set` when uniqueness matters, `Map` when
you are looking things up by key. This is the step whose idioms you will type most often
for the rest of your Java life.

## Syntax card

```java
List<String> names = new ArrayList<>();      // <String> = a List OF Strings
names.add("Ada");                            // append
names.get(0);   names.size();
names.contains("Ada");   names.indexOf("Ada");   names.remove("Ada");
List.of("a", "b")                            // IMMUTABLE -- add() throws
new ArrayList<>(List.of("a", "b"))           // a mutable copy

Set<String> tags = new HashSet<>();          // no duplicates, no order
new LinkedHashSet<>(items)                   // no duplicates, insertion order
tags.add("x")                                // returns false if already present

Map<String, Integer> ages = new HashMap<>();
ages.put("Ada", 36);
ages.get("Ada");                             // null if absent
ages.getOrDefault("Nobody", 0);
ages.containsKey("Ada");
ages.merge(word, 1, Integer::sum);                       // the counting idiom
map.computeIfAbsent(key, k -> new ArrayList<>()).add(x); // the grouping idiom

for (Map.Entry<String, Integer> e : ages.entrySet()) {
    e.getKey();  e.getValue();
}
ages.keySet();   ages.values();

new LinkedHashMap<>()    // insertion order
new TreeMap<>()          // sorted by key

list.sort(Comparator.comparingInt(String::length)
        .thenComparing(Comparator.naturalOrder()));      // sorts IN PLACE
Comparator.naturalOrder().reversed();
```

## What each piece does

**`<String>` is a type parameter, and it is checked at compile time.** A `List<String>`
will not accept an `Integer`, and `get(0)` hands you back a `String` with no cast needed.
The empty `<>` on the right — the *diamond* — means "same as the left", so you never write
the type twice.

**`List.of(...)` is immutable.** It is the quickest way to write a fixed list, and calling
`add`, `remove` or `sort` on it throws `UnsupportedOperationException` at run time, not
compile time. When you need to change it, copy: `new ArrayList<>(List.of(...))`. This
catches everyone at least once, which is why one of this step's drills forces you to meet it.

**The counting idiom is `merge`.** These three do the same thing:

```java
counts.put(w, counts.getOrDefault(w, 0) + 1);
counts.merge(w, 1, Integer::sum);
counts.compute(w, (k, v) -> v == null ? 1 : v + 1);
```

Learn `merge` — it reads as "put 1 here; if something already is here, combine them with
`Integer::sum`". It is one line, it has no null check, and you will use it constantly.

**The grouping idiom is `computeIfAbsent`.** When a Map's values are themselves collections,
you always face "is there a list here yet?". `computeIfAbsent` answers it in place:

```java
groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
```

It returns the existing list, or installs a new empty one and returns that. Either way you
get something you can `add` to immediately.

**`entrySet()` when you need both halves.** Looping over `keySet()` and calling `get(key)`
inside works, but does a second lookup per entry for no reason.

**Which Map?** Default to `HashMap`. Use `LinkedHashMap` when you want output you can
predict (tests, reports), and `TreeMap` when you want it sorted by key. `HashMap` promises
*no* order at all, and its actual order can change between runs and Java versions — never
build behaviour on it. That is why `topKey` in this step needs an explicit alphabetical
tie-break: without one, the answer would depend on the map's internal layout.

**Sorting happens in place.** `list.sort(...)` rearranges the list and returns `void`. If
the caller's list is not yours to modify — and it usually is not — copy it first. Build
comparators by chaining: `comparingInt(...).thenComparing(...)`, `.reversed()` to flip.

**The autoboxing trap on `List<Integer>`.** `list.remove(1)` removes the element *at index
1*; `list.remove(Integer.valueOf(1))` removes the *value* 1. Both compile. This is the one
place where automatic `int` ↔ `Integer` conversion actively bites.

**Returning `null` for "nothing found"** is what `topKey` does here, and what the Java
library did for twenty years. It is also why `NullPointerException` is Java's most common
crash. Step 9 gives you the modern answer; doing it the old way once makes the improvement
land properly.

## Compiler-error decoder

```
error: incompatible types: Object cannot be converted to String
    String s = list.get(0);
```
You declared a raw `List` instead of `List<String>`. Without the type parameter everything
comes back as `Object`. Always parameterise.

```
error: no suitable method found for add(int)
    List<String> l = ...; l.add(42);
```
Generics doing their job: this list holds Strings.

```
error: incompatible types: int cannot be converted to java.lang.Integer...
```
Usually a `Map<String, Integer>` being handed an `int` where inference cannot help. Rare,
but check whether you meant `Integer` or `int`.

```
Exception in thread "main" java.lang.UnsupportedOperationException
    at java.base/java.util.ImmutableCollections.uoe
```
You called `add`, `remove`, `put` or `sort` on a `List.of` / `Map.of` collection. Copy it
into an `ArrayList` or `HashMap` first.

```
Exception in thread "main" java.lang.NullPointerException:
    Cannot invoke "java.lang.Integer.intValue()" because ... is null
```
`map.get(key)` returned `null` for an absent key and you used it as an `int`. Use
`getOrDefault`, or check `containsKey` first.

```
Exception in thread "main" java.util.ConcurrentModificationException
```
You added to or removed from a collection while looping over it. Collect the changes and
apply them after the loop, or use `iterator.remove()`.

## Do the drills

```bash
java src/main/java/step05_collections/Examples.java
mvn -q test -Dtest=Step05Test
```

## Recall drill

From memory:

1. Three lines that make a `Map<String, Integer>`, count the words in
   `List.of("a","b","a")` into it, and print it.
2. The `computeIfAbsent` line that groups words into `Map<Integer, List<String>>` by length.
3. A sort of `List<String>` by length, with alphabetical tie-breaking, that leaves the
   original list alone.

Before starting step 6, re-type step 4's card from `CHEATSHEET.md` without looking.
