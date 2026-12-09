-- DAY 23: AI VERIFICATION LAB
-- Database setup and test dataset

CREATE DATABASE IF NOT EXISTS day23_ai_verification_db;

USE day23_ai_verification_db;

DROP TABLE IF EXISTS complaints;

CREATE TABLE complaints (
    complaint_id VARCHAR(10) PRIMARY KEY,
    category VARCHAR(50) NOT NULL,
    priority VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL
);

INSERT INTO complaints
    (complaint_id, category, priority, status)
VALUES
    ('C101', 'Roads', 'HIGH', 'REGISTERED'),
    ('C102', 'Water', 'MEDIUM', 'RESOLVED'),
    ('C103', 'Electricity', 'HIGH', 'IN_PROGRESS'),
    ('C104', 'Sanitation', 'LOW', 'RESOLVED'),
    ('C105', 'Roads', 'MEDIUM', 'IN_PROGRESS'),
    ('C106', 'Water', 'HIGH', 'REGISTERED');
    
-- Verify the test dataset
SELECT * FROM complaints;

-- Department/category-wise complaint summary
SELECT
    category,
    COUNT(*) AS total_complaints,
    SUM(CASE WHEN status = 'RESOLVED' THEN 1 ELSE 0 END) AS resolved_complaints
FROM complaints
GROUP BY category
ORDER BY category ASC;

-- Complaint count by status
SELECT
    status,
    COUNT(*) AS total_complaints
FROM complaints
GROUP BY status
ORDER BY status ASC;

-- HIGH-priority complaints that are not resolved
SELECT
    complaint_id,
    category,
    priority,
    status
FROM complaints
WHERE priority = 'HIGH'
  AND status <> 'RESOLVED'
ORDER BY complaint_id ASC;