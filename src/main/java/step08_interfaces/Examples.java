package step08_interfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Step 8 examples -- run me with:
 *
 * <pre>
 * java src/main/java/step08_interfaces/Examples.java
 * </pre>
 */
public class Examples {

    public static void main(String[] args) {

        // --- Polymorphism: one variable, several actual types ------------------------

        List<Shape> shapes = new ArrayList<>(List.of(
                new Circle(1),
                new Rect(3, 4),
                new Rect(2, 2),
                new Triangle(3, 4)));

        // Each call to area() runs the code of whichever shape is actually there. The
        // loop does not know or care which -- that is polymorphism.
        for (Shape s : shapes) {
            System.out.printf("  %-28s area=%6.2f%n", s, s.area());
        }
        System.out.println();

        // summary() is a DEFAULT method: written once on the interface, inherited by all.
        for (Shape s : shapes) {
            System.out.println("  " + s.summary());
        }
        System.out.println();

        // --- The same job as a switch over the sealed type ------------------------------

        // Note there is NO default arm. Shape is sealed, so the compiler knows the three
        // possibilities and checks that all three are covered.
        for (Shape s : shapes) {
            String description = switch (s) {
                case Circle(double r) -> "circle, radius " + r;
                case Rect(double w, double h) when w == h -> "square, side " + w;
                case Rect(double w, double h) -> "rectangle " + w + "x" + h;
                case Triangle(double b, double h) -> "triangle " + b + "/" + h;
            };
            System.out.println("  " + description);
        }
        System.out.println();
        System.out.println("Two styles, same result:");
        System.out.println("  interface method -> adding a SHAPE needs no other changes");
        System.out.println("  switch on sealed -> adding an OPERATION needs no other changes");
        System.out.println("Pick by which one you expect to add more often.");
        System.out.println();

        // --- Record patterns take the object apart --------------------------------------

        Object thing = new Rect(3, 4);

        // Without a record pattern: test, then pull the pieces out by hand.
        if (thing instanceof Rect r) {
            System.out.println("old style : " + r.width() + " x " + r.height());
        }
        // With one: test and destructure in a single step.
        if (thing instanceof Rect(double w, double h)) {
            System.out.println("new style : " + w + " x " + h);
        }
        System.out.println();

        // Nested patterns reach further down in one go.
        Line line = new Line(new Point(0, 0), new Point(0, 5));
        if (line instanceof Line(Point(double ax, double ay), Point(double bx, double by))) {
            System.out.println("all four coordinates at once: "
                    + ax + "," + ay + " -> " + bx + "," + by);
        }
        System.out.println();

        // --- A sealed type as a result -----------------------------------------------------

        for (int[] pair : new int[][] {{10, 2}, {7, 2}, {1, 0}}) {
            Result result = divide(pair[0], pair[1]);
            String text = switch (result) {           // exhaustive: Ok and Err, nothing else
                case Ok(int value) -> "Ok[" + value + "]";
                case Err(String message) -> "Err[" + message + "]";
            };
            System.out.println("  " + pair[0] + " / " + pair[1] + " -> " + text);
        }
        System.out.println();
        System.out.println("The failure is a VALUE: returnable, storable, and the compiler");
        System.out.println("makes sure you handle it. Compare with throwing in step 6.");
        System.out.println();

        // --- Comparable: joining a contract the library already knows ------------------------

        List<String> raw = new ArrayList<>(List.of("1.10", "1.2", "2.0"));
        raw.sort(null);
        System.out.println("sorted as text     : " + raw + "   <- wrong! 1.10 before 1.2");

        List<Version> versions = new ArrayList<>(List.of(
                new Version(1, 10), new Version(1, 2), new Version(2, 0)));
        versions.sort(null);          // null = "use the natural order", i.e. compareTo
        System.out.println("sorted as Versions : " + versions + "        <- right");
        System.out.println();
        System.out.println("Implementing Comparable made sort(), TreeMap and");
        System.out.println("Comparator.naturalOrder() all work, without touching them.");
    }

    // ---------------------------------------------------------------------------------

    private static Result divide(int a, int b) {
        return b == 0 ? new Err("cannot divide by zero") : new Ok(a / b);
    }

    sealed interface Shape permits Circle, Rect, Triangle {
        double area();

        default String summary() {
            return getClass().getSimpleName()
                    + " has area " + String.format(Locale.ROOT, "%.2f", area());
        }
    }

    record Circle(double radius) implements Shape {
        @Override
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    record Rect(double width, double height) implements Shape {
        @Override
        public double area() {
            return width * height;
        }
    }

    record Triangle(double base, double height) implements Shape {
        @Override
        public double area() {
            return base * height / 2;
        }
    }

    sealed interface Result permits Ok, Err {
    }

    record Ok(int value) implements Result {
    }

    record Err(String message) implements Result {
    }

    record Version(int major, int minor) implements Comparable<Version> {
        @Override
        public int compareTo(Version other) {
            int byMajor = Integer.compare(major, other.major);
            return byMajor != 0 ? byMajor : Integer.compare(minor, other.minor);
        }

        @Override
        public String toString() {
            return major + "." + minor;
        }
    }

    record Point(double x, double y) {
    }

    record Line(Point start, Point end) {
    }
}
