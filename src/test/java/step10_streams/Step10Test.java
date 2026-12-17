package step10_streams;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import jtutor.JavaTutor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests for step 10. Run with: {@code mvn -q test -Dtest=Step10Test} */
class Step10Test {

    static final Drills m = JavaTutor.load(new Exercises(), new Solutions());

    @Test
    @DisplayName("drill 1 - longWords")
    void drill1LongWords() {
        assertEquals(List.of("bb", "ccc"), m.longWords(List.of("a", "bb", "ccc"), 2),
                "minLength is inclusive");
        assertEquals(List.of("ccc"), m.longWords(List.of("a", "bb", "ccc"), 3), "only one");
        assertEquals(List.of(), m.longWords(List.of("a"), 5), "nothing long enough");
        assertEquals(List.of(), m.longWords(List.of(), 1), "no words at all");
        assertEquals(List.of("bb", "aa"), m.longWords(List.of("bb", "c", "aa"), 2),
                "the original order is kept -- streams over a List do not reorder");
    }

    @Test
    @DisplayName("drill 2 - upperCased")
    void drill2UpperCased() {
        assertEquals(List.of("A", "BB"), m.upperCased(List.of("a", "bb")), "two words");
        assertEquals(List.of(), m.upperCased(List.of()), "empty");
        assertEquals(List.of("ABC"), m.upperCased(List.of("AbC")), "mixed case");
        assertEquals(List.of("A", "B", "C"), m.upperCased(List.of("a", "B", "c")),
                "order preserved");
    }

    @Test
    @DisplayName("drill 3 - wordCounts")
    void drill3WordCounts() {
        assertEquals(Map.of("a", 2L, "b", 1L), m.wordCounts(List.of("a", "b", "a")),
                "note the L: counting() gives Long, not Integer");
        assertEquals(Map.of(), m.wordCounts(List.of()), "no words");
        assertEquals(Map.of("x", 3L), m.wordCounts(List.of("x", "x", "x")), "one word, thrice");
        assertEquals(Map.of("a", 1L, "b", 1L, "c", 1L), m.wordCounts(List.of("a", "b", "c")),
                "all distinct");
    }

    @Test
    @DisplayName("drill 4 - topN")
    void drill4TopN() {
        Map<String, Long> counts = new LinkedHashMap<>();
        counts.put("a", 1L);
        counts.put("b", 5L);
        counts.put("c", 5L);

        assertEquals(List.of("b", "c"), m.topN(counts, 2),
                "5 and 5 tie -> alphabetical, so b before c");
        assertEquals(List.of("b", "c", "a"), m.topN(counts, 10),
                "asking for more than there are is fine");
        assertEquals(List.of("b"), m.topN(counts, 1), "just the top one");
        assertEquals(List.of(), m.topN(counts, 0), "n = 0 gives nothing");
        assertEquals(List.of(), m.topN(Map.of(), 3), "an empty map");

        Map<String, Long> tied = new LinkedHashMap<>();
        tied.put("zebra", 2L);
        tied.put("apple", 2L);
        assertEquals(List.of("apple", "zebra"), m.topN(tied, 2),
                "a pure tie must sort alphabetically, not by insertion order");
    }

    @Test
    @DisplayName("drill 5 - averageLength")
    void drill5AverageLength() {
        assertEquals(OptionalDouble.of(2.0), m.averageLength(List.of("a", "bb", "ccc")),
                "(1 + 2 + 3) / 3");
        assertEquals(OptionalDouble.of(2.0), m.averageLength(List.of("ab", "cd")), "(2 + 2) / 2");
        assertEquals(OptionalDouble.of(1.5), m.averageLength(List.of("a", "bb")),
                "(1 + 2) / 2 -- a double, not truncated to 1");
        assertEquals(OptionalDouble.empty(), m.averageLength(List.of()),
                "the average of nothing does not exist -> empty, not 0.0");
    }

    @Test
    @DisplayName("drill 6 - flattenAndJoin")
    void drill6FlattenAndJoin() {
        assertEquals("a-b-c", m.flattenAndJoin(List.of(List.of("a", "b"), List.of("c")), "-"),
                "two lists flattened, then joined");
        assertEquals("x", m.flattenAndJoin(List.of(List.of(), List.of("x")), "-"),
                "an empty inner list contributes nothing -- and no stray separator");
        assertEquals("", m.flattenAndJoin(List.of(), "-"), "no lists at all");
        assertEquals("", m.flattenAndJoin(List.of(List.of(), List.of()), "-"), "all empty");
        assertEquals("a, b", m.flattenAndJoin(List.of(List.of("a"), List.of("b")), ", "),
                "a multi-character separator");
    }
}
