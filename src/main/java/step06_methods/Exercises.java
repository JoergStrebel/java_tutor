package step06_methods;

import java.nio.file.Path;

/**
 * Step 6 drills -- methods, exceptions and files.
 *
 * <p>Run {@code mvn -q test -Dtest=Step06Test} after each one.
 */
public class Exercises implements Drills {

    /**
     * Sum any number of arguments, including none at all.
     *
     * <pre>
     * sumAll(1, 2, 3)  ->  6
     * sumAll(42)       ->  42
     * sumAll()         ->  0
     * </pre>
     *
     * Practise: <i>varargs</i>. The {@code ...} means "zero or more of these", and inside
     * the method {@code numbers} is simply an {@code int[]} -- so the step 3 accumulator
     * works unchanged.
     *
     * <p>A varargs parameter must be the LAST one in the signature, and a method may have
     * only one.
     */
    @Override
    public int sumAll(int... numbers) {
        throw new UnsupportedOperationException("sumAll");
    }

    /**
     * Join two strings with a single space.
     *
     * <pre>
     * join("a", "b")  ->  "a b"
     * </pre>
     *
     * Practise: <i>overloading</i>. This method and the three-argument one below share a
     * name; Java picks between them by the arguments at the call site.
     *
     * <p>Write this one by CALLING the other with {@code " "} as the separator. Two methods
     * that duplicate the same logic will eventually disagree with each other; one that
     * delegates cannot.
     */
    @Override
    public String join(String a, String b) {
        throw new UnsupportedOperationException("join/2");
    }

    /**
     * Join two strings with the given separator.
     *
     * <pre>
     * join("a", "b", "-")   ->  "a-b"
     * join("a", "b", "")    ->  "ab"
     * join("a", "b", ", ")  ->  "a, b"
     * </pre>
     */
    @Override
    public String join(String a, String b, String separator) {
        throw new UnsupportedOperationException("join/3");
    }

    /**
     * Return n factorial: {@code n * (n-1) * ... * 1}, with {@code 0! == 1}.
     *
     * <pre>
     * factorial(0)   ->  1
     * factorial(5)   ->  120
     * factorial(20)  ->  2432902008176640000    (the largest that fits in a long)
     * factorial(-1)  ->  throws IllegalArgumentException
     * </pre>
     *
     * Practise: recursion, and rejecting a bad argument with an exception.
     *
     * <p>A recursive method needs two things, and forgetting either one is the classic bug:
     * a BASE CASE that returns without recursing ({@code n <= 1}), and a recursive step
     * that moves towards it ({@code n - 1}).
     *
     * <p>Validate the argument BEFORE recursing, so the error is reported once rather than
     * at the bottom of a stack of calls. {@code IllegalArgumentException} is unchecked, so
     * it needs no {@code throws} clause.
     *
     * <p>A loop would do this just as well -- the recursion here is the point of the drill.
     */
    @Override
    public long factorial(int n) {
        throw new UnsupportedOperationException("factorial");
    }

    /**
     * Parse {@code text} as an int, returning {@code fallback} if it is not a number.
     *
     * <pre>
     * parseIntOrDefault("42", 0)     ->  42
     * parseIntOrDefault("  7 ", 0)   ->  7
     * parseIntOrDefault("abc", -1)   ->  -1
     * parseIntOrDefault("", 5)       ->  5
     * parseIntOrDefault(null, 9)     ->  9
     * </pre>
     *
     * Practise: {@code try} / {@code catch} used to turn a failure into a normal value.
     *
     * <p>Two different things can go wrong here, so you need to handle both:
     * {@code Integer.parseInt} throws {@code NumberFormatException} for anything that is
     * not a plain integer, and {@code text.strip()} throws {@code NullPointerException}
     * when {@code text} is null. One handler can cover both:
     *
     * <pre>{@code
     * catch (NumberFormatException | NullPointerException e) { ... }
     * }</pre>
     *
     * <p>Catch the NARROWEST exceptions that do the job. {@code catch (Exception e)} would
     * also swallow bugs you wanted to hear about.
     */
    @Override
    public int parseIntOrDefault(String text, int fallback) {
        throw new UnsupportedOperationException("parseIntOrDefault");
    }

    /**
     * Return the whole contents of a text file, or {@code ""} if it cannot be read.
     *
     * <pre>
     * readOrEmpty(Path.of("exists.txt"))   ->  the file's contents
     * readOrEmpty(Path.of("nope.txt"))     ->  ""
     * </pre>
     *
     * Practise: calling a method that throws a CHECKED exception.
     *
     * <p>{@code Files.readString(path)} declares {@code throws IOException}, so the
     * compiler will not let you ignore it: you must either catch it here or add
     * {@code throws IOException} to this method. The signature is fixed, so catch it and
     * return {@code ""}.
     *
     * <p>A missing file is a normal outcome for this method, not a crash.
     */
    @Override
    public String readOrEmpty(Path path) {
        throw new UnsupportedOperationException("readOrEmpty");
    }

    /**
     * Divide {@code a} by {@code b}, refusing to divide by zero.
     *
     * <pre>
     * divide(10, 2)  ->  5
     * divide(7, 2)   ->  3    (integer division truncates)
     * divide(1, 0)   ->  throws DivisionByZeroException
     * </pre>
     *
     * Practise: THROWING a checked exception you defined yourself.
     *
     * <p>Read {@link DivisionByZeroException} first -- it is nine lines and most of them
     * are comments. Throw it with a helpful message; {@code getMessage()} is what the
     * person debugging at 3am will actually see.
     *
     * <p>Because the exception is checked, {@code throws DivisionByZeroException} is
     * already part of this method's signature.
     */
    @Override
    public int divide(int a, int b) throws DivisionByZeroException {
        throw new UnsupportedOperationException("divide");
    }
}
