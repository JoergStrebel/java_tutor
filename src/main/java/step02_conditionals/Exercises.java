package step02_conditionals;

/**
 * Step 2 drills -- conditionals and switch expressions.
 *
 * <p>Run {@code mvn -q test -Dtest=Step02Test} after each one.
 */
public class Exercises implements Drills {

    /**
     * Return the largest of the three numbers.
     *
     * <pre>
     * max3(1, 2, 3)     ->  3
     * max3(9, 2, 3)     ->  9
     * max3(5, 5, 5)     ->  5
     * max3(-1, -7, -3)  ->  -1
     * </pre>
     *
     * Practise: comparison and either an if-chain or the conditional operator
     * {@code condition ? whenTrue : whenFalse}.
     *
     * <p>{@code Math.max(a, Math.max(b, c))} also works and is what you would write in real
     * code -- but write the if-chain at least once first, so the shape is in your fingers.
     */
    @Override
    public int max3(int a, int b, int c) {
        throw new UnsupportedOperationException("max3");
    }

    /**
     * Return whether {@code year} is a leap year in the Gregorian calendar.
     *
     * <p>The rule: divisible by 4, EXCEPT centuries, WHICH ARE leap years when divisible
     * by 400.
     *
     * <pre>
     * isLeapYear(2024)  ->  true    (divisible by 4)
     * isLeapYear(2023)  ->  false
     * isLeapYear(1900)  ->  false   (century, not divisible by 400)
     * isLeapYear(2000)  ->  true    (century, divisible by 400)
     * </pre>
     *
     * Practise: {@code &&}, {@code ||} and {@code %}, and returning a boolean expression
     * directly instead of {@code if (x) return true; else return false;}
     */
    @Override
    public boolean isLeapYear(int year) {
        throw new UnsupportedOperationException("isLeapYear");
    }

    /**
     * Return the letter grade for a percentage score.
     *
     * <pre>
     * 90 and above  ->  "A"
     * 80 to 89      ->  "B"
     * 70 to 79      ->  "C"
     * 60 to 69      ->  "D"
     * below 60      ->  "F"
     * </pre>
     *
     * Practise: the {@code if / else if / else} chain.
     *
     * <p>Order matters. Each {@code else if} is only reached when every test above it
     * failed, which is exactly why you can write {@code score >= 80} without also having
     * to write {@code && score < 90}.
     */
    @Override
    public String grade(int score) {
        throw new UnsupportedOperationException("grade");
    }

    /**
     * Classify a three-letter day name (always upper case).
     *
     * <pre>
     * dayType("SAT")  ->  "weekend"
     * dayType("SUN")  ->  "weekend"
     * dayType("MON")  ->  "weekday"
     * dayType("FRI")  ->  "weekday"
     * dayType("XYZ")  ->  "unknown"
     * </pre>
     *
     * Practise: an arrow switch over a String, with several labels sharing one arm.
     *
     * <pre>{@code
     * return switch (day) {
     *     case "SAT", "SUN" -> "weekend";
     *     ...
     * };
     * }</pre>
     *
     * <p>Note there is no {@code break} anywhere. The arrow form does not fall through,
     * which removes the classic bug of the old colon form.
     */
    @Override
    public String dayType(String day) {
        throw new UnsupportedOperationException("dayType");
    }

    /**
     * Return the number of days in a month, 1 = January.
     *
     * <pre>
     * daysInMonth(1, false)   ->  31
     * daysInMonth(4, false)   ->  30
     * daysInMonth(2, false)   ->  28
     * daysInMonth(2, true)    ->  29
     * daysInMonth(13, false)  ->  throws IllegalArgumentException
     * </pre>
     *
     * Practise: a switch expression whose arms mostly return a value directly, but where
     * one arm needs a small block. A block arm uses {@code yield} to produce its value:
     *
     * <pre>{@code
     * case 2 -> {
     *     int days = leapYear ? 29 : 28;
     *     yield days;
     * }
     * }</pre>
     *
     * <p>An arm may also {@code throw} instead of producing a value -- that is how the
     * {@code default} arm should reject an invalid month.
     */
    @Override
    public int daysInMonth(int month, boolean leapYear) {
        throw new UnsupportedOperationException("daysInMonth");
    }

    /**
     * Describe any value, including null.
     *
     * <pre>
     * describe(null)      ->  "nothing"
     * describe(42)        ->  "a positive int: 42"
     * describe(-5)        ->  "a negative int: -5"
     * describe(0)         ->  "zero"
     * describe("hi")      ->  "a String of length 2"
     * describe(2.5)       ->  "a Double: 2.5"
     * describe(true)      ->  "something else"
     * </pre>
     *
     * Practise: pattern matching for switch (Java 21) -- {@code case Type name ->} both
     * tests the type and gives you a correctly typed variable, with no cast.
     *
     * <pre>{@code
     * return switch (value) {
     *     case null -> "nothing";
     *     case Integer i when i > 0 -> "a positive int: " + i;
     *     ...
     * };
     * }</pre>
     *
     * <p>{@code when} adds a guard: the arm matches only if the pattern fits AND the guard
     * is true. Guarded arms must come before the unguarded arm for the same type, since
     * the first matching arm wins.
     *
     * <p>Without an explicit {@code case null}, a switch on an object throws
     * {@code NullPointerException} when handed null.
     */
    @Override
    public String describe(Object value) {
        throw new UnsupportedOperationException("describe");
    }
}
