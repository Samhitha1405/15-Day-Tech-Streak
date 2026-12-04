import java.util.ArrayList;
import java.util.Scanner;

public class MarksManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> studentRecords = new ArrayList<>();

        System.out.println("====================================================");
        System.out.println("       ENGINEERING STUDENT MARKS MANAGER            ");
        System.out.println("====================================================");

        boolean keepRunning = true;
        while (keepRunning) {
            String name = readValidName(scanner);
            double[] marks = new double[Student.SUBJECTS.length];

            for (int i = 0; i < Student.SUBJECTS.length; i++) {
                marks[i] = readValidMark(scanner, Student.SUBJECTS[i]);
            }

            Student student = new Student(name, marks);
            studentRecords.add(student);
            student.printReport();

            keepRunning = askToContinue(scanner);
        }

        printSessionSummary(studentRecords);
        scanner.close();
    }

    public static String readValidName(Scanner scanner) {
        while (true) {
            System.out.print("\nEnter Student Name: ");
            if (!scanner.hasNextLine()) {
                throw new IllegalStateException("Input stream closed unexpectedly.");
            }
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("[Error] Name cannot be empty. Please try again.");
        }
    }

    public static double readValidMark(Scanner scanner, String subject) {
        while (true) {
            System.out.print("Enter marks for " + subject + " (0 - 100): ");
            if (!scanner.hasNextLine()) {
                throw new IllegalStateException("Input stream closed unexpectedly.");
            }
            String input = scanner.nextLine().trim();
            try {
                double mark = Double.parseDouble(input);
                if (!Double.isFinite(mark)) {
                    System.out.println("[Error] Invalid input. Please enter a valid number.");
                } else if (mark >= 0 && mark <= 100) {
                    return mark;
                } else {
                    System.out.println("[Error] Marks must be between 0 and 100.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[Error] Invalid input. Please enter a valid number.");
            }
        }
    }

    public static boolean askToContinue(Scanner scanner) {
        while (true) {
            System.out.print("Would you like to add another student? (y/n): ");
            if (!scanner.hasNextLine()) {
                return false;
            }
            String choice = scanner.nextLine().trim().toLowerCase();
            if (choice.equals("y") || choice.equals("yes")) {
                return true;
            } else if (choice.equals("n") || choice.equals("no")) {
                return false;
            }
            System.out.println("[Error] Please enter 'y' for yes or 'n' for no.");
        }
    }

    public static void printSessionSummary(ArrayList<Student> records) {
        System.out.println("\n=======================================================================================");
        System.out.println("                                    SESSION SUMMARY                                    ");
        System.out.println("=======================================================================================");
        System.out.printf("%-18s | %-7s | %-7s | %-7s | %-8s | %-8s | %s%n",
                "Student Name", "DSA", "DBMS", "OS", "Total", "Average", "Grade");
        System.out.println("---------------------------------------------------------------------------------------");
        for (Student s : records) {
            String displayName = s.getName().length() > 18
                    ? s.getName().substring(0, 15) + "..."
                    : s.getName();
            System.out.printf("%-18s | %7.2f | %7.2f | %7.2f | %8.2f | %7.2f%% | %s%n",
                    displayName,
                    s.getMark(0),
                    s.getMark(1),
                    s.getMark(2),
                    s.calculateTotal(),
                    s.calculateAverage(),
                    s.detGrade());
        }
        System.out.println("=======================================================================================");
        System.out.println("Total Students Processed: " + records.size());
        System.out.println("Thank you for using Engineering Student Marks Manager!");
    }
}