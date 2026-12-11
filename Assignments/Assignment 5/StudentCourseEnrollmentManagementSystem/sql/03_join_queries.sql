
USE student_course_enrollment_db;

-- INNER JOIN
SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_date,
    e.marks
FROM Student s
         INNER JOIN Enrollment e
                    ON s.student_id = e.student_id
         INNER JOIN Course c
                    ON e.course_id = c.course_id
ORDER BY s.student_id;


USE student_course_enrollment_db;

-- LEFT JOIN
SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.marks
FROM Student s
         LEFT JOIN Enrollment e
                   ON s.student_id = e.student_id
         LEFT JOIN Course c
                   ON e.course_id = c.course_id
ORDER BY s.student_id;


-- Insert an additional student without enrollment
INSERT INTO Student VALUES
    (11, 'Manoj', 'manoj@gmail.com', 'MECH', 22);

-- Run LEFT JOIN again
SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.marks
FROM Student s
         LEFT JOIN Enrollment e
                   ON s.student_id = e.student_id
         LEFT JOIN Course c
                   ON e.course_id = c.course_id
ORDER BY s.student_id;
