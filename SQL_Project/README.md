# Student Course Tracker (Day 6 SQL Project)

A three-table relational database (`Students`, `Courses`, `Enrollments`) built in MySQL to manage student registrations, available courses, and enrollment tracking.

---

## Project Overview

This project models a clean, normalized relational database using primary and foreign keys:
- **`Students`**: Stores student details (`student_id` PK, `name`, `email`, `year`).
- **`Courses`**: Stores course catalog details (`course_id` PK, `course_name`, `credits`).
- **`Enrollments`**: Acts as a junction table connecting students to courses (`enrollment_id` PK, `student_id` FK, `course_id` FK, `enrollment_date`).

---

## Folder Structure

```text
Day-6-SQL-Project/
├── README.md
├── student_course_tracker.sql
└── screenshots/
    ├── students_table.png
    └── query_results.png
```

---

## How to Run (MySQL CLI)

1. Open the MySQL Command-Line Client:
   ```bash
   mysql -u root -p
   ```
2. Execute the complete SQL script:
   ```sql
   SOURCE E:/student_course_tracker.sql;
   ```

---

## Queries Included

1. **Display all students:** `SELECT * FROM Students;`
2. **Select chosen columns:** Retrieves course names and credit values from `Courses`.
3. **Filter with `WHERE`:** Lists all Year 1 students.
4. **Sort with `ORDER BY`:** Sorts students alphabetically by name (`ASC`).
5. **Limit results:** Uses `LIMIT 3` to display the first three student records.
6. **Count records:** Uses `COUNT(*)` to calculate total registered students.
7. **Group records with `GROUP BY`:** Uses `LEFT JOIN` and `GROUP BY` to count enrolled students per course.
8. **Join all three tables:** Uses `INNER JOIN` across `Enrollments`, `Students`, and `Courses` to find students enrolled in *SQL Foundations*.
9. **Safe `UPDATE` workflow:** Inspects `student_id = 3` with `SELECT`, updates `year` from `1` to `2`, and verifies the updated row.

---

## Reflection

- **What was easiest:** Designing the `Students` and `Courses` tables and writing straightforward single-table queries (`SELECT`, `WHERE`, `ORDER BY`, and `LIMIT`) was intuitive once the data types and primary keys were defined.
- **What was challenging:** Writing multi-table `INNER JOIN` and `GROUP BY` queries required careful attention to matching the exact foreign key columns (`student_id` and `course_id`) and handling line breaks properly when running scripts in the MySQL CLI.
- **What I learned about table relationships:** Instead of duplicating student names and emails inside the `Courses` table, a separate `Enrollments` junction table links primary keys via foreign keys. This keeps data normalized, avoids redundancy, and prevents update anomalies.
