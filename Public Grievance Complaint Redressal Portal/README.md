# Public Grievance Complaint Redressal Portal (PGCRP)

## Project Overview

The Public Grievance Complaint Redressal Portal (PGCRP) is a Java-based console application designed to manage public complaints efficiently.

The system allows citizens to register complaints, route them to appropriate departments, assign field workers, track complaint progress, escalate unresolved issues, submit feedback, and monitor SLA compliance.

This project integrates the Core Java concepts and functionalities developed during Days 1–11 of the HCL Java Full Stack Training Program.

## Technologies Used

- Java 21
- Maven
- Spring Boot (project configuration)
- Java Collections Framework
- Object-Oriented Programming (OOP)
- Java Generics
- Exception Handling
- Java Streams
- CSV File Handling
- Git and GitHub
- IntelliJ IDEA

## Functional Requirements

### FR1: File Complaint
Citizens can register complaints by providing their citizen ID, category, description, and location. Each complaint receives a unique complaint ID.

### FR2: Route Complaint
Registered complaints are processed using a pending queue and marked as routed.

### FR3: Assign Field Worker
Field workers are assigned using the Strategy design pattern.

Implemented strategies:
- CategoryBasedRouting
- LeastLoadedRouting

### FR4: Update Complaint Status
Complaint statuses can be updated to reflect their progress.

Supported statuses:
- REGISTERED
- ROUTED
- ASSIGNED
- IN_PROGRESS
- RESOLVED
- REOPENED

### FR5: Escalate Complaint
Unresolved complaints can be escalated, increasing their priority to HIGH.

### FR6: Track Complaint
Citizens can track complaints using their unique complaint IDs.

### FR7: Rate and Reopen Complaint
Citizens can provide ratings from 1 to 5 and submit feedback for resolved complaints.

Duplicate feedback submissions are prevented.

Resolved complaints can be reopened only once.

### FR8: SLA Compliance
The application generates SLA compliance reports using complaint creation and resolution timestamps.

The current implementation uses a 48-hour SLA threshold.

## Additional Features

- CSV seed data loading
- Generic in-memory repositories
- Complaint sorting and reporting
- Priority-based sorting
- Status-based sorting
- Custom exception handling
- Input validation
- Console-based menu navigation

## Core Java Concepts Implemented

### Object-Oriented Programming
Inheritance, abstraction, encapsulation, and polymorphism are used across the application's models and services.

### Collections Framework
ArrayList, HashMap, ArrayDeque, and other Java collections are used to manage application data.

### Generics
A generic repository provides reusable data access operations.

### Exception Handling
Custom exceptions handle invalid complaint information and missing complaints.

### Strategy Design Pattern
Different worker-assignment strategies are implemented through a common interface.

### Comparator Interface
Custom comparators sort complaints by priority and status.

### Java Streams
Streams are used for filtering, searching, and processing collections.

## Project Architecture

```text
Main Application
       |
       v
ConsoleMenu
       |
       v
ComplaintService
       |
       +---- Models
       |
       +---- Repositories
       |
       +---- Routing Strategies
       |
       +---- Comparators
       |
       +---- CSV Data Loader
```

## Build Instructions

### Prerequisites

- Java 21
- Git
- IntelliJ IDEA or another Java IDE

### Build the Application

Open a terminal in the project root directory.

On Windows:

```powershell
.\mvnw.cmd clean package
```

A successful build displays:

```text
[INFO] BUILD SUCCESS
```

### Run the Application

Open `PublicGrievanceComplaintRedressalPortalApplication.java` in IntelliJ IDEA.

Run the `main()` method.

The application starts with an interactive console menu.

## Testing

The following functionality has been manually tested:

- Complaint registration
- Complaint routing
- Field worker assignment
- Complaint status updates
- Complaint escalation
- Complaint tracking
- Feedback submission
- Duplicate feedback prevention
- One-time complaint reopening
- SLA compliance reports
- Sorted complaint reports
- Application exit

The Maven build has also been verified successfully.

## Current Limitations

- Application data is stored in memory.
- CSV files are used to load initial sample data.
- New complaints and feedback are not permanently persisted.
- The application currently uses a console interface.
- The SLA calculation uses a fixed 48-hour threshold.

## Version

**v1.0-core-java**

