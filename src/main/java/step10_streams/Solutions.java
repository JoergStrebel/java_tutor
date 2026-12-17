package step10_streams;

import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

/** Step 10 reference solutions. */
public class Solutions implements Drills {

    @Override
    public List<String> longWords(List<String> words, int minLength) {
        // stream() -> filter (lazy) -> toList() (terminal, runs the whole pipeline once).
        // toList() arrived in Java 16 and returns an UNMODIFIABLE list. The older
        // .collect(Collectors.toList()) returns a modifiable one; prefer toList() unless
        // you specifically need to change the result afterwards.
        return words.stream()
                .filter(word -> word.length() >= minLength)
                .toList();
    }

    @Override
    public List<String> upperCased(List<String> words) {
        // String::toUpperCase rather than w -> w.toUpperCase(): when the lambda would do
        // nothing but forward its argument, the method reference says only what matters.
        return words.stream()
                .map(String::toUpperCase)
                .toList();
    }

    @Override
    public Map<String, Long> wordCounts(List<String> words) {
        // "Group by the word itself, and instead of collecting each group into a List,
        // just count it."
        //
        // counting() produces Long, not Integer -- a stream may be longer than an int.
        return words.stream()
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()));
    }

    @Override
    public List<String> topN(Map<String, Long> counts, int n) {
        return counts.entrySet().stream()
                // reversed() applies to the comparator built SO FAR, so the count descends
                // while the thenComparing tie-break stays ascending -- which is what makes
                // ties alphabetical rather than reverse-alphabetical.
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(n)                       // fewer than n available is fine
                .map(Map.Entry::getKey)
                .toList();
    }

    @Override
    public OptionalDouble averageLength(List<String> words) {
        // mapToInt gives an IntStream, which has average(), sum(), max() and friends --
        // and avoids boxing every length into an Integer along the way.
        //
        // average() returns OptionalDouble because the average of nothing does not exist.
        return words.stream()
                .mapToInt(String::length)
                .average();
    }

    @Override
    public String flattenAndJoin(List<List<String>> lists, String separator) {
        // flatMap: each element becomes a whole STREAM, and they are run together into one
        // flat stream. map(List::stream) here would give Stream<Stream<String>> -- the same
        // box-in-a-box mistake as map/flatMap on Optional in step 9.
        return lists.stream()
                .flatMap(List::stream)
                .collect(Collectors.joining(separator));
    }
}
