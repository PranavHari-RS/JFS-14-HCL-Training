
-- ============================================================
-- HCL JFS-14 - DAY 21 DAILY TASK
-- DATABASE CONSTRAINTS, COMPOSITE INDEX, EXPLAIN,
-- REPORTING VIEW AND CASCADING DELETE
-- ============================================================

-- PART 0: CREATE A SEPARATE DAILY TASK DATABASE

CREATE DATABASE IF NOT EXISTS hcl_day21_daily_task_db;

USE hcl_day21_daily_task_db;

-- Rebuild only this dedicated daily task database
DROP VIEW IF EXISTS vw_daily_department_report;
DROP TABLE IF EXISTS complaint_feedback;
DROP TABLE IF EXISTS complaints;
DROP TABLE IF EXISTS citizens;


-- PART 1: CREATE TABLES WITH BUSINESS CONSTRAINTS

CREATE TABLE citizens (
                          citizen_id VARCHAR(20) PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          email VARCHAR(100) NOT NULL UNIQUE,
                          address VARCHAR(255)
);

CREATE TABLE complaints (
                            complaint_id VARCHAR(20) PRIMARY KEY,
                            citizen_id VARCHAR(20) NOT NULL,
                            category VARCHAR(50) NOT NULL,
                            description VARCHAR(255) NOT NULL,
                            status VARCHAR(30) NOT NULL,
                            priority VARCHAR(20) NOT NULL,

                            CONSTRAINT chk_daily_status
                                CHECK (status IN (
                                                  'REGISTERED',
                                                  'ROUTED',
                                                  'ASSIGNED',
                                                  'IN_PROGRESS',
                                                  'RESOLVED',
                                                  'REOPENED'
                                    )),

                            CONSTRAINT chk_daily_priority
                                CHECK (priority IN ('LOW', 'MEDIUM', 'HIGH')),

                            CONSTRAINT fk_daily_citizen
                                FOREIGN KEY (citizen_id)
                                    REFERENCES citizens(citizen_id)
                                    ON DELETE CASCADE
);

CREATE TABLE complaint_feedback (
                                    feedback_id INT AUTO_INCREMENT PRIMARY KEY,
                                    complaint_id VARCHAR(20) NOT NULL UNIQUE,
                                    rating INT NOT NULL,
                                    comments VARCHAR(255),

                                    CONSTRAINT chk_daily_rating
                                        CHECK (rating BETWEEN 1 AND 5),

                                    CONSTRAINT fk_daily_feedback_complaint
                                        FOREIGN KEY (complaint_id)
                                            REFERENCES complaints(complaint_id)
                                            ON DELETE CASCADE
);


-- PART 2: INSERT VALID SAMPLE DATA

INSERT INTO citizens
(citizen_id, name, email, address)
VALUES
    ('C001', 'Pranav', 'pranav@example.com', 'Karur'),
    ('C002', 'Arun', 'arun@example.com', 'Erode'),
    ('C003', 'Kumar', 'kumar@example.com', 'Salem'),
    ('C004', 'Ravi', 'ravi@example.com', 'Coimbatore');

INSERT INTO complaints
(complaint_id, citizen_id, category, description, status, priority)
VALUES
    ('G101', 'C001', 'ROADS', 'Damaged road', 'REGISTERED', 'HIGH'),
    ('G102', 'C002', 'WATER', 'Water leakage', 'IN_PROGRESS', 'MEDIUM'),
    ('G103', 'C003', 'ROADS', 'Pothole issue', 'REGISTERED', 'HIGH'),
    ('G104', 'C004', 'ELECTRICITY', 'Power interruption', 'RESOLVED', 'LOW'),
    ('G105', 'C001', 'SANITATION', 'Garbage collection', 'ASSIGNED', 'MEDIUM'),
    ('G106', 'C002', 'WATER', 'Water shortage', 'REGISTERED', 'HIGH'),
    ('G107', 'C003', 'ROADS', 'Road repair request', 'IN_PROGRESS', 'MEDIUM'),
    ('G108', 'C004', 'ELECTRICITY', 'Street light issue', 'REGISTERED', 'LOW');

INSERT INTO complaint_feedback
(complaint_id, rating, comments)
VALUES
    ('G104', 5, 'Issue resolved successfully');

-- Verify valid sample records
SELECT * FROM citizens;
SELECT * FROM complaints;
SELECT * FROM complaint_feedback;


-- PART 3: PROVE THAT CONSTRAINTS REJECT INVALID DATA
-- Run EACH invalid INSERT separately.
-- Each statement is expected to produce an error.

-- TEST 1: NOT NULL CONSTRAINT
INSERT INTO citizens
(citizen_id, name, email, address)
VALUES
    ('C101', NULL, 'invalid1@example.com', 'Karur');

