package step07_records;

/**
 * Step 7 drills -- classes, records and enums.
 *
 * <p>This step is different from the others: as well as filling in the six methods, you
 * declare the TYPES they use. Put them at the bottom of this class, where the marker is.
 *
 * <p>Run {@code mvn -q test -Dtest=Step07Test} after each one.
 */
public class Exercises implements Drills {

    /**
     * Return the text form of a point, using the one a {@code record} generates for free.
     *
     * <pre>
     * describePoint(3, 4)   ->  "Point[x=3, y=4]"
     * describePoint(0, 0)   ->  "Point[x=0, y=0]"
     * describePoint(-1, 2)  ->  "Point[x=-1, y=2]"
     * </pre>
     *
     * Practise: declaring a {@code record} and letting it write {@code toString} for you.
     *
     * <p>Declare {@code record Point(int x, int y) { }} at the bottom of this class, then
     * return {@code new Point(x, y).toString()}. That exact format --
     * {@code Name[field=value, field=value]} -- is what the compiler generates. You are not
     * formatting the string yourself; you are checking that the record did.
     *
     * <p>One line gives you a constructor, accessors {@code x()} and {@code y()},
     * {@code toString}, {@code equals} and {@code hashCode}. The same class written out by
     * hand is about forty lines, and the hand-written {@code equals} is usually wrong.
     */
    @Override
    public String describePoint(int x, int y) {
        throw new UnsupportedOperationException("describePoint");
    }

    /**
     * Return the straight-line distance between two points.
     *
     * <pre>
     * distance(0, 0, 3, 4)  ->  5.0
     * distance(0, 0, 0, 0)  ->  0.0
     * distance(1, 1, 4, 5)  ->  5.0
     * </pre>
     *
     * Practise: giving a record a method of its own.
     *
     * <p>Records are not limited to data. Add a method to {@code Point}:
     *
     * <pre>{@code
     * record Point(int x, int y) {
     *     double distanceTo(Point other) {
     *         return Math.hypot(x - other.x, y - other.y);
     *     }
     * }
     * }</pre>
     *
     * <p>Inside the record you can use the component names directly as {@code x} and
     * {@code y}. {@code Math.hypot(a, b)} computes the square root of a squared plus b
     * squared, without overflowing on the way.
     */
    @Override
    public double distance(int x1, int y1, int x2, int y2) {
        throw new UnsupportedOperationException("distance");
    }

    /**
     * Count how many DISTINCT points appear in the list of coordinate pairs.
     *
     * <pre>
     * countDistinctPoints(new int[][] {{1,2}, {1,2}, {3,4}})  ->  2
     * countDistinctPoints(new int[][] {{0,0}})                ->  1
     * countDistinctPoints(new int[][] {})                     ->  0
     * </pre>
     *
     * Practise: proving to yourself that records have VALUE semantics.
     *
     * <p>Build a {@code Point} from each pair, put them all in a {@code HashSet}, and
     * return its size. This works only because the record's generated {@code equals} and
     * {@code hashCode} compare the CONTENTS -- two separately created {@code Point(1, 2)}
     * objects are equal and collapse into one set element.
     *
     * <p>Try the same thing with a plain {@code class} that has no {@code equals} and the
     * answer comes back 3, because the default comparison is identity. That is the whole
     * argument for records in one experiment.
     */
    @Override
    public int countDistinctPoints(int[][] coordinates) {
        throw new UnsupportedOperationException("countDistinctPoints");
    }

