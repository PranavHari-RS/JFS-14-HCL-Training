
USE student_course_enrollment_db;

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.student_id) AS total_students,
    AVG(e.marks) AS average_marks
FROM Course c
         INNER JOIN Enrollment e
                    ON c.course_id = e.course_id
GROUP BY
    c.course_id,
    c.course_name
ORDER BY average_marks DESC;


SELECT
    c.course_name,
    COUNT(e.student_id) AS total_students,
    AVG(e.marks) AS average_marks
FROM Course c
         INNER JOIN Enrollment e
                    ON c.course_id = e.course_id
GROUP BY
    c.course_id,
    c.course_name
HAVING COUNT(e.student_id) >= 3;

SELECT
    c.course_name,
    COUNT(e.student_id) AS total_students,
    ROUND(AVG(e.marks), 2) AS average_marks
FROM Course c
         INNER JOIN Enrollment e
                    ON c.course_id = e.course_id
GROUP BY
    c.course_id,
    c.course_name
HAVING AVG(e.marks) > 85
ORDER BY average_marks DESC;
