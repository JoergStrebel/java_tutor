package step11_modern;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedCollection;
import java.util.SequencedMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Appendix -- two things Java 21 added that the ten steps do not cover.
 *
 * <pre>
 * java src/main/java/step11_modern/Examples.java
 * </pre>
 *
 * <p>There are no drills here. This is a tour, not a step: read it, run it, and come back
 * when you have a use for it.
 */
public class Examples {

    public static void main(String[] args) throws Exception {
        sequencedCollections();
        virtualThreads();
    }

    // =====================================================================
    //  1. Sequenced collections (JEP 431, final in Java 21)
    // =====================================================================

    private static void sequencedCollections() {
        System.out.println("=== Sequenced collections ===");
        System.out.println();

        // Before Java 21, "give me the first element" was spelled differently for every
        // collection, and "give me the last" was sometimes not available at all:
        //     list.get(0)                    vs.  list.get(list.size() - 1)
        //     deque.peekFirst()              vs.  deque.peekLast()
        //     linkedHashSet.iterator().next()vs.  ...no way at all, short of looping
        //
        // Java 21 gave every ordered collection one shared vocabulary.

        List<String> names = new ArrayList<>(List.of("Ada", "Grace", "Alan"));

        System.out.println("names            = " + names);
        System.out.println("getFirst()       = " + names.getFirst());
        System.out.println("getLast()        = " + names.getLast());
        System.out.println("reversed()       = " + names.reversed());
        System.out.println();

        names.addFirst("Barbara");
        names.addLast("Edsger");
        System.out.println("after addFirst/addLast = " + names);
        System.out.println("removeFirst()    = " + names.removeFirst() + " -> " + names);
        System.out.println();

        // The same methods work on a LinkedHashSet, which never had them before.
        SequencedCollection<String> tags = new LinkedHashSet<>(List.of("java", "jvm", "jdk"));
        System.out.println("LinkedHashSet    = " + tags);
        System.out.println("  getFirst()     = " + tags.getFirst());
        System.out.println("  getLast()      = " + tags.getLast());
        System.out.println("  reversed()     = " + tags.reversed());
        System.out.println();

        // And on a LinkedHashMap, via SequencedMap.
        SequencedMap<String, Integer> ages = new LinkedHashMap<>();
        ages.put("Ada", 36);
        ages.put("Grace", 45);
        ages.put("Alan", 41);

        System.out.println("LinkedHashMap    = " + ages);
        System.out.println("  firstEntry()   = " + ages.firstEntry());
        System.out.println("  lastEntry()    = " + ages.lastEntry());
        System.out.println("  reversed()     = " + ages.reversed());
        ages.putFirst("Barbara", 30);
        System.out.println("  after putFirst = " + ages);
        System.out.println();

        // reversed() is a VIEW, not a copy: changing the original shows through.
        List<String> numbers = new ArrayList<>(List.of("one", "two"));
        List<String> backwards = numbers.reversed();
        numbers.add("three");
        System.out.println("original  = " + numbers);
        System.out.println("reversed  = " + backwards + "   <- a live view, not a snapshot");
        System.out.println();
    }

    // =====================================================================
    //  2. Virtual threads (JEP 444, final in Java 21)
    // =====================================================================

    private static void virtualThreads() throws Exception {
        System.out.println("=== Virtual threads ===");
        System.out.println();

        // A platform thread is a thin wrapper over an operating-system thread: it costs
        // about a megabyte of stack, and a few thousand of them will exhaust a machine.
        // That is why pools exist -- you were rationing a scarce resource.
        //
        // A virtual thread is managed by the JVM instead. It costs a few hundred bytes,
        // and a million of them is unremarkable. When one blocks on I/O, the JVM parks it
        // and reuses the underlying OS thread for someone else.

        Thread virtual = Thread.ofVirtual().start(() ->
                System.out.println("  hello from " + Thread.currentThread()));
        virtual.join();
        System.out.println();

        // The everyday form: an executor that makes one virtual thread per task.
        // try-with-resources (step 6) closes it, which waits for every task to finish.
        AtomicInteger completed = new AtomicInteger();

        long start = System.currentTimeMillis();
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10_000; i++) {
                executor.submit(() -> {
                    // Pretend to wait on a network call. With platform threads, 10 000 of
                    // these at once is simply not possible on a normal machine.
                    Thread.sleep(100);
                    completed.incrementAndGet();
                    return null;
                });
            }
        }   // close() waits for all 10 000 tasks
        long elapsed = System.currentTimeMillis() - start;

        System.out.println("  ran " + completed.get() + " tasks, each sleeping 100ms");
        System.out.println("  wall-clock time: " + elapsed + "ms");
        System.out.println("  (sequentially that would be " + (10_000 * 100 / 1000) + " seconds)");
        System.out.println();

        System.out.println("  Note the shape of the code: a plain blocking Thread.sleep,");
        System.out.println("  written the obvious way. No callbacks, no CompletableFuture,");
        System.out.println("  no reactive library. That is the point of virtual threads --");
        System.out.println("  simple blocking code that also scales.");
        System.out.println();
        System.out.println("  Caveats: use them for tasks that WAIT (I/O, network). They do");
        System.out.println("  nothing for CPU-bound work -- you still only have so many cores.");
        System.out.println("  And do not pool them: creating one per task is the whole idea.");
    }
}
