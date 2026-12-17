package step08_interfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Step 8 reference solutions. */
public class Solutions implements Drills {

    @Override
    public double area(String kind, double a, double b) {
        Shape shape = toShape(kind, a, b);

        // An exhaustive switch over a sealed type. There is no `default`, on purpose:
        // the compiler knows Shape has exactly three implementations and checks that all
        // three appear. Add a fourth and this stops compiling -- which is the whole point.
        return switch (shape) {
            case Circle(double r) -> Math.PI * r * r;
            case Rect(double w, double h) -> w * h;
            case Triangle(double base, double height) -> base * height / 2;
        };
    }

    @Override
    public String describeShape(String kind, double a, double b) {
        Shape shape = toShape(kind, a, b);
        return switch (shape) {
            case Circle(double r) -> "a circle of radius " + r;
            // The guarded arm must come first: a square IS a rectangle, so the general
            // arm below would otherwise match every Rect and make this one unreachable.
            case Rect(double w, double h) when w == h -> "a square of side " + w;
            case Rect(double w, double h) -> "a " + w + " by " + h + " rectangle";
            case Triangle(double base, double height) ->
                    "a triangle with base " + base + " and height " + height;
        };
        // Note the unguarded Rect arm is still required. A guarded arm never counts
        // towards exhaustiveness, because the compiler cannot know if the guard holds.
    }

    @Override
    public String summary(String kind, double a, double b) {
        // No switch at all this time. Each shape knows its own area, and the interface's
        // default method builds the sentence once for all of them.
        return toShape(kind, a, b).summary();
    }

    @Override
    public String divideResult(int a, int b) {
        // The failure is a VALUE here, not an exception: it can be returned, stored in a
        // list, or passed on, and the compiler still makes sure the caller deals with it.
        Result result = b == 0 ? new Err("cannot divide by zero") : new Ok(a / b);

        return switch (result) {
            case Ok(int value) -> "Ok[" + value + "]";
            case Err(String message) -> "Err[" + message + "]";
        };
    }

    @Override
    public List<String> sortVersions(List<String> versions) {
        List<Version> parsed = new ArrayList<>();
        for (String text : versions) {
            // "\\." because split takes a REGEX, and a bare dot means "any character".
            String[] parts = text.split("\\.");
            parsed.add(new Version(Integer.parseInt(parts[0]), Integer.parseInt(parts[1])));
        }

        // Because Version implements Comparable, sort() needs no comparator at all.
        parsed.sort(null);

        List<String> result = new ArrayList<>();
        for (Version v : parsed) {
            result.add(v.toString());
        }
        return result;
    }

    @Override
    public String describeLine(double x1, double y1, double x2, double y2) {
        Line line = new Line(new Point(x1, y1), new Point(x2, y2));

        // One nested pattern reaches two levels down and binds all four coordinates.
        // The zero-length case must be tested first: it is also "vertical" by the
        // x1 == x2 test, and the first matching arm wins.
        return switch (line) {
            case Line(Point(double ax, double ay), Point(double bx, double by))
                    when ax == bx && ay == by -> "a point";
            case Line(Point(double ax, double ay), Point(double bx, double by))
                    when ax == bx -> "vertical";
            case Line(Point(double ax, double ay), Point(double bx, double by))
                    when ay == by -> "horizontal";
            default -> "diagonal";
        };
        // A `default` IS needed here: every arm above is guarded, and guarded arms never
        // establish exhaustiveness.
    }

    /** Shared helper: turns the drill's plain arguments into a Shape. */
    private static Shape toShape(String kind, double a, double b) {
        return switch (kind) {
            case "circle" -> new Circle(a);
            case "rect" -> new Rect(a, b);
            case "triangle" -> new Triangle(a, b);
            default -> throw new IllegalArgumentException("unknown shape: " + kind);
        };
    }

    // =========================================================================
    //  The types
    // =========================================================================

    /**
     * A sealed interface: the list of implementations is fixed and known to the compiler.
     *
     * <p>`permits` may be omitted when every implementation is in the same file, as here.
     * It is spelled out to show what is happening.
     */
    sealed interface Shape permits Circle, Rect, Triangle {

        /** Abstract: every shape must supply its own. */
        double area();

        /** Default: written once here, inherited by all three shapes. */
        default String summary() {
            return getClass().getSimpleName()
                    + " has area " + String.format(Locale.ROOT, "%.2f", area());
        }
    }

    // Records may implement interfaces. `public` is required: interface methods are
    // public, and an implementation may never narrow visibility.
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

    /** Two possible answers, and no third one. */
    sealed interface Result permits Ok, Err {
    }

    record Ok(int value) implements Result {
    }

    record Err(String message) implements Result {
    }

    /** Comparable is an interface from the library -- implementing it joins a contract
     *  that Collections.sort, TreeMap and Comparator.naturalOrder() already understand. */
    record Version(int major, int minor) implements Comparable<Version> {

        @Override
        public int compareTo(Version other) {
            int byMajor = Integer.compare(major, other.major);
            // Only look at the minor number when the major numbers tie.
            return byMajor != 0 ? byMajor : Integer.compare(minor, other.minor);
            // Integer.compare, not subtraction: `major - other.major` overflows for
            // large values and silently returns the wrong sign.
        }

        @Override
        public String toString() {
            // A record generates toString, but you may override it when you want another
            // format -- here "1.2" rather than "Version[major=1, minor=2]".
            return major + "." + minor;
        }
    }

    record Point(double x, double y) {
    }

    record Line(Point start, Point end) {
    }
}
