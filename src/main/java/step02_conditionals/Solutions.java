package step02_conditionals;

/** Step 2 reference solutions. */
public class Solutions implements Drills {

    @Override
    public int max3(int a, int b, int c) {
        // The explicit shape, worth typing once:
        //
        //     int best = a;
        //     if (b > best) best = b;
        //     if (c > best) best = c;
        //     return best;
        //
        // ...but in real code you would write this, and so should you from now on.
        // Math.max is a static method: called on the class, not on an object.
        return Math.max(a, Math.max(b, c));
    }

    @Override
    public boolean isLeapYear(int year) {
        // A comparison ALREADY produces a boolean, so return it directly. Writing
        //     if (cond) { return true; } else { return false; }
        // is four extra lines that say exactly what `return cond;` says.
        //
        // && binds tighter than ||, so the parentheses here are technically optional.
        // Keep them: they show the reader the two independent ways of being a leap year.
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    @Override
    public String grade(int score) {
        // Each test only runs when all the ones above it failed. That is why the lower
        // bound alone is enough -- by the time we ask `score >= 80`, we already know it
        // is below 90.
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    @Override
    public String dayType(String day) {
        // An arrow switch used as an EXPRESSION: the whole switch produces one value,
        // which we return. No `break`, and no fall-through between arms.
        //
        // Because this switch is used as an expression it must cover every possible input,
        // which is what `default` is doing.
        return switch (day) {
            case "SAT", "SUN" -> "weekend";
            case "MON", "TUE", "WED", "THU", "FRI" -> "weekday";
            default -> "unknown";
        };
    }

    @Override
    public int daysInMonth(int month, boolean leapYear) {
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            // A block arm needs `yield` to say which value the arm produces.
            // (A one-liner would not need the block at all -- it is here to drill `yield`.)
            case 2 -> {
                int days = leapYear ? 29 : 28;
                yield days;
            }
            // An arm may throw instead of producing a value. `throw` ends the method, so
            // there is nothing to yield.
            default -> throw new IllegalArgumentException("month must be 1..12, got " + month);
        };
    }

    @Override
    public String describe(Object value) {
        // Pattern matching for switch, finalised in Java 21.
        //
        // `case Integer i` means: if value is an Integer, bind it to a new variable `i`
        // of type Integer. No instanceof, no cast, no chance of getting the cast wrong.
        //
        // `when` adds a guard. The first arm that both matches AND passes its guard wins,
        // so the guarded Integer arms must come before the plain `case Integer i` --
        // otherwise the plain one would swallow every Integer and the compiler would
        // reject the later arms as unreachable.
        return switch (value) {
            case null -> "nothing";
            case Integer i when i > 0 -> "a positive int: " + i;
            case Integer i when i < 0 -> "a negative int: " + i;
            case Integer i -> "zero";
            case String s -> "a String of length " + s.length();
            case Double d -> "a Double: " + d;
            default -> "something else";
        };
    }
}
