
-- ============================================================
-- QUESTION 2: ONLINE COURSE ENROLLMENT AND ANALYTICS MANAGEMENT
-- Database: online_course_enrollment_db
-- ============================================================


-- ============================================================
-- SECTION 1: DATABASE CREATION AND SELECTION
-- ============================================================

CREATE DATABASE online_course_enrollment_db;

USE online_course_enrollment_db;


-- ============================================================
-- SECTION 2: TABLE CREATION WITH CONSTRAINTS
-- ============================================================

-- 2.1 Create Student table

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    admission_date DATE NOT NULL
);


-- 2.2 Create Course table

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,

    CHECK (course_fee > 0)
);


-- 2.3 Create Enrollment table

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id)
        REFERENCES Student(student_id),

    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id)
        REFERENCES Course(course_id),

    CONSTRAINT chk_enrollment_status
        CHECK (status IN ('ENROLLED', 'COMPLETED', 'CANCELLED'))
);


-- 2.4 Create Payment table

CREATE TABLE Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_payment_enrollment
        FOREIGN KEY (enrollment_id)
        REFERENCES Enrollment(enrollment_id),

    CONSTRAINT chk_payment_amount
        CHECK (amount > 0),

    CONSTRAINT chk_payment_status
        CHECK (
            payment_status IN ('SUCCESSFUL', 'PENDING', 'FAILED')
        )
);


-- ============================================================
-- SECTION 3: VERIFY TABLE CREATION AND STRUCTURE
-- ============================================================

SHOW TABLES;

DESC Student;

DESC Course;

DESC Enrollment;

DESC Payment;


-- ============================================================
-- SECTION 4: INSERT SAMPLE STUDENT RECORDS
-- Minimum Requirement: 10 Students
-- ============================================================

INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
(101, 'Pranav', 'IT', 'pranav@gmail.com', '2024-06-10'),
(102, 'Arun', 'CSE', 'arun@gmail.com', '2024-06-12'),
(103, 'Bala', 'ECE', 'bala@gmail.com', '2024-06-15'),
(104, 'Charan', 'IT', 'charan@gmail.com', '2024-06-18'),
(105, 'Deepak', 'CSE', 'deepak@gmail.com', '2024-06-20'),
(106, 'Elango', 'ECE', 'elango@gmail.com', '2024-06-22'),
(107, 'Gokul', 'IT', 'gokul@gmail.com', '2024-06-25'),
(108, 'Hari', 'CSE', 'hari@gmail.com', '2024-06-28'),
(109, 'Karthik', 'ECE', 'karthik@gmail.com', '2024-07-01'),
(110, 'Manoj', 'MECH', 'manoj@gmail.com', '2024-07-05');


-- Display all students

SELECT * FROM Student;


-- ============================================================
-- SECTION 5: INSERT SAMPLE COURSE RECORDS
-- Minimum Requirement: 5 Courses
-- ============================================================

INSERT INTO Course
(course_id, course_name, category, course_fee)
VALUES
(201, 'Java Programming', 'Programming', 8000.00),
(202, 'Python Development', 'Programming', 10000.00),
(203, 'Database Management', 'Database', 6000.00),
(204, 'Web Development', 'Development', 15000.00),
(205, 'Data Science', 'Analytics', 20000.00);


-- Display all courses

SELECT * FROM Course;


-- ============================================================
-- SECTION 6: INSERT SAMPLE ENROLLMENT RECORDS
-- Minimum Requirement: 15 Enrollments
-- ============================================================

INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, status)
VALUES
(301, 101, 201, '2025-01-10', 'ENROLLED'),
(302, 101, 203, '2025-01-12', 'COMPLETED'),
(303, 102, 201, '2025-01-15', 'COMPLETED'),
(304, 102, 202, '2025-01-18', 'ENROLLED'),
(305, 103, 203, '2025-01-20', 'ENROLLED'),
(306, 104, 201, '2025-01-22', 'COMPLETED'),
(307, 104, 204, '2025-01-25', 'ENROLLED'),
(308, 105, 202, '2025-02-01', 'COMPLETED'),
(309, 105, 205, '2025-02-05', 'ENROLLED'),
(310, 106, 203, '2025-02-10', 'ENROLLED'),
(311, 107, 204, '2025-02-15', 'COMPLETED'),
(312, 108, 205, '2025-02-20', 'ENROLLED'),
(313, 108, 201, '2025-02-22', 'COMPLETED'),
(314, 109, 202, '2025-03-01', 'ENROLLED'),
(315, 109, 204, '2025-03-05', 'ENROLLED');


-- Display all enrollments

SELECT * FROM Enrollment;


-- ============================================================
-- SECTION 7: INSERT SAMPLE PAYMENT RECORDS
-- Minimum Requirement: Corresponding Payment Records
-- ============================================================

INSERT INTO Payment
(payment_id, enrollment_id, amount, payment_date, payment_status)
VALUES
(401, 301, 8000.00, '2025-01-10', 'SUCCESSFUL'),
(402, 302, 6000.00, '2025-01-12', 'SUCCESSFUL'),
(403, 303, 8000.00, '2025-01-15', 'SUCCESSFUL'),
(404, 304, 5000.00, '2025-01-18', 'PENDING'),
(405, 305, 6000.00, '2025-01-20', 'SUCCESSFUL'),
(406, 306, 8000.00, '2025-01-22', 'SUCCESSFUL'),
(407, 307, 15000.00, '2025-01-25', 'FAILED'),
(408, 308, 10000.00, '2025-02-01', 'SUCCESSFUL'),
(409, 309, 10000.00, '2025-02-05', 'PENDING'),
(410, 310, 6000.00, '2025-02-10', 'SUCCESSFUL'),
(411, 311, 15000.00, '2025-02-15', 'SUCCESSFUL'),
(412, 312, 10000.00, '2025-02-20', 'PENDING'),
(413, 313, 8000.00, '2025-02-22', 'SUCCESSFUL'),
(414, 314, 10000.00, '2025-03-01', 'FAILED'),
(415, 315, 15000.00, '2025-03-05', 'SUCCESSFUL');


