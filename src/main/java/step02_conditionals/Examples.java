package step02_conditionals;

/**
 * Step 2 examples -- run me with:
 *
 * <pre>
 * java src/main/java/step02_conditionals/Examples.java
 * </pre>
 */
public class Examples {

    public static void main(String[] args) {

        // --- if / else if / else ----------------------------------------------------

        int temperature = 18;

        if (temperature > 25) {
            System.out.println("hot");
        } else if (temperature > 15) {
            System.out.println("mild");
        } else {
            System.out.println("cold");
        }

        // The braces are optional for a single statement, but ALWAYS write them. The
        // famous bug is adding a second line later and not noticing it is outside the if.
        System.out.println();

        // --- Comparison and boolean operators ---------------------------------------

        int a = 5;
        int b = 8;
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a <  b : " + (a < b));
        System.out.println("a >= 5 : " + (a >= 5));
        System.out.println();

        System.out.println("&& (and): " + (a < b && b < 10));
        System.out.println("|| (or) : " + (a > 100 || b == 8));
        System.out.println("!  (not): " + !(a == b));
        System.out.println();

        // && and || SHORT-CIRCUIT: if the left side settles the answer, the right side is
        // never evaluated. That is what makes this null check safe -- swap the two halves
        // and it would throw.
        String name = null;
        if (name != null && name.length() > 3) {
            System.out.println("long name");
        } else {
            System.out.println("no name, and no NullPointerException either");
        }
        System.out.println();

        // There is no truthiness in Java. `if (someString)` does not compile; a condition
        // must be a genuine boolean. This is a feature: no arguing about whether 0 or ""
        // counts as false.

        // --- The conditional operator  ?  : -----------------------------------------

        int count = 1;
        String label = count == 1 ? "item" : "items";
        System.out.println(count + " " + label);
        System.out.println(2 + " " + (2 == 1 ? "item" : "items"));
        System.out.println();

        // --- switch as an EXPRESSION -------------------------------------------------

        // Modern form: arrow arms, no break, no fall-through, and the whole switch
        // produces a value you can assign or return.
        String day = "SAT";
        String kind = switch (day) {
            case "SAT", "SUN" -> "weekend";
            case "MON", "TUE", "WED", "THU", "FRI" -> "weekday";
            default -> "unknown";
        };
        System.out.println(day + " is a " + kind);

        // A block arm needs `yield` to produce its value.
        int month = 2;
        boolean leap = true;
        int days = switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                System.out.println("  (February needs a moment's thought)");
                yield leap ? 29 : 28;
            }
            default -> throw new IllegalArgumentException("bad month: " + month);
        };
        System.out.println("month " + month + " has " + days + " days");
        System.out.println();

        // --- instanceof with a pattern variable --------------------------------------

        Object thing = "hello";

        // The old way needed the type twice and a cast:
        //     if (thing instanceof String) { String s = (String) thing; ... }
        // The modern way declares the variable as part of the test:
        if (thing instanceof String s) {
            System.out.println("it is a String of length " + s.length());
        }

        // The pattern variable is even in scope after a negated test, because the compiler
        // knows the method already returned if it did not match. This shape is very common:
        //     if (!(o instanceof String s)) return "not a string";
        //     ... s is usable here ...
        System.out.println();

        // --- Pattern matching for switch (Java 21) -----------------------------------

        for (Object value : new Object[] {null, 42, -5, 0, "hi", 2.5, true}) {
            String description = switch (value) {
                case null -> "nothing";
                case Integer i when i > 0 -> "a positive int: " + i;
                case Integer i when i < 0 -> "a negative int: " + i;
                case Integer i -> "zero";
                case String s -> "a String of length " + s.length();
                case Double d -> "a Double: " + d;
                default -> "something else";
            };
            System.out.printf("  %-6s -> %s%n", value, description);
        }
        System.out.println();

        // Without `case null`, a switch over an object throws on null. Prove it:
        try {
            Object nothing = null;
            String ignored = switch (nothing) {
                case String s -> "string";
                default -> "other";
            };
            System.out.println(ignored);
        } catch (NullPointerException e) {
            System.out.println("switch without `case null` on a null value -> "
                    + e.getClass().getSimpleName());
        }
    }
}
