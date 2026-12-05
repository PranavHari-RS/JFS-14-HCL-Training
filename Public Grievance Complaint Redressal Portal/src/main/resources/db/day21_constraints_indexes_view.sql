
-- ============================================================
-- HCL JFS-14 - DAY 21
-- PUBLIC GRIEVANCE COMPLAINT REDRESSAL PORTAL
-- BUSINESS RULE CONSTRAINTS, INDEXES AND REPORTING VIEW
-- ============================================================

USE pgcrp_db;

-- ============================================================
-- PART 1: BUSINESS RULE CONSTRAINTS
-- ============================================================

-- 1. Only valid complaint statuses are allowed.
-- Matches the Java ComplaintStatus enum.

ALTER TABLE complaints
    ADD CONSTRAINT chk_complaint_status
        CHECK (
            status IN (
                       'REGISTERED',
                       'ROUTED',
                       'ASSIGNED',
                       'IN_PROGRESS',
                       'RESOLVED',
                       'REOPENED'
                )
            );

-- 2. Escalation flag must be either TRUE or FALSE.

ALTER TABLE complaints
    ADD CONSTRAINT chk_complaint_escalated
        CHECK (escalated IN (0, 1));

-- 3. Reopened flag must be either TRUE or FALSE.

ALTER TABLE complaints
    ADD CONSTRAINT chk_complaint_reopened
        CHECK (reopened IN (0, 1));

-- 4. Field worker availability must be TRUE or FALSE.

ALTER TABLE field_workers
    ADD CONSTRAINT chk_worker_available
        CHECK (available IN (0, 1));

-- 5. Active complaint count cannot be negative.

ALTER TABLE field_workers
    ADD CONSTRAINT chk_worker_active_count
        CHECK (active_complaint_count >= 0);

-- 6. A complaint must have a unique citizen/complaint pair.
-- This supports the composite foreign key below.

ALTER TABLE complaints
    ADD CONSTRAINT uq_complaint_citizen_pair
        UNIQUE (citizen_id, complaint_id);

-- 7. A complaint can receive only one feedback record.

ALTER TABLE complaint_feedback
    ADD CONSTRAINT uq_feedback_complaint
        UNIQUE (complaint_id);

-- 8. Feedback must be submitted by the citizen who
-- originally filed that complaint.

ALTER TABLE complaint_feedback
    ADD CONSTRAINT fk_feedback_citizen_complaint
        FOREIGN KEY (citizen_id, complaint_id)
            REFERENCES complaints (citizen_id, complaint_id);

-- ============================================================
-- PART 2: TWO JUSTIFIED PERFORMANCE INDEXES
-- ============================================================

-- INDEX 1:
-- Supports department/category-wise complaint status reports.
-- Useful for Day 20 Reports 1 and 4.

CREATE INDEX idx_complaint_category_status
    ON complaints (category, status);

-- INDEX 2:
-- Supports worker-wise complaint and workload filtering.
-- Useful for Day 20 Report 2.

CREATE INDEX idx_complaint_worker_status
    ON complaints (assigned_worker_id, status);

-- ============================================================
-- PART 3: REPORTING VIEW
-- Department-wise Complaint Summary
-- ============================================================

CREATE OR REPLACE VIEW vw_department_complaint_summary AS

SELECT
    c.category AS department,

    COUNT(c.complaint_id) AS total_complaints,

    SUM(
            CASE
                WHEN c.assigned_worker_id IS NOT NULL THEN 1
                ELSE 0
                END
    ) AS assigned_complaints,

    SUM(
            CASE
                WHEN c.status = 'RESOLVED' THEN 1
                ELSE 0
                END
    ) AS resolved_complaints,

    SUM(
            CASE
                WHEN c.status = 'IN_PROGRESS' THEN 1
                ELSE 0
                END
    ) AS in_progress_complaints,

    SUM(
            CASE
                WHEN c.status = 'REGISTERED' THEN 1
                ELSE 0
                END
    ) AS registered_complaints,

    SUM(
            CASE
                WHEN c.escalated = TRUE THEN 1
                ELSE 0
                END
    ) AS escalated_complaints,

    SUM(
            CASE
                WHEN c.assigned_worker_id IS NULL THEN 1
                ELSE 0
                END
    ) AS unassigned_complaints,

    COUNT(cf.feedback_id) AS total_feedback,

    ROUND(AVG(cf.rating), 2) AS average_rating

FROM complaints c

         LEFT JOIN complaint_feedback cf
                   ON c.complaint_id = cf.complaint_id

GROUP BY c.category;

-- ============================================================
-- PART 4: VERIFICATION QUERIES
-- ============================================================

-- 1. Verify all complaint constraints.

SHOW CREATE TABLE complaints;

-- 2. Verify field worker constraints.

SHOW CREATE TABLE field_workers;

-- 3. Verify feedback constraints.

SHOW CREATE TABLE complaint_feedback;

-- 4. Verify newly created indexes.

SHOW INDEX FROM complaints;

-- 5. Verify reporting view.

SHOW CREATE VIEW vw_department_complaint_summary;

-- 6. Display department-wise reporting results.

SELECT *
FROM vw_department_complaint_summary
ORDER BY total_complaints DESC;

-- ============================================================
-- END OF DAY 21
-- ============================================================
