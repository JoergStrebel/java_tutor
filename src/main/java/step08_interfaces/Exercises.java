package step08_interfaces;

import java.util.List;

/**
 * Step 8 drills -- interfaces, sealed types and pattern matching.
 *
 * <p>Like step 7, you declare the types as well as the methods. Put them at the bottom,
 * where the marker is.
 *
 * <p>Every drill takes plain values and builds the objects itself. That keeps the
 * {@code Drills} contract simple; the type hierarchies are your business.
 *
 * <p>Run {@code mvn -q test -Dtest=Step08Test} after each one.
 */
public class Exercises implements Drills {

    /**
     * Compute the area of a shape.
     *
     * <pre>
     * area("circle", 2, 0)     ->  12.566370614359172   (pi * r * r)
     * area("rect", 3, 4)       ->  12.0
     * area("triangle", 3, 4)   ->  6.0                  (base * height / 2)
     * area("hexagon", 1, 1)    ->  throws IllegalArgumentException
     * </pre>
     *
     * Practise: a SEALED interface plus an exhaustive switch with RECORD PATTERNS.
     *
     * <pre>{@code
     * sealed interface Shape permits Circle, Rect, Triangle { }
     * record Circle(double radius) implements Shape { }
     * record Rect(double width, double height) implements Shape { }
     * record Triangle(double base, double height) implements Shape { }
     * }</pre>
     *
     * <p>{@code sealed} means "these three are the only shapes there will ever be". The
     * compiler then knows the full list, so a switch covering all three is EXHAUSTIVE and
     * needs no {@code default} arm:
     *
     * <pre>{@code
     * return switch (shape) {
     *     case Circle(double r) -> Math.PI * r * r;
     *     case Rect(double w, double h) -> w * h;
     *     case Triangle(double b, double h) -> b * h / 2;
     * };
     * }</pre>
     *
     * <p>{@code case Circle(double r)} is a record pattern: it matches a Circle AND takes
     * it apart, binding the component to {@code r} in one step.
     *
     * <p>Leaving out {@code default} is the point. Add a fourth shape later and this switch
     * stops compiling -- the compiler shows you every place that needs updating, instead of
     * a {@code default} arm silently returning a wrong answer.
     *
     * <p>Write a small helper that turns {@code kind} plus the two numbers into a
     * {@code Shape}, throwing {@code IllegalArgumentException} for an unknown kind. All
     * three drills below need it.
     */
    @Override
    public double area(String kind, double a, double b) {
        throw new UnsupportedOperationException("area");
    }

    /**
     * Describe a shape in words.
     *
     * <pre>
     * describeShape("circle", 2, 0)    ->  "a circle of radius 2.0"
     * describeShape("rect", 3, 4)      ->  "a 3.0 by 4.0 rectangle"
     * describeShape("rect", 3, 3)      ->  "a square of side 3.0"
     * describeShape("triangle", 3, 4)  ->  "a triangle with base 3.0 and height 4.0"
     * </pre>
     *
     * Practise: a {@code when} guard on a record pattern.
     *
     * <p>A square is just a Rect whose sides are equal, so it needs no type of its own --
     * only an extra arm, placed BEFORE the general rectangle arm:
     *
     * <pre>{@code
     * case Rect(double w, double h) when w == h -> "a square of side " + w;
     * case Rect(double w, double h)             -> "a " + w + " by " + h + " rectangle";
     * }</pre>
     *
     * <p>Note that a guarded arm never counts towards exhaustiveness -- the compiler cannot
     * know whether the guard will ever be true. That is why the unguarded Rect arm must
     * still be there.
     *
     * <p>A {@code double} pasted into a String always renders with a dot and at least one
     * decimal ({@code 3.0}), on every machine. Only {@code String.format} needs a Locale.
     */
    @Override
    public String describeShape(String kind, double a, double b) {
        throw new UnsupportedOperationException("describeShape");
    }

    /**
     * Summarise a shape using a method the interface provides.
     *
     * <pre>
     * summary("rect", 3, 4)      ->  "Rect has area 12.00"
     * summary("circle", 2, 0)    ->  "Circle has area 12.57"
     * summary("triangle", 3, 4)  ->  "Triangle has area 6.00"
     * </pre>
     *
     * Practise: an abstract method plus a {@code default} method on an interface -- the
     * OBJECT-ORIENTED way of doing what drill 1 did with a switch.
     *
     * <pre>{@code
     * sealed interface Shape permits Circle, Rect, Triangle {
     *     double area();                        // abstract: each shape must supply it
     *
     *     default String summary() {            // default: written once, shared by all
     *         return getClass().getSimpleName()
     *                 + " has area " + String.format(Locale.ROOT, "%.2f", area());
     *     }
     * }
     * }</pre>
     *
     * <p>Each record then implements {@code area()} for itself. Note the {@code public}:
     * interface methods are public, and an implementation may not reduce visibility.
     *
     * <p>Now you have both styles in front of you. Which to use?
     * <ul>
     *   <li><b>Interface method</b> when the behaviour belongs to the type and every
     *       implementation should carry it. Adding a new shape needs no changes elsewhere.
     *   <li><b>Switch over a sealed type</b> when the behaviour belongs to the caller --
     *       rendering, exporting, one report out of many. Adding an operation needs no
     *       changes to the shapes.
     * </ul>
     * You will use both. Neither is the "right" one.
     */
    @Override
    public String summary(String kind, double a, double b) {
        throw new UnsupportedOperationException("summary");
    }

