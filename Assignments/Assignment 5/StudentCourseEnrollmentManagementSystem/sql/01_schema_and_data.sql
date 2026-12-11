
CREATE DATABASE IF NOT EXISTS student_course_enrollment_db;

USE student_course_enrollment_db;

-- 1. Create Student table
CREATE TABLE Student (
                         student_id INT PRIMARY KEY,
                         student_name VARCHAR(100) NOT NULL,
                         email VARCHAR(100) UNIQUE,
                         department VARCHAR(50),
                         age INT
);

-- 2. Create Course table
CREATE TABLE Course (
                        course_id INT PRIMARY KEY,
                        course_name VARCHAR(100) NOT NULL,
                        instructor VARCHAR(100),
                        credits INT
);

-- 3. Create Enrollment table
CREATE TABLE Enrollment (
                            enrollment_id INT PRIMARY KEY,
                            student_id INT NOT NULL,
                            course_id INT NOT NULL,
                            enrollment_date DATE,
                            marks DECIMAL(5,2),

                            CONSTRAINT fk_student
                                FOREIGN KEY (student_id)
                                    REFERENCES Student(student_id),

                            CONSTRAINT fk_course
                                FOREIGN KEY (course_id)
                                    REFERENCES Course(course_id),

                            CONSTRAINT chk_marks
                                CHECK (marks BETWEEN 0 AND 100)
);

-- Insert 10 student records
INSERT INTO Student VALUES
                        (1, 'Pranav', 'pranav@gmail.com', 'IT', 20),
                        (2, 'Arun', 'arun@gmail.com', 'CSE', 21),
                        (3, 'Karthik', 'karthik@gmail.com', 'ECE', 20),
                        (4, 'Divya', 'divya@gmail.com', 'IT', 21),
                        (5, 'Priya', 'priya@gmail.com', 'CSE', 20),
                        (6, 'Rahul', 'rahul@gmail.com', 'EEE', 22),
                        (7, 'Nithya', 'nithya@gmail.com', 'IT', 21),
                        (8, 'Vikram', 'vikram@gmail.com', 'ECE', 22),
                        (9, 'Sneha', 'sneha@gmail.com', 'CSE', 20),
                        (10, 'Ajay', 'ajay@gmail.com', 'IT', 21);

-- Insert 5 course records
INSERT INTO Course VALUES
                       (101, 'Java Programming', 'Dr. Kumar', 4),
                       (102, 'Database Management', 'Dr. Priya', 3),
                       (103, 'Python Programming', 'Mr. Raj', 4),
                       (104, 'Web Development', 'Ms. Anitha', 3),
                       (105, 'Data Structures', 'Mr. Suresh', 4);

-- Insert enrollment records
INSERT INTO Enrollment VALUES
                           (1, 1, 101, '2026-07-01', 92),
                           (2, 1, 102, '2026-07-02', 88),
                           (3, 2, 101, '2026-07-01', 85),
                           (4, 2, 103, '2026-07-03', 78),
                           (5, 3, 102, '2026-07-02', 90),
                           (6, 3, 104, '2026-07-04', 82),
                           (7, 4, 101, '2026-07-01', 95),
                           (8, 4, 105, '2026-07-05', 89),
                           (9, 5, 103, '2026-07-03', 91),
                           (10, 5, 102, '2026-07-02', 87),
                           (11, 6, 104, '2026-07-04', 75),
                           (12, 7, 101, '2026-07-01', 86),
                           (13, 8, 105, '2026-07-05', 80),
                           (14, 9, 103, '2026-07-03', 94),
                           (15, 10, 102, '2026-07-02', 83);

-- Verify records
SELECT * FROM Student;
SELECT * FROM Course;
SELECT * FROM Enrollment;

-- Verify table structures
DESC Student;
DESC Course;
DESC Enrollment;
