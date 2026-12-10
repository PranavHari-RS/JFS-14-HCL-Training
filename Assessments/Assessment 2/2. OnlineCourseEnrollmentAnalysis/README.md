# Online Course Enrollment and Analytics Management System

## 1. Project Overview

The Online Course Enrollment and Analytics Management System is a SQL-based database application developed to manage student details, course information, enrollments, and payment records.

The system helps an educational institution maintain enrollment information, track payment statuses, and generate useful analytical reports using SQL queries.

## 2. Technologies Used

- Database: MySQL
- Query Language: SQL
- Database Tool: MySQL Workbench

## 3. Database Name

`online_course_enrollment_db`

## 4. Database Tables

The database contains four tables:

| Table Name | Description |
|---|---|
| Student | Stores student information |
| Course | Stores course details and fees |
| Enrollment | Maintains student course enrollments |
| Payment | Stores payment details and payment status |

## 5. Constraints Implemented

- PRIMARY KEY – Uniquely identifies each record.
- FOREIGN KEY – Establishes relationships between tables.
- UNIQUE – Prevents duplicate student email addresses.
- NOT NULL – Ensures mandatory fields contain values.
- CHECK – Validates course fees, enrollment status, payment amount, and payment status.

## 6. Sample Data

The database contains:

- 10 student records.
- 5 course records.
- 15 enrollment records.
- 15 payment records.

## 7. SQL Operations Implemented

1. Database and table creation.
2. Inserting student, course, enrollment, and payment records.
3. Retrieving students using the WHERE clause.
4. Filtering course fees using BETWEEN.
5. INNER JOIN to identify students enrolled in multiple courses.
6. LEFT JOIN to display all students, including those without enrollments.
7. GROUP BY to generate course-wise enrollment reports.
8. HAVING to identify courses with more than three enrollments.
9. SUM to calculate successful payment revenue.
10. Creating and retrieving records from a VIEW.
11. Creating an INDEX to improve enrollment searches.
12. Verifying table structures and constraints.
13. Demonstrating transaction management using COMMIT and ROLLBACK.
14. Identifying students with incomplete payments.

## 8. Analytical Results

- Total students: 10
- Total courses: 5
- Total enrollments: 15
- Total payments: 15
- Course with more than three enrollments: Java Programming
- Total successful payment revenue: ₹90,000
- Incomplete payment records: 5
- Student without enrollment: Manoj

## 9. Conclusion

The Online Course Enrollment and Analytics Management System successfully demonstrates relational database design and SQL query implementation.

It provides an organized approach to managing students, courses, enrollments, and payments while generating analytical reports. The project demonstrates practical knowledge of SQL joins, aggregate functions, constraints, views, indexes, and transaction management.
