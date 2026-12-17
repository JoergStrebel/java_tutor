package step03_loops;

import java.util.Arrays;

/**
 * Step 3 examples -- run me with:
 *
 * <pre>
 * java src/main/java/step03_loops/Examples.java
 * </pre>
 */
public class Examples {

    public static void main(String[] args) {

        // --- Arrays: fixed size, known type -----------------------------------------

        int[] scores = {90, 72, 85, 61};              // literal form
        int[] empty = new int[3];                     // 3 slots, all zero
        String[] names = new String[2];               // 2 slots, both null

        System.out.println("scores      = " + Arrays.toString(scores));
        System.out.println("scores.length = " + scores.length);   // a field, not a method!
        System.out.println("new int[3]    = " + Arrays.toString(empty));
        System.out.println("new String[2] = " + Arrays.toString(names));
        System.out.println();

        // Printing an array directly gives you its identity, not its contents. This
        // surprises everyone once. Arrays.toString is what you actually want.
        System.out.println("scores printed directly: " + scores);
        System.out.println("scores via Arrays.toString: " + Arrays.toString(scores));
        System.out.println();

        // Index from 0 to length - 1. One past the end is an exception, not a null.
        System.out.println("scores[0] = " + scores[0]);
        System.out.println("scores[scores.length - 1] = " + scores[scores.length - 1]);
        try {
            System.out.println(scores[4]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("scores[4] -> " + e.getMessage());
        }
        System.out.println();

        // --- The enhanced for loop: when you only need the values --------------------

        int total = 0;
        for (int score : scores) {
            total += score;
        }
        System.out.println("total = " + total);
        System.out.println();

        // --- The classic for loop: when you need the index ---------------------------

        for (int i = 0; i < scores.length; i++) {
            System.out.printf("  scores[%d] = %d%n", i, scores[i]);
        }
        System.out.println();

        // Counting down, and stepping by 2:
        System.out.print("countdown: ");
        for (int i = 5; i > 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("evens:     ");
        for (int i = 0; i < 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println();

        // --- while and do-while -------------------------------------------------------

        // while: the test comes first, so the body may run zero times.
        int n = 27;
        int steps = 0;
        while (n != 1) {                    // the Collatz sequence
            n = (n % 2 == 0) ? n / 2 : 3 * n + 1;
            steps++;
        }
        System.out.println("27 reaches 1 in " + steps + " Collatz steps");

        // do-while: the body runs at least once, then the test decides.
        int countdown = 0;
        do {
            System.out.println("  this line runs even though the test is already false");
            countdown--;
        } while (countdown > 0);
        System.out.println();

        // Something inside a while loop MUST change the condition, or it never ends.
        // If your program hangs, this is almost always why.

        // --- break and continue --------------------------------------------------------

        // continue: skip the rest of THIS iteration.
        System.out.print("odd numbers under 10: ");
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // break: leave the loop entirely.
        int firstOver80 = -1;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] > 80) {
                firstOver80 = i;
                break;
            }
        }
        System.out.println("first score over 80 is at index " + firstOver80);
        System.out.println();

        // --- Nested loops and 2-D arrays ------------------------------------------------

        int size = 4;
        int[][] table = new int[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                table[row][col] = (row + 1) * (col + 1);
            }
        }

        // A 2-D array is an array OF ARRAYS, so deepToString is needed to see inside.
        System.out.println("table = " + Arrays.deepToString(table));
        for (int[] row : table) {
            for (int cell : row) {
                System.out.printf("%4d", cell);
            }
            System.out.println();
        }
        System.out.println();

        // --- Handy Arrays helpers --------------------------------------------------------

        int[] copy = Arrays.copyOf(scores, scores.length);
        Arrays.sort(copy);                      // sorts IN PLACE, hence the copy
        System.out.println("original: " + Arrays.toString(scores));
        System.out.println("sorted:   " + Arrays.toString(copy));

        int[] filled = new int[5];
        Arrays.fill(filled, 7);
        System.out.println("filled:   " + Arrays.toString(filled));

        // Comparing arrays: == compares identities, Arrays.equals compares contents.
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        System.out.println("a == b            : " + (a == b));
        System.out.println("Arrays.equals(a,b): " + Arrays.equals(a, b));
    }
}
