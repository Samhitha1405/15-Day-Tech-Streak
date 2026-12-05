# Engineering Student Marks Manager

A console-based Java application built for **Day 5: Java Basics with AI** that manages student academic records, validates input across edge cases, calculates subject totals and averages, assigns grades, and generates both individual report cards and a full multi-student session summary table.

---

## Project Structure

```text
student-marks-manager/
├── Student.java           # Encapsulated model class for student details, calculations, and report card formatting
├── MarksManager.java      # Interactive CLI controller with input validation loops and session summary table
├── TestMarksManager.java  # Automated edge-case test suite using Java assertions
└── README.md              # Project documentation, sample output, and Day 5 reflection
```

---

## Features

- **Object-Oriented Design:** Uses a `Student` class with private fields (`name`, `marks`), defensive array copying, constructor validation guards, and getter/calculation methods.
- **Individual Subject Tracking:** Records and displays marks for **DSA**, **DBMS**, and **OS** individually alongside total marks (`/ 300`), percentage average, and letter grade.
- **Strict Input Validation:** Handles blank/whitespace names, out-of-range scores (`< 0` or `> 100`), non-numeric strings (`abc`), special floating-point values (`NaN`, `Infinity`), and invalid continuation prompts without crashing.
- **Multi-Student Session Summary:** Tracks all entered students in an `ArrayList<Student>` and prints a formatted comparison table at the end of the session.
- **Automated Edge-Case Testing:** Includes `TestMarksManager.java` to verify normal decimal inputs, boundary values (`0` and `100`), exact grade thresholds (`90, 80, 70, 60, 50, 40`), and input recovery.

---

## Prerequisites

- **Java Development Kit (JDK):** JDK 17 or later (tested on **JDK 21.0.11**).
- Verify installation in your terminal:
  ```cmd
  java -version
  javac -version
  ```

---

## How to Compile and Run

1. Open a terminal and navigate to the project folder:
   ```cmd
   cd student-marks-manager
   ```

2. Compile all Java source files:
   ```cmd
   javac Student.java MarksManager.java TestMarksManager.java
   ```

3. Run the automated edge-case test suite (with assertions enabled via `-ea`):
   ```cmd
   java -ea TestMarksManager
   ```

4. Run the interactive Student Marks Manager application:
   ```cmd
   java MarksManager
   ```

---

## Sample Session Output

```text
=======================================================================================
                                    SESSION SUMMARY                                    
=======================================================================================
Student Name       | DSA     | DBMS    | OS      | Total    | Average  | Grade
---------------------------------------------------------------------------------------
Samhitha           |   92.00 |   88.50 |   95.00 |   275.50 |   91.83% | O (Outstanding)
Aarav Sharma       |   78.00 |   82.00 |   74.50 |   234.50 |   78.17% | A (Very Good)
Rohan Verma        |   45.00 |   52.00 |   38.00 |   135.00 |   45.00% | C (Average)
=======================================================================================
Total Students Processed: 3
Thank you for using Engineering Student Marks Manager!
```

---

## Day 5 Reflection

### 1. What is the role of the JDK, JVM, and `main` method?
- **JDK (Java Development Kit):** Provides the developer tools—such as the `javac` compiler and standard libraries—needed to write and compile `.java` source code into `.class` bytecode files.
- **JVM (Java Virtual Machine):** Loads and executes the compiled `.class` bytecode on the host operating system, enabling platform independence.
- **`main` method (`public static void main(String[] args)`):** Serves as the entry point where the JVM starts executing the application.

### 2. When would you use an `if` statement instead of a loop?
- **`if` / `else if` / `else`:** Used for a single decision based on a condition—such as mapping a student's average percentage to a specific grade or checking whether an entered mark falls within `0` to `100`.
- **Loops (`for`, `while`):** Used when an action must repeat—such as iterating through all three subjects (`DSA`, `DBMS`, `OS`), repeatedly re-prompting the user until valid input is entered, or processing multiple students in one session.

### 3. What is the difference between a method and a class?
- **Class (`Student`):** A blueprint that defines the structure and behavior of an entity by grouping related data fields (`name`, `marks`) and operations together.
- **Method (`calculateTotal()`, `calculateAverage()`, `detGrade()`):** A named, reusable block of code inside a class that performs one specific task when called.

### 4. How did you check whether an AI-generated suggestion was correct?
- **Line-by-Line Review & Compilation:** Inspected all generated logic and compiled the files using `javac` to ensure clean types, encapsulation, and zero warnings.
- **Edge-Case Testing:** Verified behavior across normal decimal values (`80.0, 75.5, 90.0`), boundary limits (`0` and `100`), exact grade cutoffs (`90, 80, 70, 60, 50, 40`), and invalid inputs (`-5`, `120`, `"abc"`, `"NaN"`, `"Infinity"`, blank strings).
- **Improvements Made:** Added constructor validation guards in `Student.java`, handled special floating-point edge cases (`Double.isFinite`), and extended the final `Session Summary` table to display individual subject scores alongside total and average marks.
