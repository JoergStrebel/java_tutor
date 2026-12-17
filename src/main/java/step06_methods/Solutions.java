package step06_methods;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Step 6 reference solutions. */
public class Solutions implements Drills {

    @Override
    public int sumAll(int... numbers) {
        // Inside the method, a varargs parameter IS an array. sumAll() with no arguments
        // gives you an empty array, not null, so no special case is needed.
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    @Override
    public String join(String a, String b) {
        // Delegate rather than duplicate. If the joining rule ever changes, it changes in
        // exactly one place. This "short overload calls the long one" shape is everywhere
        // in the Java library.
        return join(a, b, " ");
    }

    @Override
    public String join(String a, String b, String separator) {
        return a + separator + b;
    }

    @Override
    public long factorial(int n) {
        // Validate first, so a bad argument is reported once, at the top, rather than
        // after a stack of recursive calls has already been built.
        if (n < 0) {
            throw new IllegalArgumentException("factorial is undefined for " + n);
        }
        // Base case: stops the recursion. 0! and 1! are both 1.
        if (n <= 1) {
            return 1;
        }
        // Recursive step: a smaller problem, moving towards the base case.
        // The result type is long, and n is int, so `n *` promotes to long arithmetic.
        return n * factorial(n - 1);
    }

    @Override
    public int parseIntOrDefault(String text, int fallback) {
        try {
            return Integer.parseInt(text.strip());
        } catch (NumberFormatException | NullPointerException e) {
            // Two things can fail on this one line, so both are handled:
            //   text.strip()       -> NullPointerException when text is null
            //   Integer.parseInt() -> NumberFormatException for "abc", "" and so on
            // The | form gives them one shared handler instead of two identical blocks.
            return fallback;
        }
    }

    @Override
    public String readOrEmpty(Path path) {
        try {
            // Files.readString reads the whole file as UTF-8 in one call (Java 11+).
            return Files.readString(path);
        } catch (IOException e) {
            // A missing or unreadable file is an expected outcome here, so we answer with
            // a value rather than letting the exception escape.
            //
            // Note we do NOT catch and ignore silently in real code without thinking:
            // swallowing an exception you did not expect is how bugs become invisible.
            return "";
        }
    }

    @Override
    public int divide(int a, int b) throws DivisionByZeroException {
        if (b == 0) {
            // The message is the whole value of a custom exception -- make it specific.
            throw new DivisionByZeroException("cannot divide " + a + " by zero");
        }
        return a / b;
    }
}
