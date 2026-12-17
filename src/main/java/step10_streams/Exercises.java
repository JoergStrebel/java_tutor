package step10_streams;

import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;

/**
 * Step 10 drills -- lambdas and the Stream API.
 *
 * <p>A stream is a pipeline: a SOURCE, any number of lazy INTERMEDIATE operations, and one
 * TERMINAL operation that actually makes it run and produces an answer.
 *
 * <pre>{@code
 * words.stream()                      // source
 *      .filter(w -> w.length() > 3)   // intermediate  (lazy -- nothing happens yet)
 *      .map(String::toUpperCase)      // intermediate  (still nothing)
 *      .toList();                     // terminal      -- NOW it runs, once, over the data
 * }</pre>
 *
 * <p>Every drill here has a loop-based equivalent you already know. Write the stream version
 * -- that is the rep. Then look at the loop you would have written and decide which one
 * states the intent more clearly. Usually, but not always, it is the stream.
 *
 * <p>Run {@code mvn -q test -Dtest=Step10Test} after each one.
 */
public class Exercises implements Drills {

    /**
     * Keep only the words of at least {@code minLength} characters.
     *
     * <pre>
     * longWords(List.of("a", "bb", "ccc"), 2)  ->  ["bb", "ccc"]
     * longWords(List.of("a"), 5)               ->  []
     * longWords(List.of(), 1)                  ->  []
     * </pre>
     *
     * Practise: {@code filter} plus the terminal {@code toList()}.
     *
     * <pre>{@code
     * words.stream().filter(w -> w.length() >= minLength).toList();
     * }</pre>
     *
     * <p>{@code w -> w.length() >= minLength} is a LAMBDA: an unnamed function. Read the
     * arrow as "goes to". It fits where a {@code Predicate<String>} is wanted -- an
     * interface with one method taking a String and returning a boolean -- and the compiler
     * works the types out from the context, so you never write them.
     *
     * <p>Note the order stays as it was. Streams over a List keep it.
     */
    @Override
    public List<String> longWords(List<String> words, int minLength) {
        throw new UnsupportedOperationException("longWords");
    }

    /**
     * Upper-case every word.
     *
     * <pre>
     * upperCased(List.of("a", "bb"))  ->  ["A", "BB"]
     * upperCased(List.of())           ->  []
     * </pre>
     *
     * Practise: {@code map} with a METHOD REFERENCE.
     *
     * <p>These two are the same function written two ways:
     *
     * <pre>{@code
     * .map(w -> w.toUpperCase())    // lambda
     * .map(String::toUpperCase)     // method reference -- shorter, and says only what matters
     * }</pre>
     *
     * <p>The four shapes of method reference:
     * <ul>
     *   <li>{@code String::toUpperCase} -- call it on each element
     *   <li>{@code Integer::parseInt} -- a static method, element as argument
     *   <li>{@code System.out::println} -- call it on one particular object
     *   <li>{@code Point::new} -- a constructor
     * </ul>
     *
     * <p>Use a method reference when the lambda would do nothing but forward its argument.
     * Keep the lambda when there is any real work in it.
     */
    @Override
    public List<String> upperCased(List<String> words) {
        throw new UnsupportedOperationException("upperCased");
    }

    /**
     * Count how often each word appears.
     *
     * <pre>
     * wordCounts(List.of("a", "b", "a"))  ->  {a=2, b=1}
     * wordCounts(List.of())               ->  {}
     * </pre>
     *
     * Practise: {@code Collectors.groupingBy} with a downstream collector.
     *
     * <pre>{@code
     * words.stream().collect(Collectors.groupingBy(w -> w, Collectors.counting()));
     * }</pre>
     *
     * <p>Read it as: group the elements by this key, and instead of collecting each group
     * into a List, just count it. {@code Function.identity()} may be used in place of
     * {@code w -> w}; both are fine, and the lambda is arguably clearer.
     *
     * <p>Note the value type is {@code Long}, not {@code Integer} -- {@code counting()}
     * returns a {@code long} because a stream can be longer than an int. This trips people
     * up, so the signature says {@code Map<String, Long>} deliberately.
     *
     * <p>Compare with step 5's {@code merge} loop. Three lines became one, and the one
     * says "group and count" rather than "make a map, walk the list, update entries".
     */
    @Override
    public Map<String, Long> wordCounts(List<String> words) {
        throw new UnsupportedOperationException("wordCounts");
    }

