
-- ============================================
-- HCL JFS-14 - DAY 18
-- NORMALISATION WORKSHOP
-- College Registration System
-- ============================================

CREATE DATABASE IF NOT EXISTS college_normalisation;
USE college_normalisation;

-- ============================================
-- STEP 0: ORIGINAL FLAT TABLE
-- ============================================

DROP TABLE IF EXISTS college_registrations_flat;

CREATE TABLE college_registrations_flat (
    student_id VARCHAR(10),
    student_name VARCHAR(50),
    course_id VARCHAR(10),
    course_name VARCHAR(50),
    faculty_id VARCHAR(10),
    faculty_name VARCHAR(50),
    course_fee DECIMAL(10,2),

    PRIMARY KEY (student_id, course_id)
);

INSERT INTO college_registrations_flat VALUES
('S101', 'Arun',    'C101', 'Java',   'F101', 'Ravi',  5000.00),
('S101', 'Arun',    'C102', 'Python', 'F102', 'Kumar', 4000.00),
('S102', 'Priya',   'C101', 'Java',   'F101', 'Ravi',  5000.00),
('S103', 'Karthik', 'C103', 'SQL',    'F103', 'Manoj', 3000.00),
('S104', 'Divya',   'C102', 'Python', 'F102', 'Kumar', 4000.00);

-- View original flat table
SELECT * FROM college_registrations_flat;


-- ============================================
-- STEP 1: FIRST NORMAL FORM (1NF)
-- Every column contains atomic values.
-- The original table already satisfies 1NF.
-- Composite primary key: student_id + course_id
-- ============================================

SELECT * FROM college_registrations_flat;


-- ============================================
-- STEP 2: SECOND NORMAL FORM (2NF)
-- Remove partial dependencies.
-- Separate Student, Course and Registration.
-- Faculty details remain in COURSE for now.
-- ============================================

DROP TABLE IF EXISTS registration_2nf;
DROP TABLE IF EXISTS course_2nf;
DROP TABLE IF EXISTS student_2nf;

CREATE TABLE student_2nf (
    student_id VARCHAR(10) PRIMARY KEY,
    student_name VARCHAR(50) NOT NULL
);

CREATE TABLE course_2nf (
    course_id VARCHAR(10) PRIMARY KEY,
    course_name VARCHAR(50) NOT NULL,
    faculty_id VARCHAR(10) NOT NULL,
    faculty_name VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL
);

CREATE TABLE registration_2nf (
    student_id VARCHAR(10),
    course_id VARCHAR(10),

    PRIMARY KEY (student_id, course_id),

    FOREIGN KEY (student_id)
        REFERENCES student_2nf(student_id),

    FOREIGN KEY (course_id)
        REFERENCES course_2nf(course_id)
);

-- Insert unique students
INSERT INTO student_2nf
SELECT DISTINCT student_id, student_name
FROM college_registrations_flat;

-- Insert unique courses
INSERT INTO course_2nf
SELECT DISTINCT course_id, course_name,
       faculty_id, faculty_name, course_fee
FROM college_registrations_flat;

-- Insert student-course registrations
INSERT INTO registration_2nf
SELECT student_id, course_id
FROM college_registrations_flat;

-- View 2NF tables
SELECT * FROM student_2nf;
SELECT * FROM course_2nf;
SELECT * FROM registration_2nf;


-- ============================================
-- STEP 3: THIRD NORMAL FORM (3NF)
-- Remove transitive dependency:
-- course_id -> faculty_id -> faculty_name
-- Separate Faculty into its own table.
-- ============================================

DROP TABLE IF EXISTS registration;
DROP TABLE IF EXISTS course;
DROP TABLE IF EXISTS faculty;
DROP TABLE IF EXISTS student;

CREATE TABLE student (
    student_id VARCHAR(10) PRIMARY KEY,
    student_name VARCHAR(50) NOT NULL
);

CREATE TABLE faculty (
    faculty_id VARCHAR(10) PRIMARY KEY,
    faculty_name VARCHAR(50) NOT NULL
);

CREATE TABLE course (
    course_id VARCHAR(10) PRIMARY KEY,
    course_name VARCHAR(50) NOT NULL,
    faculty_id VARCHAR(10) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,

    FOREIGN KEY (faculty_id)
        REFERENCES faculty(faculty_id)
);

CREATE TABLE registration (
    student_id VARCHAR(10),
    course_id VARCHAR(10),

    PRIMARY KEY (student_id, course_id),

    FOREIGN KEY (student_id)
        REFERENCES student(student_id),

    FOREIGN KEY (course_id)
        REFERENCES course(course_id)
);

-- Insert students
INSERT INTO student VALUES
('S101', 'Arun'),
('S102', 'Priya'),
('S103', 'Karthik'),
('S104', 'Divya');

-- Insert faculty
INSERT INTO faculty VALUES
('F101', 'Ravi'),
('F102', 'Kumar'),
('F103', 'Manoj');

-- Insert courses
INSERT INTO course VALUES
('C101', 'Java',   'F101', 5000.00),
('C102', 'Python', 'F102', 4000.00),
('C103', 'SQL',    'F103', 3000.00);

-- Insert registrations
INSERT INTO registration VALUES
('S101', 'C101'),
('S101', 'C102'),
('S102', 'C101'),
('S103', 'C103'),
('S104', 'C102');


-- ============================================
-- STEP 4: VERIFY FINAL 3NF DATABASE
-- ============================================

SELECT * FROM student;
SELECT * FROM faculty;
SELECT * FROM course;
SELECT * FROM registration;

-- Display complete registration details
SELECT
    s.student_id,
    s.student_name,
    c.course_id,
    c.course_name,
    f.faculty_id,
    f.faculty_name,
    c.course_fee
FROM registration r
JOIN student s
    ON r.student_id = s.student_id
JOIN course c
    ON r.course_id = c.course_id
JOIN faculty f
    ON c.faculty_id = f.faculty_id
ORDER BY s.student_id, c.course_id;
