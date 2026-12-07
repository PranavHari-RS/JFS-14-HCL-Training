
-- =====================================================
-- HCL JFS-14 - DAY 22 DAILY TASK
-- BANK TRANSFER LAB
-- COMMIT, ROLLBACK AND LOST UPDATE
-- =====================================================

-- PART 1: DATABASE SETUP

DROP DATABASE IF EXISTS day22_bank_transfer_lab;

CREATE DATABASE day22_bank_transfer_lab;

USE day22_bank_transfer_lab;

CREATE TABLE accounts (
                          account_id VARCHAR(20) PRIMARY KEY,
                          account_holder VARCHAR(100) NOT NULL,
                          balance DECIMAL(12,2) NOT NULL,
                          CONSTRAINT chk_balance CHECK (balance >= 0)
) ENGINE = InnoDB;

-- Insert sample bank accounts

INSERT INTO accounts
(account_id, account_holder, balance)
VALUES
    ('ACC001', 'Pranav', 10000.00),
    ('ACC002', 'Arun', 5000.00);

-- Verify initial balances

SELECT * FROM accounts;


-- =====================================================
-- PART 2: SUCCESSFUL BANK TRANSFER USING COMMIT
-- Transfer Rs.1000 from ACC001 to ACC002
-- =====================================================

START TRANSACTION;

-- Debit sender account

UPDATE accounts
SET balance = balance - 1000
WHERE account_id = 'ACC001'
  AND balance >= 1000;

-- Credit receiver account

UPDATE accounts
SET balance = balance + 1000
WHERE account_id = 'ACC002';

-- Save transaction permanently

COMMIT;

-- Verify successful transfer

SELECT * FROM accounts;

-- Check total balance

SELECT SUM(balance) AS total_bank_balance
FROM accounts;


-- =====================================================
-- PART 3: FAILED TRANSFER USING ROLLBACK
-- Simulate an invalid receiver account
-- =====================================================

START TRANSACTION;

-- First operation: Debit ACC001

UPDATE accounts
SET balance = balance - 500
WHERE account_id = 'ACC001'
  AND balance >= 500;

-- Second operation: Attempt to credit invalid account

UPDATE accounts
SET balance = balance + 500
WHERE account_id = 'ACC999';

-- Verify that the receiver update affected zero rows.
-- The transfer cannot be completed.

SELECT ROW_COUNT() AS affected_rows;

-- Inspect temporary balance before rollback

SELECT * FROM accounts;

-- Cancel the entire transaction

ROLLBACK;

-- Verify original balances are restored

SELECT * FROM accounts;

-- =====================================================
-- PART 4: RESET DATA FOR CONCURRENCY EXPERIMENT
-- Run this only after completing the rollback test.
-- =====================================================

UPDATE accounts
SET balance = 10000.00
WHERE account_id = 'ACC001';

UPDATE accounts
SET balance = 5000.00
WHERE account_id = 'ACC002';

SELECT * FROM accounts;

-- =====================================================
-- END OF SETUP AND TRANSACTION LAB
-- =====================================================
