package step09_optional;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Step 9 examples -- run me with:
 *
 * <pre>
 * java src/main/java/step09_optional/Examples.java
 * </pre>
 */
public class Examples {

    public static void main(String[] args) {

        // --- The problem Optional exists to solve --------------------------------------

        Map<String, String> users = Map.of("u1", "Ada", "u2", "Grace");

        String missing = users.get("u9");            // null, and nothing warned you
        System.out.println("users.get(\"u9\") = " + missing);
        try {
            System.out.println(missing.length());    // the classic crash
        } catch (NullPointerException e) {
            System.out.println("  .length() on it -> NullPointerException");
            System.out.println("  message: " + e.getMessage());
        }
        System.out.println();
        System.out.println("The type said String. It lied. That is the whole problem.");
        System.out.println();

        // --- Making an Optional -----------------------------------------------------------

        Optional<String> full = Optional.of("Ada");
        Optional<String> empty = Optional.empty();
        Optional<String> maybe = Optional.ofNullable(users.get("u9"));

        System.out.println("Optional.of(\"Ada\")      = " + full);
        System.out.println("Optional.empty()       = " + empty);
        System.out.println("ofNullable(null)       = " + maybe);

        try {
            Optional.of(users.get("u9"));            // of() rejects null loudly
        } catch (NullPointerException e) {
            System.out.println("Optional.of(null)      -> NullPointerException (use ofNullable)");
        }
        System.out.println();

        // --- Getting the value out ---------------------------------------------------------

        System.out.println("full.orElse(\"?\")            = " + full.orElse("?"));
        System.out.println("empty.orElse(\"?\")           = " + empty.orElse("?"));
        System.out.println("empty.orElseGet(() -> \"lazy\")= " + empty.orElseGet(() -> "lazy"));
        System.out.println("empty.or(-> Optional.of(\"x\"))= " + empty.or(() -> Optional.of("x")));
        System.out.println();

        // orElse evaluates its argument ALWAYS; orElseGet only when needed.
        System.out.println("full.orElse(expensive())          :");
        System.out.println("   -> " + full.orElse(expensive()));
        System.out.println("full.orElseGet(Examples::expensive):");
        System.out.println("   -> " + full.orElseGet(Examples::expensive));
        System.out.println("   ^ expensive() ran only for orElse -- and its result was");
        System.out.println("     thrown away, because the Optional was full all along.");
        System.out.println();

        // --- map, filter, flatMap ------------------------------------------------------------

        System.out.println("full.map(String::toUpperCase)  = " + full.map(String::toUpperCase));
        System.out.println("empty.map(String::toUpperCase) = " + empty.map(String::toUpperCase)
                + "   <- the function never ran");
        System.out.println();

        System.out.println("of(5).filter(n -> n > 3)  = " + Optional.of(5).filter(n -> n > 3));
        System.out.println("of(2).filter(n -> n > 3)  = " + Optional.of(2).filter(n -> n > 3)
                + "   <- filtered away");
        System.out.println();

        // map wraps, flatMap keeps it flat.
        Map<String, String> codes = Map.of("u1", "DE");
        Map<String, String> cities = Map.of("DE", "Berlin");

        Optional<Optional<String>> nested = Optional.ofNullable(codes.get("u1"))
                .map(code -> Optional.ofNullable(cities.get(code)));
        Optional<String> flat = Optional.ofNullable(codes.get("u1"))
                .flatMap(code -> Optional.ofNullable(cities.get(code)));

        System.out.println("with map     : " + nested + "   <- a box in a box, useless");
        System.out.println("with flatMap : " + flat + "            <- what you wanted");
        System.out.println();
        System.out.println("Rule: function returns a plain value -> map.");
        System.out.println("      function returns an Optional   -> flatMap.");
        System.out.println();

        // A chain short-circuits the moment anything is empty:
        System.out.println("unknown user  : " + Optional.ofNullable(codes.get("u9"))
                .flatMap(code -> Optional.ofNullable(cities.get(code))));
        System.out.println("unknown code  : " + Optional.ofNullable(Map.of("u1", "XX").get("u1"))
                .flatMap(code -> Optional.ofNullable(cities.get(code))));
        System.out.println();

        // --- Doing something, rather than returning something -----------------------------------

        full.ifPresent(name -> System.out.println("ifPresent        : hello " + name));
        empty.ifPresent(name -> System.out.println("never printed"));

        empty.ifPresentOrElse(
                name -> System.out.println("found " + name),
                () -> System.out.println("ifPresentOrElse  : nobody there"));
        System.out.println();

        // --- orElseThrow ---------------------------------------------------------------------------

        try {
            empty.orElseThrow(() -> new NoSuchElementException("no user with id u9"));
        } catch (NoSuchElementException e) {
            System.out.println("orElseThrow      : " + e.getMessage());
        }
        try {
            empty.orElseThrow();                     // the no-argument form
        } catch (NoSuchElementException e) {
            System.out.println("orElseThrow()    : " + e.getMessage() + "   <- unhelpful");
        }
        System.out.println();

        // --- THE ANTI-PATTERN ------------------------------------------------------------------------

        Optional<String> name = Optional.of("ada");

        // Do NOT write this. It is a null check wearing a costume: same branching, same
        // chance of forgetting, plus a wrapper object for nothing.
        String bad;
        if (name.isPresent()) {
            bad = name.get().toUpperCase();
        } else {
            bad = "ANONYMOUS";
        }

        // Write this instead. One line, no branch, and get() cannot throw because it is
        // never called.
        String good = name.map(String::toUpperCase).orElse("ANONYMOUS");

        System.out.println("isPresent/get version : " + bad);
        System.out.println("map/orElse version    : " + good);
        System.out.println();
        System.out.println("If you have typed .get(), stop and look for map/filter/orElse.");
        System.out.println("In this whole tutorial there is never a good reason to call it.");
        System.out.println();

        // --- Where Optional does NOT belong ------------------------------------------------------------

        System.out.println("Use Optional as a RETURN type. Do not use it for:");
        System.out.println("  - fields          (an Optional field is just a nullable field, boxed)");
        System.out.println("  - method parameters (write two overloads instead)");
        System.out.println("  - collections     (an empty List already means 'nothing')");
        System.out.println();

        // --- The bridge to step 10 ---------------------------------------------------------------------

        List<String> words = List.of("a", "bb", "ccc");
        Optional<String> firstLong = words.stream().filter(w -> w.length() >= 2).findFirst();
        Optional<String> longest = words.stream().max(java.util.Comparator.comparingInt(String::length));

        System.out.println("stream().findFirst() -> " + firstLong);
        System.out.println("stream().max(...)    -> " + longest);
        System.out.println("Streams hand you Optionals all the time. That is step 10.");
    }

    private static String expensive() {
        System.out.println("      (expensive() was called)");
        return "computed";
    }
}
