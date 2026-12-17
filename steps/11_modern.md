# Appendix — Modern Java Beyond the Ten Steps

Not a step: no drills, no tests. This is a tour of four things modern Java added that the
core ten do not need but that you will meet in real code. Read it once, run the examples,
and come back when you have a use for one.

Two of these compile as part of this project. Two do not, on purpose — see the note at the
end.

---

## 1. Sequenced collections (Java 21)

Before Java 21, "the first element" was spelled differently for every collection, and "the
last element" was sometimes not available at all short of writing a loop. Java 21 gave every
ordered collection one shared vocabulary.

```java
List<String> names = new ArrayList<>(List.of("Ada", "Grace", "Alan"));

names.getFirst();      names.getLast();        // instead of get(0) / get(size() - 1)
names.addFirst("Bo");  names.addLast("Ed");
names.removeFirst();   names.removeLast();
names.reversed();                              // a live VIEW, not a copy

SequencedMap<String, Integer> ages = new LinkedHashMap<>();
ages.firstEntry();     ages.lastEntry();
ages.putFirst("Bo", 30);
ages.reversed();
```

These arrive via three new interfaces — `SequencedCollection`, `SequencedSet`,
`SequencedMap` — which `List`, `Deque`, `LinkedHashSet` and `LinkedHashMap` now implement.
`LinkedHashSet.getLast()` in particular was genuinely awkward before.

`reversed()` returns a **view**, not a snapshot: change the original and the reversed version
changes with it.

## 2. Virtual threads (Java 21)

A platform thread wraps an operating-system thread: about a megabyte of stack each, and a few
thousand will exhaust a machine. That scarcity is why thread pools exist — you were rationing.

A virtual thread is managed by the JVM: a few hundred bytes, and a million is unremarkable.
When one blocks on I/O, the JVM parks it and reuses the underlying OS thread for something
else.

```java
Thread.ofVirtual().start(() -> System.out.println("hi"));

try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    for (int i = 0; i < 10_000; i++) {
        executor.submit(() -> { Thread.sleep(100); return null; });
    }
}   // close() waits for every task
```

On the machine this tutorial was written on, those ten thousand tasks — each sleeping 100 ms
— finish in about **120 ms** in total. Sequentially they would take a thousand seconds.

The important part is the *shape* of the code: a plain blocking `Thread.sleep`, written the
obvious way. No callbacks, no `CompletableFuture`, no reactive framework. That is the whole
proposition — simple blocking code that also scales.

Three caveats:

- They help tasks that **wait** (network, files, databases). They do nothing for CPU-bound
  work; you still have only so many cores.
- **Do not pool them.** One per task is the design. Pooling virtual threads reintroduces the
  scarcity they exist to remove.
- Ordinary concurrency hazards are unchanged. Shared mutable state still needs care.

Run it:

```bash
java src/main/java/step11_modern/Examples.java
```

---

## The two that need a newer JDK than this project targets

This project sets `maven.compiler.release=21` so everything you write stays valid on any
JDK 21 or newer. The two features below need JDK 24 and 25 respectively, so they are **not**
compiled as part of the build. Your installed JDK is newer than 21, so you can still try them
directly with the single-file launcher or `jshell`.

Check what you have:

```bash
java --version
```

### 3. Stream gatherers (Java 24)

`Stream` had a fixed set of intermediate operations — `filter`, `map`, `flatMap` and a few
more — and no way to add your own. Gatherers are the extension point, plus a handful of
useful built-ins.

Save as `G.java` and run `java G.java`:

```java
import java.util.stream.*;

public class G {
    public static void main(String[] args) {
        System.out.println(Stream.of(1, 2, 3, 4, 5)
                .gather(Gatherers.windowFixed(2)).toList());
        // [[1, 2], [3, 4], [5]]

        System.out.println(Stream.of(1, 2, 3, 4)
                .gather(Gatherers.windowSliding(2)).toList());
        // [[1, 2], [2, 3], [3, 4]]

        System.out.println(Stream.of(1, 2, 3)
                .gather(Gatherers.scan(() -> 0, Integer::sum)).toList());
        // [1, 3, 6]   -- a running total
    }
}
```

`windowFixed` batches, `windowSliding` gives overlapping pairs, `scan` produces running
totals. All three were awkward or impossible with plain streams.

### 4. Compact source files and instance `main` (Java 25, JEP 512)

The ceremony in `public static void main(String[] args)` is four concepts a beginner cannot
yet understand. Java 25 makes it optional. This entire file is a valid program:

```java
void main() {
    IO.println("Hello!");
}
```

```bash
java hello.java
```

No class declaration, no `public`, no `static`, no `String[] args`. `IO.println` and
`IO.readln` come from a class that is auto-imported in compact source files.

This is aimed squarely at teaching and at short scripts. Real applications still declare
classes — and this tutorial deliberately uses the full form throughout, because that is what
you will read in every existing codebase.

---

## Where to go next

- **`jshell`** — Java's REPL. Start it with no arguments and paste any snippet from this
  tutorial. The fastest feedback loop there is.
- **The capstone extensions** in `CAPSTONE.md`, which have no tests, on purpose.
- **Rewrite something you built in another language.** The fastest way to find the gaps in
  your Java is to already know exactly what the program should do.
- **Read the JDK source.** `Optional.java` is about 500 lines, most of it comments, and it is
  a genuinely good read now that you know what every line is for.
