
-- =====================================================
-- HCL JFS-14 - DAY 20 DAILY TASK
-- E-COMMERCE DATABASE REPORTING
-- =====================================================

-- STEP 1: CREATE DATABASE

CREATE DATABASE IF NOT EXISTS ecommerce_db;

USE ecommerce_db;


-- =====================================================
-- STEP 2: DROP EXISTING TABLES
-- =====================================================

DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS employees;
DROP TABLE IF EXISTS customers;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS suppliers;


-- =====================================================
-- STEP 3: CREATE TABLES
-- =====================================================

-- 1. CATEGORIES

CREATE TABLE categories (
    category_id INT PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL
);


-- 2. SUPPLIERS

CREATE TABLE suppliers (
    supplier_id INT PRIMARY KEY,
    supplier_name VARCHAR(100) NOT NULL,
    city VARCHAR(100)
);


-- 3. CUSTOMERS

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    city VARCHAR(100)
);


-- 4. EMPLOYEES

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100) NOT NULL,
    manager_id INT,
    department VARCHAR(100),

    FOREIGN KEY (manager_id)
        REFERENCES employees(employee_id)
);


-- 5. PRODUCTS

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    category_id INT,
    supplier_id INT,
    unit_price DECIMAL(10,2),
    stock_quantity INT,

    FOREIGN KEY (category_id)
        REFERENCES categories(category_id),

    FOREIGN KEY (supplier_id)
        REFERENCES suppliers(supplier_id)
);


-- 6. ORDERS

CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    employee_id INT,
    order_date DATE,
    status VARCHAR(30),

    FOREIGN KEY (customer_id)
        REFERENCES customers(customer_id),

    FOREIGN KEY (employee_id)
        REFERENCES employees(employee_id)
);


-- 7. ORDER ITEMS

CREATE TABLE order_items (
    order_item_id INT PRIMARY KEY,
    order_id INT,
    product_id INT,
    quantity INT,
    unit_price DECIMAL(10,2),

    FOREIGN KEY (order_id)
        REFERENCES orders(order_id),

    FOREIGN KEY (product_id)
        REFERENCES products(product_id)
);


-- =====================================================
-- STEP 4: INSERT SAMPLE DATA
-- =====================================================

-- CATEGORIES

INSERT INTO categories VALUES
(1, 'Electronics'),
(2, 'Accessories'),
(3, 'Home'),
(4, 'Books'),
(5, 'Grocery');


-- SUPPLIERS

INSERT INTO suppliers VALUES
(101, 'Tech Solutions', 'Chennai'),
(102, 'Home Essentials', 'Coimbatore'),
(103, 'Book World', 'Bangalore');


-- CUSTOMERS

INSERT INTO customers VALUES
(1, 'Pranav', 'pranav@gmail.com', 'Karur'),
(2, 'Arun', 'arun@gmail.com', 'Chennai'),
(3, 'Ramesh', 'ramesh@gmail.com', 'Erode'),
(4, 'Karthik', 'karthik@gmail.com', 'Salem'),
(5, 'Suresh', 'suresh@gmail.com', 'Madurai'),
(6, 'Vignesh', 'vignesh@gmail.com', 'Trichy');


-- EMPLOYEES

INSERT INTO employees VALUES
(1, 'Rajesh', NULL, 'Management'),
(2, 'Kumar', 1, 'Sales'),
(3, 'Vijay', 1, 'Sales'),
(4, 'Arun Kumar', 2, 'Support'),
(5, 'Dinesh', 2, 'Support');


-- PRODUCTS

INSERT INTO products VALUES
(201, 'Laptop', 1, 101, 50000, 10),
(202, 'Headphones', 2, 101, 1500, 30),
(203, 'Desk', 3, 102, 7000, 8),
(204, 'Monitor', 1, 101, 12000, 15),
(205, 'Chair', 3, 102, 5000, 20),
(206, 'Camera', 1, 101, 30000, 5),
(207, 'Keyboard', 2, 101, 2000, 25),
(208, 'Novel', 4, 103, 400, 50),
(209, 'Notebook', 4, 103, 100, 100);


-- ORDERS

INSERT INTO orders VALUES
(1001, 1, 2, '2026-11-01', 'DELIVERED'),
(1002, 2, 3, '2026-11-05', 'DELIVERED'),
(1003, 1, 2, '2026-11-10', 'SHIPPED'),
(1004, 3, 4, '2026-11-12', 'CANCELLED'),
(1005, 4, 3, '2026-11-15', 'DELIVERED'),
(1006, 5, 5, '2026-12-01', 'PENDING'),
(1007, 2, 4, '2026-12-02', 'DELIVERED');


-- ORDER ITEMS

INSERT INTO order_items VALUES
(1, 1001, 201, 1, 50000),
(2, 1001, 203, 1, 7000),
(3, 1002, 202, 3, 1500),
(4, 1002, 205, 1, 5000),
(5, 1003, 204, 2, 12000),
(6, 1003, 207, 1, 2000),
(7, 1004, 206, 1, 30000),
(8, 1005, 203, 2, 7000),
(9, 1005, 207, 1, 2000),
(10, 1006, 208, 1, 400),
(11, 1006, 202, 1, 1500),
(12, 1007, 205, 2, 5000),
(13, 1007, 204, 1, 12000);


-- =====================================================
-- STEP 5: VERIFY SAMPLE DATA
-- =====================================================