Core Java integration milestone covering the functionality developed during Days 1–11.

## Project

HCL Java Full Stack Training – Public Grievance Complaint Redressal Portal.


### Day 16 – CompletableFuture Integration

**Project Task: Parallel Field Worker Availability Check**

- Implemented asynchronous worker availability checks using Java `CompletableFuture`.
- Used `supplyAsync()` to check worker availability concurrently.
- Used `exceptionally()` to handle individual task failures.
- Used `CompletableFuture.allOf()` to wait for all availability checks to complete.
- Displayed only available field workers through the new Option 13 in the console menu.
- Tested the functionality with available and unavailable workers.
- Verified that the existing worker assignment functionality continues to work.

**Testing:** Successfully verified the availability check with all three workers available and with F102 temporarily marked unavailable.


## Day 19 - Database Schema and Seed Data

### Database
MySQL

### Database Name
pgcrp_db

### SQL Files
- schema.sql - Creates database tables and constraints.
- seed.sql - Inserts sample records.

### Tables
1. citizens
2. admins
3. field_workers
4. complaints
5. complaint_feedback

### Sample Data
- 20 Citizens
- 2 Admins
- 20 Field Workers
- 20 Complaints
- 20 Complaint Feedback records

### Database Features
- Primary Keys
- Foreign Keys
- NOT NULL Constraints
- UNIQUE Constraints
- CHECK Constraints
- Indexes
- Referential Integrity

### Verification
Verified table creation, sample data insertion,
foreign key relationships, JOIN queries,
aggregate queries and data integrity.

## Day 20 - Business Reports using JOIN, GROUP BY and HAVING

### Database
MySQL

### Database Name
pgcrp_db

### SQL Files
- schema.sql - Defines database tables and constraints.
- seed.sql - Inserts sample records.
- day20_business_reports.sql - Contains five business report queries.

### Business Reports
1. Department-wise Complaint Statistics
2. Field Worker Performance Analysis
3. Citizen Complaint Activity Analysis
4. Department-wise Complaint Status Analysis
5. Citizen Feedback and Satisfaction Analysis

### SQL Concepts Used
- INNER JOIN
- LEFT JOIN
- GROUP BY
- HAVING
- COUNT()
- SUM()
- AVG()
- ROUND()
- CASE WHEN
- ORDER BY
- COUNT(DISTINCT)

### Tables Used
1. citizens
2. field_workers
3. complaints
4. complaint_feedback

### Report Results
- 4 departments analyzed.
- 20 complaints analyzed.
- 15 field workers with assigned complaints.
- 20 citizens analyzed.
- 11 department-wise complaint status groups generated.
- Average feedback ratings calculated for all 4 departments.

### Verification
Successfully executed all five business reports in MySQL Workbench.

Verified JOIN operations, GROUP BY and HAVING conditions, aggregate calculations, complaint status distribution, field worker performance and citizen feedback ratings.

### Conclusion
Successfully implemented five business reports for the Public Grievance Complaint Redressal Portal using SQL JOIN, GROUP BY, HAVING and aggregate functions.

## Day 21 - Business Rule Constraints, Indexes and Reporting View

### Database
MySQL

### Database Name
pgcrp_db

### SQL Files
- schema.sql - Defines database tables and existing constraints.
- seed.sql - Inserts sample records.
- day20_business_reports.sql - Contains five business report queries.
- day21_constraints_indexes_view.sql - Implements additional business-rule constraints, two indexes and one reporting view.

### Business-Rule Constraints
1. Complaint Status Validation
2. Complaint Escalation Flag Validation
3. Complaint Reopened Flag Validation
4. Field Worker Availability Validation
5. Non-Negative Active Complaint Count
6. Unique Citizen and Complaint Combination
7. One Feedback Record Per Complaint
8. Feedback Ownership Validation using Composite Foreign Key

### Performance Indexes
1. idx_complaint_category_status
2. idx_complaint_worker_status

### Reporting View
- View Name: vw_department_complaint_summary
- Department-wise total complaints.
- Assigned and unassigned complaints.
- Resolved, in-progress and registered complaints.
- Escalated complaints.
- Total feedback records.
- Average citizen feedback rating.

