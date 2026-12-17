package capstone;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * Capstone -- a word frequency tool.
 *
 * <p>Read {@code CAPSTONE.md} for the full specification, then fill in the stubs below.
 * There is no solutions file: the tests in {@code WordFreqTest} ARE the spec.
 *
 * <p>Build it one method at a time, top to bottom. Each is testable before the next one
 * exists:
 *
 * <pre>
 * mvn -q test -Dtest=WordFreqTest#normalise*
 * mvn -q test -Dtest=WordFreqTest#countWords*
 * mvn -q test -Dtest=WordFreqTest
 * </pre>
 *
 * <p>When it all passes:
 *
 * <pre>
 * mvn -q compile
 * java -cp target/classes capstone.WordFreq capstone/sample.txt 3
 * </pre>
 */
public final class WordFreq {

    private WordFreq() {
    }

    /**
     * Turn raw text into a list of lower-case words with no punctuation at either end.
     *
     * <pre>
     * normalise("The cat THE Cat")   ->  ["the", "cat", "the", "cat"]
     * normalise("cat, mat. dog!")    ->  ["cat", "mat", "dog"]
     * normalise("(hello) [world];")  ->  ["hello", "world"]
     * normalise("don't")             ->  ["don't"]     only the ENDS are stripped
     * normalise("--- ...")           ->  []            punctuation-only words vanish
     * normalise("")                  ->  []
     * normalise("a\nb\tc")           ->  ["a", "b", "c"]
     * </pre>
     *
     * <p>Lower-case the text, split it on runs of whitespace, strip any character that is
     * not a letter or a digit off BOTH ENDS of each word, and drop whatever is left empty.
     *
     * <p>Two traps you have already met. {@code "".split("\\s+")} gives an array containing
     * one empty string, not an empty array -- but dropping empty words handles that for
     * free. And {@code "\\s+"} is how you write the regex {@code \s+} in Java source.
     *
     * <p>To strip the ends, {@code replaceAll("^[^a-z0-9]+|[^a-z0-9]+$", "")} does both in
     * one pass: {@code ^} anchors to the start, {@code $} to the end, {@code |} means "or".
     *
     * <p>Steps 4 and 10.
     */
    public static List<String> normalise(String text) {
        throw new UnsupportedOperationException("normalise");
    }

    /**
     * Count how often each word appears.
     *
     * <pre>
     * countWords(List.of("a", "b", "a"))  ->  {a=2, b=1}
     * countWords(List.of())               ->  {}
     * </pre>
     *
     * <p>Step 10's {@code groupingBy} + {@code counting()}, unchanged. (Step 5's
     * {@code merge} loop is just as correct, if you prefer it.)
     *
     * <p>Note the {@code Long}: {@code counting()} produces a {@code long}.
     *
     * <p>Steps 5 and 10.
     */
    public static Map<String, Long> countWords(List<String> words) {
        throw new UnsupportedOperationException("countWords");
    }

    /**
     * Return the {@code n} most frequent entries, most frequent first, ties broken
     * alphabetically.
     *
     * <pre>
     * topN({"a":1, "b":3, "c":2}, 3)  ->  [b=3, c=2, a=1]
     * topN({"b":2, "a":2, "c":1}, 2)  ->  [a=2, b=2]     tie on 2, "a" sorts first
     * topN({"a":1}, 10)               ->  [a=1]          asking for too many is fine
     * topN({}, 5)                     ->  []
     * </pre>
     *
     * <p>This is step 10's drill 4 almost exactly, except that it returns the whole entries
     * rather than only the keys.
     *
     * <p>The alphabetical tie-break is not decoration: without it, the order of equal counts
     * depends on the map's internals and the output stops being reproducible.
     *
     * <p>Step 10.
     */
    public static List<Map.Entry<String, Long>> topN(Map<String, Long> counts, int n) {
        throw new UnsupportedOperationException("topN");
    }

    /**
     * Return the whole contents of the file, or {@code ""} if it cannot be read.
     *
     * <p>A missing file is a normal outcome here, not a crash. Step 6's {@code readOrEmpty},
     * unchanged.
     *
     * <p>Step 6.
     */
    public static String loadText(Path path) {
        throw new UnsupportedOperationException("loadText");
    }

    /**
     * The result of analysing one source.
     *
     * <pre>
     * var r = new Report("a.txt", Map.of("the", 2L, "cat", 1L));
     * r.totalWords()     ->  3
     * r.distinctWords()  ->  2
     * r.format(5)        ->  "a.txt: 3 words, 2 distinct\n1. the 2\n2. cat 1"
     * r.format()         ->  the same, defaulting to 5
     * r.toString()       ->  "Report[source=a.txt, distinct=2]"
     * </pre>
     *
     * <p>A record is the right shape here: a report is data that never changes once made.
     *
     * <p>Steps 7 and 10.
     */
    public record Report(String source, Map<String, Long> counts) {

        /** The total number of words, i.e. the sum of all the counts. */
        public int totalWords() {
            throw new UnsupportedOperationException("Report.totalWords");
        }

        /** How many different words there are. */
        public int distinctWords() {
            throw new UnsupportedOperationException("Report.distinctWords");
        }

        /** {@link #format(int)} with the default of 5. */
        public String format() {
            return format(5);
        }

        /**
         * Return the whole report as one string, lines joined by {@code "\n"}.
         *
         * <p>First line: {@code "<source>: <total> words, <distinct> distinct"}
         * <br>Then one line per word: {@code "<position>. <word> <count>"}, numbered from 1.
         *
         * <p>There is NO trailing newline, and a report with no words is just the first
         * line on its own.
         *
         * <p>A {@code StringBuilder} or {@code String.join} both work well here. Watch the
         * numbering: the positions run from 1 while list indices run from 0.
         */
        public String format(int n) {
            throw new UnsupportedOperationException("Report.format");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("Report.toString");
        }
    }

    /**
     * Turn command-line arguments into the text that should be printed.
     *
     * <pre>
     * run(new String[] {})                      ->  "usage: java capstone.WordFreq &lt;path&gt; [count]"
     * run(new String[] {"missing.txt"})         ->  "missing.txt: file not found"
     * run(new String[] {"sample.txt"})          ->  the report, top 5
     * run(new String[] {"sample.txt", "3"})     ->  the report, top 3
     * run(new String[] {"sample.txt", "abc"})   ->  the report, top 5 (bad count -> default)
     * </pre>
     *
     * <p>Returning the text instead of printing it is what makes this testable. The real
     * {@code main} below does the printing.
     *
     * <p>Watch out: {@code loadText} returns {@code ""} for a missing file AND for an empty
     * one, so it cannot tell you which happened. {@code Files.exists(path)} can -- and an
     * empty file still deserves a report.
     *
     * <p>For the count, step 6's {@code parseIntOrDefault} is exactly the tool.
     *
     * <p>Steps 2, 6 and 7.
     */
    public static String run(String[] args) {
        throw new UnsupportedOperationException("run");
    }

    /**
     * The real entry point. It only prints; all the logic is in {@link #run} so that the
     * tests can check it.
     */
    public static void main(String[] args) {
        System.out.println(run(args));
    }
}
