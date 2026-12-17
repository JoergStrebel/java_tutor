package step03_loops;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import jtutor.JavaTutor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests for step 3. Run with: {@code mvn -q test -Dtest=Step03Test} */
class Step03Test {

    static final Drills m = JavaTutor.load(new Exercises(), new Solutions());

    @Test
    @DisplayName("drill 1 - sum")
    void drill1Sum() {
        assertEquals(6, m.sum(new int[] {1, 2, 3}), "1 + 2 + 3");
        assertEquals(0, m.sum(new int[] {}), "the sum of nothing is 0, not an error");
        assertEquals(0, m.sum(new int[] {-1, 1}), "negatives cancel out");
        assertEquals(42, m.sum(new int[] {42}), "a single element");
    }

    @Test
    @DisplayName("drill 2 - countVowels")
    void drill2CountVowels() {
        assertEquals(3, m.countVowels("Hello World"), "e, o, o");
        assertEquals(5, m.countVowels("AEIOU"), "upper case counts too");
        assertEquals(5, m.countVowels("aeiou"), "lower case");
        assertEquals(0, m.countVowels("xyz"), "no vowels");
        assertEquals(0, m.countVowels(""), "empty string");
        assertEquals(0, m.countVowels("rhythm"), "y is not a vowel here");
    }

    @Test
    @DisplayName("drill 3 - reverse")
    void drill3Reverse() {
        assertArrayEquals(new int[] {3, 2, 1}, m.reverse(new int[] {1, 2, 3}), "odd length");
        assertArrayEquals(new int[] {4, 3, 2, 1}, m.reverse(new int[] {1, 2, 3, 4}), "even length");
        assertArrayEquals(new int[] {}, m.reverse(new int[] {}), "empty stays empty");
        assertArrayEquals(new int[] {7}, m.reverse(new int[] {7}), "one element");

        // The input must be left alone: return a NEW array rather than shuffling this one.
        int[] original = {1, 2, 3};
        m.reverse(original);
        assertArrayEquals(new int[] {1, 2, 3}, original,
                "reverse must not modify the array it was given");
    }

    @Test
    @DisplayName("drill 4 - firstIndexOf")
    void drill4FirstIndexOf() {
        assertEquals(1, m.firstIndexOf(new int[] {5, 7, 9}, 7), "7 is at index 1");
        assertEquals(0, m.firstIndexOf(new int[] {7, 7, 7}, 7), "the FIRST match, not the last");
        assertEquals(2, m.firstIndexOf(new int[] {5, 7, 9}, 9), "last element");
        assertEquals(-1, m.firstIndexOf(new int[] {5, 7, 9}, 4), "absent -> -1");
        assertEquals(-1, m.firstIndexOf(new int[] {}, 1), "empty array -> -1");
    }

    @Test
    @DisplayName("drill 5 - fizzBuzz")
    void drill5FizzBuzz() {
        assertArrayEquals(new String[] {"1", "2", "Fizz", "4", "Buzz"}, m.fizzBuzz(5),
                "1 to 5");
        assertArrayEquals(new String[] {}, m.fizzBuzz(0), "n = 0 gives an empty array");
        assertArrayEquals(new String[] {"1"}, m.fizzBuzz(1), "n = 1");

        String[] fifteen = m.fizzBuzz(15);
        assertEquals(15, fifteen.length, "fizzBuzz(15) must have 15 entries");
        assertEquals("FizzBuzz", fifteen[14],
                "15 is divisible by BOTH -- test that case before the other two");
        assertEquals("Fizz", fifteen[2], "3 -> Fizz");
        assertEquals("Buzz", fifteen[4], "5 -> Buzz");
        assertEquals("7", fifteen[6], "7 -> the number as text");
    }

    @Test
    @DisplayName("drill 6 - multiplicationTable")
    void drill6MultiplicationTable() {
        assertArrayEquals(
                new int[][] {{1, 2, 3}, {2, 4, 6}, {3, 6, 9}},
                m.multiplicationTable(3),
                "3x3 table");
        assertArrayEquals(new int[][] {{1}}, m.multiplicationTable(1), "1x1 table");
        assertArrayEquals(new int[][] {}, m.multiplicationTable(0), "0 gives an empty table");

        int[][] five = m.multiplicationTable(5);
        assertEquals(5, five.length, "5 rows");
        assertEquals(5, five[0].length, "5 columns");
        assertEquals(25, five[4][4], "bottom right is 5 * 5");
    }
}