SELECT * FROM customers;
SELECT * FROM orders;
SELECT * FROM products;
SELECT * FROM suppliers;
SELECT * FROM employees;
SELECT * FROM categories;
SELECT * FROM order_items;


-- =====================================================
-- REPORT 1: CUSTOMERS WHO NEVER PLACED AN ORDER
-- LEFT JOIN + IS NULL
-- =====================================================

SELECT
    c.customer_id,
    c.customer_name,
    c.city

FROM customers c

LEFT JOIN orders o
    ON c.customer_id = o.customer_id

WHERE o.order_id IS NULL;


-- =====================================================
-- REPORT 2: REVENUE PER CATEGORY
-- JOIN + GROUP BY + SUM
-- =====================================================

SELECT
    cat.category_name,

    SUM(oi.quantity * oi.unit_price)
        AS total_revenue

FROM categories cat

INNER JOIN products p
    ON cat.category_id = p.category_id

INNER JOIN order_items oi
    ON p.product_id = oi.product_id

INNER JOIN orders o
    ON oi.order_id = o.order_id

WHERE o.status <> 'CANCELLED'

GROUP BY cat.category_id, cat.category_name

ORDER BY total_revenue DESC;


-- =====================================================
-- REPORT 3: CATEGORIES WITH AVERAGE ORDER VALUE > 500
-- GROUP BY + HAVING
-- =====================================================

SELECT
    category_name,
    ROUND(AVG(category_order_value), 2)
        AS average_order_value

FROM
(
    SELECT
        cat.category_id,
        cat.category_name,
        o.order_id,

        SUM(oi.quantity * oi.unit_price)
            AS category_order_value

    FROM categories cat

    INNER JOIN products p
        ON cat.category_id = p.category_id

    INNER JOIN order_items oi
        ON p.product_id = oi.product_id

    INNER JOIN orders o
        ON oi.order_id = o.order_id

    WHERE o.status <> 'CANCELLED'

    GROUP BY
        cat.category_id,
        cat.category_name,
        o.order_id

) AS category_orders

GROUP BY category_id, category_name

HAVING AVG(category_order_value) > 500

ORDER BY average_order_value DESC;


-- =====================================================
-- REPORT 4: EMPLOYEE AND MANAGER PAIRS
-- SELF JOIN
-- =====================================================

SELECT
    e.employee_id,
    e.employee_name AS employee,

    m.employee_name AS manager,

    e.department

FROM employees e

LEFT JOIN employees m
    ON e.manager_id = m.employee_id

ORDER BY e.employee_id;


-- =====================================================
-- REPORT 5: FULL LIST OF PRODUCTS AND SUPPLIERS
-- UNION
-- =====================================================

SELECT
    'PRODUCT' AS record_type,
    product_name AS name

FROM products

UNION

SELECT
    'SUPPLIER' AS record_type,
    supplier_name AS name

FROM suppliers

ORDER BY record_type, name;


-- =====================================================
-- REPORT 6: TOP SPENDING CUSTOMERS
-- JOIN + GROUP BY + ORDER BY
-- =====================================================

SELECT
    c.customer_id,
    c.customer_name,

    SUM(oi.quantity * oi.unit_price)
        AS total_spending

FROM customers c

INNER JOIN orders o
    ON c.customer_id = o.customer_id

INNER JOIN order_items oi
    ON o.order_id = oi.order_id

WHERE o.status <> 'CANCELLED'

GROUP BY c.customer_id, c.customer_name

ORDER BY total_spending DESC

LIMIT 5;


-- =====================================================
-- REPORT 7: MONTHLY SALES REVENUE
-- GROUP BY + SUM
-- =====================================================

SELECT
    DATE_FORMAT(o.order_date, '%Y-%m')
        AS sales_month,

    SUM(oi.quantity * oi.unit_price)
        AS monthly_revenue

FROM orders o

INNER JOIN order_items oi
    ON o.order_id = oi.order_id

WHERE o.status <> 'CANCELLED'

GROUP BY DATE_FORMAT(o.order_date, '%Y-%m')

ORDER BY sales_month;


-- =====================================================
-- REPORT 8: ORDER COUNT BY STATUS
-- GROUP BY + COUNT
-- =====================================================

SELECT
    status,

    COUNT(order_id) AS total_orders

FROM orders

GROUP BY status

ORDER BY total_orders DESC;


-- =====================================================
-- REPORT 9: PRODUCTS NEVER ORDERED
-- LEFT JOIN + IS NULL
-- =====================================================

SELECT
    p.product_id,
    p.product_name,
    p.unit_price

FROM products p

LEFT JOIN order_items oi
    ON p.product_id = oi.product_id

WHERE oi.product_id IS NULL;


-- =====================================================
-- REPORT 10: SUPPLIER-WISE PRODUCT AND INVENTORY REPORT
-- JOIN + GROUP BY + SUM
-- =====================================================

SELECT
    s.supplier_id,
    s.supplier_name,

    COUNT(p.product_id) AS total_products,

    SUM(p.stock_quantity) AS total_stock,

    SUM(p.stock_quantity * p.unit_price)
        AS inventory_value

FROM suppliers s

LEFT JOIN products p
    ON s.supplier_id = p.supplier_id

GROUP BY s.supplier_id, s.supplier_name

ORDER BY inventory_value DESC;


-- =====================================================
-- END OF DAY 20 DAILY TASK
-- =====================================================
