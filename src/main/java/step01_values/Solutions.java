package step01_values;

import java.util.Locale;

/**
 * Step 1 reference solutions.
 *
 * <p>Look here AFTER your own tests go green. The point of comparing is not "was I right"
 * -- the tests already told you that -- but "was there a shorter way to say it".
 */
public class Solutions implements Drills {

    @Override
    public String greet(String name) {
        // Java has no f-strings. The plain `+` operator concatenates, and any non-String
        // operand is converted to a String automatically. For two or three pieces this is
        // the clearest thing to write.
        //
        // The alternative, "Hello, %s!".formatted(name), pays off once there are several
        // placeholders or a format spec involved -- see formatPrice below.
        return "Hello, " + name + "!";
    }

    @Override
    public double celsiusToFahrenheit(double celsius) {
        // `celsius` is a double, so `celsius * 9` is a double, so `/ 5` is double division.
        // The order matters: `9 / 5 * celsius` would evaluate 9/5 as INTEGER division
        // first, get 1, and quietly return the wrong answer. Java does not warn about this.
        return celsius * 9 / 5 + 32;
    }

    @Override
    public String formatPrice(double amount) {
        // %.2f -> fixed-point notation, exactly 2 digits after the decimal point.
        // It rounds rather than truncates, so 0.999 becomes "1.00".
        //
        // Locale.ROOT is the important part. Without it, String.format uses the machine's
        // default locale, and on a German system %.2f produces "3,50" instead of "3.50".
        // Locale.ROOT means "the neutral locale": always a dot, everywhere, forever.
        return String.format(Locale.ROOT, "%.2f EUR", amount);
    }

    @Override
    public int toInt(String text) {
        // strip() removes leading and trailing whitespace and returns a NEW string --
        // Strings are immutable, so it cannot modify `text` in place.
        //
        // Unlike Python's int(), Integer.parseInt does not forgive surrounding spaces,
        // so the strip() is doing real work here, not decoration.
        return Integer.parseInt(text.strip());
    }

    @Override
    public String describeType(Object value) {
        // getClass() gives the runtime type object, e.g. class java.lang.Integer.
        // getSimpleName() pulls out just the readable tail, "Integer".
        // (getName() would give the full "java.lang.Integer".)
        return value.getClass().getSimpleName();
    }

    @Override
    public String receipt(String item, int quantity, double unitPrice) {
        // A text block: everything between the two """ delimiters, newlines included.
        // Java strips the common leading indentation, measured against the least-indented
        // line -- here the closing """ -- so the returned string has no leading spaces.
        //
        // The trailing newline is there because the closing """ sits on its own line.
        // Putting it right after "EUR" instead would drop that final newline.
        //
        // Reusing formatPrice keeps the Locale.ROOT decision in exactly one place.
        return """
                Item:  %s
                Qty:   %d
                Total: %s
                """.formatted(item, quantity, formatPrice(quantity * unitPrice));
    }
}
