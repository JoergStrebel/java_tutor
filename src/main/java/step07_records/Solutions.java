package step07_records;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/** Step 7 reference solutions. */
public class Solutions implements Drills {

    @Override
    public String describePoint(int x, int y) {
        // We do not build this string -- the record's generated toString does.
        return new Point(x, y).toString();
    }

    @Override
    public double distance(int x1, int y1, int x2, int y2) {
        return new Point(x1, y1).distanceTo(new Point(x2, y2));
    }

    @Override
    public int countDistinctPoints(int[][] coordinates) {
        Set<Point> seen = new HashSet<>();
        for (int[] pair : coordinates) {
            seen.add(new Point(pair[0], pair[1]));
        }
        // This returns the right answer only because Point is a record: its generated
        // equals/hashCode compare contents, so two separate Point(1, 2) objects are one
        // element. Swap `record` for `class` with no equals and this returns 3.
        return seen.size();
    }

    @Override
    public String formatMoney(String currency, long cents) {
        // The validation lives in Money's compact constructor, not here -- so EVERY way of
        // making a Money is checked, not just this one path.
        return new Money(currency, cents).formatted();
    }

    @Override
    public int countUp(int times) {
        // A fresh Counter on every call. Because `value` is an instance field, each Counter
        // starts at 0 and this method has no memory between calls.
        Counter counter = new Counter();
        for (int i = 0; i < times; i++) {
            counter.increment();
        }
        return counter.value();
    }

    @Override
    public String weekdayReport(String day) {
        // valueOf throws IllegalArgumentException for an unknown name, which is exactly the
        // behaviour the drill asks for -- so there is nothing to write for the error case.
        Weekday weekday = Weekday.valueOf(day);
        return day + " is a " + (weekday.isWeekend() ? "weekend" : "working") + " day";
    }

    // =========================================================================
    //  The types
    // =========================================================================

    /**
     * An immutable pair of coordinates.
     *
     * <p>This one line generates: a constructor, the accessors x() and y(), toString,
     * equals and hashCode. Written out by hand it is roughly forty lines, and the
     * hand-written equals/hashCode pair is where the bugs traditionally live.
     */
    record Point(int x, int y) {

        /** Records may have methods like any other type. */
        double distanceTo(Point other) {
            // Inside the record, the components are readable directly as x and y.
            // Math.hypot is sqrt(a*a + b*b), computed without intermediate overflow.
            return Math.hypot(x - other.x, y - other.y);
        }
    }

    /** An amount of money, stored as whole cents to avoid double's rounding errors. */
    record Money(String currency, long cents) {

        /**
         * A COMPACT CONSTRUCTOR: no parameter list, no explicit field assignment.
         * It runs before the fields are set, so an invalid Money never exists.
         */
        Money {
            if (currency == null || currency.isBlank()) {
                throw new IllegalArgumentException("currency must not be blank");
            }
            if (cents < 0) {
                throw new IllegalArgumentException("negative amount: " + cents);
            }
        }

        String formatted() {
            // %02d pads to two digits, so 5 cents prints as "05" and the result is "0.05".
            // Locale.ROOT for the same reason as in step 1.
            return String.format(Locale.ROOT, "%s %d.%02d", currency, cents / 100, cents % 100);
        }
    }

    /**
     * Mutable state, which is what a plain class is for.
     *
     * <p>`static` here only means "does not need an enclosing Solutions instance" -- it is
     * about nesting, not about sharing. The FIELD is not static, which is the part that
     * matters: every Counter has its own.
     */
    static class Counter {

        private int value;          // private: the outside world goes through the methods

        void increment() {
            value++;
        }

        int value() {
            return value;
        }
    }

    /** A fixed set of values, each carrying a piece of data. */
    enum Weekday {
        // Each constant calls the constructor below.
        MON(false), TUE(false), WED(false), THU(false), FRI(false), SAT(true), SUN(true);

        private final boolean weekend;

        // Enum constructors are implicitly private -- you cannot make new Weekdays.
        Weekday(boolean weekend) {
            this.weekend = weekend;
        }

        boolean isWeekend() {
            return weekend;
        }
    }
}
