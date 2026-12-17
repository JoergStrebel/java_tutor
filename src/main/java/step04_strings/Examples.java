package step04_strings;

import java.util.Arrays;

/**
 * Step 4 examples -- run me with:
 *
 * <pre>
 * java src/main/java/step04_strings/Examples.java
 * </pre>
 */
public class Examples {

    public static void main(String[] args) {

        // ===========================================================================
        //  THE most important block in this tutorial: == versus .equals
        // ===========================================================================

        String a = "hello";
        String b = "hello";
        String c = new String("hello");          // deliberately a separate object

        System.out.println("a == b        : " + (a == b) + "   <- true, but by accident!");
        System.out.println("a == c        : " + (a == c) + "  <- same text, different object");
        System.out.println("a.equals(c)   : " + a.equals(c) + "   <- what you actually meant");
        System.out.println();
        System.out.println("== asks 'the same object?'   .equals asks 'the same text?'");
        System.out.println("a == b is true only because Java shares identical literals.");
        System.out.println("Text that is built at run time is NOT shared:");

        String built = "hel" + readLikeInput();   // not known at compile time
        System.out.println("  built           = " + built);
        System.out.println("  built == a      : " + (built == a) + "  <- the bug");
        System.out.println("  built.equals(a) : " + built.equals(a) + "   <- the fix");
        System.out.println();
        System.out.println("Rule: ALWAYS compare Strings with .equals (or equalsIgnoreCase).");
        System.out.println("The compiler will not warn you. == compiles perfectly happily.");
        System.out.println();

        // Comparing against a literal? Put the literal first and null can never bite you:
        String maybeNull = null;
        System.out.println("\"yes\".equals(null) : " + "yes".equals(maybeNull) + " (no exception)");
        System.out.println();

        // --- Strings are immutable ---------------------------------------------------

        String greeting = "hello";
        greeting.toUpperCase();                  // return value thrown away!
        System.out.println("after greeting.toUpperCase();        -> " + greeting);
        greeting = greeting.toUpperCase();       // reassignment is what changes the name
        System.out.println("after greeting = greeting.toUpperCase() -> " + greeting);
        System.out.println();
        System.out.println("No String method modifies the string. They all RETURN a new one.");
        System.out.println();

        // --- Reading a String ---------------------------------------------------------

        String text = "  Ada Lovelace, 1815  ";
        System.out.println("text            = '" + text + "'");
        System.out.println("length()        = " + text.length());       // method, with ()
        System.out.println("strip()         = '" + text.strip() + "'");
        System.out.println("isBlank()       = " + "   ".isBlank());     // whitespace only
        System.out.println("isEmpty()       = " + "".isEmpty());        // length 0
        System.out.println();

        String name = text.strip();
        System.out.println("charAt(0)       = " + name.charAt(0));
        System.out.println("indexOf(\"Love\") = " + name.indexOf("Love"));
        System.out.println("indexOf(\"zzz\")  = " + name.indexOf("zzz") + "   <- -1 means absent");
        System.out.println("contains(\"Ada\") = " + name.contains("Ada"));
        System.out.println("startsWith(\"Ada\")= " + name.startsWith("Ada"));
        System.out.println();

        // substring: first index inclusive, second EXCLUSIVE -- like Python slices.
        System.out.println("substring(0, 3) = '" + name.substring(0, 3) + "'");
        System.out.println("substring(4)    = '" + name.substring(4) + "'");
        System.out.println("last 4 chars    = '" + name.substring(name.length() - 4) + "'");
        System.out.println();

        // --- split and join -------------------------------------------------------------

        String csv = "red,green,blue";
        String[] parts = csv.split(",");
        System.out.println("split(\",\")      = " + Arrays.toString(parts));

        // \\s+ = one or more whitespace characters. In Java source the backslash itself
        // must be escaped, so the regex \s is written "\\s".
        String spaced = "one   two\tthree";
        System.out.println("split(\"\\\\s+\")   = " + Arrays.toString(spaced.split("\\s+")));

        // The trap: splitting the empty string gives ONE empty string, not zero strings.
        System.out.println("\"\".split(\",\").length = " + "".split(",").length + "  <- not 0!");

        // join: separator FIRST, then the pieces.
        System.out.println("String.join(\" | \", parts) = " + String.join(" | ", parts));
        System.out.println();

        // --- repeat, replace, case ------------------------------------------------------

        System.out.println("\"-\".repeat(20)      = " + "-".repeat(20));
        System.out.println("replace             = " + "a-b-c".replace("-", "+"));
        System.out.println("replaceAll (regex)  = " + "a1b22c".replaceAll("[0-9]+", "#"));
        System.out.println("toUpperCase         = " + "hello".toUpperCase());
        System.out.println("equalsIgnoreCase    = " + "HELLO".equalsIgnoreCase("hello"));
        System.out.println("compareTo           = " + "apple".compareTo("banana")
                + "   <- negative: apple sorts first");
        System.out.println();

        // --- StringBuilder: for building strings in a loop --------------------------------

        // Because Strings are immutable, `result += word` creates a WHOLE NEW String on
        // every iteration and copies everything so far into it. For 10 words nobody
        // notices; for 100 000 it is the difference between instant and a coffee break.
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sb.append(i);
            if (i < 5) {
                sb.append(" -> ");
            }
        }
        System.out.println("built with StringBuilder: " + sb.toString());

        // StringBuilder IS mutable -- reverse() changes it in place and returns itself.
        System.out.println("reversed: " + new StringBuilder("stressed").reverse());
        System.out.println();

        // --- Text blocks recap ------------------------------------------------------------

        String report = """
                Name:  %s
                Words: %d
                """.formatted("Ada", 2);
        System.out.print(report);
    }

    /** Pretends to be user input, so the compiler cannot fold this into a literal. */
    private static String readLikeInput() {
        return "lo";
    }
}
