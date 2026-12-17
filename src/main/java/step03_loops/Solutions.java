package step03_loops;

/** Step 3 reference solutions. */
public class Solutions implements Drills {

    @Override
    public int sum(int[] numbers) {
        // The accumulator shape: declare before, update inside, return after.
        // `total` must be declared outside the loop -- a variable declared inside the
        // braces would cease to exist at the end of each iteration.
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    @Override
    public int countVowels(String text) {
        // Lowercasing once up front is both shorter and cheaper than testing for ten
        // characters on every iteration.
        String lower = text.toLowerCase();
        int count = 0;
        for (int i = 0; i < lower.length(); i++) {
            // indexOf returns -1 when the character is absent, so `>= 0` means "found".
            if ("aeiou".indexOf(lower.charAt(i)) >= 0) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int[] reverse(int[] numbers) {
        // A new array of the right size, filled from the other end. Arrays have a FIXED
        // length -- there is no `append`, so the size has to be known up front.
        // (This is exactly the limitation that List solves, in step 5.)
        int[] result = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            result[i] = numbers[numbers.length - 1 - i];
        }
        return result;
        // Note we never assign into `numbers`, so the caller's array is untouched.
        // Arrays are objects: writing numbers[0] = ... here WOULD be visible to the caller.
    }

    @Override
    public int firstIndexOf(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return i;   // returning is the cleanest early exit
            }
        }
        return -1;          // reached only if the loop never matched
    }

    @Override
    public String[] fizzBuzz(int n) {
        String[] result = new String[n];
        for (int i = 1; i <= n; i++) {
            // The "both" test MUST come first. If `i % 3 == 0` were checked first, 15
            // would match it and never get the chance to be FizzBuzz.
            String value;
            if (i % 15 == 0) {
                value = "FizzBuzz";
            } else if (i % 3 == 0) {
                value = "Fizz";
            } else if (i % 5 == 0) {
                value = "Buzz";
            } else {
                value = String.valueOf(i);
            }
            // The loop counts 1..n but the array is indexed 0..n-1, hence the i - 1.
            result[i - 1] = value;
        }
        return result;
    }

    @Override
    public int[][] multiplicationTable(int n) {
        // new int[n][n] allocates the outer array AND every row, all zero-filled.
        int[][] table = new int[n][n];
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                table[row][col] = (row + 1) * (col + 1);
            }
        }
        return table;
    }
}
