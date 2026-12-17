package step06_methods;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Step 6 examples -- run me with:
 *
 * <pre>
 * java src/main/java/step06_methods/Examples.java
 * </pre>
 */
public class Examples {

    public static void main(String[] args) throws IOException {

        // --- Methods: signature, parameters, return ---------------------------------

        System.out.println("area(3, 4)        = " + area(3, 4));
        System.out.println("describe(3, 4)    = " + describe(3, 4));
        greet("Ada");                                    // void: does something, returns nothing
        System.out.println();

        // --- Overloading: one name, several signatures --------------------------------

        System.out.println("label(42)         = " + label(42));
        System.out.println("label(\"x\")        = " + label("x"));
        System.out.println("label(42, \"!\")    = " + label(42, "!"));
        System.out.println("Java picks by the ARGUMENT TYPES, at compile time.");
        System.out.println();

        // --- Varargs -------------------------------------------------------------------

        System.out.println("sum()             = " + sum());
        System.out.println("sum(1, 2, 3)      = " + sum(1, 2, 3));
        System.out.println("sum(new int[]{4,5})= " + sum(new int[] {4, 5}));
        System.out.println();

        // --- Pass by value -- the one that confuses everyone ----------------------------

        int number = 1;
        tryToChange(number);
        System.out.println("after tryToChange(number): " + number + "   <- unchanged");

        List<String> list = new ArrayList<>(List.of("a"));
        tryToChangeList(list);
        System.out.println("after tryToChangeList(list): " + list + "   <- CHANGED");

        List<String> other = new ArrayList<>(List.of("a"));
        tryToReplaceList(other);
        System.out.println("after tryToReplaceList(other): " + other + "   <- unchanged");
        System.out.println();
        System.out.println("Java is always pass-by-VALUE. For an object, the value copied is");
        System.out.println("the REFERENCE. So the method can change the object it points at,");
        System.out.println("but cannot make the caller's variable point somewhere else.");
        System.out.println();

        // --- Recursion --------------------------------------------------------------------

        System.out.println("factorial(5)      = " + factorial(5));
        System.out.println("fib(10)           = " + fib(10));
        try {
            countDown(-1);                     // no base case reached -> stack overflow
        } catch (StackOverflowError e) {
            System.out.println("recursion with no reachable base case -> StackOverflowError");
        }
        System.out.println();

        // --- Exceptions: try / catch / finally ---------------------------------------------

        System.out.println("parse(\"42\")  = " + parse("42"));
        System.out.println("parse(\"abc\") = " + parse("abc"));

        // finally runs whether or not an exception was thrown -- even after a return.
        System.out.println("withFinally() = " + withFinally());
        System.out.println();

        // Catching several types with one handler:
        for (String input : new String[] {"5", "oops", null}) {
            try {
                System.out.println("  parsed " + input + " -> " + Integer.parseInt(input));
            } catch (NumberFormatException | NullPointerException e) {
                System.out.println("  " + input + " -> " + e.getClass().getSimpleName());
            }
        }
        System.out.println();

        // Order matters: catch the most specific type FIRST. Putting Exception first would
        // not compile, because the later blocks could never be reached.

        // --- Checked versus unchecked ------------------------------------------------------

        // Unchecked (RuntimeException and friends): no throws clause, compiler says nothing.
        try {
            throw new IllegalArgumentException("unchecked -- a programming mistake");
        } catch (IllegalArgumentException e) {
            System.out.println("unchecked: " + e.getMessage());
        }

        // Checked (everything else): the compiler FORCES you to catch or declare.
        try {
            throw new DivisionByZeroException("checked -- a recoverable situation");
        } catch (DivisionByZeroException e) {
            System.out.println("checked:   " + e.getMessage());
        }
        System.out.println();

        // --- Files, and try-with-resources ---------------------------------------------------

        Path temp = Files.createTempFile("jtutor", ".txt");
        Files.writeString(temp, "line one\nline two\n");

        System.out.println("readString:  " + Files.readString(temp).replace("\n", "\\n"));
        System.out.println("readAllLines:" + Files.readAllLines(temp));
        System.out.println("exists:      " + Files.exists(temp));
        System.out.println("missing:     " + Files.exists(Path.of("no-such-file.txt")));

        // try-with-resources: anything opened in the parentheses is closed automatically,
        // even if the body throws. This replaces the old try/finally close dance.
        try (var reader = Files.newBufferedReader(temp)) {
            System.out.println("first line via reader: " + reader.readLine());
        }   // reader.close() happens here, guaranteed

        Files.deleteIfExists(temp);
        System.out.println("cleaned up:  " + !Files.exists(temp));
    }

    // ---------------------------------------------------------------------------------

    /** A method: modifier, return type, name, parameter list, body. */
    private static int area(int width, int height) {
        return width * height;
    }

    private static String describe(int width, int height) {
        return width + "x" + height + " = " + area(width, height);
    }

    /** void means "returns nothing"; it is called for its effect. */
    private static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    private static String label(int n) {
        return "int:" + n;
    }

    private static String label(String s) {
        return "String:" + s;
    }

    private static String label(int n, String suffix) {
        return label(n) + suffix;
    }

    /** Varargs: zero or more ints, seen inside as an int[]. */
    private static int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    private static void tryToChange(int n) {
        n = 99;                        // changes this method's own copy only
    }

    private static void tryToChangeList(List<String> list) {
        list.add("added inside");      // changes the object BOTH names point at
    }

    private static void tryToReplaceList(List<String> list) {
        list = new ArrayList<>();      // re-points the local copy; caller sees nothing
        list.add("invisible");
    }

    private static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("undefined for " + n);
        }
        if (n <= 1) {
            return 1;                  // base case
        }
        return n * factorial(n - 1);   // recursive step, moving towards the base
    }

    private static long fib(int n) {
        return n < 2 ? n : fib(n - 1) + fib(n - 2);
    }

    private static void countDown(int n) {
        countDown(n - 1);              // deliberately broken: never reaches a base case
    }

    private static int parse(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    @SuppressWarnings("finally")
    private static String withFinally() {
        try {
            return "from try";
        } finally {
            System.out.println("  (finally runs even after the return statement)");
        }
    }
}