    /**
     * Divide, reporting success or failure as a VALUE rather than an exception.
     *
     * <pre>
     * divideResult(10, 2)  ->  "Ok[5]"
     * divideResult(7, 2)   ->  "Ok[3]"
     * divideResult(1, 0)   ->  "Err[cannot divide by zero]"
     * </pre>
     *
     * Practise: a sealed type used as a RESULT -- two possible shapes of answer, both
     * ordinary objects.
     *
     * <pre>{@code
     * sealed interface Result permits Ok, Err { }
     * record Ok(int value) implements Result { }
     * record Err(String message) implements Result { }
     * }</pre>
     *
     * <p>Compute a {@code Result}, then turn it into text with an exhaustive switch. No
     * {@code default}: {@code Ok} and {@code Err} are the only possibilities, and the
     * compiler knows it.
     *
     * <p>This is the same problem step 6 solved by throwing an exception. Here the failure
     * is a value you can return, store in a list or pass around -- and the compiler makes
     * sure you handle it. Step 9's {@code Optional} is this idea, already built for you.
     */
    @Override
    public String divideResult(int a, int b) {
        throw new UnsupportedOperationException("divideResult");
    }

    /**
     * Sort version strings correctly -- by number, not alphabetically.
     *
     * <pre>
     * sortVersions(List.of("1.10", "1.2", "2.0"))  ->  ["1.2", "1.10", "2.0"]
     * sortVersions(List.of("2.0", "1.0"))          ->  ["1.0", "2.0"]
     * sortVersions(List.of())                      ->  []
     * </pre>
     *
     * <p>Note that plain text sorting gets this wrong: as Strings, {@code "1.10"} comes
     * before {@code "1.2"}, because {@code '1'} sorts before {@code '2'}.
     *
     * Practise: implementing an interface the library gives you, {@code Comparable}.
     *
     * <pre>{@code
     * record Version(int major, int minor) implements Comparable<Version> {
     *     public int compareTo(Version other) { ... }
     * }
     * }</pre>
     *
     * <p>{@code compareTo} returns a negative number when {@code this} sorts first, zero
     * when they tie, positive when it sorts later. Do not write {@code this.major -
     * other.major} -- that overflows for large values. Use {@code Integer.compare(a, b)},
     * which is the same idea done safely.
     *
     * <p>Implementing {@code Comparable} makes the type work with
     * {@code Collections.sort}, {@code List.sort(null)}, {@code TreeMap} and
     * {@code Comparator.naturalOrder()} -- all for free. That is what an interface buys
     * you: joining a contract the whole library already understands.
     *
     * <p>Parse with {@code split("\\.")} -- remember the dot must be escaped in a regex.
     * Give {@code Version} a {@code toString} so you can turn the sorted list back into
     * Strings.
     */
    @Override
    public List<String> sortVersions(List<String> versions) {
        throw new UnsupportedOperationException("sortVersions");
    }

    /**
     * Classify the line between two points.
     *
     * <pre>
     * describeLine(0, 0, 0, 5)  ->  "vertical"
     * describeLine(0, 0, 5, 0)  ->  "horizontal"
     * describeLine(0, 0, 3, 4)  ->  "diagonal"
     * describeLine(2, 2, 2, 2)  ->  "a point"
     * </pre>
     *
     * Practise: NESTED record patterns -- taking apart a record inside a record, in one
     * pattern.
     *
     * <pre>{@code
     * record Point(double x, double y) { }
     * record Line(Point start, Point end) { }
     *
     * return switch (line) {
     *     case Line(Point(double x1, double y1), Point(double x2, double y2))
     *             when x1 == x2 && y1 == y2 -> "a point";
     *     ...
     * };
     * }</pre>
     *
     * <p>One pattern reaches two levels down and binds all four coordinates. Without record
     * patterns this is four accessor calls and a lot of noise.
     *
     * <p>Mind the order: "a point" must be tested before "vertical", because a
     * zero-length line satisfies both.
     */
    @Override
    public String describeLine(double x1, double y1, double x2, double y2) {
        throw new UnsupportedOperationException("describeLine");
    }

    // =========================================================================
    //  Declare your types below: Shape + Circle/Rect/Triangle, Result + Ok/Err,
    //  Version, and Point + Line.
    // =========================================================================

}