    /**
     * Format an amount of money held as a whole number of cents.
     *
     * <pre>
     * formatMoney("EUR", 1250)  ->  "EUR 12.50"
     * formatMoney("EUR", 5)     ->  "EUR 0.05"
     * formatMoney("USD", 0)     ->  "USD 0.00"
     * formatMoney("EUR", -1)    ->  throws IllegalArgumentException
     * formatMoney("", 100)      ->  throws IllegalArgumentException
     * </pre>
     *
     * Practise: a COMPACT CONSTRUCTOR, which is where a record validates itself.
     *
     * <pre>{@code
     * record Money(String currency, long cents) {
     *     Money {                                     // no parameter list, no body braces
     *         if (cents < 0) {
     *             throw new IllegalArgumentException("negative amount: " + cents);
     *         }
     *         ...
     *     }
     * }
     * }</pre>
     *
     * <p>The compact constructor runs BEFORE the fields are assigned, so an object that
     * would be invalid never comes into existence. Because a record is immutable, checking
     * once at construction is enough -- nothing can make it invalid later.
     *
     * <p>Reject a currency that is null or blank as well. {@code String.isBlank()} is true
     * for {@code ""} and for whitespace alone.
     *
     * <p>Watch the formatting: cents must always be two digits, so 5 cents is
     * {@code "0.05"}, not {@code "0.5"}. {@code "%02d"} pads with a leading zero. And use
     * {@link java.util.Locale#ROOT}, exactly as in step 1.
     */
    @Override
    public String formatMoney(String currency, long cents) {
        throw new UnsupportedOperationException("formatMoney");
    }

    /**
     * Create a counter, increment it {@code times} times, and return its final value.
     *
     * <pre>
     * countUp(3)  ->  3
     * countUp(0)  ->  0
     * countUp(5)  ->  5
     * </pre>
     *
     * Practise: a plain {@code class} with MUTABLE state -- the opposite of a record.
     *
     * <pre>{@code
     * static class Counter {
     *     private int value;              // private: nobody outside can poke at it
     *     void increment() { value++; }
     *     int value() { return value; }
     * }
     * }</pre>
     *
     * <p>Records are the right answer when a type is just data that never changes. When
     * something genuinely has changing state -- a counter, a connection, a game board -- a
     * class with private fields is what you want.
     *
     * <p><b>Make sure {@code value} is an instance field, not {@code static}.</b> A static
     * field is shared by every Counter that will ever exist, so the second call to
     * {@code countUp} would carry on from where the first one stopped. The test calls this
     * method twice specifically to catch that.
     */
    @Override
    public int countUp(int times) {
        throw new UnsupportedOperationException("countUp");
    }

    /**
     * Report whether a day is a working day or a weekend day.
     *
     * <pre>
     * weekdayReport("MON")  ->  "MON is a working day"
     * weekdayReport("SAT")  ->  "SAT is a weekend day"
     * weekdayReport("SUN")  ->  "SUN is a weekend day"
     * weekdayReport("XYZ")  ->  throws IllegalArgumentException
     * </pre>
     *
     * Practise: an {@code enum} that carries data and behaviour, not just a name.
     *
     * <pre>{@code
     * enum Weekday {
     *     MON(false), TUE(false), WED(false), THU(false),
     *     FRI(false), SAT(true), SUN(true);
     *
     *     private final boolean weekend;
     *
     *     Weekday(boolean weekend) { this.weekend = weekend; }
     *
     *     boolean isWeekend() { return weekend; }
     * }
     * }</pre>
     *
     * <p>{@code Weekday.valueOf("SAT")} looks a constant up by name and throws
     * {@code IllegalArgumentException} for anything that is not one -- so the error case
     * above needs no code from you at all.
     *
     * <p>An enum is the right type whenever the set of values is fixed and known. It gives
     * you a compile-time guarantee no {@code String} ever can: you cannot misspell
     * {@code Weekday.SAT}, but you can absolutely misspell {@code "SAT"}.
     */
    @Override
    public String weekdayReport(String day) {
        throw new UnsupportedOperationException("weekdayReport");
    }

    // =========================================================================
    //  Declare your types below. Nested types are implicitly static, so
    //  `record Point(...)` and `enum Weekday { ... }` work exactly as written
    //  in the drill comments above. A nested plain class needs `static`.
    // =========================================================================

}