### SQL Concepts Used
- CHECK Constraint
- UNIQUE Constraint
- FOREIGN KEY Constraint
- Composite Foreign Key
- CREATE INDEX
- Composite Index
- CREATE OR REPLACE VIEW
- SELECT
- CASE WHEN
- COUNT()
- SUM()
- AVG()
- ROUND()
- GROUP BY
- ORDER BY
- SHOW INDEX
- SHOW CREATE TABLE
- SHOW CREATE VIEW

### Tables Used
1. citizens
2. admins
3. field_workers
4. complaints
5. complaint_feedback

### Verification
Successfully executed the Day 21 SQL implementation in MySQL Workbench.

Verified business-rule constraints, complaint status validation, field worker workload validation, feedback ownership, duplicate feedback prevention, both performance indexes and the department-wise reporting view.

### Screenshots
1. Day21_business-constraints.png
2. Day21_performance-indexes.png
3. Day21_reporting-view.png

### Conclusion
Successfully enhanced the Public Grievance Complaint Redressal Portal database by implementing additional business-rule constraints, two justified performance indexes and one department-wise reporting view.

The implementation improves data integrity, query performance and reporting capabilities of the application.

# Day 22 – Database Transactions and Rollback

## Project
**Public Grievance Complaint Redressal Portal (PGCRP)**

**Training:** HCL JFS-14

## 1. Objective

Implement a database transaction for the project's most critical concurrency-sensitive operation: assigning a field worker to a complaint.

The implementation demonstrates transaction management, row-level locking, COMMIT, ROLLBACK, and database consistency.

## 2. Critical Operation

**Field Worker Assignment**

When an administrator assigns a field worker to a complaint, two database operations must be completed together:

1. Update the complaint with the assigned field worker and change its status.
2. Increment the field worker's active complaint count.

Both operations must succeed together. If an operation fails, all uncommitted changes must be rolled back.

## 3. Database Tables Used

| Table | Purpose |
|---|---|
| `complaints` | Stores complaint details and assigned worker information |
| `field_workers` | Stores worker availability and active complaint count |

## 4. Implementation Details

The following SQL transaction concepts were implemented:

- `START TRANSACTION` – Begins a transaction.
- `SELECT ... FOR UPDATE` – Locks selected records to prevent conflicting concurrent updates.
- `UPDATE` – Modifies complaint and worker records.
- `COMMIT` – Permanently saves successful changes.
- `ROLLBACK` – Reverses uncommitted changes.

## 5. Successful Transaction Demonstration

**Test Scenario:**

- Complaint ID: C104
- Worker ID: W004
- Department: Sanitation

| Attribute | Before | After |
|---|---|---|
| Complaint Status | REGISTERED | IN_PROGRESS |
| Assigned Worker | NULL | W004 |
| Active Complaint Count | 1 | 2 |

The transaction successfully updated both records and committed the changes.

## 6. Rollback Demonstration

**Test Scenario:**

- Complaint ID: C108
- Worker ID: W008

The transaction temporarily updated the complaint and worker records.

A simulated failure was demonstrated by executing `ROLLBACK` instead of `COMMIT`.

**Verified Result:**

| Attribute | Before | After Rollback |
|---|---|---|
| Complaint Status | REGISTERED | REGISTERED |
| Assigned Worker | NULL | NULL |
| Active Complaint Count | 1 | 1 |

Both records returned to their original state.

## 7. Concurrency Handling

Row-level locking using `SELECT ... FOR UPDATE` was implemented to prevent multiple transactions from simultaneously modifying the same complaint or worker records without coordination.

The worker count is incremented directly in SQL to avoid lost updates caused by reading and writing stale values.

Both tables must use the InnoDB storage engine to support transactional operations and row-level locking.


## 8. Concepts Learned

- Database transaction management.
- ACID properties.
- Atomicity and consistency.
- COMMIT and ROLLBACK.
- Row-level locking.
- Concurrency control.
- Prevention of lost updates.
- Database state verification.

## 9. Conclusion

Successfully implemented a database transaction for the field worker assignment operation in the Public Grievance Complaint Redressal Portal.

The implementation demonstrates how COMMIT saves related database changes together and how ROLLBACK restores the original database state when a transaction is cancelled.

This improves the reliability and consistency of complaint assignment operations in the PGCRP system.