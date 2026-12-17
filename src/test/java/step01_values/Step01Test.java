package step01_values;

import static org.junit.jupiter.api.Assertions.assertEquals;

import jtutor.JavaTutor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Tests for step 1. Run with:
 *
 * <pre>
 * mvn -q test -Dtest=Step01Test
 * </pre>
 *
 * You do not need to edit this file, but do read it: the assertions are the exact
 * specification of each drill, and the failure messages tell you what was expected.
 */
class Step01Test {

    /**
     * Your Exercises normally; the reference Solutions when run with
     * -Djtutor.solutions=true. See jtutor.JavaTutor.
     */
    static final Drills m = JavaTutor.load(new Exercises(), new Solutions());

    @Test
    @DisplayName("drill 1 - greet")
    void drill1Greet() {
        assertEquals("Hello, Ada!", m.greet("Ada"), "greet(\"Ada\")");
        assertEquals("Hello, Bob!", m.greet("Bob"), "greet(\"Bob\")");
        assertEquals("Hello, !", m.greet(""), "an empty name still gets the punctuation");
    }

    @Test
    @DisplayName("drill 2 - celsiusToFahrenheit")
    void drill2CelsiusToFahrenheit() {
        // Doubles are approximations, so compare with a tolerance rather than ==.
        assertEquals(32.0, m.celsiusToFahrenheit(0), 1e-9, "0 C is 32 F");
        assertEquals(212.0, m.celsiusToFahrenheit(100), 1e-9, "100 C is 212 F");
        assertEquals(-40.0, m.celsiusToFahrenheit(-40), 1e-9, "-40 C is -40 F (they meet there)");
        assertEquals(98.6, m.celsiusToFahrenheit(37), 1e-9,
                "37 C is 98.6 F -- if you got 69.0, integer division ate the 9/5");
    }

    @Test
    @DisplayName("drill 3 - formatPrice")
    void drill3FormatPrice() {
        assertEquals("3.50 EUR", m.formatPrice(3.5),
                "3.5 should render as 3.50 -- if you see a comma, you need Locale.ROOT");
        assertEquals("12.00 EUR", m.formatPrice(12), "a whole number still gets 2 decimals");
        assertEquals("1.00 EUR", m.formatPrice(0.999), "the format spec rounds");
        assertEquals("0.00 EUR", m.formatPrice(0), "zero renders as 0.00");
        assertEquals("1234.50 EUR", m.formatPrice(1234.5),
                "no thousands separator -- %.2f does not group digits");
    }

    @Test
    @DisplayName("drill 4 - toInt")
    void drill4ToInt() {
        assertEquals(42, m.toInt("42"), "toInt(\"42\")");
        assertEquals(7, m.toInt("  7  "),
                "Integer.parseInt does NOT strip whitespace for you -- do it yourself");
        assertEquals(-3, m.toInt("-3"), "negative numbers work too");
        assertEquals(0, m.toInt("0"), "zero");
    }

    @Test
    @DisplayName("drill 5 - describeType")
    void drill5DescribeType() {
        assertEquals("Integer", m.describeType(3), "an int autoboxes to Integer");
        assertEquals("String", m.describeType("hi"), "\"hi\" is a String");
        assertEquals("Double", m.describeType(2.5), "2.5 autoboxes to Double");
        assertEquals("Boolean", m.describeType(true), "true autoboxes to Boolean");
        assertEquals("Long", m.describeType(7L), "the L suffix makes it a long -> Long");
    }

    @Test
    @DisplayName("drill 6 - receipt")
    void drill6Receipt() {
        assertEquals("""
                        Item:  Coffee
                        Qty:   3
                        Total: 7.50 EUR
                        """,
                m.receipt("Coffee", 3, 2.5),
                "three lines, aligned values, trailing newline");

        assertEquals("""
                        Item:  Tea
                        Qty:   1
                        Total: 2.00 EUR
                        """,
                m.receipt("Tea", 1, 2.0),
                "a quantity of 1 changes nothing about the layout");
    }
}
