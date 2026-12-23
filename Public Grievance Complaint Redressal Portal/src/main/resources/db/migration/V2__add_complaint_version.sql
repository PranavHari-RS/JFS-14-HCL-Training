
-- ============================================
-- HCL JFS-14 - DAY 33
-- PGCRP - OPTIMISTIC LOCKING
-- ============================================

ALTER TABLE complaints
    ADD COLUMN version BIGINT NOT NULL DEFAULT 0;

