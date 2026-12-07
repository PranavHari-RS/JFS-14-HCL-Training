# Day 22 – Bank Transfer Lab: MySQL Transactions and Concurrency

## Objective

To understand and demonstrate MySQL transaction management using `COMMIT`, `ROLLBACK`, and `SELECT ... FOR UPDATE`.

This lab demonstrates successful bank transfers, transaction rollback, the Lost Update problem, and how row-level locking prevents concurrent update conflicts.

## Tools Used

- MySQL Server
- MySQL Workbench
- SQL
- InnoDB Storage Engine

## Database Details

**Database Name:** `day22_bank_transfer_lab`

**Table Name:** `accounts`

| Column | Description |
|---|---|
| account_id | Unique account identifier |
| account_holder | Account holder's name |
| balance | Current account balance |

Two sample accounts were created:

- ACC001 – Pranav – ₹10,000
- ACC002 – Arun – ₹5,000

## Tasks Performed

### 1. Create Bank Accounts

Created the database and `accounts` table using the InnoDB storage engine. Inserted two sample bank accounts.

### 2. Successful Bank Transfer Using COMMIT

Transferred ₹1,000 from ACC001 to ACC002 inside a transaction.

Used `START TRANSACTION` to begin the transaction and `COMMIT` to permanently save the changes.

**Expected result:**

- ACC001 balance: ₹9,000
- ACC002 balance: ₹6,000
- Total balance: ₹15,000

### 3. Failed Bank Transfer Using ROLLBACK

Simulated a failed transfer by attempting to transfer money to a non-existing account, ACC999.

The receiver update affected zero rows. The transaction was rolled back using `ROLLBACK`.

The sender's balance was restored, demonstrating that uncommitted changes can be cancelled.

### 4. Demonstrating the Lost Update Problem

Opened two independent MySQL sessions to simulate concurrent transactions.

Both sessions initially read the same account balance. They then performed updates using previously calculated balance values.

The second update overwrote the first update, resulting in an incorrect final balance.

This demonstrated the Lost Update problem.

### 5. Preventing Lost Updates Using SELECT ... FOR UPDATE

Repeated the concurrent update scenario using:

`SELECT balance FROM accounts WHERE account_id = 'ACC001' FOR UPDATE;`

The first session acquired a row-level lock. The second session had to wait until the first transaction committed.

After the lock was released, the second session read the latest committed balance and performed its update.

**Expected final balance:** ₹7,000.

This demonstrated how row-level locking helps prevent lost updates.

## Screenshots

All execution screenshots are available in the `output/` folder.

1. Output-1.png
2. Output-2.png

## Key Concepts Learned

- Transaction management in MySQL
- START TRANSACTION
- COMMIT
- ROLLBACK
- ACID properties
- Concurrent database transactions
- Lost Update problem
- InnoDB row-level locking
- SELECT ... FOR UPDATE
- Transaction isolation and consistency

## Conclusion

Successfully completed the Bank Transfer Lab by implementing transaction management and demonstrating concurrency problems using two independent MySQL sessions.

Learned how COMMIT and ROLLBACK manage transaction changes and how SELECT ... FOR UPDATE helps protect data from concurrent update conflicts.