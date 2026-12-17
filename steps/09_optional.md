# Step 9 — Optional

Tony Hoare called the null reference his "billion-dollar mistake". `Optional<T>` is Java's
answer: a box that holds either one value or nothing, so that "there might be no answer here"
stops being something you have to remember and becomes something the compiler enforces.

The whole step rests on one habit: **never call `get()`**. Every drill here can be written
without it, and every one of them is shorter that way.

## Syntax card

```java
Optional.of(value)          // value must NOT be null -- throws immediately if it is
Optional.ofNullable(value)  // null becomes empty      <- the bridge from old APIs
Optional.empty()            // definitely nothing

opt.map(String::toUpperCase)        // apply IF present; empty stays empty
opt.filter(s -> s.length() > 3)     // keep IF the test passes, else empty
opt.flatMap(s -> lookup(s))         // when the function ITSELF returns an Optional

opt.orElse("fallback")              // the value, or this
opt.orElseGet(() -> compute())      // the value, or this -- computed only if needed
opt.or(() -> Optional.of("x"))      // another Optional if this one is empty
opt.orElseThrow(() -> new NoSuchElementException("no user " + id))

opt.ifPresent(v -> System.out.println(v));
opt.ifPresentOrElse(v -> print(v), () -> print("nothing"));

opt.isPresent()   opt.isEmpty()     // rarely needed -- see the anti-patterns
opt.get()                           // never. really.
opt.stream()                        // 0 or 1 elements -- the bridge to step 10
```

## What each piece does

**The type is the message.** A method returning `String` that sometimes hands back `null`
is lying: the signature promises a String. A method returning `Optional<String>` states the
truth in a way the caller cannot skip past, because they have to open the box.

**`of` versus `ofNullable`.** `Optional.of(null)` throws `NullPointerException` on the spot —
which is correct, because you claimed there was a value. `ofNullable` is the one you wrap old
APIs with: `Optional.ofNullable(map.get(key))`.

**`map` applies a function only if there is a value.** If the box is empty, the function
never runs and the result is empty. That is where the null checks went: the emptiness flows
through the chain on its own.

**`filter` can empty a full box.** "Parsed successfully *and* non-negative" becomes
`Optional.of(age).filter(a -> a >= 0)` — one expression, no branch.

**`map` versus `flatMap` is the one thing to think about.** It depends entirely on what your
function returns:

| Your function returns | Use | Result |
|---|---|---|
| a plain value (`String`) | `map` | `Optional<String>` |
| an `Optional<String>` | `flatMap` | `Optional<String>` |

Use `map` where `flatMap` was needed and you get `Optional<Optional<String>>` — a box in a
box, useless, and the compiler will tell you about it in an ugly way.

**`orElse` versus `orElseGet`.** `orElse(x)` evaluates `x` *always*, even when the Optional
is full and the result is thrown away. `orElseGet(() -> x)` only runs it when actually
needed. For a constant it makes no difference; for anything computed, `orElseGet`. Run
`Examples.java` to watch `expensive()` be called pointlessly.

**`orElseThrow` when absence really is an error.** Optional does not mean "never throw"; it
means the decision is yours and visible. Always pass a supplier with a message — the
no-argument form produces a bare `No value present`, which helps nobody.

## The anti-patterns

**1. `isPresent()` + `get()`.** This is the one to unlearn:

```java
// no
if (name.isPresent()) {
    return name.get().toUpperCase();
} else {
    return "ANONYMOUS";
}

// yes
return name.map(String::toUpperCase).orElse("ANONYMOUS");
```

The first version is a null check wearing a costume: same branch, same chance of forgetting,
plus an extra object. If you have typed `.get()`, stop and look for `map`/`filter`/`orElse`.

**2. `Optional` as a field.** An `Optional` field is just a nullable field with a wrapper
around it. Optional is designed as a *return* type.

**3. `Optional` as a parameter.** Now callers must wrap perfectly good values before calling
you, and you still have to handle `null` being passed as the Optional itself. Write two
overloads instead.

**4. `Optional<List<T>>`.** An empty list already means "nothing here". Return the empty
list.

**5. `opt.orElse(null)`.** You have gone all the way round the circle and arrived back at
null.

## Compiler-error decoder

```
error: incompatible types: java.util.Optional<java.lang.String>
       cannot be converted to java.lang.String
```
You returned the box where the value was wanted. Open it with `orElse`, `orElseGet` or
`orElseThrow`.

```
error: incompatible types: Optional<Optional<String>>
       cannot be converted to Optional<String>
```
`map` where `flatMap` was needed. Your function already returns an Optional.

```
error: no suitable method found for map(...)
```
Usually a lambda whose parameter type does not match what the Optional holds.

```
Exception in thread "main" java.util.NoSuchElementException: No value present
```
`get()` or `orElseThrow()` on an empty Optional. This is the crash Optional was supposed to
prevent, which is why `get()` is on the never list — it is `null` with extra steps.

```
Exception in thread "main" java.lang.NullPointerException
    at java.base/java.util.Objects.requireNonNull
    at java.base/java.util.Optional.of
```
`Optional.of(null)`. You wanted `ofNullable`.

## Do the drills

```bash
java src/main/java/step09_optional/Examples.java
mvn -q test -Dtest=Step09Test
```

Take `Examples.java` slowly — it is the longest in the tutorial, and the `map`/`flatMap`
comparison in the middle is the part worth re-reading.

## Recall drill

From memory:

1. Wrap `map.get("k")` so an absent key becomes an empty Optional rather than null.
2. Take an `Optional<String>`, upper-case it if present, and fall back to `"NONE"` — in one
   line, with no `if`.
3. Chain two lookups where the second may also find nothing, returning
   `Optional<String>` — and say out loud why it is `flatMap` and not `map`.

Before starting step 10, re-type step 8's card from `CHEATSHEET.md` without looking.
