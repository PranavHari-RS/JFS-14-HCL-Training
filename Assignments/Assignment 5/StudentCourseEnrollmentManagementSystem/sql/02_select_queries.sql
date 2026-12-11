
USE student_course_enrollment_db;

-- 1. WHERE
-- Display students belonging to IT department
SELECT *
FROM Student
WHERE department = 'IT';


-- 2. IN
-- Display students from IT and CSE departments
SELECT *
FROM Student
WHERE department IN ('IT', 'CSE');


-- 3. BETWEEN
-- Display students whose age is between 20 and 21
SELECT *
FROM Student
WHERE age BETWEEN 20 AND 21;


-- 4. LIKE
-- Display students whose names start with 'P'
SELECT *
FROM Student
WHERE student_name LIKE 'P%';


-- Additional LIKE example
-- Display courses containing the word 'Programming'
SELECT *
FROM Course
WHERE course_name LIKE '%Programming%';
