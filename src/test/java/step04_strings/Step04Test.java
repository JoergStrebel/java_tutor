package step04_strings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jtutor.JavaTutor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests for step 4. Run with: {@code mvn -q test -Dtest=Step04Test} */
class Step04Test {

    static final Drills m = JavaTutor.load(new Exercises(), new Solutions());

    @Test
    @DisplayName("drill 1 - isPalindrome")
    void drill1IsPalindrome() {
        assertTrue(m.isPalindrome("Racecar"), "case must be ignored");
        assertTrue(m.isPalindrome("A man, a plan, a canal: Panama"),
                "punctuation and spaces must be ignored");
        assertTrue(m.isPalindrome("12321"), "digits count");
        assertTrue(m.isPalindrome(""), "the empty string is a palindrome");
        assertTrue(m.isPalindrome("x"), "a single character is a palindrome");
        assertFalse(m.isPalindrome("hello"), "hello is not");
        assertFalse(m.isPalindrome("ab"), "two different characters are not");
    }

    @Test
    @DisplayName("drill 2 - initials")
    void drill2Initials() {
        assertEquals("A.L.", m.initials("Ada Lovelace"), "two names");
        assertEquals("G.B.M.H.", m.initials("Grace Brewster Murray Hopper"), "four names");
        assertEquals("P.", m.initials("Plato"), "one name");
        assertEquals("", m.initials(""), "empty in, empty out -- mind the split(\"\") trap");
        assertEquals("A.L.", m.initials("  ada   lovelace  "),
                "extra whitespace collapses, and the result is upper case");
    }

    @Test
    @DisplayName("drill 3 - joinWords")
    void drill3JoinWords() {
        assertEquals("a-b-c", m.joinWords(new String[] {"a", "b", "c"}, "-"), "three words");
        assertEquals("solo", m.joinWords(new String[] {"solo"}, "-"), "no trailing separator");
        assertEquals("", m.joinWords(new String[] {}, "-"), "nothing to join");
        assertEquals("x, y", m.joinWords(new String[] {"x", "y"}, ", "),
                "the separator can be more than one character");
    }

    @Test
    @DisplayName("drill 4 - titleCase")
    void drill4TitleCase() {
        assertEquals("Hello World", m.titleCase("hello world"), "two words");
        assertEquals("Hello World", m.titleCase("hELLO wORLD"), "the rest is lower-cased");
        assertEquals("Java", m.titleCase("java"), "one word");
        assertEquals("", m.titleCase(""), "empty in, empty out");
        assertEquals("A B C", m.titleCase("a b c"), "single letters");
    }

    @Test
    @DisplayName("drill 5 - mask")
    void drill5Mask() {
        assertEquals("******7890", m.mask("1234567890", 4), "last 4 stay visible");
        assertEquals("***", m.mask("abc", 0), "nothing visible");
        assertEquals("abc", m.mask("abc", 5), "visible longer than the text: unchanged");
        assertEquals("abc", m.mask("abc", 3), "visible equal to the length: unchanged");
        assertEquals("", m.mask("", 3), "empty stays empty");
        assertEquals("*bc", m.mask("abc", 2), "one hidden character");
    }

    @Test
    @DisplayName("drill 6 - countOccurrences")
    void drill6CountOccurrences() {
        assertEquals(2, m.countOccurrences("the cat and the dog", "the"), "two matches");
        assertEquals(2, m.countOccurrences("The cat THE dog", "the"), "case-insensitive");
        assertEquals(0, m.countOccurrences("theatre and theory", "the"),
                "WHOLE words only -- contains() would wrongly find 2 here");
        assertEquals(0, m.countOccurrences("", "the"), "empty text");
        assertEquals(1, m.countOccurrences("the", "the"), "the whole text is the word");
        assertEquals(3, m.countOccurrences("a a  a", "a"), "runs of spaces do not create words");
    }
}
