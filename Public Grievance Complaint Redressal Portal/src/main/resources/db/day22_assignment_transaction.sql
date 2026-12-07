
-- =====================================================
-- HCL JFS-14 - DAY 22
-- PUBLIC GRIEVANCE COMPLAINT REDRESSAL PORTAL
-- TRANSACTION MANAGEMENT AND ROLLBACK
-- =====================================================

USE pgcrp_db;

-- =====================================================
-- PART 1: CHECK INITIAL DATA
-- =====================================================

SELECT
    c.complaint_id,
    c.category,
    c.status,
    c.assigned_worker_id,
    w.worker_id,
    w.name AS worker_name,
    w.available,
    w.active_complaint_count
FROM complaints c
         JOIN field_workers w
              ON w.department = c.category
WHERE c.complaint_id = 'C104'
  AND w.worker_id = 'W004';


-- =====================================================
-- PART 2: SUCCESSFUL TRANSACTION (COMMIT)
-- Operation: Assign W004 to complaint C104
-- =====================================================

START TRANSACTION;

-- Lock complaint row
SELECT complaint_id, status, assigned_worker_id
FROM complaints
WHERE complaint_id = 'C104'
    FOR UPDATE;

-- Lock worker row
SELECT worker_id, available, active_complaint_count
FROM field_workers
WHERE worker_id = 'W004'
    FOR UPDATE;

-- Assign worker to complaint
UPDATE complaints
SET assigned_worker_id = 'W004',
    status = 'IN_PROGRESS'
WHERE complaint_id = 'C104'
  AND status = 'REGISTERED'
  AND assigned_worker_id IS NULL;

-- Increase worker's active complaint count
UPDATE field_workers
SET active_complaint_count = active_complaint_count + 1
WHERE worker_id = 'W004'
  AND available = TRUE
  AND department = 'Sanitation';

-- Save both changes permanently
COMMIT;

-- Verify successful transaction
SELECT complaint_id, status, assigned_worker_id
FROM complaints
WHERE complaint_id = 'C104';

SELECT worker_id, available, active_complaint_count
FROM field_workers
WHERE worker_id = 'W004';


-- =====================================================
-- PART 3: ROLLBACK DEMONSTRATION
-- Operation: Assign W008 to complaint C108
-- Simulate a failure before transaction completion
-- =====================================================

START TRANSACTION;

-- Lock complaint row
SELECT complaint_id, status, assigned_worker_id
FROM complaints
WHERE complaint_id = 'C108'
    FOR UPDATE;

-- Lock worker row
SELECT worker_id, available, active_complaint_count
FROM field_workers
WHERE worker_id = 'W008'
    FOR UPDATE;

-- First database operation
UPDATE complaints
SET assigned_worker_id = 'W008',
    status = 'IN_PROGRESS'
WHERE complaint_id = 'C108'
  AND status = 'REGISTERED'
  AND assigned_worker_id IS NULL;

-- Second database operation
UPDATE field_workers
SET active_complaint_count = active_complaint_count + 1
WHERE worker_id = 'W008'
  AND available = TRUE
  AND department = 'Sanitation';

-- Inspect the uncommitted changes
SELECT complaint_id, status, assigned_worker_id
FROM complaints
WHERE complaint_id = 'C108';

SELECT worker_id, active_complaint_count
FROM field_workers
WHERE worker_id = 'W008';

-- Simulate transaction failure:
-- Undo both updates instead of committing
ROLLBACK;


-- =====================================================
-- PART 4: VERIFY ROLLBACK
-- Original values must be restored
-- =====================================================

SELECT complaint_id, status, assigned_worker_id
FROM complaints
WHERE complaint_id = 'C108';

SELECT worker_id, available, active_complaint_count
FROM field_workers
WHERE worker_id = 'W008';


-- =====================================================
-- END OF DAY 22
-- =====================================================