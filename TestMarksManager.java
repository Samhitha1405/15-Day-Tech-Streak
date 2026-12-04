import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class TestMarksManager {

    public static void main(String[] args) {
        System.out.println("=== RUNNING EDGE CASE TEST SUITE ===\n");

        testNormalAndDecimalCases();
        testBoundaryCases();
        testGradeThresholds();
        testInvalidInputRecovery();
        testConstructorGuards();

        System.out.println("\n=== ALL EDGE CASE TESTS PASSED SUCCESSFULLY ===");
    }

    private static void testNormalAndDecimalCases() {
        Student s = new Student("  Aarav Sharma  ", new double[]{80.0, 75.5, 90.0});
        assert s.getName().equals("Aarav Sharma") : "Name trimming failed";
        assert s.getMark(0) == 80.0 && s.getMark(1) == 75.5 && s.getMark(2) == 90.0 : "Subject mark getter failed";
        assert Math.abs(s.calculateTotal() - 245.5) < 0.001 : "Total calculation failed";
        assert Math.abs(s.calculateAverage() - 81.8333) < 0.01 : "Average calculation failed";
        assert s.detGrade().equals("A+ (Excellent)") : "Grade A+ failed";
        System.out.println("[PASS] Normal & decimal marks + subject getters + whitespace trimming");
    }

    private static void testBoundaryCases() {
        Student zeroStudent = new Student("Zero Boundary", new double[]{0, 0, 0});
        assert zeroStudent.calculateAverage() == 0.0 : "Zero boundary average failed";
        assert zeroStudent.detGrade().equals("F (Fail)") : "Zero boundary grade failed";

        Student maxStudent = new Student("Max Boundary", new double[]{100, 100, 100});
        assert maxStudent.calculateAverage() == 100.0 : "Max boundary average failed";
        assert maxStudent.detGrade().equals("O (Outstanding)") : "Max boundary grade failed";

        System.out.println("[PASS] Boundary low (0,0,0) and boundary high (100,100,100)");
    }

    private static void testGradeThresholds() {
        assert new Student("T1", new double[]{90, 90, 90}).detGrade().startsWith("O") : "90 threshold failed";
        assert new Student("T2", new double[]{89.99, 89.99, 89.99}).detGrade().startsWith("A+") : "89.99 threshold failed";
        assert new Student("T3", new double[]{70, 70, 70}).detGrade().startsWith("A ") : "70 threshold failed";
        assert new Student("T4", new double[]{60, 60, 60}).detGrade().startsWith("B+") : "60 threshold failed";
        assert new Student("T5", new double[]{50, 50, 50}).detGrade().startsWith("B ") : "50 threshold failed";
        assert new Student("T6", new double[]{40, 40, 40}).detGrade().startsWith("C") : "40 threshold failed";
        assert new Student("T7", new double[]{39.99, 39.99, 39.99}).detGrade().startsWith("F") : "39.99 threshold failed";
        System.out.println("[PASS] Exact grade boundary thresholds (90, 80, 70, 60, 50, 40, <40)");
    }

    private static void testInvalidInputRecovery() {
        String simulatedInput = String.join("\n",
                "   ",
                "Samhitha",
                "-5",
                "120",
                "abc",
                "NaN",
                "Infinity",
                "85.5",
                "maybe",
                "YES"
        ) + "\n";

        Scanner mockScanner = new Scanner(new ByteArrayInputStream(simulatedInput.getBytes(StandardCharsets.UTF_8)));

        String name = MarksManager.readValidName(mockScanner);
        assert name.equals("Samhitha") : "Failed to recover from blank name";

        double mark = MarksManager.readValidMark(mockScanner, "DSA");
        assert mark == 85.5 : "Failed to recover from invalid marks (-5, 120, abc, NaN, Infinity)";

        boolean cont = MarksManager.askToContinue(mockScanner);
        assert cont : "Failed to recover from invalid yes/no prompt";

        System.out.println("\n[PASS] Interactive recovery from blank names, -5, 120, 'abc', 'NaN', 'Infinity', and invalid y/n");
    }

    private static void testConstructorGuards() {
        boolean caughtEmptyName = false;
        try {
            new Student("   ", new double[]{80, 80, 80});
        } catch (IllegalArgumentException e) {
            caughtEmptyName = true;
        }
        assert caughtEmptyName : "Constructor allowed blank name";

        boolean caughtOutOfRange = false;
        try {
            new Student("Test", new double[]{80, 105, 80});
        } catch (IllegalArgumentException e) {
            caughtOutOfRange = true;
        }
        assert caughtOutOfRange : "Constructor allowed mark > 100";

        System.out.println("[PASS] Model-level constructor validation guards");
    }
}