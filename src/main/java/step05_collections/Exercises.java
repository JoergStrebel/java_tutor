package step05_collections;

import java.util.List;
import java.util.Map;

/**
 * Step 5 drills -- List, Map, Set and generics.
 *
 * <p>Run {@code mvn -q test -Dtest=Step05Test} after each one.
 */
public class Exercises implements Drills {

    /**
     * Return the items with duplicates removed, keeping the order of first appearance.
     *
     * <pre>
     * unique(List.of("b", "a", "b", "c"))  ->  ["b", "a", "c"]
     * unique(List.of())                    ->  []
     * unique(List.of("x", "x", "x"))       ->  ["x"]
     * </pre>
     *
     * Practise: a {@code Set} for the "have I seen this?" question, and a {@code List} for
     * the answer.
     *
     * <p>{@code new LinkedHashSet<>(items)} removes duplicates AND keeps insertion order,
     * so {@code new ArrayList<>(new LinkedHashSet<>(items))} is the whole job in one line.
     * A plain {@code HashSet} would lose the order -- try it and see.
     */
    @Override
    public List<String> unique(List<String> items) {
        throw new UnsupportedOperationException("unique");
    }

    /**
     * Count how often each word appears.
     *
     * <pre>
     * countWords(List.of("a", "b", "a"))  ->  {a=2, b=1}
     * countWords(List.of())               ->  {}
     * </pre>
     *
     * Practise: the counting idiom. Three ways, all worth knowing:
     *
     * <pre>{@code
     * counts.put(word, counts.getOrDefault(word, 0) + 1);   // explicit
     * counts.merge(word, 1, Integer::sum);                  // idiomatic
     * counts.compute(word, (k, v) -> v == null ? 1 : v + 1);
     * }</pre>
     *
     * <p>{@code merge} reads as: "put 1 under this key; if something is already there,
     * combine the old and new values with Integer::sum".
     */
    @Override
    public Map<String, Integer> countWords(List<String> words) {
        throw new UnsupportedOperationException("countWords");
    }

    /**
     * Group the words by their length.
     *
     * <pre>
     * groupByLength(List.of("ab", "c", "de"))  ->  {1=["c"], 2=["ab", "de"]}
     * groupByLength(List.of())                 ->  {}
     * </pre>
     *
     * <p>Within each group, keep the original order.
     *
     * Practise: a {@code Map} whose values are themselves {@code List}s, and
     * {@code computeIfAbsent}:
     *
     * <pre>{@code
     * groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
     * }</pre>
     *
     * <p>That single line means "get the list for this key, creating an empty one first if
     * there is none, then add to it". Without it you need a null check every time.
     */
    @Override
    public Map<Integer, List<String>> groupByLength(List<String> words) {
        throw new UnsupportedOperationException("groupByLength");
    }

    /**
     * Return a NEW list sorted by length (shortest first), ties broken alphabetically.
     *
     * <pre>
     * sortByLengthThenAlpha(List.of("bb", "a", "aa"))  ->  ["a", "aa", "bb"]
     * sortByLengthThenAlpha(List.of("pear", "fig"))    ->  ["fig", "pear"]
     * </pre>
     *
     * <p>The input list must not be modified -- the test checks this.
     *
     * Practise: building a {@code Comparator} by chaining:
     *
     * <pre>{@code
     * Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder())
     * }</pre>
     *
     * <p>{@code List.sort} sorts IN PLACE, so copy first:
     * {@code List<String> copy = new ArrayList<>(words);}
     *
     * <p>You cannot sort the list you were given anyway -- {@code List.of(...)} produces an
     * IMMUTABLE list, and calling {@code sort} on it throws
     * {@code UnsupportedOperationException}.
     */
    @Override
    public List<String> sortByLengthThenAlpha(List<String> words) {
        throw new UnsupportedOperationException("sortByLengthThenAlpha");
    }

    /**
     * Swap keys and values.
     *
     * <pre>
     * invert(Map.of("a", "1", "b", "2"))  ->  {1=a, 2=b}
     * invert(Map.of())                    ->  {}
     * </pre>
     *
     * <p>Assume the values are unique, so no key gets overwritten.
     *
     * Practise: iterating a Map with {@code entrySet()}:
     *
     * <pre>{@code
     * for (Map.Entry<String, String> entry : map.entrySet()) {
     *     entry.getKey();
     *     entry.getValue();
     * }
     * }</pre>
     *
     * <p>{@code keySet()} and {@code values()} exist too, but {@code entrySet()} is the one
     * to reach for when you need both halves -- it avoids a second lookup per key.
     */
    @Override
    public Map<String, String> invert(Map<String, String> map) {
        throw new UnsupportedOperationException("invert");
    }

    /**
     * Return the key with the highest count. Ties are broken alphabetically, so the answer
     * is always predictable.
     *
     * <pre>
     * topKey(Map.of("a", 1, "b", 5))          ->  "b"
     * topKey(Map.of("b", 2, "a", 2, "c", 1))  ->  "a"    (tie on 2, "a" sorts first)
     * topKey(Map.of())                        ->  null
     * </pre>
     *
     * Practise: walking {@code entrySet()} while keeping a "best so far" -- the accumulator
     * from step 3, applied to a Map.
     *
     * <p>Returning {@code null} for "there is no answer" is what the Java library did for
     * decades, and it is the reason {@code NullPointerException} is the most common crash
     * in Java. Step 9 shows you what to return instead. For now, do it the old way so that
     * the improvement lands properly when you get there.
     */
    @Override
    public String topKey(Map<String, Integer> counts) {
        throw new UnsupportedOperationException("topKey");
    }
}
