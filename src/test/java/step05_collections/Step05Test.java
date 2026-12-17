package step05_collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jtutor.JavaTutor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests for step 5. Run with: {@code mvn -q test -Dtest=Step05Test} */
class Step05Test {

    static final Drills m = JavaTutor.load(new Exercises(), new Solutions());

    @Test
    @DisplayName("drill 1 - unique")
    void drill1Unique() {
        assertEquals(List.of("b", "a", "c"), m.unique(List.of("b", "a", "b", "c")),
                "duplicates go, and the ORDER OF FIRST APPEARANCE stays");
        assertEquals(List.of(), m.unique(List.of()), "empty in, empty out");
        assertEquals(List.of("x"), m.unique(List.of("x", "x", "x")), "all the same");
        assertEquals(List.of("a", "b", "c"), m.unique(List.of("a", "b", "c")),
                "nothing to remove");
    }

    @Test
    @DisplayName("drill 2 - countWords")
    void drill2CountWords() {
        assertEquals(Map.of("a", 2, "b", 1), m.countWords(List.of("a", "b", "a")),
                "a appears twice");
        assertEquals(Map.of(), m.countWords(List.of()), "no words, no counts");
        assertEquals(Map.of("x", 3), m.countWords(List.of("x", "x", "x")), "one word, three times");
        assertEquals(Map.of("a", 1, "b", 1, "c", 1), m.countWords(List.of("a", "b", "c")),
                "all distinct");
    }

    @Test
    @DisplayName("drill 3 - groupByLength")
    void drill3GroupByLength() {
        Map<Integer, List<String>> expected = new LinkedHashMap<>();
        expected.put(2, List.of("ab", "de"));
        expected.put(1, List.of("c"));
        assertEquals(expected, m.groupByLength(List.of("ab", "c", "de")),
                "grouped by length, original order kept inside each group");

        assertEquals(Map.of(), m.groupByLength(List.of()), "empty in, empty out");
        assertEquals(Map.of(3, List.of("abc")), m.groupByLength(List.of("abc")), "one word");
    }

    @Test
    @DisplayName("drill 4 - sortByLengthThenAlpha")
    void drill4SortByLengthThenAlpha() {
        assertEquals(List.of("a", "aa", "bb"), m.sortByLengthThenAlpha(List.of("bb", "a", "aa")),
                "shortest first, ties alphabetical");
        assertEquals(List.of("fig", "pear"), m.sortByLengthThenAlpha(List.of("pear", "fig")),
                "by length");
        assertEquals(List.of("ant", "bee", "cow"),
                m.sortByLengthThenAlpha(List.of("cow", "ant", "bee")),
                "all the same length -> purely alphabetical");
        assertEquals(List.of(), m.sortByLengthThenAlpha(List.of()), "empty");

        // The caller's list must come back untouched.
        List<String> input = new ArrayList<>(List.of("bb", "a"));
        m.sortByLengthThenAlpha(input);
        assertEquals(List.of("bb", "a"), input,
                "sort a COPY -- the list you were given is not yours to rearrange");
    }

    @Test
    @DisplayName("drill 5 - invert")
    void drill5Invert() {
        assertEquals(Map.of("1", "a", "2", "b"), m.invert(Map.of("a", "1", "b", "2")),
                "keys and values swap");
        assertEquals(Map.of(), m.invert(Map.of()), "empty in, empty out");
        assertEquals(Map.of("only", "one"), m.invert(Map.of("one", "only")), "single entry");
    }

    @Test
    @DisplayName("drill 6 - topKey")
    void drill6TopKey() {
        assertEquals("b", m.topKey(Map.of("a", 1, "b", 5)), "b has the higher count");
        assertEquals("a", m.topKey(Map.of("b", 2, "a", 2, "c", 1)),
                "tie on 2 -> the alphabetically first key wins");
        assertEquals("solo", m.topKey(Map.of("solo", 1)), "a single entry");
        assertNull(m.topKey(Map.<String, Integer>of()),
                "no entries -> null (step 9 shows the better answer)");
    }
}
