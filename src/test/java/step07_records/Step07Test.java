package step07_records;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import jtutor.JavaTutor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests for step 7. Run with: {@code mvn -q test -Dtest=Step07Test} */
class Step07Test {

    static final Drills m = JavaTutor.load(new Exercises(), new Solutions());

    @Test
    @DisplayName("drill 1 - describePoint")
    void drill1DescribePoint() {
        assertEquals("Point[x=3, y=4]", m.describePoint(3, 4),
                "this is the toString a record generates -- name it Point and let it write this");
        assertEquals("Point[x=0, y=0]", m.describePoint(0, 0), "origin");
        assertEquals("Point[x=-1, y=2]", m.describePoint(-1, 2), "negatives");
    }

    @Test
    @DisplayName("drill 2 - distance")
    void drill2Distance() {
        assertEquals(5.0, m.distance(0, 0, 3, 4), 1e-9, "the 3-4-5 triangle");
        assertEquals(0.0, m.distance(0, 0, 0, 0), 1e-9, "a point is zero from itself");
        assertEquals(5.0, m.distance(1, 1, 4, 5), 1e-9, "the same triangle, moved");
        assertEquals(5.0, m.distance(3, 4, 0, 0), 1e-9, "distance is symmetric");
        assertEquals(Math.sqrt(2), m.distance(0, 0, 1, 1), 1e-9, "the diagonal of a unit square");
    }

    @Test
    @DisplayName("drill 3 - countDistinctPoints")
    void drill3CountDistinctPoints() {
        assertEquals(2, m.countDistinctPoints(new int[][] {{1, 2}, {1, 2}, {3, 4}}),
                "two Point(1,2) objects must count as ONE -- that needs value equality");
        assertEquals(1, m.countDistinctPoints(new int[][] {{0, 0}}), "a single point");
        assertEquals(0, m.countDistinctPoints(new int[][] {}), "no points");
        assertEquals(3, m.countDistinctPoints(new int[][] {{1, 2}, {2, 1}, {1, 3}}),
                "(1,2) and (2,1) are different points");
        assertEquals(1, m.countDistinctPoints(new int[][] {{5, 5}, {5, 5}, {5, 5}}),
                "all identical");
    }

    @Test
    @DisplayName("drill 4 - formatMoney")
    void drill4FormatMoney() {
        assertEquals("EUR 12.50", m.formatMoney("EUR", 1250), "1250 cents is 12.50");
        assertEquals("EUR 0.05", m.formatMoney("EUR", 5), "5 cents must pad to 0.05, not 0.5");
        assertEquals("USD 0.00", m.formatMoney("USD", 0), "zero");
        assertEquals("EUR 100.00", m.formatMoney("EUR", 10000), "a round amount");
        assertEquals("EUR 9.99", m.formatMoney("EUR", 999), "a dot, not a comma -- Locale.ROOT");

        assertThrows(IllegalArgumentException.class, () -> m.formatMoney("EUR", -1),
                "a negative amount must be rejected in the compact constructor");
        assertThrows(IllegalArgumentException.class, () -> m.formatMoney("", 100),
                "a blank currency must be rejected");
        assertThrows(IllegalArgumentException.class, () -> m.formatMoney(null, 100),
                "a null currency must be rejected");
    }

    @Test
    @DisplayName("drill 5 - countUp")
    void drill5CountUp() {
        assertEquals(3, m.countUp(3), "three increments");
        assertEquals(0, m.countUp(0), "no increments");

        // Called twice on purpose: if the counter's field is `static`, this second call
        // carries on from the first and returns 8 instead of 5.
        assertEquals(5, m.countUp(5),
                "each call must start from 0 -- if this says 8, your field is static");
        assertEquals(5, m.countUp(5), "and again");
    }

    @Test
    @DisplayName("drill 6 - weekdayReport")
    void drill6WeekdayReport() {
        assertEquals("MON is a working day", m.weekdayReport("MON"), "Monday");
        assertEquals("FRI is a working day", m.weekdayReport("FRI"), "Friday");
        assertEquals("SAT is a weekend day", m.weekdayReport("SAT"), "Saturday");
        assertEquals("SUN is a weekend day", m.weekdayReport("SUN"), "Sunday");

        assertThrows(IllegalArgumentException.class, () -> m.weekdayReport("XYZ"),
                "Weekday.valueOf throws this for you -- no code needed");
        assertThrows(IllegalArgumentException.class, () -> m.weekdayReport("mon"),
                "valueOf is case-sensitive");
    }
}
