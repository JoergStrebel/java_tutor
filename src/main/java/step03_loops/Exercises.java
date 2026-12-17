package step03_loops;

/**
 * Step 3 drills -- loops and arrays.
 *
 * <p>Run {@code mvn -q test -Dtest=Step03Test} after each one.
 */
public class Exercises implements Drills {

    /**
     * Return the sum of all the numbers.
     *
     * <pre>
     * sum(new int[] {1, 2, 3})  ->  6
     * sum(new int[] {})         ->  0
     * sum(new int[] {-1, 1})    ->  0
     * </pre>
     *
     * Practise: the accumulator -- a variable declared BEFORE the loop, updated inside it,
     * returned after it. This is the single most reused loop shape there is.
     *
     * <p>Use the enhanced for loop, which reads "for each number in numbers":
     * {@code for (int n : numbers) { ... }}
     */
    @Override
    public int sum(int[] numbers) {
        throw new UnsupportedOperationException("sum");
    }

    /**
     * Count the vowels (a, e, i, o, u) in the text, ignoring case.
     *
     * <pre>
     * countVowels("Hello World")  ->  3
     * countVowels("AEIOU")        ->  5
     * countVowels("xyz")          ->  0
     * countVowels("")             ->  0
     * </pre>
     *
     * Practise: looping over the characters of a String.
     *
     * <p>A String is not an array, so {@code for (char c : text)} does not compile. Either
     * index it with {@code text.charAt(i)} in a classic for loop, or turn it into an array
     * first with {@code text.toCharArray()}.
     *
     * <p>{@code "aeiou".indexOf(c) >= 0} is a compact way to ask "is this one of these
     * five characters?" -- and lowercasing the text once at the start is cheaper than
     * testing ten characters each time round.
     */
    @Override
    public int countVowels(String text) {
        throw new UnsupportedOperationException("countVowels");
    }

    /**
     * Return a NEW array with the numbers in the opposite order.
     *
     * <pre>
     * reverse(new int[] {1, 2, 3})  ->  {3, 2, 1}
     * reverse(new int[] {})         ->  {}
     * </pre>
     *
     * <p>The input array must be left untouched -- the test checks this.
     *
     * Practise: creating an array with {@code new int[length]}, and indexing it from both
     * ends at once. Element {@code i} of the result comes from element
     * {@code numbers.length - 1 - i} of the input.
     */
    @Override
    public int[] reverse(int[] numbers) {
        throw new UnsupportedOperationException("reverse");
    }

    /**
     * Return the index of the first occurrence of {@code target}, or -1 if it is absent.
     *
     * <pre>
     * firstIndexOf(new int[] {5, 7, 9}, 7)  ->  1
     * firstIndexOf(new int[] {7, 7, 7}, 7)  ->  0    (the FIRST one)
     * firstIndexOf(new int[] {5, 7, 9}, 4)  ->  -1
     * firstIndexOf(new int[] {}, 1)         ->  -1
     * </pre>
     *
     * Practise: a classic indexed for loop -- you need {@code i} itself, not just the
     * value, so the enhanced for loop cannot help here.
     *
     * <p>Returning as soon as you find it is the idiomatic way to stop early. {@code break}
     * is the alternative when you still have work to do after the loop.
     *
     * <p>-1 as "not found" is the convention across the whole Java library:
     * {@code String.indexOf} and {@code List.indexOf} both do it.
     */
    @Override
    public int firstIndexOf(int[] numbers, int target) {
        throw new UnsupportedOperationException("firstIndexOf");
    }

    /**
     * Return the FizzBuzz sequence from 1 to n, as an array of Strings.
     *
     * <p>Multiples of 3 become {@code "Fizz"}, multiples of 5 become {@code "Buzz"},
     * multiples of both become {@code "FizzBuzz"}, everything else is the number itself
     * as text.
     *
     * <pre>
     * fizzBuzz(5)   ->  {"1", "2", "Fizz", "4", "Buzz"}
     * fizzBuzz(15)  ->  {..., "FizzBuzz"}   (15 lands on both)
     * fizzBuzz(0)   ->  {}
     * </pre>
     *
     * Practise: a counted loop that fills an array, plus getting the order of the tests
     * right -- the "both" case has to be checked FIRST, or it can never be reached.
     *
     * <p>Careful with the two index systems: the array runs 0..n-1 while the numbers run
     * 1..n, so {@code result[i] = ...} holds the answer for {@code i + 1}.
     */
    @Override
    public String[] fizzBuzz(int n) {
        throw new UnsupportedOperationException("fizzBuzz");
    }

    /**
     * Return an n-by-n multiplication table.
     *
     * <p>Row {@code i}, column {@code j} holds {@code (i + 1) * (j + 1)}.
     *
     * <pre>
     * multiplicationTable(3)  ->  {{1, 2, 3},
     *                              {2, 4, 6},
     *                              {3, 6, 9}}
     * multiplicationTable(0)  ->  {}
     * </pre>
     *
     * Practise: nested loops and a 2-D array.
     *
     * <p>{@code new int[n][n]} makes the whole rectangle in one go. A 2-D array in Java is
     * really an array of arrays, so {@code table[i]} is itself an {@code int[]} and
     * {@code table[i].length} is the width of row {@code i}.
     */
    @Override
    public int[][] multiplicationTable(int n) {
        throw new UnsupportedOperationException("multiplicationTable");
    }
}
