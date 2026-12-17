package step05_collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/** Step 5 reference solutions. */
public class Solutions implements Drills {

    @Override
    public List<String> unique(List<String> items) {
        // LinkedHashSet does two jobs at once: it rejects duplicates (because it is a Set)
        // and it remembers insertion order (because it is Linked). Wrapping it back in an
        // ArrayList gives the List the caller asked for.
        return new ArrayList<>(new LinkedHashSet<>(items));

        // The explicit version, worth writing once:
        //     Set<String> seen = new HashSet<>();
        //     List<String> result = new ArrayList<>();
        //     for (String item : items) {
        //         if (seen.add(item)) {      // add() returns false if already present
        //             result.add(item);
        //         }
        //     }
        //     return result;
    }

    @Override
    public Map<String, Integer> countWords(List<String> words) {
        // LinkedHashMap rather than HashMap so the iteration order is predictable. The
        // tests do not depend on it, but predictable output is worth having for free.
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String word : words) {
            // "put 1 under this key; if a value is already there, replace it with
            // Integer.sum(old, 1)". One line instead of a get, a null check and a put.
            counts.merge(word, 1, Integer::sum);
        }
        return counts;
    }

    @Override
    public Map<Integer, List<String>> groupByLength(List<String> words) {
        Map<Integer, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            // computeIfAbsent returns the existing list, or installs a new empty one first
            // and returns that. Either way you get a list you can immediately add to.
            groups.computeIfAbsent(word.length(), key -> new ArrayList<>()).add(word);
        }
        return groups;
    }

    @Override
    public List<String> sortByLengthThenAlpha(List<String> words) {
        // Copy first: List.sort sorts in place, and the caller's list is not ours to
        // rearrange. (It is very likely immutable anyway -- see the README.)
        List<String> copy = new ArrayList<>(words);

        // Read this as: compare by length; when that is equal, compare naturally.
        // String::length is a method reference -- step 10 explains the syntax properly;
        // here it just means "the function that takes a String and returns its length".
        copy.sort(Comparator.comparingInt(String::length)
                .thenComparing(Comparator.naturalOrder()));
        return copy;
    }

    @Override
    public Map<String, String> invert(Map<String, String> map) {
        Map<String, String> result = new LinkedHashMap<>();
        // entrySet gives you both halves in one pass. Looping over keySet() and calling
        // get() for each would do the same job with twice the lookups.
        for (Map.Entry<String, String> entry : map.entrySet()) {
            result.put(entry.getValue(), entry.getKey());
        }
        return result;
    }

    @Override
    public String topKey(Map<String, Integer> counts) {
        // The step 3 accumulator, with "best so far" instead of a running total.
        String bestKey = null;
        int bestCount = 0;

        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            String key = entry.getKey();
            int count = entry.getValue();

            // Strictly greater -> a new winner.
            // Equal -> the alphabetically smaller key wins, which makes the result
            // independent of the map's iteration order. Without this tie-break the answer
            // would depend on HashMap's internal layout, and the test would be flaky.
            if (bestKey == null || count > bestCount
                    || (count == bestCount && key.compareTo(bestKey) < 0)) {
                bestKey = key;
                bestCount = count;
            }
        }
        return bestKey;
    }
}
