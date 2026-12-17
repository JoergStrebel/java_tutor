package step01_values;

import java.util.Locale;

/**
 * Step 1 examples -- run me with:
 *
 * <pre>
 * java src/main/java/step01_values/Examples.java
 * </pre>
 *
 * No build, no classpath: the JDK compiles a single source file in memory and runs it.
 *
 * <p>Read each block next to its printed output. Then change a value and run the file
 * again. Breaking things on purpose is how you find out what the rules actually are.
 */
public class Examples {

    public static void main(String[] args) {

        // --- Variables and the types you will touch daily --------------------------

        // Java makes you say what type each name holds. The type is checked at compile
        // time, which is why a typo here is a build error rather than a 3am surprise.
        String name = "Ada";
        int age = 36;
        double height = 1.72;
        boolean isStudent = false;
        char initial = 'A';          // single quotes: exactly one character
        long distance = 9_460_730_472_580_800L;   // underscores are ignored; L = long

        System.out.println("name     = " + name);
        System.out.println("age      = " + age);
        System.out.println("height   = " + height);
        System.out.println("student  = " + isStudent);
        System.out.println("initial  = " + initial);
        System.out.println("distance = " + distance);
        System.out.println();

        // `var` lets the compiler work the type out from the right-hand side. The variable
        // still has ONE fixed type forever -- this is not Python. `var` is about typing
        // less, not about being dynamic.
        var city = "Munich";          // compiler infers String
        var year = 2026;              // compiler infers int
        System.out.println("city is a " + city.getClass().getSimpleName() + ": " + city);
        System.out.println("year + 1 = " + (year + 1));
        System.out.println();

        // `final` means "this name may not be reassigned". Use it freely; it documents
        // intent and costs nothing.
        final double vatRate = 0.19;
        System.out.println("vatRate = " + vatRate);
        System.out.println();

        // --- Building strings -------------------------------------------------------

        // 1. Concatenation with +. Simple, and fine for a few pieces.
        System.out.println(name + " is " + age + " years old.");

        // 2. Any expression works, but WATCH THE PARENTHESES: + is evaluated left to
        //    right, so "..." + age + 1 concatenates the 1 instead of adding it.
        System.out.println("Wrong: next year " + name + " will be " + age + 1);
        System.out.println("Right: next year " + name + " will be " + (age + 1));
        System.out.println();

        // 3. formatted() / String.format for anything with a format spec.
        System.out.println("Height: %.1f m".formatted(height));
        System.out.println("One third: %.3f".formatted(1.0 / 3));

        // THE LOCALE TRAP. formatted() uses the machine's default locale.
        System.out.println("default locale here is: " + Locale.getDefault());
        System.out.println("  \"%.2f\".formatted(3.5)              = " + "%.2f".formatted(3.5));
        System.out.println("  String.format(ROOT, \"%.2f\", 3.5)   = "
                + String.format(Locale.ROOT, "%.2f", 3.5));
        System.out.println("  ^ if those two differ, that is why formatPrice needs Locale.ROOT");
        System.out.println();

        // 4. Text blocks: multi-line strings, no \n and no + at the end of every line.
        String menu = """
                Coffee   2.50
                Tea      2.00
                Water    1.00
                """;
        System.out.print(menu);
        System.out.println("(the text block above ends with a newline of its own)");
        System.out.println();

        // --- Why type matters -------------------------------------------------------

        System.out.println("3 + 4       = " + (3 + 4));            // int addition
        System.out.println("\"3\" + \"4\" = " + ("3" + "4"));      // concatenation!
        System.out.println();

        // Integer division truncates. This surprises everyone exactly once.
        System.out.println("9 / 5       = " + (9 / 5));            // 1  -- not 1.8
        System.out.println("9 / 5.0     = " + (9 / 5.0));          // 1.8
        System.out.println("9 % 5       = " + (9 % 5));            // 4  -- the remainder
        System.out.println();

        // Doubles are approximations. Never compare them with ==.
        System.out.println("0.1 + 0.2   = " + (0.1 + 0.2));
        System.out.println("0.1 + 0.2 == 0.3 ? " + (0.1 + 0.2 == 0.3));
        System.out.println();

        // --- Converting between types ----------------------------------------------

        String typedByUser = "42";                 // input always arrives as text
        int asNumber = Integer.parseInt(typedByUser);
        System.out.println("parseInt(\"42\") + 3 = " + (asNumber + 3));

        // parseInt is strict: no spaces, no "twelve", no "3.5".
        try {
            Integer.parseInt("  7  ");
        } catch (NumberFormatException e) {
            System.out.println("parseInt(\"  7  \") throws: " + e.getMessage());
            System.out.println("  fix it with strip(): " + Integer.parseInt("  7  ".strip()));
        }

        System.out.println("parseDouble(\"3.5\") = " + Double.parseDouble("3.5"));
        System.out.println("String.valueOf(42) = \"" + String.valueOf(42) + "\"");
        System.out.println();

        // Casting a double to an int TRUNCATES towards zero -- it does not round.
        System.out.println("(int) 9.99      = " + (int) 9.99);
        System.out.println("Math.round(9.99) = " + Math.round(9.99));
        System.out.println();

        // --- Swapping two values ----------------------------------------------------

        // Java has no `a, b = b, a`. You need the temporary variable.
        int a = 1;
        int b = 2;
        System.out.println("before swap: a=" + a + ", b=" + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println("after swap:  a=" + a + ", b=" + b);
    }
}
