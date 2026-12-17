package step07_records;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Step 7 examples -- run me with:
 *
 * <pre>
 * java src/main/java/step07_records/Examples.java
 * </pre>
 */
public class Examples {

    public static void main(String[] args) {

        // --- A record: data that never changes ---------------------------------------

        Point p = new Point(3, 4);
        System.out.println("toString()  : " + p);            // generated
        System.out.println("p.x()       : " + p.x());        // accessor, no "get" prefix
        System.out.println("distanceTo  : " + p.distanceTo(new Point(0, 0)));
        System.out.println();

        // Value semantics: two separately created records with the same contents are equal.
        Point a = new Point(1, 2);
        Point b = new Point(1, 2);
        System.out.println("a == b       : " + (a == b) + "   <- different objects");
        System.out.println("a.equals(b)  : " + a.equals(b) + "    <- same VALUE");
        System.out.println("same hashCode: " + (a.hashCode() == b.hashCode()));
        System.out.println();

        // Which is what makes them work correctly in sets and as map keys:
        Set<Point> points = new HashSet<>(List.of(new Point(1, 2), new Point(1, 2), new Point(3, 4)));
        System.out.println("HashSet of 3 points, 2 identical -> size " + points.size());

        // The same experiment with a class that has no equals:
        Set<PlainPoint> plain = new HashSet<>(
                List.of(new PlainPoint(1, 2), new PlainPoint(1, 2), new PlainPoint(3, 4)));
        System.out.println("...same thing with a plain class -> size " + plain.size()
                + "   <- identity, not value");
        System.out.println("new PlainPoint(1,2) : " + new PlainPoint(1, 2)
                + "   <- and no useful toString either");
        System.out.println();

        // Records are immutable: there is no setX(). To "change" one, build a new one.
        Point moved = new Point(p.x() + 1, p.y());
        System.out.println("original: " + p + "   moved: " + moved);
        System.out.println();

        // --- Validation in a compact constructor ---------------------------------------

        System.out.println("Money(EUR, 1250) : " + new Money("EUR", 1250).formatted());
        System.out.println("Money(EUR, 5)    : " + new Money("EUR", 5).formatted());
        try {
            new Money("EUR", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("Money(EUR, -1)   -> " + e.getMessage());
        }
        try {
            new Money(" ", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Money(\" \", 100)  -> " + e.getMessage());
        }
        System.out.println("An invalid Money can never exist -- checked before the fields are set.");
        System.out.println();

        // --- A class: state that DOES change --------------------------------------------

        Counter c1 = new Counter();
        Counter c2 = new Counter();
        c1.increment();
        c1.increment();
        c2.increment();
        System.out.println("c1 = " + c1.value() + ", c2 = " + c2.value()
                + "   <- separate instance fields, separate counts");
        System.out.println();

        // --- An enum: a fixed set of values ------------------------------------------------

        for (Weekday day : Weekday.values()) {
            System.out.printf("  %-4s weekend=%-5s ordinal=%d%n",
                    day, day.isWeekend(), day.ordinal());
        }
        System.out.println();

        System.out.println("valueOf(\"SAT\") : " + Weekday.valueOf("SAT"));
        try {
            Weekday.valueOf("XYZ");
        } catch (IllegalArgumentException e) {
            System.out.println("valueOf(\"XYZ\") -> IllegalArgumentException");
        }

        // Enums are the one place where == is not only safe but preferred: there is exactly
        // one SAT object in the whole JVM.
        Weekday today = Weekday.SAT;
        System.out.println("today == Weekday.SAT : " + (today == Weekday.SAT));

        // A switch over an enum needs no default when every constant is covered.
        String plan = switch (today) {
            case SAT, SUN -> "rest";
            case MON, TUE, WED, THU, FRI -> "work";
        };
        System.out.println("plan: " + plan);
        System.out.println();
        System.out.println("Note: no `default` above. The compiler checked that every");
        System.out.println("constant is handled -- add a Weekday and this stops compiling,");
        System.out.println("which is exactly when you want to be told.");
    }

    // ---------------------------------------------------------------------------------

    record Point(int x, int y) {
        double distanceTo(Point other) {
            return Math.hypot(x - other.x, y - other.y);
        }
    }

    /** The same idea without `record`, to show what you are being given for free. */
    static class PlainPoint {
        private final int x;
        private final int y;

        PlainPoint(int x, int y) {
            this.x = x;
            this.y = y;
        }
        // no equals, no hashCode, no toString -- so it compares by identity
        // and prints as step07_records.Examples$PlainPoint@1b6d3586
    }

    record Money(String currency, long cents) {
        Money {
            if (currency == null || currency.isBlank()) {
                throw new IllegalArgumentException("currency must not be blank");
            }
            if (cents < 0) {
                throw new IllegalArgumentException("negative amount: " + cents);
            }
        }

        String formatted() {
            return String.format(Locale.ROOT, "%s %d.%02d", currency, cents / 100, cents % 100);
        }
    }

    static class Counter {
        private int value;

        void increment() {
            value++;
        }

        int value() {
            return value;
        }
    }

    enum Weekday {
        MON(false), TUE(false), WED(false), THU(false), FRI(false), SAT(true), SUN(true);

        private final boolean weekend;

        Weekday(boolean weekend) {
            this.weekend = weekend;
        }

        boolean isWeekend() {
            return weekend;
        }
    }
}
