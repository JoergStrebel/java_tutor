package step09_optional;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Step 9 drills -- Optional.
 *
 * <p>An {@code Optional<T>} is a box that holds either one {@code T} or nothing. Its job is
 * to move "there might be no answer here" out of your head and into the type system, where
 * the compiler can help.
 *
 * <p><b>The rule for this whole step: never call {@code get()}, and never call
 * {@code isPresent()} followed by {@code get()}.</b> Every drill can be written without
 * them, and doing so is exactly the habit being drilled.
 *
 * <p>Run {@code mvn -q test -Dtest=Step09Test} after each one.
 */
public class Exercises implements Drills {

    /**
     * Look up a user by id.
     *
     * <pre>
     * findUser(Map.of("u1", "Ada"), "u1")  ->  Optional[Ada]
     * findUser(Map.of("u1", "Ada"), "u9")  ->  Optional.empty
     * findUser(Map.of(), "u1")             ->  Optional.empty
     * </pre>
     *
     * Practise: {@code Optional.ofNullable} -- the bridge from the old null-returning world
     * to this one.
     *
     * <pre>{@code
     * Optional.ofNullable(users.get(id))
     * }</pre>
     *
     * <p>{@code Map.get} returns {@code null} when the key is absent.
     * {@code Optional.ofNullable} turns that {@code null} into an empty Optional and any
     * other value into a full one. It is one line, and it is how you wrap almost every
     * library method that predates Optional.
     *
     * <p>The three factory methods:
     * <ul>
     *   <li>{@code Optional.of(x)} -- x must NOT be null, or it throws immediately
     *   <li>{@code Optional.ofNullable(x)} -- null becomes empty
     *   <li>{@code Optional.empty()} -- definitely nothing
     * </ul>
     */
    @Override
    public Optional<String> findUser(Map<String, String> users, String id) {
        throw new UnsupportedOperationException("findUser");
    }

    /**
     * Find the first word of at least {@code minLength} characters.
     *
     * <pre>
     * firstLongWord(List.of("a", "bb", "ccc"), 2)  ->  Optional[bb]
     * firstLongWord(List.of("a", "bb"), 5)         ->  Optional.empty
     * firstLongWord(List.of(), 1)                  ->  Optional.empty
     * </pre>
     *
     * Practise: RETURNING an Optional from a search, instead of returning null.
     *
     * <p>Write the loop from step 3, but return {@code Optional.of(word)} on a hit and
     * {@code Optional.empty()} after the loop. Compare with step 5's {@code topKey}, which
     * returned {@code null}: the caller of that one had to remember to check, and the
     * compiler said nothing if they forgot. Here they cannot forget, because they have to
     * open the box to get at the value.
     */
    @Override
    public Optional<String> firstLongWord(List<String> words, int minLength) {
        throw new UnsupportedOperationException("firstLongWord");
    }

    /**
     * Turn an optional name into a display name, in capitals.
     *
     * <pre>
     * displayName(Optional.of("ada"))  ->  "ADA"
     * displayName(Optional.empty())    ->  "ANONYMOUS"
     * displayName(Optional.of(""))     ->  ""
     * </pre>
     *
     * Practise: {@code map} then {@code orElse} -- the two-step move you will write more
     * than any other.
     *
     * <pre>{@code
     * name.map(String::toUpperCase).orElse("ANONYMOUS");
     * }</pre>
     *
     * <p>{@code map} applies a function to the value IF there is one, and does nothing at
     * all if the box is empty -- so no null check is needed anywhere. {@code orElse} then
     * opens the box, supplying the fallback when it is empty.
     *
     * <p>Compare the version you must NOT write:
     *
     * <pre>{@code
     * if (name.isPresent()) {          // this is just a null check wearing a hat
     *     return name.get().toUpperCase();
     * } else {
     *     return "ANONYMOUS";
     * }
     * }</pre>
     *
     * <p>{@code orElse} versus {@code orElseGet}: {@code orElse(expensive())} evaluates its
     * argument every time, even when the Optional is full. {@code orElseGet(() ->
     * expensive())} only runs it when actually needed. For a constant like
     * {@code "ANONYMOUS"} it makes no difference; for anything computed, prefer
     * {@code orElseGet}.
     */
    @Override
    public String displayName(Optional<String> name) {
        throw new UnsupportedOperationException("displayName");
    }

