package step06_methods;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import jtutor.JavaTutor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** Tests for step 6. Run with: {@code mvn -q test -Dtest=Step06Test} */
class Step06Test {

    static final Drills m = JavaTutor.load(new Exercises(), new Solutions());

    /** JUnit creates a fresh empty directory here and deletes it afterwards. */
    @TempDir
    Path tempDir;

    @Test
    @DisplayName("drill 1 - sumAll")
    void drill1SumAll() {
        assertEquals(6, m.sumAll(1, 2, 3), "three arguments");
        assertEquals(42, m.sumAll(42), "one argument");
        assertEquals(0, m.sumAll(), "no arguments at all -> an empty array, not null");
        assertEquals(0, m.sumAll(-5, 5), "negatives cancel");
        assertEquals(10, m.sumAll(new int[] {1, 2, 3, 4}),
                "an array can be passed directly to a varargs parameter");
    }

    @Test
    @DisplayName("drill 2 - join (both overloads)")
    void drill2Join() {
        assertEquals("a b", m.join("a", "b"), "the two-argument form uses a space");
        assertEquals("a-b", m.join("a", "b", "-"), "the three-argument form uses the separator");
        assertEquals("ab", m.join("a", "b", ""), "an empty separator joins them directly");
        assertEquals("a, b", m.join("a", "b", ", "), "a multi-character separator");
        assertEquals(" ", m.join("", ""), "two empty strings still get their separator");
    }

    @Test
    @DisplayName("drill 3 - factorial")
    void drill3Factorial() {
        assertEquals(1, m.factorial(0), "0! is 1 by definition -- the base case");
        assertEquals(1, m.factorial(1), "1! is 1");
        assertEquals(120, m.factorial(5), "5! = 120");
        assertEquals(3628800, m.factorial(10), "10! = 3628800");
        assertEquals(2432902008176640000L, m.factorial(20),
                "20! is the largest factorial that fits in a long");

        assertThrows(IllegalArgumentException.class, () -> m.factorial(-1),
                "a negative argument must be rejected, not looped over forever");
    }

    @Test
    @DisplayName("drill 4 - parseIntOrDefault")
    void drill4ParseIntOrDefault() {
        assertEquals(42, m.parseIntOrDefault("42", 0), "a plain number");
        assertEquals(7, m.parseIntOrDefault("  7 ", 0), "surrounding whitespace is fine");
        assertEquals(-3, m.parseIntOrDefault("-3", 0), "negative numbers parse");
        assertEquals(-1, m.parseIntOrDefault("abc", -1), "not a number -> the fallback");
        assertEquals(5, m.parseIntOrDefault("", 5), "empty -> the fallback");
        assertEquals(9, m.parseIntOrDefault(null, 9), "null -> the fallback, not a crash");
        assertEquals(4, m.parseIntOrDefault("3.5", 4), "3.5 is not an int -> the fallback");
    }

    @Test
    @DisplayName("drill 5 - readOrEmpty")
    void drill5ReadOrEmpty() throws IOException {
        Path existing = tempDir.resolve("hello.txt");
        Files.writeString(existing, "line one\nline two\n");

        assertEquals("line one\nline two\n", m.readOrEmpty(existing),
                "the whole file, newlines included");

        assertEquals("", m.readOrEmpty(tempDir.resolve("does-not-exist.txt")),
                "a missing file is a normal outcome here -- return \"\", do not throw");

        Path empty = tempDir.resolve("empty.txt");
        Files.writeString(empty, "");
        assertEquals("", m.readOrEmpty(empty), "an existing but empty file also reads as \"\"");
    }

    @Test
    @DisplayName("drill 6 - divide")
    void drill6Divide() throws DivisionByZeroException {
        assertEquals(5, m.divide(10, 2), "10 / 2");
        assertEquals(3, m.divide(7, 2), "integer division truncates towards zero");
        assertEquals(-5, m.divide(-10, 2), "negatives divide normally");

        DivisionByZeroException thrown = assertThrows(DivisionByZeroException.class,
                () -> m.divide(1, 0),
                "dividing by zero must throw your custom exception");
        assertTrue(thrown.getMessage() != null && !thrown.getMessage().isBlank(),
                "give the exception a useful message -- that is the whole point of it");
    }
}
