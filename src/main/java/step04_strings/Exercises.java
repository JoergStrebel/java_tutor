package step04_strings;

/**
 * Step 4 drills -- Strings and StringBuilder.
 *
 * <p>Run {@code mvn -q test -Dtest=Step04Test} after each one.
 */
public class Exercises implements Drills {

    /**
     * Return whether the text reads the same forwards and backwards, ignoring case and
     * anything that is not a letter or digit.
     *
     * <pre>
     * isPalindrome("Racecar")                       ->  true
     * isPalindrome("A man, a plan, a canal: Panama") ->  true
     * isPalindrome("hello")                         ->  false
     * isPalindrome("")                              ->  true
     * </pre>
     *
     * Practise: normalising a String before comparing it, then walking it from both ends.
     *
     * <p>To keep only letters and digits, either loop with
     * {@code Character.isLetterOrDigit(c)} or use
     * {@code text.replaceAll("[^A-Za-z0-9]", "")}.
     *
     * <p>Compare with {@code .equals}, never with {@code ==}. See the README.
     */
    @Override
    public boolean isPalindrome(String text) {
        throw new UnsupportedOperationException("isPalindrome");
    }

    /**
     * Return the initials of a full name, each followed by a dot.
     *
     * <pre>
     * initials("Ada Lovelace")                  ->  "A.L."
     * initials("Grace Brewster Murray Hopper")  ->  "G.B.M.H."
     * initials("Plato")                         ->  "P."
     * initials("")                              ->  ""
     * initials("  ada   lovelace  ")            ->  "A.L."
     * </pre>
     *
     * Practise: {@code split}, {@code charAt}, {@code toUpperCase} and building up a result.
     *
     * <p>{@code text.strip().split("\\s+")} splits on runs of whitespace. Careful: splitting
     * the EMPTY string gives you an array containing one empty string, not an empty array --
     * handle that case explicitly.
     */
    @Override
    public String initials(String fullName) {
        throw new UnsupportedOperationException("initials");
    }

    /**
     * Join the words with the separator between them.
     *
     * <pre>
     * joinWords(new String[] {"a", "b", "c"}, "-")   ->  "a-b-c"
     * joinWords(new String[] {"solo"}, "-")          ->  "solo"
     * joinWords(new String[] {}, "-")                ->  ""
     * joinWords(new String[] {"x", "y"}, ", ")       ->  "x, y"
     * </pre>
     *
     * Practise: {@code String.join} -- a static method that already does exactly this.
     *
     * <p>Write the loop version first if you like, and notice how easy it is to get the
     * separator wrong at one end. Then delete it and call {@code String.join}. Knowing
     * which library method already exists is as much a skill as writing the loop.
     */
    @Override
    public String joinWords(String[] words, String separator) {
        throw new UnsupportedOperationException("joinWords");
    }

    /**
     * Capitalise the first letter of every word and lower-case the rest.
     *
     * <pre>
     * titleCase("hello world")  ->  "Hello World"
     * titleCase("hELLO wORLD")  ->  "Hello World"
     * titleCase("java")         ->  "Java"
     * titleCase("")             ->  ""
     * </pre>
     *
     * <p>Words are separated by single spaces, and the result keeps single spaces.
     *
     * Practise: {@code split}, {@code substring}, {@code toUpperCase} / {@code toLowerCase},
     * and joining the pieces back together.
     *
     * <p>{@code word.substring(0, 1)} is the first character as a String;
     * {@code word.substring(1)} is everything after it. The second index of
     * {@code substring} is EXCLUSIVE, exactly like Python's slices.
     */
    @Override
    public String titleCase(String text) {
        throw new UnsupportedOperationException("titleCase");
    }

    /**
     * Hide all but the last {@code visible} characters behind asterisks.
     *
     * <pre>
     * mask("1234567890", 4)  ->  "******7890"
     * mask("abc", 0)         ->  "***"
     * mask("abc", 5)         ->  "abc"       (nothing to hide)
     * mask("", 3)            ->  ""
     * </pre>
     *
     * Practise: {@code StringBuilder}, or {@code "*".repeat(n)} plus {@code substring}.
     *
     * <p>If {@code visible} is greater than or equal to the length, return the text
     * unchanged. Assume {@code visible} is never negative.
     */
    @Override
    public String mask(String text, int visible) {
        throw new UnsupportedOperationException("mask");
    }

    /**
     * Count how often {@code word} appears in {@code text} as a WHOLE word, ignoring case.
     *
     * <pre>
     * countOccurrences("the cat and the dog", "the")  ->  2
     * countOccurrences("The cat THE dog", "the")      ->  2    (case-insensitive)
     * countOccurrences("theatre and theory", "the")   ->  0    (whole words only!)
     * countOccurrences("", "the")                     ->  0
     * </pre>
     *
     * Practise: splitting text into words and comparing with {@code equals}.
     *
     * <p>The obvious {@code text.contains(word)} approach fails the third case -- "theatre"
     * contains "the". Split into words first, then compare each word for equality.
     * {@code equalsIgnoreCase} saves you a {@code toLowerCase} call.
     */
    @Override
    public int countOccurrences(String text, String word) {
        throw new UnsupportedOperationException("countOccurrences");
    }
}