    /**
     * Parse an age, accepting only valid non-negative numbers.
     *
     * <pre>
     * parseAge("42")   ->  Optional[42]
     * parseAge("0")    ->  Optional[0]
     * parseAge("abc")  ->  Optional.empty
     * parseAge("-1")   ->  Optional.empty     (a negative age is not valid)
     * parseAge(null)   ->  Optional.empty
     * parseAge("")     ->  Optional.empty
     * </pre>
     *
     * Practise: turning a failure into an empty Optional, then {@code filter}.
     *
     * <p>Two things to handle. The parse may throw -- wrap it in a try/catch as in step 6
     * and return {@code Optional.empty()} from the catch. And the value may be out of
     * range -- that is {@code filter}'s job:
     *
     * <pre>{@code
     * Optional.of(value).filter(age -> age >= 0)
     * }</pre>
     *
     * <p>{@code filter} keeps the value if the test passes and empties the box if it does
     * not. An already-empty Optional stays empty. So "parsed, and non-negative" reads as
     * one chain with no branching.
     */
    @Override
    public Optional<Integer> parseAge(String text) {
        throw new UnsupportedOperationException("parseAge");
    }

    /**
     * Find a user's city, going through two lookups: id to country code, code to city name.
     *
     * <pre>
     * userToCode = {"u1": "DE"}
     * codeToCity = {"DE": "Berlin"}
     *
     * cityOfUser(userToCode, codeToCity, "u1")  ->  Optional[Berlin]
     * cityOfUser(userToCode, codeToCity, "u9")  ->  Optional.empty   (no such user)
     * </pre>
     *
     * <p>And with {@code userToCode = {"u1": "XX"}} but no {@code "XX"} in
     * {@code codeToCity}, the answer is also {@code Optional.empty} -- the user exists but
     * their code does not resolve.
     *
     * Practise: {@code flatMap}, for chaining a lookup that may itself find nothing.
     *
     * <pre>{@code
     * Optional.ofNullable(userToCode.get(id))
     *         .flatMap(code -> Optional.ofNullable(codeToCity.get(code)));
     * }</pre>
     *
     * <p><b>{@code map} versus {@code flatMap}</b> is the one piece of Optional that needs
     * real thought. Your function returns an {@code Optional<String>}:
     * <ul>
     *   <li>{@code map} would wrap that result again, giving
     *       {@code Optional<Optional<String>>} -- a box in a box, which is useless
     *   <li>{@code flatMap} expects the function to return an Optional and keeps it flat,
     *       giving {@code Optional<String>}
     * </ul>
     * The rule: if the function you are passing returns a plain value, use {@code map}. If
     * it returns an Optional, use {@code flatMap}.
     *
     * <p>Notice that nothing in the chain checks for null or for emptiness. Either step
     * finding nothing short-circuits the whole expression to empty. Written with null
     * checks this is two nested ifs.
     */
    @Override
    public Optional<String> cityOfUser(Map<String, String> userToCode,
                                       Map<String, String> codeToCity,
                                       String id) {
        throw new UnsupportedOperationException("cityOfUser");
    }

    /**
     * Look up a user, or fail loudly.
     *
     * <pre>
     * requireUser(Map.of("u1", "Ada"), "u1")  ->  "Ada"
     * requireUser(Map.of("u1", "Ada"), "u9")  ->  throws NoSuchElementException
     *                                             with the message "no user with id u9"
     * </pre>
     *
     * Practise: {@code orElseThrow}, for when the absence really is an error.
     *
     * <pre>{@code
     * .orElseThrow(() -> new NoSuchElementException("no user with id " + id))
     * }</pre>
     *
     * <p>Optional does not mean "never throw". It means the decision is yours and is
     * visible in the code. Some callers can carry on without a value; this one cannot, and
     * says so.
     *
     * <p>The {@code () -> } part is a lambda -- step 10's subject. Here it means "build
     * this exception, but only if you actually need it". The no-argument
     * {@code orElseThrow()} exists too, but it throws a bare
     * {@code NoSuchElementException("No value present")}, which tells whoever is debugging
     * nothing at all. Always pass a message.
     */
    @Override
    public String requireUser(Map<String, String> users, String id) {
        throw new UnsupportedOperationException("requireUser");
    }
}
