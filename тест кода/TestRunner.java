import java.util.ArrayList;
import java.util.List;

public class TestRunner {
    private static int passed = 0;
    private static int failed = 0;
    private static List<String> failedTests = new ArrayList<>();

    public static void assertTrue(String name, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name);
            failed++;
            failedTests.add(name);
        }
    }

    public static void assertEquals(String name, Object expected, Object actual) {
        boolean ok = expected == null ? actual == null : expected.equals(actual);
        if (ok) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name + " | ожидалось: " + expected + ", получено: " + actual);
            failed++;
            failedTests.add(name);
        }
    }

    public static void printSummary() {
        System.out.println("\n=============================");
        System.out.println("Пройдено:  " + passed);
        System.out.println("Провалено: " + failed);
        if (!failedTests.isEmpty()) {
            System.out.println("Упавшие тесты:");
            for (String t : failedTests) System.out.println("  - " + t);
        }
        System.out.println("=============================");
    }
}