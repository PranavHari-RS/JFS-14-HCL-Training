
-- =========================================================
-- HCL JFS-14 - DAY 20
-- PUBLIC GRIEVANCE COMPLAINT REDRESSAL PORTAL
-- FIVE BUSINESS REPORTS USING JOIN, GROUP BY AND HAVING
-- =========================================================

USE pgcrp_db;


-- =========================================================
-- REPORT 1: DEPARTMENT-WISE COMPLAINT STATISTICS
-- =========================================================
-- Business Purpose:
-- Analyze the number of complaints received by each
-- department, including resolved, pending and escalated
-- complaints.
--
-- Tables: complaints, field_workers

SELECT
    c.category AS department,
    COUNT(c.complaint_id) AS total_complaints,
    COUNT(fw.worker_id) AS assigned_complaints,

    SUM(CASE
            WHEN c.status = 'RESOLVED' THEN 1
            ELSE 0
        END) AS resolved_complaints,

    SUM(CASE
            WHEN c.status = 'IN_PROGRESS' THEN 1
            ELSE 0
        END) AS in_progress_complaints,

    SUM(CASE
            WHEN c.status = 'REGISTERED' THEN 1
            ELSE 0
        END) AS registered_complaints,

    SUM(CASE
            WHEN c.escalated = TRUE THEN 1
            ELSE 0
        END) AS escalated_complaints,

    SUM(CASE
            WHEN c.assigned_worker_id IS NULL THEN 1
            ELSE 0
        END) AS unassigned_complaints

FROM complaints c
         LEFT JOIN field_workers fw
                   ON c.assigned_worker_id = fw.worker_id

GROUP BY c.category

HAVING COUNT(c.complaint_id) >= 1

ORDER BY total_complaints DESC;


-- =========================================================
-- REPORT 2: FIELD WORKER PERFORMANCE ANALYSIS
-- =========================================================
-- Business Purpose:
-- Evaluate field worker performance based on the number
-- of complaints assigned, resolved and still active.
--
-- Tables: field_workers, complaints

SELECT
    fw.worker_id,
    fw.name AS worker_name,
    fw.department,

    COUNT(c.complaint_id) AS assigned_complaints,

    SUM(CASE
            WHEN c.status = 'RESOLVED' THEN 1
            ELSE 0
        END) AS resolved_complaints,

    SUM(CASE
            WHEN c.status = 'IN_PROGRESS'
                OR c.status = 'REGISTERED' THEN 1
            ELSE 0
        END) AS pending_complaints

FROM field_workers fw
         INNER JOIN complaints c
                    ON fw.worker_id = c.assigned_worker_id

GROUP BY
    fw.worker_id,
    fw.name,
    fw.department

HAVING COUNT(c.complaint_id) >= 1

ORDER BY resolved_complaints DESC;


-- =========================================================
-- REPORT 3: CITIZEN COMPLAINT ACTIVITY ANALYSIS
-- =========================================================
-- Business Purpose:
-- Identify citizens who have submitted complaints and
-- analyze their complaint activity.
--
-- Tables: citizens, complaints

SELECT
    ci.citizen_id,
    ci.name AS citizen_name,
    ci.address,

    COUNT(c.complaint_id) AS total_complaints,

    SUM(CASE
            WHEN c.status = 'RESOLVED' THEN 1
            ELSE 0
        END) AS resolved_complaints,

    SUM(CASE
            WHEN c.status = 'IN_PROGRESS' THEN 1
            ELSE 0
        END) AS in_progress_complaints,

    SUM(CASE
            WHEN c.status = 'REGISTERED' THEN 1
            ELSE 0
        END) AS registered_complaints

FROM citizens ci
         INNER JOIN complaints c
                    ON ci.citizen_id = c.citizen_id

GROUP BY
    ci.citizen_id,
    ci.name,
    ci.address

HAVING COUNT(c.complaint_id) >= 1

ORDER BY total_complaints DESC;


-- =========================================================
-- REPORT 4: DEPARTMENT-WISE COMPLAINT STATUS ANALYSIS
-- =========================================================
-- Business Purpose:
-- Understand the distribution of complaint statuses
-- across departments and identify workload patterns.
--
-- Tables: complaints, citizens, field_workers

SELECT
    c.category AS department,
    c.status,

    COUNT(DISTINCT c.complaint_id) AS total_complaints,

    COUNT(DISTINCT ci.citizen_id) AS affected_citizens,

    COUNT(DISTINCT fw.worker_id) AS assigned_workers

FROM complaints c

         INNER JOIN citizens ci
                    ON c.citizen_id = ci.citizen_id

         LEFT JOIN field_workers fw
                   ON c.assigned_worker_id = fw.worker_id

GROUP BY
    c.category,
    c.status

HAVING COUNT(DISTINCT c.complaint_id) >= 1

ORDER BY
    c.category,
    total_complaints DESC;


-- =========================================================
-- REPORT 5: CITIZEN FEEDBACK AND SATISFACTION ANALYSIS
-- =========================================================
-- Business Purpose:
-- Calculate average citizen feedback ratings for each
-- department and identify departments with good ratings.
--
-- Tables: citizens, complaints, complaint_feedback

SELECT
    c.category AS department,

    COUNT(cf.feedback_id) AS total_feedback,

    ROUND(AVG(cf.rating), 2) AS average_rating,

    SUM(CASE
            WHEN cf.rating >= 4 THEN 1
            ELSE 0
        END) AS positive_feedback,

    SUM(CASE
            WHEN cf.rating <= 2 THEN 1
            ELSE 0
        END) AS low_ratings

FROM complaints c

         INNER JOIN citizens ci
                    ON c.citizen_id = ci.citizen_id

         INNER JOIN complaint_feedback cf
                    ON c.complaint_id = cf.complaint_id
                        AND ci.citizen_id = cf.citizen_id

GROUP BY c.category

HAVING AVG(cf.rating) >= 3.5

ORDER BY average_rating DESC;


-- =========================================================
-- END OF DAY 20 BUSINESS REPORTS
-- =========================================================
