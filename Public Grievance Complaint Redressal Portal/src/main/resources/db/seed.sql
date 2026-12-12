
-- ============================================
-- HCL JFS-14 - DAY 19
-- PGCRP SAMPLE SEED DATA
-- ============================================

USE pgcrp_db;

-- ============================================
-- 1. INSERT 20 CITIZENS
-- ============================================

INSERT INTO citizens
(citizen_id, name, email, phone_number, address)
VALUES
    ('CIT001','Arun Kumar','arun@gmail.com','9876500001','Karur'),
    ('CIT002','Pranav Hari','pranav@gmail.com','9876500002','Karur'),
    ('CIT003','Ramesh','ramesh@gmail.com','9876500003','Erode'),
    ('CIT004','Suresh','suresh@gmail.com','9876500004','Salem'),
    ('CIT005','Karthik','karthik@gmail.com','9876500005','Coimbatore'),
    ('CIT006','Vignesh','vignesh@gmail.com','9876500006','Madurai'),
    ('CIT007','Ajith','ajith@gmail.com','9876500007','Trichy'),
    ('CIT008','Bala','bala@gmail.com','9876500008','Chennai'),
    ('CIT009','Dinesh','dinesh@gmail.com','9876500009','Namakkal'),
    ('CIT010','Gokul','gokul@gmail.com','9876500010','Tiruppur'),
    ('CIT011','Hari','hari@gmail.com','9876500011','Karur'),
    ('CIT012','Manoj','manoj@gmail.com','9876500012','Erode'),
    ('CIT013','Naveen','naveen@gmail.com','9876500013','Salem'),
    ('CIT014','Prakash','prakash@gmail.com','9876500014','Madurai'),
    ('CIT015','Rahul','rahul@gmail.com','9876500015','Coimbatore'),
    ('CIT016','Santhosh','santhosh@gmail.com','9876500016','Trichy'),
    ('CIT017','Vijay','vijay@gmail.com','9876500017','Chennai'),
    ('CIT018','Mohan','mohan@gmail.com','9876500018','Namakkal'),
    ('CIT019','Kavin','kavin@gmail.com','9876500019','Tiruppur'),
    ('CIT020','Surya','surya@gmail.com','9876500020','Karur');

-- ============================================
-- 2. INSERT ADMINS
-- ============================================

INSERT INTO admins
(admin_id, name, email)
VALUES
    ('ADM001','Admin One','admin1@pgcrp.com'),
    ('ADM002','Admin Two','admin2@pgcrp.com');

-- ============================================
-- 3. INSERT 20 FIELD WORKERS
-- ============================================

INSERT INTO field_workers
(worker_id, name, email, department, phone_number,
 available, active_complaint_count)
VALUES
    ('W001','Ravi','ravi@pgcrp.com','Road','9000000001',TRUE,0),
    ('W002','Kumar','kumar@pgcrp.com','Water','9000000002',TRUE,0),
    ('W003','Arun','arun.worker@pgcrp.com','Electricity','9000000003',TRUE,0),
    ('W004','Bala','bala.worker@pgcrp.com','Sanitation','9000000004',TRUE,0),
    ('W005','Dinesh','dinesh.worker@pgcrp.com','Road','9000000005',TRUE,0),
    ('W006','Ganesh','ganesh@pgcrp.com','Water','9000000006',TRUE,0),
    ('W007','Hari','hari.worker@pgcrp.com','Electricity','9000000007',TRUE,0),
    ('W008','Jeeva','jeeva@pgcrp.com','Sanitation','9000000008',TRUE,0),
    ('W009','Karthik','karthik.worker@pgcrp.com','Road','9000000009',TRUE,0),
    ('W010','Lokesh','lokesh@pgcrp.com','Water','9000000010',TRUE,0),
    ('W011','Manoj','manoj.worker@pgcrp.com','Electricity','9000000011',TRUE,0),
    ('W012','Naveen','naveen.worker@pgcrp.com','Sanitation','9000000012',TRUE,0),
    ('W013','Prakash','prakash.worker@pgcrp.com','Road','9000000013',TRUE,0),
    ('W014','Rahul','rahul.worker@pgcrp.com','Water','9000000014',TRUE,0),
    ('W015','Suresh','suresh.worker@pgcrp.com','Electricity','9000000015',TRUE,0),
    ('W016','Vijay','vijay.worker@pgcrp.com','Sanitation','9000000016',TRUE,0),
    ('W017','Ajith','ajith.worker@pgcrp.com','Road','9000000017',TRUE,0),
    ('W018','Mohan','mohan.worker@pgcrp.com','Water','9000000018',TRUE,0),
    ('W019','Surya','surya.worker@pgcrp.com','Electricity','9000000019',TRUE,0),
    ('W020','Kavin','kavin.worker@pgcrp.com','Sanitation','9000000020',TRUE,0);
    
-- ============================================
-- 4. INSERT 20 COMPLAINTS
-- ============================================

INSERT INTO complaints
(complaint_id, citizen_id, category, description,
 location, status, priority, assigned_worker_id,
 escalated, rating, resolved_at, reopened)
