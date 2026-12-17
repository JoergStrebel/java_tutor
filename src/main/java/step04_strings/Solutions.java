package step04_strings;

/** Step 4 reference solutions. */
public class Solutions implements Drills {

    @Override
    public boolean isPalindrome(String text) {
        // Normalise first, compare second. Doing both at once is where the bugs live.
        // The regex [^A-Za-z0-9] means "any character that is NOT a letter or digit".
        String clean = text.toLowerCase().replaceAll("[^a-z0-9]", "");

        // Walk from both ends towards the middle. They meet after length/2 comparisons,
        // which is half the work of building a reversed copy and comparing.
        int left = 0;
        int right = clean.length() - 1;
        while (left < right) {
            if (clean.charAt(left) != clean.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;

        // The one-liner alternative:
        //     return clean.equals(new StringBuilder(clean).reverse().toString());
        // Shorter, allocates a second string, and uses .equals -- never ==.
    }

    @Override
    public String initials(String fullName) {
        String trimmed = fullName.strip();

        // "".split(...) returns { "" } -- an array of ONE empty string, not an empty array.
        // Without this guard we would produce "." for the empty input.
        if (trimmed.isEmpty()) {
            return "";
        }

        // \\s+ means "one or more whitespace characters", so runs of spaces collapse.
        // In Java source, \s must be written \\s: the first backslash escapes the second
        // for the compiler, and the regex engine then sees \s.
        String[] words = trimmed.split("\\s+");

        // StringBuilder is the right tool for building a string in a loop. Using += here
        // would allocate a brand new String on every iteration, because Strings are
        // immutable and cannot be extended in place.
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(word.charAt(0));
            result.append('.');
        }
        return result.toString().toUpperCase();
    }

    @Override
    public String joinWords(String[] words, String separator) {
        // String.join handles the "no separator after the last element" problem, the empty
        // array, and the single-element array, all correctly. Note the argument order:
        // separator FIRST.
        return String.join(separator, words);
    }

    @Override
    public String titleCase(String text) {
        if (text.isEmpty()) {
            return "";
        }
        String[] words = text.split(" ");
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (!word.isEmpty()) {
                // substring(0, 1) -> first character; the second index is EXCLUSIVE.
                // substring(1)    -> everything from index 1 to the end.
                result.append(word.substring(0, 1).toUpperCase());
                result.append(word.substring(1).toLowerCase());
            }
            // Separator between words, but not after the last one.
            if (i < words.length - 1) {
                result.append(' ');
            }
        }
        return result.toString();
    }

    @Override
    public String mask(String text, int visible) {
        // Nothing to hide: return the original. Strings are immutable, so handing back the
        // same object is perfectly safe -- nobody can change it behind your back.
        if (visible >= text.length()) {
            return text;
        }
        int hidden = text.length() - visible;
        // "*".repeat(n) (Java 11+) is clearer than a loop appending one star at a time.
        return "*".repeat(hidden) + text.substring(hidden);
    }

    @Override
    public int countOccurrences(String text, String word) {
        String trimmed = text.strip();
        if (trimmed.isEmpty()) {
            return 0;
        }
        int count = 0;
        for (String candidate : trimmed.split("\\s+")) {
            // equalsIgnoreCase compares CONTENTS, ignoring case. Using == here would
            // compare object identities and return 0 nearly every time -- and it would
            // compile without a single warning, which is what makes it dangerous.
            if (candidate.equalsIgnoreCase(word)) {
                count++;
            }
        }
        return count;
    }
}
