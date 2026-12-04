public class Student {
    private String name;
    private double[] marks;
    public static final String[] SUBJECTS = {"DSA", "DBMS", "OS"};

    public Student(String name, double[] marks) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        if (marks == null || marks.length != SUBJECTS.length) {
            throw new IllegalArgumentException("Marks must be provided for all " + SUBJECTS.length + " subjects.");
        }
        for (double m : marks) {
            if (!Double.isFinite(m) || m < 0 || m > 100) {
                throw new IllegalArgumentException("Each mark must be a valid number between 0 and 100.");
            }
        }
        this.name = name.trim();
        this.marks = marks.clone();
    }

    public String getName() {
        return name;
    }

    public double getMark(int index) {
        return marks[index];
    }

    public double calculateTotal() {
        double total = 0;
        for (double m : marks) {
            total += m;
        }
        return total;
    }

    public double calculateAverage() {
        return calculateTotal() / marks.length;
    }

    public String detGrade() {
        double avg = calculateAverage();
        if (avg >= 90) return "O (Outstanding)";
        else if (avg >= 80) return "A+ (Excellent)";
        else if (avg >= 70) return "A (Very Good)";
        else if (avg >= 60) return "B+ (Good)";
        else if (avg >= 50) return "B (Above Average)";
        else if (avg >= 40) return "C (Average)";
        else return "F (Fail)";
    }

    public void printReport() {
        System.out.println("\n====================================================");
        System.out.println("             ENGINEERING REPORT CARD                ");
        System.out.println("====================================================");
        System.out.printf("Student Name : %s%n", name);
        System.out.println("----------------------------------------------------");
        for (int i = 0; i < SUBJECTS.length; i++) {
            System.out.printf("%-30s : %.2f / 100%n", SUBJECTS[i], marks[i]);
        }
        System.out.println("----------------------------------------------------");
        System.out.printf("Total Marks                    : %.2f / 300%n", calculateTotal());
        System.out.printf("Average Percentage             : %.2f%%%n", calculateAverage());
        System.out.printf("Semester Grade                 : %s%n", detGrade());
        System.out.println("====================================================\n");
    }
}