-- Display all payments

SELECT * FROM Payment;


-- ============================================================
-- SECTION 8: VERIFY TOTAL RECORD COUNTS
-- ============================================================

SELECT COUNT(*) AS total_students FROM Student;

SELECT COUNT(*) AS total_courses FROM Course;

SELECT COUNT(*) AS total_enrollments FROM Enrollment;

SELECT COUNT(*) AS total_payments FROM Payment;


-- ============================================================
-- SECTION 9: WHERE CLAUSE
-- Retrieve Students From IT Department
-- ============================================================

SELECT *
FROM Student
WHERE department = 'IT';


-- ============================================================
-- SECTION 10: BETWEEN OPERATOR
-- Retrieve Courses With Fees Between 5000 And 20000
-- ============================================================

SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;


-- ============================================================
-- SECTION 11: INNER JOIN
-- Find Students Enrolled In Multiple Courses
-- ============================================================

SELECT
    s.student_id,
    s.student_name,
    s.department,
    COUNT(e.enrollment_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
GROUP BY
    s.student_id,
    s.student_name,
    s.department
HAVING COUNT(e.enrollment_id) > 1;


-- ============================================================
-- SECTION 12: LEFT JOIN
-- Display All Students Including Those Without Enrollment
-- ============================================================

SELECT
    s.student_id,
    s.student_name,
    s.department,
    e.enrollment_id,
    e.course_id,
    e.status
FROM Student s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id
ORDER BY s.student_id;


-- ============================================================
-- SECTION 13: GROUP BY
-- Course-Wise Enrollment Count
-- ============================================================

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY
    c.course_id,
    c.course_name
ORDER BY c.course_id;


-- ============================================================
-- SECTION 14: HAVING CLAUSE
-- Find Courses Having More Than 3 Enrollments
-- ============================================================

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY
    c.course_id,
    c.course_name
HAVING COUNT(e.enrollment_id) > 3;


-- ============================================================
-- SECTION 15: SUM AGGREGATE FUNCTION
-- Calculate Total Successful Payment Revenue
-- ============================================================

SELECT
    SUM(amount) AS total_revenue
FROM Payment
WHERE payment_status = 'SUCCESSFUL';


-- ============================================================
-- SECTION 16: CREATE VIEW
-- Student Name, Course Name, Enrollment Date And Payment Status
-- ============================================================

CREATE VIEW StudentCoursePaymentView AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id;


-- Display View Records

SELECT * FROM StudentCoursePaymentView;


-- Verify View Creation

SHOW FULL TABLES
WHERE Table_type = 'VIEW';


-- ============================================================
-- SECTION 17: CREATE INDEX
-- Improve Enrollment Search By Student ID
-- ============================================================

CREATE INDEX idx_enrollment_student_id
ON Enrollment(student_id);


-- Verify Index Creation

SHOW INDEX FROM Enrollment;


-- Explain Query Execution

EXPLAIN
SELECT *
FROM Enrollment
WHERE student_id = 101;


-- ============================================================
-- SECTION 18: VERIFY TABLE CONSTRAINTS
-- ============================================================

SHOW CREATE TABLE Student;

SHOW CREATE TABLE Course;

SHOW CREATE TABLE Enrollment;

SHOW CREATE TABLE Payment;


-- ============================================================
-- SECTION 19: TRANSACTION MANAGEMENT - COMMIT
-- Demonstrate Saving A Transaction Permanently
-- ============================================================

START TRANSACTION;

INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
(999, 'Commit Test', 'TEST', 'commit.test@example.com', '2025-01-01');

-- Verify Before Commit

SELECT *
FROM Student
WHERE student_id = 999;

-- Save Transaction

COMMIT;

-- Verify After Commit

SELECT *
FROM Student
WHERE student_id = 999;


-- Remove Temporary Commit Test Record

DELETE FROM Student
WHERE student_id = 999;

COMMIT;


-- ============================================================
-- SECTION 20: TRANSACTION MANAGEMENT - ROLLBACK
-- Demonstrate Reverting A Transaction
-- ============================================================

START TRANSACTION;

INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
(998, 'Rollback Test', 'TEST', 'rollback.test@example.com', '2025-01-01');

-- Verify Before Rollback

SELECT *
FROM Student
WHERE student_id = 998;

-- Revert Transaction

ROLLBACK;

-- Verify After Rollback
-- Expected: Zero Rows

SELECT *
FROM Student
WHERE student_id = 998;


-- ============================================================
-- SECTION 21: INCOMPLETE PAYMENT REPORT
-- Find Students Whose Payments Are Not Successful
-- ============================================================

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_id,
    COALESCE(p.payment_status, 'NO PAYMENT') AS payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id
WHERE p.payment_id IS NULL
   OR p.payment_status <> 'SUCCESSFUL'
ORDER BY s.student_id, e.enrollment_id;


-- ============================================================
-- END OF QUESTION 2 SQL SCRIPT
-- ============================================================
