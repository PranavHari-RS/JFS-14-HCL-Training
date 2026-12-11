
# Student Course Enrollment Management System

## Project Description

The Student Course Enrollment Management System is a
MySQL-based database project developed as part of
HCL JFS-14 Assignment 5.

The project manages student details, course information,
and student course enrollments using relational database
concepts.

It demonstrates SQL queries, table relationships,
JOIN operations, aggregate functions, and transaction
management.

## Technologies Used

- MySQL 8.0+
- MySQL Workbench
- SQL

## Database Details

Main Database:
student_course_enrollment_db

Transaction Test Database:
assignment5_transaction_test_db

## Tables

1. Student
2. Course
3. Enrollment

## Assignment Requirements Completed

### 1. Table Creation
- Created Student, Course, and Enrollment tables.
- Implemented Primary Keys and Foreign Keys.

### 2. Data Insertion
- Inserted at least 10 student records.
- Inserted 5 course records.
- Inserted 15 enrollment records.

### 3. SELECT Queries
- WHERE
- IN
- BETWEEN
- LIKE

### 4. JOIN Operations
- INNER JOIN
- LEFT JOIN

### 5. Aggregate Functions
- GROUP BY
- HAVING
- COUNT()
- AVG()

### 6. Transaction Management
- START TRANSACTION
- COMMIT
- ROLLBACK

## Project Structure

StudentCourseEnrollmentManagementSystem/
|
|-- sql/
|   |-- 01_schema_and_data.sql
|   |-- 02_select_queries.sql
|   |-- 03_join_queries.sql
|   |-- 04_aggregate_reports.sql
|   |-- 05_transaction_demo.sql
|
|-- docs/
|   |-- ASSIGNMENT_REPORT.md
|
|-- output/
|
|-- README.md

## How to Execute

1. Open MySQL Workbench.
2. Connect to the MySQL server.
3. Execute 01_schema_and_data.sql.
4. Execute 02_select_queries.sql.
5. Execute 03_join_queries.sql.
6. Execute 04_aggregate_reports.sql.
7. Execute 05_transaction_demo.sql.
8. Verify the output of each query.

## Conclusion

This project demonstrates practical implementation
of relational database concepts and SQL operations.

It provides experience in database design, data
manipulation, data retrieval, report generation,
and transaction management.