package step08_interfaces;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import jtutor.JavaTutor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests for step 8. Run with: {@code mvn -q test -Dtest=Step08Test} */
class Step08Test {

    static final Drills m = JavaTutor.load(new Exercises(), new Solutions());

    @Test
    @DisplayName("drill 1 - area")
    void drill1Area() {
        assertEquals(Math.PI * 4, m.area("circle", 2, 0), 1e-9, "pi * r * r");
        assertEquals(12.0, m.area("rect", 3, 4), 1e-9, "width * height");
        assertEquals(6.0, m.area("triangle", 3, 4), 1e-9, "base * height / 2");
        assertEquals(0.0, m.area("rect", 0, 5), 1e-9, "a degenerate rectangle has no area");

        assertThrows(IllegalArgumentException.class, () -> m.area("hexagon", 1, 1),
                "an unknown shape name must be rejected");
    }

    @Test
    @DisplayName("drill 2 - describeShape")
    void drill2DescribeShape() {
        assertEquals("a circle of radius 2.0", m.describeShape("circle", 2, 0), "circle");
        assertEquals("a 3.0 by 4.0 rectangle", m.describeShape("rect", 3, 4), "rectangle");
        assertEquals("a square of side 3.0", m.describeShape("rect", 3, 3),
                "equal sides -> the guarded arm must win, so put it FIRST");
        assertEquals("a triangle with base 3.0 and height 4.0",
                m.describeShape("triangle", 3, 4), "triangle");
        assertEquals("a square of side 1.0", m.describeShape("rect", 1, 1), "the unit square");
    }

    @Test
    @DisplayName("drill 3 - summary")
    void drill3Summary() {
        assertEquals("Rect has area 12.00", m.summary("rect", 3, 4),
                "the default method builds this; the record supplies area()");
        assertEquals("Circle has area 12.57", m.summary("circle", 2, 0),
                "12.566... rounded to 2 decimals -- and a DOT, so use Locale.ROOT");
        assertEquals("Triangle has area 6.00", m.summary("triangle", 3, 4), "triangle");
        assertEquals("Rect has area 4.00", m.summary("rect", 2, 2),
                "a square is still a Rect -- getSimpleName() reports the real type");
    }

    @Test
    @DisplayName("drill 4 - divideResult")
    void drill4DivideResult() {
        assertEquals("Ok[5]", m.divideResult(10, 2), "a successful division");
        assertEquals("Ok[3]", m.divideResult(7, 2), "integer division truncates");
        assertEquals("Ok[-5]", m.divideResult(-10, 2), "negatives are fine");
        assertEquals("Err[cannot divide by zero]", m.divideResult(1, 0),
                "the failure is a VALUE, not an exception");
        assertEquals("Err[cannot divide by zero]", m.divideResult(0, 0), "0 / 0 too");
    }

    @Test
    @DisplayName("drill 5 - sortVersions")
    void drill5SortVersions() {
        assertEquals(List.of("1.2", "1.10", "2.0"),
                m.sortVersions(List.of("1.10", "1.2", "2.0")),
                "1.2 comes BEFORE 1.10 -- sorting as text gets this backwards");
        assertEquals(List.of("1.0", "2.0"), m.sortVersions(List.of("2.0", "1.0")),
                "by major number");
        assertEquals(List.of(), m.sortVersions(List.of()), "empty");
        assertEquals(List.of("1.0"), m.sortVersions(List.of("1.0")), "a single version");
        assertEquals(List.of("0.9", "1.0", "1.1", "10.0"),
                m.sortVersions(List.of("10.0", "1.1", "0.9", "1.0")),
                "10.0 sorts last, not first");
    }

    @Test
    @DisplayName("drill 6 - describeLine")
    void drill6DescribeLine() {
        assertEquals("vertical", m.describeLine(0, 0, 0, 5), "same x");
        assertEquals("horizontal", m.describeLine(0, 0, 5, 0), "same y");
        assertEquals("diagonal", m.describeLine(0, 0, 3, 4), "neither");
        assertEquals("a point", m.describeLine(2, 2, 2, 2),
                "zero length -- must be tested BEFORE vertical, which it also satisfies");
        assertEquals("vertical", m.describeLine(3, 1, 3, 9), "away from the origin");
        assertEquals("horizontal", m.describeLine(1, 7, 9, 7), "away from the origin");
    }
}