VALUES
    ('C101','CIT001','Road','Damaged road','Karur','RESOLVED','HIGH','W001',FALSE,5,'2026-11-20 10:00:00',FALSE),
    ('C102','CIT002','Water','Water leakage','Karur','RESOLVED','MEDIUM','W002',FALSE,4,'2026-11-21 11:00:00',FALSE),
    ('C103','CIT003','Electricity','Street light not working','Erode','IN_PROGRESS','HIGH','W003',FALSE,0,NULL,FALSE),
    ('C104','CIT004','Sanitation','Garbage not collected','Salem','REGISTERED','HIGH',NULL,FALSE,0,NULL,FALSE),
    ('C105','CIT005','Road','Pothole on main road','Coimbatore','RESOLVED','MEDIUM','W005',FALSE,4,'2026-11-22 12:00:00',FALSE),
    ('C106','CIT006','Water','Broken water pipe','Madurai','IN_PROGRESS','HIGH','W006',TRUE,0,NULL,FALSE),
    ('C107','CIT007','Electricity','Power fluctuation','Trichy','RESOLVED','LOW','W007',FALSE,3,'2026-11-23 09:00:00',FALSE),
    ('C108','CIT008','Sanitation','Overflowing dustbin','Chennai','REGISTERED','MEDIUM',NULL,FALSE,0,NULL,FALSE),
    ('C109','CIT009','Road','Roadside drainage damage','Namakkal','IN_PROGRESS','HIGH','W009',FALSE,0,NULL,FALSE),
    ('C110','CIT010','Water','Low water pressure','Tiruppur','RESOLVED','LOW','W010',FALSE,5,'2026-11-24 14:00:00',FALSE),
    ('C111','CIT011','Electricity','Damaged electric pole','Karur','REGISTERED','HIGH',NULL,FALSE,0,NULL,FALSE),
    ('C112','CIT012','Sanitation','Public area cleaning','Erode','RESOLVED','MEDIUM','W012',FALSE,4,'2026-11-25 15:00:00',FALSE),
    ('C113','CIT013','Road','Damaged street road','Salem','IN_PROGRESS','MEDIUM','W013',FALSE,0,NULL,FALSE),
    ('C114','CIT014','Water','Pipeline leakage','Madurai','REGISTERED','HIGH',NULL,FALSE,0,NULL,FALSE),
    ('C115','CIT015','Electricity','Street light failure','Coimbatore','RESOLVED','LOW','W015',FALSE,5,'2026-11-26 10:00:00',FALSE),
    ('C116','CIT016','Sanitation','Drainage blockage','Trichy','IN_PROGRESS','HIGH','W016',TRUE,0,NULL,FALSE),
    ('C117','CIT017','Road','Broken footpath','Chennai','RESOLVED','MEDIUM','W017',FALSE,4,'2026-11-27 11:00:00',FALSE),
    ('C118','CIT018','Water','Water supply interruption','Namakkal','REGISTERED','MEDIUM',NULL,FALSE,0,NULL,FALSE),
    ('C119','CIT019','Electricity','Transformer issue','Tiruppur','IN_PROGRESS','HIGH','W019',FALSE,0,NULL,FALSE),
    ('C120','CIT020','Sanitation','Waste disposal issue','Karur','RESOLVED','LOW','W020',FALSE,5,'2026-11-28 16:00:00',FALSE);

-- Update worker active complaint counts
SET SQL_SAFE_UPDATES = 0;

UPDATE field_workers fw
LEFT JOIN (
    SELECT
        assigned_worker_id,
        COUNT(*) AS actual_count
    FROM complaints
    WHERE status IN ('ASSIGNED', 'IN_PROGRESS')
      AND assigned_worker_id IS NOT NULL
    GROUP BY assigned_worker_id
) ac
ON fw.worker_id = ac.assigned_worker_id
SET fw.active_complaint_count = COALESCE(ac.actual_count, 0);

SET SQL_SAFE_UPDATES = 1;

-- ============================================
-- 5. INSERT 20 COMPLAINT FEEDBACK RECORDS
-- ============================================

INSERT INTO complaint_feedback
(complaint_id, citizen_id, rating, feedback_comments, submitted_at)
VALUES
    ('C101','CIT001',5,'Excellent service','2026-11-20 11:00:00'),
    ('C102','CIT002',4,'Issue resolved quickly','2026-11-21 12:00:00'),
    ('C103','CIT003',3,'Work is still in progress','2026-11-22 09:00:00'),
    ('C104','CIT004',4,'Good response','2026-11-22 10:00:00'),
    ('C105','CIT005',4,'Satisfied with the work','2026-11-22 13:00:00'),
    ('C106','CIT006',3,'Waiting for completion','2026-11-23 10:00:00'),
    ('C107','CIT007',5,'Very good service','2026-11-23 11:00:00'),
    ('C108','CIT008',4,'Thank you for responding','2026-11-23 12:00:00'),
    ('C109','CIT009',3,'Work needs improvement','2026-11-24 09:00:00'),
    ('C110','CIT010',5,'Excellent water service','2026-11-24 15:00:00'),
    ('C111','CIT011',4,'Quick acknowledgement','2026-11-25 09:00:00'),
    ('C112','CIT012',5,'Clean surroundings now','2026-11-25 16:00:00'),
    ('C113','CIT013',3,'Still waiting for resolution','2026-11-26 09:00:00'),
    ('C114','CIT014',4,'Complaint registered successfully','2026-11-26 10:00:00'),
    ('C115','CIT015',5,'Excellent work','2026-11-26 11:00:00'),
    ('C116','CIT016',3,'Needs faster action','2026-11-27 09:00:00'),
    ('C117','CIT017',4,'Good improvement','2026-11-27 12:00:00'),
    ('C118','CIT018',4,'Awaiting action','2026-11-28 09:00:00'),
    ('C119','CIT019',3,'Issue is being investigated','2026-11-28 10:00:00'),
    ('C120','CIT020',5,'Very satisfied','2026-11-28 17:00:00');

-- ============================================
-- END OF SEED DATA
-- ============================================