    /**
     * Return the {@code n} most frequent keys, most frequent first, ties broken
     * alphabetically.
     *
     * <pre>
     * topN(Map.of("a", 1L, "b", 5L, "c", 5L), 2)  ->  ["b", "c"]
     * topN(Map.of("a", 1L), 5)                    ->  ["a"]     (fewer than n is fine)
     * topN(Map.of(), 3)                           ->  []
     * </pre>
     *
     * Practise: streaming a Map's entries, sorting with a chained comparator, and
     * {@code limit}.
     *
     * <pre>{@code
     * counts.entrySet().stream()
     *       .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
     *               .thenComparing(Map.Entry.comparingByKey()))
     *       .limit(n)
     *       .map(Map.Entry::getKey)
     *       .toList();
     * }</pre>
     *
     * <p>{@code reversed()} applies to the comparator built so far -- so counts descend,
     * and the {@code thenComparing} tie-break stays ascending. That is what makes ties
     * alphabetical rather than reverse-alphabetical.
     *
     * <p>The tie-break is not decoration. Without it the result depends on the map's
     * internal ordering and the test is flaky. Same lesson as step 5's {@code topKey}.
     *
     * <p>You will reuse this method almost unchanged in the capstone.
     */
    @Override
    public List<String> topN(Map<String, Long> counts, int n) {
        throw new UnsupportedOperationException("topN");
    }

    /**
     * Return the mean word length, or nothing at all for an empty list.
     *
     * <pre>
     * averageLength(List.of("a", "bb", "ccc"))  ->  OptionalDouble.of(2.0)
     * averageLength(List.of("ab", "cd"))        ->  OptionalDouble.of(2.0)
     * averageLength(List.of())                  ->  OptionalDouble.empty()
     * </pre>
     *
     * Practise: a PRIMITIVE stream, and meeting step 9 again.
     *
     * <pre>{@code
     * words.stream().mapToInt(String::length).average();
     * }</pre>
     *
     * <p>{@code mapToInt} turns a {@code Stream<String>} into an {@code IntStream}, which
     * has numeric operations an object stream does not: {@code sum()}, {@code average()},
     * {@code max()}, {@code summaryStatistics()}. It also avoids boxing every value into an
     * {@code Integer}.
     *
     * <p>{@code average()} returns {@code OptionalDouble} -- the primitive cousin of
     * {@code Optional<Double>} -- because the average of nothing does not exist. The Stream
     * API hands you Optionals constantly: {@code findFirst}, {@code findAny}, {@code max},
     * {@code min}, {@code reduce} with no identity. Step 9 was not a detour.
     */
    @Override
    public OptionalDouble averageLength(List<String> words) {
        throw new UnsupportedOperationException("averageLength");
    }

    /**
     * Flatten a list of lists and join everything with a separator.
     *
     * <pre>
     * flattenAndJoin(List.of(List.of("a", "b"), List.of("c")), "-")  ->  "a-b-c"
     * flattenAndJoin(List.of(List.of(), List.of("x")), "-")          ->  "x"
     * flattenAndJoin(List.of(), "-")                                 ->  ""
     * </pre>
     *
     * Practise: {@code flatMap} and {@code Collectors.joining}.
     *
     * <pre>{@code
     * lists.stream()
     *      .flatMap(List::stream)
     *      .collect(Collectors.joining(separator));
     * }</pre>
     *
     * <p>{@code flatMap} is the same idea as in step 9, one level up. Each element becomes
     * a whole STREAM of elements, and they are all run together into one flat stream. Using
     * {@code map(List::stream)} instead would give you a {@code Stream<Stream<String>>} --
     * the same box-in-a-box mistake, wearing different clothes.
     *
     * <p>{@code joining} handles the separators, including the awkward "none after the
     * last" case, exactly like {@code String.join} did in step 4.
     */
    @Override
    public String flattenAndJoin(List<List<String>> lists, String separator) {
        throw new UnsupportedOperationException("flattenAndJoin");
    }
}
