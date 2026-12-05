-- ============================================================================
-- Student Course Tracker (Day 6 SQL Practical Project)
-- Compatible with MySQL CLI
-- ============================================================================

-- 1. Create and select the database
CREATE DATABASE IF NOT EXISTS student_course_tracker;
USE student_course_tracker;

-- Drop existing tables if re-running the script
DROP TABLE IF EXISTS Enrollments;
DROP TABLE IF EXISTS Courses;
DROP TABLE IF EXISTS Students;

-- ============================================================================
-- 2. Create Tables (Primary Keys & Foreign Keys)
-- ============================================================================

-- Students Table
CREATE TABLE Students (
    student_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    year INT NOT NULL
);

-- Courses Table
CREATE TABLE Courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    credits INT NOT NULL
);

-- Enrollments Table (Junction table linking Students and Courses)
CREATE TABLE Enrollments (
    enrollment_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,
    enrollment_date DATE,
    FOREIGN KEY (student_id) REFERENCES Students(student_id),
    FOREIGN KEY (course_id) REFERENCES Courses(course_id)
);

-- ============================================================================
-- 3. Insert Fictional Sample Data
-- ============================================================================

-- Insert 5 fictional students
INSERT INTO Students (student_id, name, email, year) VALUES
(1, 'Aarav Sharma', 'aarav@example.com', 1),
(2, 'Meera Nair', 'meera@example.com', 2),
(3, 'Rohan Verma', 'rohan@example.com', 1),
(4, 'Ananya Iyer', 'ananya@example.com', 3),
(5, 'Kabir Das', 'kabir@example.com', 2);

-- Insert 3 fictional courses
INSERT INTO Courses (course_id, course_name, credits) VALUES
(101, 'SQL Foundations', 4),
(102, 'Python Programming', 4),
(103, 'Web Development Basics', 3);

-- Insert 6 fictional enrollments
INSERT INTO Enrollments (enrollment_id, student_id, course_id, enrollment_date) VALUES
(1, 1, 101, '2026-08-01'),
(2, 1, 102, '2026-08-02'),
(3, 2, 101, '2026-08-01'),
(4, 3, 103, '2026-08-03'),
(5, 4, 101, '2026-08-02'),
(6, 5, 102, '2026-08-04');

-- ============================================================================
-- 4. Analytical Queries (SELECT, WHERE, ORDER BY, LIMIT, COUNT, GROUP BY, JOIN)
-- ============================================================================

-- Query 1: Display all registered students
SELECT * FROM Students;

-- Query 2: Select chosen columns (available courses and their credits)
SELECT course_name, credits FROM Courses;

-- Query 3: Filter with WHERE (which students are in Year 1?)
SELECT student_id, name, email FROM Students
WHERE year = 1;

-- Query 4: Sort with ORDER BY (list students alphabetically by name)
SELECT name, year FROM Students
ORDER BY name ASC;

-- Query 5: Limit results (show the first 3 students)
SELECT * FROM Students
LIMIT 3;

-- Query 6: Count records (how many students are registered?)
SELECT COUNT(*) AS total_students FROM Students;

-- Query 7: Group records with GROUP BY (how many students are enrolled in each course?)
SELECT Courses.course_name, COUNT(Enrollments.student_id) AS enrolled_count
FROM Courses
LEFT JOIN Enrollments ON Courses.course_id = Enrollments.course_id
GROUP BY Courses.course_name;

-- Query 8: Join all three tables (which students are enrolled in SQL Foundations?)
SELECT Students.name AS student_name, Courses.course_name, Enrollments.enrollment_date
FROM Enrollments
INNER JOIN Students ON Enrollments.student_id = Students.student_id
INNER JOIN Courses ON Enrollments.course_id = Courses.course_id
WHERE Courses.course_name = 'SQL Foundations';

-- ============================================================================
-- 5. Safe UPDATE Workflow (Inspect -> Update -> Verify)
-- ============================================================================

-- Step A: Inspect the target record before updating
SELECT * FROM Students WHERE student_id = 3;

-- Step B: Update Rohan Verma's academic year from 1 to 2
UPDATE Students
SET year = 2
WHERE student_id = 3;

-- Step C: Verify the update
SELECT * FROM Students WHERE student_id = 3;
