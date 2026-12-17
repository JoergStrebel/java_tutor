package capstone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import capstone.WordFreq.Report;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Tests for the capstone. Run with: {@code mvn -q test -Dtest=WordFreqTest}
 *
 * <p>These tests ARE the specification -- there is no solutions file. When one fails, read
 * what it expected and work backwards.
 */
class WordFreqTest {

    private static final Path SAMPLE = Path.of("capstone", "sample.txt");

    @TempDir
    Path tempDir;

    /** Builds a Map whose iteration order is deliberately NOT the answer order. */
    private static Map<String, Long> counts(Object... keysAndValues) {
        Map<String, Long> map = new LinkedHashMap<>();
        for (int i = 0; i < keysAndValues.length; i += 2) {
            map.put((String) keysAndValues[i], ((Number) keysAndValues[i + 1]).longValue());
        }
        return map;
    }

    // --- normalise ---------------------------------------------------------------

    @Test
    @DisplayName("normalise - lower-cases and splits")
    void normaliseLowercasesAndSplits() {
        assertEquals(List.of("the", "cat", "the", "cat"), WordFreq.normalise("The cat THE Cat"),
                "everything comes back lower case");
    }

    @Test
    @DisplayName("normalise - strips punctuation from the ends")
    void normaliseStripsEdgePunctuation() {
        assertEquals(List.of("cat", "mat", "dog"), WordFreq.normalise("cat, mat. dog!"),
                "trailing punctuation goes");
        assertEquals(List.of("hello", "world"), WordFreq.normalise("(hello) [world];"),
                "leading punctuation goes too");
    }

    @Test
    @DisplayName("normalise - keeps punctuation inside a word")
    void normaliseKeepsInnerPunctuation() {
        assertEquals(List.of("don't"), WordFreq.normalise("don't"),
                "only the ENDS are stripped");
        assertEquals(List.of("well-known"), WordFreq.normalise("well-known"),
                "the hyphen is inside, so it stays");
    }

    @Test
    @DisplayName("normalise - drops anything left empty")
    void normaliseDropsEmpties() {
        assertEquals(List.of(), WordFreq.normalise("--- ..."), "punctuation-only words vanish");
        assertEquals(List.of(), WordFreq.normalise(""), "empty text -> no words");
        assertEquals(List.of(), WordFreq.normalise("   "), "whitespace only -> no words");
    }

    @Test
    @DisplayName("normalise - splits on any whitespace")
    void normaliseHandlesNewlines() {
        assertEquals(List.of("a", "b", "c"), WordFreq.normalise("a\nb\tc"),
                "newlines and tabs separate words, just like spaces");
    }

    // --- countWords --------------------------------------------------------------

    @Test
    @DisplayName("countWords")
    void countWordsCounts() {
        assertEquals(Map.of("a", 2L, "b", 1L), WordFreq.countWords(List.of("a", "b", "a")),
                "a twice, b once");
        assertEquals(Map.of(), WordFreq.countWords(List.of()), "no words -> empty map");
        assertEquals(Map.of("solo", 1L), WordFreq.countWords(List.of("solo")), "one word");
    }

    // --- topN --------------------------------------------------------------------

    @Test
    @DisplayName("topN - orders by count, descending")
    void topNOrdersByCountDescending() {
        assertEquals(List.of(Map.entry("b", 3L), Map.entry("c", 2L), Map.entry("a", 1L)),
                WordFreq.topN(counts("a", 1, "b", 3, "c", 2), 3),
                "most frequent first");
    }

    @Test
    @DisplayName("topN - breaks ties alphabetically")
    void topNBreaksTiesAlphabetically() {
        assertEquals(List.of(Map.entry("a", 2L), Map.entry("b", 2L)),
                WordFreq.topN(counts("b", 2, "a", 2, "c", 1), 2),
                "b and a tie on 2 -> a comes first, whatever order the map was built in");
    }

    @Test
    @DisplayName("topN - limits the result")
    void topNLimitsTheResult() {
        assertEquals(List.of(Map.entry("b", 3L)), WordFreq.topN(counts("a", 1, "b", 3, "c", 2), 1),
                "only the top one");
        assertEquals(List.of(), WordFreq.topN(counts("a", 1, "b", 3), 0), "top 0 is nothing");
    }

    @Test
    @DisplayName("topN - copes with being asked for too many")
    void topNCopesWithTooMany() {
        assertEquals(List.of(Map.entry("a", 1L)), WordFreq.topN(counts("a", 1), 10),
                "fewer words than asked for is fine");
        assertEquals(List.of(), WordFreq.topN(Map.of(), 5), "no words at all");
    }

    // --- loadText ----------------------------------------------------------------

