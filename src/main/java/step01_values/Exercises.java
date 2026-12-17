package step01_values;

import java.util.Locale;

/**
 * Step 1 drills -- variables, types, formatting.
 *
 * <p>Replace each {@code throw new UnsupportedOperationException(...)} with your own code.
 * Do them one at a time and run {@code mvn -q test -Dtest=Step01Test} after each one.
 *
 * <p>Keep the method names and signatures exactly as they are: the {@code Drills} interface
 * and the tests both depend on them.
 */
public class Exercises implements Drills {

    /**
     * Return a greeting.
     *
     * <pre>
     * greet("Ada")  ->  "Hello, Ada!"
     * greet("Bob")  ->  "Hello, Bob!"
     * </pre>
     *
     * Practise: building a String out of a fixed part and a variable part.
     */
    @Override
    public String greet(String name) {
        throw new UnsupportedOperationException("greet");
    }

    /**
     * Return the temperature {@code celsius} converted to degrees Fahrenheit.
     *
     * <p>The formula is: {@code F = C * 9 / 5 + 32}
     *
     * <pre>
     * celsiusToFahrenheit(0)    ->  32.0
     * celsiusToFahrenheit(100)  ->  212.0
     * celsiusToFahrenheit(-40)  ->  -40.0
     * </pre>
     *
     * Practise: arithmetic, and returning a number rather than printing it.
     *
     * <p>Watch out: {@code 9 / 5} with two ints is {@code 1}, not {@code 1.8}. Because
     * {@code celsius} is a {@code double}, writing {@code celsius * 9 / 5} keeps the whole
     * expression in double arithmetic and is safe. Writing {@code 9 / 5 * celsius} is not.
     */
    @Override
    public double celsiusToFahrenheit(double celsius) {
        throw new UnsupportedOperationException("celsiusToFahrenheit");
    }

    /**
     * Return {@code amount} as a price string with exactly two decimal places.
     *
     * <pre>
     * formatPrice(3.5)    ->  "3.50 EUR"
     * formatPrice(12)     ->  "12.00 EUR"
     * formatPrice(0.999)  ->  "1.00 EUR"    (the format spec rounds for you)
     * formatPrice(0)      ->  "0.00 EUR"
     * </pre>
     *
     * Practise: {@code String.format} with a format spec.
     *
     * <p><b>The trap:</b> {@code "%.2f".formatted(3.5)} uses your computer's default
     * locale. On a German system that produces {@code "3,50"} -- with a comma -- and the
     * test will fail. Pass {@link Locale#ROOT} explicitly to get a locale-independent
     * result: {@code String.format(Locale.ROOT, "%.2f", amount)}.
     */
    @Override
    public String formatPrice(double amount) {
        throw new UnsupportedOperationException("formatPrice");
    }

    /**
     * Convert {@code text} to a whole number and return it.
     *
     * <pre>
     * toInt("42")     ->  42
     * toInt("  7  ")  ->  7
     * toInt("-3")     ->  -3
     * </pre>
     *
     * Practise: {@code Integer.parseInt}.
     *
     * <p><b>The trap:</b> unlike Python's {@code int()}, {@code Integer.parseInt} does
     * <em>not</em> tolerate surrounding whitespace -- {@code Integer.parseInt("  7  ")}
     * throws {@code NumberFormatException}. Remove the spaces yourself first.
     * {@code String.strip()} does that.
     */
    @Override
    public int toInt(String text) {
        throw new UnsupportedOperationException("toInt");
    }

    /**
     * Return the NAME of the value's runtime type, as a String.
     *
     * <pre>
     * describeType(3)      ->  "Integer"
     * describeType("hi")   ->  "String"
     * describeType(2.5)    ->  "Double"
     * describeType(true)   ->  "Boolean"
     * </pre>
     *
     * Practise: {@code getClass().getSimpleName()} -- the "what have I actually got here?"
     * debugging tool.
     *
     * <p>Note the capital letters. The parameter type is {@code Object}, and a primitive
     * {@code int} cannot be an {@code Object}, so Java silently wraps it into an
     * {@code Integer} for you. That wrapping is called <i>autoboxing</i>.
     */
    @Override
    public String describeType(Object value) {
        throw new UnsupportedOperationException("describeType");
    }

    /**
     * Return a three-line receipt, ending with a newline.
     *
     * <pre>
     * receipt("Coffee", 3, 2.5)  ->  """
     *                                Item:  Coffee
     *                                Qty:   3
     *                                Total: 7.50 EUR
     *                                """
     * </pre>
     *
     * <p>As an ordinary Java string that is exactly:
     * {@code "Item:  Coffee\nQty:   3\nTotal: 7.50 EUR\n"}
     *
     * <p>The total is {@code quantity * unitPrice}, formatted the same way as
     * {@link #formatPrice} -- so call your own {@code formatPrice} rather than repeating
     * the format spec.
     *
     * Practise: a text block ({@code """}) plus {@code .formatted(...)}.
     *
     * <p>Mind the alignment: two spaces after {@code Item:}, three after {@code Qty:},
     * one after {@code Total:}, so that the three values line up in a column.
     */
    @Override
    public String receipt(String item, int quantity, double unitPrice) {
        throw new UnsupportedOperationException("receipt");
    }
}