-- TEST 2: UNIQUE CONSTRAINT
INSERT INTO citizens
(citizen_id, name, email, address)
VALUES
    ('C102', 'Test User', 'pranav@example.com', 'Karur');

-- TEST 3: CHECK CONSTRAINT ON STATUS
INSERT INTO complaints
(complaint_id, citizen_id, category, description, status, priority)
VALUES
    ('G201', 'C001', 'ROADS', 'Test complaint', 'INVALID', 'HIGH');

-- TEST 4: CHECK CONSTRAINT ON PRIORITY
INSERT INTO complaints
(complaint_id, citizen_id, category, description, status, priority)
VALUES
    ('G202', 'C001', 'ROADS', 'Test complaint', 'REGISTERED', 'URGENT');

-- TEST 5: FOREIGN KEY CONSTRAINT
INSERT INTO complaints
(complaint_id, citizen_id, category, description, status, priority)
VALUES
    ('G203', 'C999', 'ROADS', 'Invalid citizen complaint', 'REGISTERED', 'HIGH');

-- TEST 6: CHECK CONSTRAINT ON FEEDBACK RATING
INSERT INTO complaint_feedback
(complaint_id, rating, comments)
VALUES
    ('G101', 7, 'Invalid rating');

-- TEST 7: UNIQUE CONSTRAINT ON FEEDBACK
INSERT INTO complaint_feedback
(complaint_id, rating, comments)
VALUES
    ('G104', 4, 'Duplicate feedback');


-- PART 4: COMPOSITE INDEX AND EXPLAIN COMPARISON

-- BEFORE INDEX
EXPLAIN
SELECT complaint_id, category, status
FROM complaints
WHERE category = 'ROADS'
  AND status = 'REGISTERED';

-- CREATE COMPOSITE INDEX
CREATE INDEX idx_daily_category_status
    ON complaints(category, status);

-- AFTER INDEX
-- FORCE INDEX makes the composite index visible in EXPLAIN.
EXPLAIN
SELECT complaint_id, category, status
FROM complaints FORCE INDEX (idx_daily_category_status)
WHERE category = 'ROADS'
  AND status = 'REGISTERED';

-- Verify index
SHOW INDEX FROM complaints;


-- PART 5: CREATE REPORTING VIEW

CREATE OR REPLACE VIEW vw_daily_department_report AS
SELECT
    category AS department,
    COUNT(*) AS total_complaints,
    SUM(CASE WHEN status = 'REGISTERED' THEN 1 ELSE 0 END)
             AS registered_complaints,
    SUM(CASE WHEN status = 'IN_PROGRESS' THEN 1 ELSE 0 END)
             AS in_progress_complaints,
    SUM(CASE WHEN status = 'RESOLVED' THEN 1 ELSE 0 END)
             AS resolved_complaints,
    SUM(CASE WHEN priority = 'HIGH' THEN 1 ELSE 0 END)
             AS high_priority_complaints
FROM complaints
GROUP BY category;

-- Display reporting view
SELECT *
FROM vw_daily_department_report
ORDER BY total_complaints DESC;


-- PART 6: TEST CASCADING DELETE

-- Insert a separate test citizen
INSERT INTO citizens
(citizen_id, name, email, address)
VALUES
    ('C999', 'Cascade Test', 'cascade@example.com', 'Karur');

-- Insert complaint belonging to test citizen
INSERT INTO complaints
(complaint_id, citizen_id, category, description, status, priority)
VALUES
    ('G999', 'C999', 'ROADS', 'Cascade delete test', 'REGISTERED', 'HIGH');

-- Insert feedback for test complaint
INSERT INTO complaint_feedback
(complaint_id, rating, comments)
VALUES
    ('G999', 5, 'Cascade test feedback');

-- CHECK BEFORE DELETE
SELECT * FROM citizens WHERE citizen_id = 'C999';
SELECT * FROM complaints WHERE complaint_id = 'G999';
SELECT * FROM complaint_feedback WHERE complaint_id = 'G999';

-- DELETE PARENT RECORD
DELETE FROM citizens WHERE citizen_id = 'C999';

-- CHECK AFTER DELETE
SELECT * FROM citizens WHERE citizen_id = 'C999';
SELECT * FROM complaints WHERE complaint_id = 'G999';
SELECT * FROM complaint_feedback WHERE complaint_id = 'G999';


-- PART 7: FINAL VERIFICATION

SHOW CREATE TABLE citizens;
SHOW CREATE TABLE complaints;
SHOW CREATE TABLE complaint_feedback;

SHOW INDEX FROM complaints;

SHOW CREATE VIEW vw_daily_department_report;

SELECT * FROM vw_daily_department_report;
