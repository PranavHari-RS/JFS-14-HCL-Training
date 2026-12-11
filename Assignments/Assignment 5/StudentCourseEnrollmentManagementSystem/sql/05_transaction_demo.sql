
-- Create a separate test database
CREATE DATABASE IF NOT EXISTS assignment5_transaction_test_db;

USE assignment5_transaction_test_db;

-- Create test table
CREATE TABLE Bank_Accounts (
                               account_id INT PRIMARY KEY,
                               account_holder VARCHAR(100),
                               balance DECIMAL(10,2)
);

-- Insert sample records
INSERT INTO Bank_Accounts VALUES
                              (101, 'Pranav', 10000.00),
                              (102, 'Arun', 8000.00);

-- Check initial balances
SELECT * FROM Bank_Accounts;


-- =====================================
-- TRANSACTION 1: COMMIT DEMONSTRATION
-- =====================================

START TRANSACTION;

UPDATE Bank_Accounts
SET balance = balance - 1000
WHERE account_id = 101;

UPDATE Bank_Accounts
SET balance = balance + 1000
WHERE account_id = 102;

-- Permanently save the transaction
COMMIT;

-- Verify committed changes
SELECT * FROM Bank_Accounts;


-- =====================================
-- TRANSACTION 2: ROLLBACK DEMONSTRATION
-- =====================================

START TRANSACTION;

UPDATE Bank_Accounts
SET balance = balance - 2000
WHERE account_id = 101;

UPDATE Bank_Accounts
SET balance = balance + 2000
WHERE account_id = 102;

-- Undo the transaction
ROLLBACK;

-- Verify rollback
SELECT * FROM Bank_Accounts;