    @Test
    @DisplayName("loadText - reads a file")
    void loadTextReadsAFile() throws IOException {
        Path file = tempDir.resolve("f.txt");
        Files.writeString(file, "hello\n");
        assertEquals("hello\n", WordFreq.loadText(file), "the contents, newline included");
    }

    @Test
    @DisplayName("loadText - returns empty for a missing file")
    void loadTextReturnsEmptyForMissingFile() {
        assertEquals("", WordFreq.loadText(tempDir.resolve("nope.txt")),
                "a missing file gives \"\", not a crash");
    }

    // --- Report ------------------------------------------------------------------

    @Test
    @DisplayName("Report - counts")
    void reportCounts() {
        Report report = new Report("a.txt", counts("the", 2, "cat", 1));
        assertEquals(3, report.totalWords(), "2 + 1");
        assertEquals(2, report.distinctWords(), "two different words");
    }

    @Test
    @DisplayName("Report - format")
    void reportFormat() {
        Report report = new Report("a.txt", counts("the", 2, "cat", 1));
        assertEquals("a.txt: 3 words, 2 distinct\n1. the 2\n2. cat 1", report.format(5),
                "header, then one numbered line per word, no trailing newline");
    }

    @Test
    @DisplayName("Report - format respects n")
    void reportFormatRespectsN() {
        Report report = new Report("a.txt", counts("the", 3, "cat", 2, "dog", 1));
        assertEquals("a.txt: 6 words, 3 distinct\n1. the 3", report.format(1),
                "only the top word, but the header still counts them all");
    }

    @Test
    @DisplayName("Report - format defaults to five")
    void reportFormatDefaultsToFive() {
        Map<String, Long> many = new LinkedHashMap<>();
        String[] keys = {"a", "b", "c", "d", "e", "f", "g"};
        for (int i = 0; i < keys.length; i++) {
            many.put(keys[i], (long) (i + 1));
        }
        assertEquals(6, new Report("a.txt", many).format().split("\n").length,
                "one header line plus five words, by default");
    }

    @Test
    @DisplayName("Report - format when empty")
    void reportFormatWhenEmpty() {
        assertEquals("a.txt: 0 words, 0 distinct", new Report("a.txt", Map.of()).format(5),
                "just the header line, and no trailing newline");
    }

    @Test
    @DisplayName("Report - toString")
    void reportToString() {
        Report report = new Report("a.txt", counts("the", 2, "cat", 1));
        assertEquals("Report[source=a.txt, distinct=2]", report.toString(),
                "a short summary, NOT the whole map");
    }

    // --- run ---------------------------------------------------------------------

    @Test
    @DisplayName("run - with no arguments")
    void runWithNoArguments() {
        assertEquals("usage: java capstone.WordFreq <path> [count]",
                WordFreq.run(new String[] {}), "no arguments -> the usage line");
    }

    @Test
    @DisplayName("run - with a missing file")
    void runWithAMissingFile() {
        assertEquals("missing.txt: file not found", WordFreq.run(new String[] {"missing.txt"}),
                "a missing file is reported, not crashed on");
    }

    @Test
    @DisplayName("run - reports the sample file")
    void runReportsTheSampleFile() {
        String[] lines = WordFreq.run(new String[] {SAMPLE.toString(), "3"}).split("\n");

        assertEquals(4, lines.length, "a header plus the 3 requested words");
        assertTrue(lines[0].endsWith(": 25 words, 14 distinct"),
                "expected 25 words and 14 distinct -- check your normalise(). Got: " + lines[0]);
        assertTrue(lines[0].startsWith(SAMPLE.toString()), "the first line names the source");
        assertEquals("1. the 7", lines[1], "'the' appears 7 times");
        assertEquals("2. cat 2", lines[2], "cat and dog tie on 2 -> cat comes first");
        assertEquals("3. dog 2", lines[3], "and dog second");
    }

    @Test
    @DisplayName("run - defaults to five words")
    void runDefaultsToFiveWords() {
        assertEquals(6, WordFreq.run(new String[] {SAMPLE.toString()}).split("\n").length,
                "header plus 5 words");
    }

    @Test
    @DisplayName("run - falls back when the count is not a number")
    void runFallsBackOnBadCount() {
        assertEquals(WordFreq.run(new String[] {SAMPLE.toString()}),
                WordFreq.run(new String[] {SAMPLE.toString(), "abc"}),
                "an unparseable count falls back to the default of 5");
    }

    @Test
    @DisplayName("run - handles an empty file")
    void runHandlesAnEmptyFile() throws IOException {
        Path empty = tempDir.resolve("empty.txt");
        Files.writeString(empty, "");
        assertEquals(empty + ": 0 words, 0 distinct", WordFreq.run(new String[] {empty.toString()}),
                "an empty file still gets a report -- it exists, it just has no words");
    }
}
