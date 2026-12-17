package step09_optional;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

/** Step 9 reference solutions. */
public class Solutions implements Drills {

    @Override
    public Optional<String> findUser(Map<String, String> users, String id) {
        // Map.get returns null for an absent key. ofNullable turns that into empty and
        // anything else into a full Optional. This one line is how you wrap essentially
        // every library method written before Optional existed.
        return Optional.ofNullable(users.get(id));
    }

    @Override
    public Optional<String> firstLongWord(List<String> words, int minLength) {
        for (String word : words) {
            if (word.length() >= minLength) {
                return Optional.of(word);      // of() -- we know it is not null
            }
        }
        return Optional.empty();               // no match: say so in the type
        // Compare step 5's topKey, which returned null. A caller of that had to REMEMBER
        // to check. A caller of this one cannot forget: they must open the box.
    }

    @Override
    public String displayName(Optional<String> name) {
        // map applies the function only if there is a value; orElse supplies the fallback
        // when there is not. No branch, no null check, no get().
        return name.map(String::toUpperCase).orElse("ANONYMOUS");

        // orElse vs orElseGet: orElse's argument is evaluated even when the Optional is
        // full. For the constant "ANONYMOUS" that costs nothing. If the fallback were a
        // database call, orElseGet(() -> lookup()) would be the right choice.
    }

    @Override
    public Optional<Integer> parseAge(String text) {
        try {
            int age = Integer.parseInt(text.strip());
            // filter keeps the value if the test passes, and empties the box if not.
            // "parsed successfully AND non-negative" as one expression.
            return Optional.of(age).filter(value -> value >= 0);
        } catch (NumberFormatException | NullPointerException e) {
            // A failure to parse is simply "no answer" -- exactly what empty means.
            return Optional.empty();
        }
    }

    @Override
    public Optional<String> cityOfUser(Map<String, String> userToCode,
                                       Map<String, String> codeToCity,
                                       String id) {
        // flatMap, not map: the function returns an Optional<String>, and map would wrap
        // it a second time into Optional<Optional<String>>.
        //
        // Either lookup finding nothing short-circuits the whole chain to empty. There is
        // not a single null check here; written the old way this is two nested ifs.
        return Optional.ofNullable(userToCode.get(id))
                .flatMap(code -> Optional.ofNullable(codeToCity.get(code)));
    }

    @Override
    public String requireUser(Map<String, String> users, String id) {
        return findUser(users, id)
                // The lambda builds the exception only if it is actually needed.
                // Always pass a message: the no-argument orElseThrow() produces a bare
                // "No value present", which helps nobody at 3am.
                .orElseThrow(() -> new NoSuchElementException("no user with id " + id));
    }
}
