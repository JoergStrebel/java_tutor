package step10_streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Step 10 examples -- run me with:
 *
 * <pre>
 * java src/main/java/step10_streams/Examples.java
 * </pre>
 */
public class Examples {

    public static void main(String[] args) {

        List<String> words = List.of("banana", "fig", "apple", "kiwi", "fig", "date");

        // --- Lambdas: functions without a name ---------------------------------------

        Predicate<String> isLong = w -> w.length() > 4;          // String -> boolean
        Function<String, Integer> length = w -> w.length();      // String -> Integer
        Supplier<String> greeting = () -> "hello";               // () -> String
        Consumer<String> printer = w -> System.out.println("  consumed " + w);
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;  // (a, b) -> result

        System.out.println("isLong.test(\"banana\") = " + isLong.test("banana"));
        System.out.println("length.apply(\"fig\")   = " + length.apply("fig"));
        System.out.println("greeting.get()        = " + greeting.get());
        System.out.println("add.apply(2, 3)       = " + add.apply(2, 3));
        printer.accept("fig");
        System.out.println();

        // A lambda with a body needs braces and an explicit return:
        Function<String, String> shout = w -> {
            String trimmed = w.strip();
            return trimmed.toUpperCase() + "!";
        };
        System.out.println("shout.apply(\" hi \")   = " + shout.apply(" hi "));
        System.out.println();

        // --- Method references: four shapes ---------------------------------------------

        System.out.println("String::toUpperCase  -> " + Stream.of("a", "b").map(String::toUpperCase).toList());
        System.out.println("Integer::parseInt    -> " + Stream.of("1", "2").map(Integer::parseInt).toList());
        System.out.println("String::length       -> " + Stream.of("abc").map(String::length).toList());
        System.out.print("System.out::println  -> ");
        Stream.of("x").forEach(System.out::println);
        System.out.println();

        // --- The pipeline: source, intermediates, terminal ---------------------------------

        List<String> result = words.stream()      // SOURCE
                .filter(w -> w.length() > 3)      // intermediate, LAZY
                .map(String::toUpperCase)         // intermediate, LAZY
                .distinct()                       // intermediate, LAZY
                .sorted()                         // intermediate, LAZY
                .toList();                        // TERMINAL -- everything runs here
        System.out.println("pipeline result: " + result);
        System.out.println();

        // Proof that intermediates are lazy: peek prints nothing until a terminal arrives.
        System.out.println("building a pipeline with no terminal operation:");
        Stream<String> unused = words.stream().peek(w -> System.out.println("  peeked " + w));
        System.out.println("  ...nothing was printed. Nothing has run.");
        System.out.println("now adding a terminal operation:");
        long counted = unused.filter(w -> w.startsWith("f")).count();
        System.out.println("  count = " + counted);
        System.out.println();

        // A stream is ONE SHOT. Reusing it throws.
        Stream<String> once = words.stream();
        once.count();
        try {
            once.count();
        } catch (IllegalStateException e) {
            System.out.println("reusing a stream -> " + e.getMessage());
        }
        System.out.println();

        // --- Common intermediate operations -----------------------------------------------

        System.out.println("filter    : " + words.stream().filter(w -> w.contains("a")).toList());
        System.out.println("map       : " + words.stream().map(String::length).toList());
        System.out.println("distinct  : " + words.stream().distinct().toList());
        System.out.println("sorted    : " + words.stream().sorted().toList());
        System.out.println("sorted(c) : " + words.stream()
                .sorted(Comparator.comparingInt(String::length)).toList());
        System.out.println("limit(3)  : " + words.stream().limit(3).toList());
        System.out.println("skip(3)   : " + words.stream().skip(3).toList());
        System.out.println();

        // --- Common terminal operations ------------------------------------------------------

        System.out.println("count     : " + words.stream().count());
        System.out.println("anyMatch  : " + words.stream().anyMatch(w -> w.startsWith("f")));
        System.out.println("allMatch  : " + words.stream().allMatch(w -> w.length() > 2));
        System.out.println("noneMatch : " + words.stream().noneMatch(String::isEmpty));
        System.out.println("findFirst : " + words.stream().filter(isLong).findFirst());
        System.out.println("max       : " + words.stream().max(Comparator.comparingInt(String::length)));
        System.out.println("            ^ findFirst and max return Optionals -- step 9 again");
        System.out.println();

        // reduce: fold everything into one value.
        System.out.println("reduce sum: " + Stream.of(1, 2, 3, 4).reduce(0, Integer::sum));
        System.out.println("reduce cat: " + Stream.of("a", "b").reduce("", (a, b) -> a + b));
        System.out.println();

        // --- Collectors -------------------------------------------------------------------------

        System.out.println("toList    : " + words.stream().distinct().toList());
        System.out.println("toSet     : " + words.stream().collect(Collectors.toSet()));
        System.out.println("joining   : " + words.stream().distinct()
                .collect(Collectors.joining(", ", "[", "]")));

        System.out.println("counting  : " + words.stream()
                .collect(Collectors.groupingBy(w -> w, Collectors.counting())));
        System.out.println("byLength  : " + words.stream()
                .collect(Collectors.groupingBy(String::length)));
        System.out.println("partition : " + words.stream()
                .collect(Collectors.partitioningBy(isLong)));
        System.out.println("toMap     : " + words.stream().distinct()
                .collect(Collectors.toMap(w -> w, String::length)));
        System.out.println("summing   : " + words.stream()
                .collect(Collectors.summingInt(String::length)));
        System.out.println();

        // --- Primitive streams ---------------------------------------------------------------------

        System.out.println("mapToInt sum     : " + words.stream().mapToInt(String::length).sum());
        System.out.println("mapToInt average : " + words.stream().mapToInt(String::length).average());
        System.out.println("IntStream.range  : " + IntStream.range(0, 5).boxed().toList());
        System.out.println("summaryStatistics: " + words.stream().mapToInt(String::length)
                .summaryStatistics());
        System.out.println();

        // --- flatMap -------------------------------------------------------------------------------

        List<List<String>> nested = List.of(List.of("a", "b"), List.of("c"), List.of());
        System.out.println("nested         : " + nested);
        System.out.println("flatMap        : " + nested.stream().flatMap(List::stream).toList());
        System.out.println("split+flatMap  : " + Stream.of("a b", "c d")
                .flatMap(line -> Stream.of(line.split(" ")))
                .toList());
        System.out.println();

        // --- Loop or stream? ----------------------------------------------------------------------------

        // The same job, both ways. Neither is always right.
        List<String> loopWay = new ArrayList<>();
        for (String w : words) {
            if (w.length() > 3) {
                loopWay.add(w.toUpperCase());
            }
        }
        List<String> streamWay = words.stream()
                .filter(w -> w.length() > 3)
                .map(String::toUpperCase)
                .toList();

        System.out.println("loop   : " + loopWay);
        System.out.println("stream : " + streamWay);
        System.out.println();
        System.out.println("Prefer a stream when the pipeline reads as WHAT you want:");
        System.out.println("filter, map, group, count. Prefer a loop when you need an index,");
        System.out.println("must modify things outside, or want to break out early --");
        System.out.println("streams handle all three badly. Clarity decides, not fashion.");
    }
}
