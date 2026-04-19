package arena.support;

import java.util.ArrayList;
import java.util.List;

/**
 * Tiny stand-alone test harness so we don't depend on JUnit.
 *
 * Each test class exposes `public static void runAll(TestRunner r)`, which
 * calls `r.run("name", () -> ...)` for every test. Failures are collected
 * and a summary is printed by {@link arena.AllTests}.
 */
public class TestRunner {

    public interface Test {
        void run() throws Throwable;
    }

    private int passed = 0;
    private int failed = 0;
    private final List<String> failures = new ArrayList<>();
    private String currentClass = "";

    public void startClass(String name) {
        this.currentClass = name;
        System.out.println("\n[" + name + "]");
    }

    public void run(String name, Test t) {
        try {
            t.run();
            passed++;
            System.out.println("  ok   " + name);
        } catch (AssertionError e) {
            failed++;
            String msg = currentClass + "." + name + " :: " + e.getMessage();
            failures.add(msg);
            System.out.println("  FAIL " + name + " -- " + e.getMessage());
        } catch (Throwable other) {
            failed++;
            String msg = currentClass + "." + name + " :: threw " + other;
            failures.add(msg);
            System.out.println("  ERR  " + name + " -- " + other);
        }
    }

    public int passed() { return passed; }
    public int failed() { return failed; }
    public List<String> failures() { return failures; }

    // -------- assertions --------

    public static void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError("expected <" + expected + "> but was <" + actual + ">");
        }
    }

    public static void assertEquals(String message, int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(message + " (expected <" + expected + "> but was <" + actual + ">)");
        }
    }

    public static void assertEquals(Object expected, Object actual) {
        boolean equal = (expected == null) ? (actual == null) : expected.equals(actual);
        if (!equal) {
            throw new AssertionError("expected <" + expected + "> but was <" + actual + ">");
        }
    }

    public static void assertTrue(boolean cond) {
        if (!cond) throw new AssertionError("expected true");
    }

    public static void assertTrue(String message, boolean cond) {
        if (!cond) throw new AssertionError(message);
    }

    public static void assertFalse(boolean cond) {
        if (cond) throw new AssertionError("expected false");
    }

    public static void assertFalse(String message, boolean cond) {
        if (cond) throw new AssertionError(message);
    }

    public static void assertNull(Object o) {
        if (o != null) throw new AssertionError("expected null but was <" + o + ">");
    }

    public static void assertNotNull(Object o) {
        if (o == null) throw new AssertionError("expected non-null");
    }

    public static void assertSame(Object expected, Object actual) {
        if (expected != actual) throw new AssertionError("expected same reference");
    }

    public static void fail(String message) {
        throw new AssertionError(message);
    }
}
