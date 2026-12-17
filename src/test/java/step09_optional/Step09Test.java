package step09_optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import jtutor.JavaTutor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests for step 9. Run with: {@code mvn -q test -Dtest=Step09Test} */
class Step09Test {

    static final Drills m = JavaTutor.load(new Exercises(), new Solutions());

    private static final Map<String, String> USERS = Map.of("u1", "Ada", "u2", "Grace");

    @Test
    @DisplayName("drill 1 - findUser")
    void drill1FindUser() {
        assertEquals(Optional.of("Ada"), m.findUser(USERS, "u1"), "a user who exists");
        assertEquals(Optional.of("Grace"), m.findUser(USERS, "u2"), "another one");
        assertEquals(Optional.empty(), m.findUser(USERS, "u9"),
                "an absent key must give empty, not null and not a crash");
        assertEquals(Optional.empty(), m.findUser(Map.of(), "u1"), "an empty map");
    }

    @Test
    @DisplayName("drill 2 - firstLongWord")
    void drill2FirstLongWord() {
        assertEquals(Optional.of("bb"), m.firstLongWord(List.of("a", "bb", "ccc"), 2),
                "the FIRST match, not the longest");
        assertEquals(Optional.of("ccc"), m.firstLongWord(List.of("a", "bb", "ccc"), 3),
                "only one is long enough");
        assertEquals(Optional.empty(), m.firstLongWord(List.of("a", "bb"), 5), "no match");
        assertEquals(Optional.empty(), m.firstLongWord(List.of(), 1), "no words at all");
        assertEquals(Optional.of("a"), m.firstLongWord(List.of("a"), 1),
                "minLength is inclusive: length 1 satisfies >= 1");
    }

    @Test
    @DisplayName("drill 3 - displayName")
    void drill3DisplayName() {
        assertEquals("ADA", m.displayName(Optional.of("ada")), "present -> upper case");
        assertEquals("ANONYMOUS", m.displayName(Optional.empty()), "empty -> the fallback");
        assertEquals("", m.displayName(Optional.of("")),
                "an empty STRING is still a value -- do not confuse it with an empty Optional");
        assertEquals("GRACE", m.displayName(Optional.of("Grace")), "mixed case in");
    }

    @Test
    @DisplayName("drill 4 - parseAge")
    void drill4ParseAge() {
        assertEquals(Optional.of(42), m.parseAge("42"), "a plain number");
        assertEquals(Optional.of(0), m.parseAge("0"), "zero is a valid age");
        assertEquals(Optional.of(7), m.parseAge("  7 "), "surrounding whitespace is fine");
        assertEquals(Optional.empty(), m.parseAge("abc"), "not a number -> empty");
        assertEquals(Optional.empty(), m.parseAge("-1"), "negative -> filtered away");
        assertEquals(Optional.empty(), m.parseAge(""), "empty text -> empty");
        assertEquals(Optional.empty(), m.parseAge(null), "null -> empty, not a crash");
    }

    @Test
    @DisplayName("drill 5 - cityOfUser")
    void drill5CityOfUser() {
        Map<String, String> userToCode = Map.of("u1", "DE", "u2", "FR", "u3", "XX");
        Map<String, String> codeToCity = Map.of("DE", "Berlin", "FR", "Paris");

        assertEquals(Optional.of("Berlin"), m.cityOfUser(userToCode, codeToCity, "u1"),
                "both lookups succeed");
        assertEquals(Optional.of("Paris"), m.cityOfUser(userToCode, codeToCity, "u2"),
                "and again");
        assertEquals(Optional.empty(), m.cityOfUser(userToCode, codeToCity, "u9"),
                "no such user -> the chain short-circuits at the first step");
        assertEquals(Optional.empty(), m.cityOfUser(userToCode, codeToCity, "u3"),
                "the user exists but the code does not resolve -> empty at the SECOND step");
        assertEquals(Optional.empty(), m.cityOfUser(Map.of(), Map.of(), "u1"), "both empty");
    }

    @Test
    @DisplayName("drill 6 - requireUser")
    void drill6RequireUser() {
        assertEquals("Ada", m.requireUser(USERS, "u1"), "present -> the plain value");
        assertEquals("Grace", m.requireUser(USERS, "u2"), "and again");

        NoSuchElementException thrown = assertThrows(NoSuchElementException.class,
                () -> m.requireUser(USERS, "u9"),
                "an absent user must throw NoSuchElementException");
        assertEquals("no user with id u9", thrown.getMessage(),
                "the message must name the id -- pass a supplier to orElseThrow");

        assertTrue(assertThrows(NoSuchElementException.class,
                () -> m.requireUser(Map.of(), "abc")).getMessage().contains("abc"),
                "the id belongs in the message whatever it is");
    }
}
