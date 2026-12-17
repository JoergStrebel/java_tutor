package step02_conditionals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jtutor.JavaTutor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests for step 2. Run with: {@code mvn -q test -Dtest=Step02Test} */
class Step02Test {

    static final Drills m = JavaTutor.load(new Exercises(), new Solutions());

    @Test
    @DisplayName("drill 1 - max3")
    void drill1Max3() {
        assertEquals(3, m.max3(1, 2, 3), "largest is last");
        assertEquals(9, m.max3(9, 2, 3), "largest is first");
        assertEquals(8, m.max3(1, 8, 3), "largest is in the middle");
        assertEquals(5, m.max3(5, 5, 5), "all equal");
        assertEquals(-1, m.max3(-1, -7, -3), "all negative: -1 is the largest");
    }

    @Test
    @DisplayName("drill 2 - isLeapYear")
    void drill2IsLeapYear() {
        assertTrue(m.isLeapYear(2024), "2024 is divisible by 4");
        assertFalse(m.isLeapYear(2023), "2023 is not divisible by 4");
        assertFalse(m.isLeapYear(1900), "1900 is a century but not divisible by 400");
        assertTrue(m.isLeapYear(2000), "2000 is a century AND divisible by 400");
        assertTrue(m.isLeapYear(1600), "1600 likewise");
        assertFalse(m.isLeapYear(2100), "2100 is the next century that is not a leap year");
    }

    @Test
    @DisplayName("drill 3 - grade")
    void drill3Grade() {
        assertEquals("A", m.grade(100), "100 -> A");
        assertEquals("A", m.grade(90), "90 is the boundary of A");
        assertEquals("B", m.grade(89), "89 -> B");
        assertEquals("C", m.grade(70), "70 is the boundary of C");
        assertEquals("D", m.grade(65), "65 -> D");
        assertEquals("F", m.grade(59), "59 -> F");
        assertEquals("F", m.grade(0), "0 -> F");
    }

    @Test
    @DisplayName("drill 4 - dayType")
    void drill4DayType() {
        assertEquals("weekend", m.dayType("SAT"), "SAT is the weekend");
        assertEquals("weekend", m.dayType("SUN"), "SUN is the weekend");
        assertEquals("weekday", m.dayType("MON"), "MON is a weekday");
        assertEquals("weekday", m.dayType("FRI"), "FRI is a weekday");
        assertEquals("weekday", m.dayType("WED"), "WED is a weekday");
        assertEquals("unknown", m.dayType("XYZ"), "anything else is unknown");
        assertEquals("unknown", m.dayType(""), "the empty string is unknown, not a crash");
    }

    @Test
    @DisplayName("drill 5 - daysInMonth")
    void drill5DaysInMonth() {
        assertEquals(31, m.daysInMonth(1, false), "January");
        assertEquals(31, m.daysInMonth(12, false), "December");
        assertEquals(30, m.daysInMonth(4, false), "April");
        assertEquals(30, m.daysInMonth(11, true), "November, leap year makes no difference");
        assertEquals(28, m.daysInMonth(2, false), "February, common year");
        assertEquals(29, m.daysInMonth(2, true), "February, leap year");

        assertThrows(IllegalArgumentException.class, () -> m.daysInMonth(13, false),
                "month 13 must be rejected with IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> m.daysInMonth(0, false),
                "month 0 must be rejected too");
    }

    @Test
    @DisplayName("drill 6 - describe")
    void drill6Describe() {
        assertEquals("nothing", m.describe(null), "null must not throw -- use `case null`");
        assertEquals("a positive int: 42", m.describe(42), "positive Integer");
        assertEquals("a negative int: -5", m.describe(-5), "negative Integer");
        assertEquals("zero", m.describe(0), "the unguarded Integer arm catches 0");
        assertEquals("a String of length 2", m.describe("hi"), "String");
        assertEquals("a String of length 0", m.describe(""), "empty String");
        assertEquals("a Double: 2.5", m.describe(2.5), "Double");
        assertEquals("something else", m.describe(true), "Boolean falls through to default");
    }
}
