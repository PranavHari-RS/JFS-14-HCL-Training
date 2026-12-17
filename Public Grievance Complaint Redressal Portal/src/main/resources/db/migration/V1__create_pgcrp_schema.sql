
-- ============================================
-- HCL JFS-14 - DAY 32
-- PGCRP - FLYWAY V1 MIGRATION
-- ============================================

-- 1. CITIZENS TABLE
CREATE TABLE citizens (
                          citizen_id VARCHAR(20) PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          email VARCHAR(100) NOT NULL UNIQUE,
                          phone_number VARCHAR(15),
                          address VARCHAR(255),
                          created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                          updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
                              ON UPDATE CURRENT_TIMESTAMP
);

-- 2. ADMINS TABLE
CREATE TABLE admins (
                        admin_id VARCHAR(20) PRIMARY KEY,
                        name VARCHAR(100) NOT NULL,
                        email VARCHAR(100) NOT NULL UNIQUE,
                        created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 3. FIELD WORKERS TABLE
CREATE TABLE field_workers (
                               worker_id VARCHAR(20) PRIMARY KEY,
                               name VARCHAR(100) NOT NULL,
                               email VARCHAR(100) NOT NULL UNIQUE,
                               department VARCHAR(100) NOT NULL,
                               phone_number VARCHAR(15),
                               available BOOLEAN DEFAULT TRUE,
                               active_complaint_count INT DEFAULT 0,
                               created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                               updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
                                   ON UPDATE CURRENT_TIMESTAMP
);

-- 4. COMPLAINTS TABLE
CREATE TABLE complaints (
                            complaint_id VARCHAR(20) PRIMARY KEY,
                            citizen_id VARCHAR(20) NOT NULL,
                            category VARCHAR(50) NOT NULL,
                            description TEXT NOT NULL,
                            location VARCHAR(255) NOT NULL,
                            status VARCHAR(30) NOT NULL,
                            priority VARCHAR(20) NOT NULL,
                            assigned_worker_id VARCHAR(20),
                            escalated BOOLEAN DEFAULT FALSE,
                            rating INT DEFAULT 0,
                            resolved_at DATETIME,
                            reopened BOOLEAN DEFAULT FALSE,
                            created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                            updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
                                ON UPDATE CURRENT_TIMESTAMP,

                            UNIQUE KEY uq_complaint_citizen_pair (citizen_id, complaint_id),

                            CONSTRAINT fk_complaint_citizen
                                FOREIGN KEY (citizen_id)
                                    REFERENCES citizens(citizen_id),

                            CONSTRAINT fk_complaint_worker
                                FOREIGN KEY (assigned_worker_id)
                                    REFERENCES field_workers(worker_id),

                            CONSTRAINT chk_complaint_priority
                                CHECK (priority IN ('LOW', 'MEDIUM', 'HIGH')),

                            CONSTRAINT chk_complaint_rating
                                CHECK (rating BETWEEN 0 AND 5),

                            CONSTRAINT chk_complaint_status
                                CHECK (status IN (
                                                  'REGISTERED', 'ROUTED', 'ASSIGNED',
                                                  'IN_PROGRESS', 'RESOLVED', 'REOPENED'
                                    )),

                            CONSTRAINT chk_complaint_escalated
                                CHECK (escalated IN (0, 1)),

                            CONSTRAINT chk_complaint_reopened
                                CHECK (reopened IN (0, 1))
);

-- 5. COMPLAINT FEEDBACK TABLE
CREATE TABLE complaint_feedback (
                                    feedback_id INT AUTO_INCREMENT PRIMARY KEY,
                                    complaint_id VARCHAR(20) NOT NULL,
                                    citizen_id VARCHAR(20) NOT NULL,
                                    rating INT NOT NULL,
                                    feedback_comments TEXT,
                                    submitted_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                                    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                                    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
                                        ON UPDATE CURRENT_TIMESTAMP,

                                    CONSTRAINT fk_feedback_complaint
                                        FOREIGN KEY (complaint_id)
                                            REFERENCES complaints(complaint_id),

                                    CONSTRAINT fk_feedback_citizen
                                        FOREIGN KEY (citizen_id)
                                            REFERENCES citizens(citizen_id),

                                    CONSTRAINT chk_feedback_rating
                                        CHECK (rating BETWEEN 1 AND 5)
);

-- 6. INDEXES
CREATE INDEX idx_complaint_status
    ON complaints(status);

CREATE INDEX idx_complaint_category
    ON complaints(category);

CREATE INDEX idx_complaint_priority
    ON complaints(priority);

CREATE INDEX idx_complaint_citizen
    ON complaints(citizen_id);

CREATE INDEX idx_complaint_category_status
    ON complaints(category, status);

CREATE INDEX idx_complaint_worker_status
    ON complaints(assigned_worker_id, status);

CREATE INDEX idx_worker_department
    ON field_workers(department);

-- ============================================
-- END OF V1 MIGRATION
-- ============================================
