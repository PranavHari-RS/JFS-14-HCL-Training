
USE pgcrp_db;

-- 1. Verify total records in all tables
SELECT 'Citizens' AS table_name, COUNT(*) AS total_records FROM citizens
UNION ALL
SELECT 'Admins', COUNT(*) FROM admins
UNION ALL
SELECT 'Field Workers', COUNT(*) FROM field_workers
UNION ALL
SELECT 'Complaints', COUNT(*) FROM complaints
UNION ALL
SELECT 'Feedback', COUNT(*) FROM complaint_feedback;

-- 2. Worker active complaint workload
SELECT
    fw.worker_id,
    fw.name,
    fw.active_complaint_count,
    COUNT(c.complaint_id) AS actual_active_count
FROM field_workers fw
         LEFT JOIN complaints c
                   ON fw.worker_id = c.assigned_worker_id
                       AND c.status IN ('ASSIGNED', 'IN_PROGRESS')
GROUP BY
    fw.worker_id,
    fw.name,
    fw.active_complaint_count
ORDER BY fw.worker_id;

-- 3. Department complaint summary
SELECT *
FROM vw_department_complaint_summary
ORDER BY department;

-- 4. High-priority unresolved complaints
SELECT
    complaint_id,
    category,
    priority,
    status,
    location
FROM complaints
WHERE priority = 'HIGH'
  AND status <> 'RESOLVED'
ORDER BY complaint_id;

-- 5. Complaints without an assigned worker
SELECT
    complaint_id,
    category,
    status,
    priority
FROM complaints
WHERE assigned_worker_id IS NULL
ORDER BY complaint_id;

-- 6. Feedback rating summary
SELECT
    COUNT(*) AS total_feedback,
    ROUND(AVG(rating), 2) AS average_rating,
    MIN(rating) AS minimum_rating,
    MAX(rating) AS maximum_rating
FROM complaint_feedback;
