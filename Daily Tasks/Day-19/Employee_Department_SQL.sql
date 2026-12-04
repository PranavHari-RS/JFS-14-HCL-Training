
-- ============================================
-- DAY 19 DAILY TASK
-- EMPLOYEES AND DEPARTMENTS DATABASE
-- ============================================

CREATE DATABASE IF NOT EXISTS employee_management_db;

USE employee_management_db;

-- Drop existing tables if resetting
DROP TABLE IF EXISTS employees;
DROP TABLE IF EXISTS departments;

-- ============================================
-- 1. DEPARTMENTS TABLE
-- ============================================

CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50) NOT NULL UNIQUE,
    location VARCHAR(100)
);

-- ============================================
-- 2. EMPLOYEES TABLE
-- ============================================

CREATE TABLE employees (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    salary DECIMAL(10,2) NOT NULL,
    department_id INT,
    hire_date DATE,
    city VARCHAR(50),

    CONSTRAINT fk_employee_department
        FOREIGN KEY (department_id)
        REFERENCES departments(department_id)
);

-- ============================================
-- END OF TABLE CREATION
-- ============================================

-- ============================================
-- INSERT 5 DEPARTMENTS
-- ============================================

INSERT INTO departments
(department_id, department_name, location)
VALUES
(1, 'IT', 'Chennai'),
(2, 'HR', 'Bangalore'),
(3, 'Finance', 'Coimbatore'),
(4, 'Marketing', 'Hyderabad'),
(5, 'Sales', 'Mumbai');

-- ============================================
-- INSERT 30 EMPLOYEES
-- ============================================

INSERT INTO employees
(first_name, last_name, email, salary,
 department_id, hire_date, city)
VALUES
('Arun', 'Kumar', 'arun@gmail.com', 45000, 1, '2022-01-15', 'Chennai'),
('Pranav', 'Hari', 'pranav@gmail.com', 65000, 1, '2023-06-10', 'Karur'),
('Ajay', 'Raj', 'ajay@gmail.com', 55000, 1, '2021-03-20', 'Coimbatore'),
('Anand', 'Kumar', 'anand@gmail.com', 72000, 1, '2020-07-12', 'Chennai'),
('Bala', 'Murugan', 'bala@gmail.com', 38000, 2, '2023-02-18', 'Bangalore'),
('Deepak', 'Raj', 'deepak@gmail.com', 42000, 2, '2022-05-25', 'Bangalore'),
('Divya', 'Shree', 'divya@gmail.com', 58000, 2, '2021-09-14', 'Chennai'),
('Anitha', 'Devi', 'anitha@gmail.com', 62000, 2, '2019-11-05', 'Hyderabad'),
('Ganesh', 'Kumar', 'ganesh@gmail.com', 50000, 3, '2022-04-17', 'Coimbatore'),
('Hari', 'Prasad', 'hari@gmail.com', 68000, 3, '2020-08-22', 'Chennai'),
('Karthik', 'Raja', 'karthik@gmail.com', 75000, 3, '2019-01-30', 'Mumbai'),
('Aarthi', 'Lakshmi', 'aarthi@gmail.com', 47000, 3, '2023-07-19', 'Coimbatore'),
('Manoj', 'Kumar', 'manoj@gmail.com', 40000, 4, '2022-10-11', 'Hyderabad'),
('Naveen', 'Raj', 'naveen@gmail.com', 52000, 4, '2021-12-08', 'Chennai'),
('Priya', 'Sharma', 'priya@gmail.com', 60000, 4, '2020-05-16', 'Bangalore'),
('Akash', 'Dev', 'akash@gmail.com', 48000, 4, '2023-03-21', 'Hyderabad'),
('Ramesh', 'Babu', 'ramesh@gmail.com', 35000, 5, '2022-06-13', 'Mumbai'),
('Suresh', 'Kumar', 'suresh@gmail.com', 44000, 5, '2021-04-09', 'Chennai'),
('Vijay', 'Raj', 'vijay@gmail.com', 70000, 5, '2019-09-27', 'Coimbatore'),
('Anandhi', 'Devi', 'anandhi@gmail.com', 56000, 5, '2020-02-14', 'Mumbai'),
('Ajith', 'Kumar', 'ajith@gmail.com', 80000, 1, '2018-06-01', 'Chennai'),
('Arun', 'Prakash', 'arun.prakash@gmail.com', 39000, 2, '2023-08-12', 'Bangalore'),
('Ashwin', 'Raj', 'ashwin@gmail.com', 61000, 3, '2021-01-25', 'Coimbatore'),
('Abinaya', 'Devi', 'abinaya@gmail.com', 53000, 4, '2022-09-05', 'Hyderabad'),
('Bharath', 'Kumar', 'bharath@gmail.com', 46000, 5, '2023-04-18', 'Mumbai'),
('Charan', 'Raj', 'charan@gmail.com', 90000, 1, '2017-12-10', 'Chennai'),
('Dinesh', 'Kumar', 'dinesh@gmail.com', 57000, 2, '2020-10-20', 'Bangalore'),
('Gokul', 'Raj', 'gokul@gmail.com', 64000, 3, '2019-07-15', 'Coimbatore'),
('Harish', 'Kumar', 'harish@gmail.com', 43000, 4, '2022-11-22', 'Hyderabad'),
('Kavin', 'Raj', 'kavin@gmail.com', 67000, 5, '2020-03-17', 'Mumbai');

SELECT COUNT(*) AS total_departments
FROM departments;

SELECT COUNT(*) AS total_employees
FROM employees;

SELECT * FROM departments;

SELECT * FROM employees;

SELECT *
FROM employees
WHERE salary BETWEEN 40000 AND 60000;

SELECT *
FROM employees
WHERE first_name LIKE 'A%';

SELECT *
FROM employees
WHERE department_id IN (1, 2, 3);

SELECT first_name, last_name, salary
FROM employees
WHERE salary > 60000;

SELECT first_name, last_name, salary
FROM employees
ORDER BY salary DESC;

SELECT first_name, last_name, salary
FROM employees
ORDER BY salary ASC;

SELECT *
FROM employees
WHERE hire_date > '2022-01-01';

SELECT *
FROM employees
WHERE city = 'Chennai';

SELECT *
FROM employees
WHERE first_name LIKE '%an%';

SELECT first_name, last_name, salary
FROM employees
ORDER BY salary DESC
LIMIT 5;

SELECT
    e.employee_id,
    e.first_name,
    e.last_name,
    e.salary,
    d.department_name
FROM employees e
JOIN departments d
ON e.department_id = d.department_id
ORDER BY d.department_name ASC, e.salary DESC;

START TRANSACTION;

UPDATE employees
SET salary = 70000
WHERE employee_id = 2;

-- Check the updated value
SELECT *
FROM employees
WHERE employee_id = 2;

-- Cancel the update
ROLLBACK;

-- Verify that the original salary is restored
SELECT *
FROM employees
WHERE employee_id = 2;

START TRANSACTION;

UPDATE employees
SET salary = 70000
WHERE employee_id = 2;

SELECT *
FROM employees
WHERE employee_id = 2;

COMMIT;

-- Verify permanent update
SELECT *
FROM employees
WHERE employee_id = 2;