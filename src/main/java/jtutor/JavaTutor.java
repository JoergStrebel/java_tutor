package jtutor;

/**
 * Test-support plumbing for the Java tutor drills.
 *
 * <p>Every step's test class begins with one line like this:
 *
 * <pre>{@code
 * static final Drills m = JavaTutor.load(new Exercises(), new Solutions());
 * }</pre>
 *
 * <p>{@link #load} normally returns <em>your</em> {@code Exercises}, so the tests always
 * check your work. Running the build with {@code -Djtutor.solutions=true} makes it return
 * the reference {@code Solutions} instead -- that is how the reference answers are checked
 * against the very same tests.
 *
 * <p>You do not need to understand this file to do the tutorial. Come back to it after
 * step 8, when generics ({@code <T>}) and interfaces will both make sense.
 */
public final class JavaTutor {

    /** No instances: this class is a holder for one static method. */
    private JavaTutor() {
    }

    /**
     * Returns {@code solutions} when the system property {@code jtutor.solutions} is
     * {@code "true"}, and {@code exercises} otherwise.
     *
     * <p>The {@code <T>} is a type parameter: whatever type you pass in, you get the same
     * type back. Because both arguments are declared as the step's {@code Drills}
     * interface, the test can call the six drill methods on the result without caring
     * which of the two implementations it actually got.
     *
     * @param exercises the student's implementation
     * @param solutions the reference implementation
     * @param <T>       the step's {@code Drills} interface
     * @return one of the two, depending on the system property
     */
    public static <T> T load(T exercises, T solutions) {
        return Boolean.getBoolean("jtutor.solutions") ? solutions : exercises;
    }
}
