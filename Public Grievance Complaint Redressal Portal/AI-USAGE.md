# AI Usage Documentation

## Project
Public Grievance Complaint Redressal Portal

---

# Day 11 - AI-Assisted Development

## AI Tool Used
GitHub Copilot

## Purpose
To assist in generating an additional entity and repository for the complaint feedback functionality.

## Generated Components
1. `ComplaintFeedback.java`
2. `ComplaintFeedbackRepository.java`

## AI Assistance
GitHub Copilot was used to suggest:
- Entity structure
- Constructors
- Getter and setter methods
- Repository methods
- In-memory storage implementation

## Code Review
The generated code was reviewed for:
- Correct Java syntax
- Compatibility with existing classes
- Proper object-oriented design
- Input validation
- Exception handling
- Repository integration

## Human Contributions
- Reviewed AI-generated code
- Verified business requirements
- Checked integration with existing project
- Corrected errors where necessary
- Tested application functionality

## Functional Requirements
- FR7 - Rate and Reopen Complaint
- FR8 - View SLA Compliance

## Conclusion
AI was used as a development assistant. All generated code must be reviewed and tested before being included in the project.

---

# Day 11 Implementation and Testing

## Functional Requirements Implemented

### FR7 - Rate/Reopen Complaint
- Implemented complaint rating functionality.
- Added feedback submission.
- Implemented complaint reopening.
- Verified complaint status updates.

### FR8 - View SLA Compliance
- Implemented SLA deadline calculation.
- Added SLA compliance reporting.
- Displayed compliant and breached complaint counts.
- Handled complaints with unavailable timestamps.

## Testing Results
- FR7 rating functionality verified successfully.
- FR7 complaint reopening verified successfully.
- FR8 SLA report displayed successfully.
- SLA compliance percentage calculated correctly for evaluated complaints.
- Existing CSV complaints without timestamps displayed DATA UNAVAILABLE.

## AI Code Review
- Reviewed ComplaintFeedback entity.
- Reviewed ComplaintFeedbackRepository implementation.
- Checked integration with existing project classes.
- Verified basic FR7 and FR8 functionality.

---

# Day 23 – AI Usage Documentation

## Objective
To use AI assistance to identify, review and improve Java Stream API operations and SQL queries in the Public Grievance Complaint Redressal Portal.

---

## 1. AI-Assisted Java Stream API Corrections

### Correction 1: Reusing Complaint Priority Comparator

**File:** `ComplaintService.java`

**Problem:**

The `displayPriorityReport()` method contained duplicate priority-sorting logic even though the project already had a dedicated `ComplaintPriorityComparator` class.

**Original Code:**

```java
.sorted((c1, c2) -> {
    // Custom priority sorting logic
})
.toList();
```

**AI Suggestion:**

Reuse the existing comparator instead of duplicating the sorting implementation.

**Corrected Code:**

```java
.sorted(new ComplaintPriorityComparator())
.toList();
```

**Reason for Correction:**
- Avoids duplicate sorting logic.
- Improves code reusability.
- Maintains consistent priority ordering.
- Makes the Stream operation easier to maintain.

**Verification:**

Compile the project and test the priority-sorted complaint report.

### Correction 2: Avoiding Unnecessary Stream Creation

**File:** `ComplaintService.java`

**Problem:**

The `viewSLACompliance()` method used a Stream only to iterate over an existing List.

**Original Code:**

```java
complaints.stream().forEach(complaint -> {
    // SLA reporting logic
});
```

**AI Suggestion:**

Use the List's direct `forEach()` method when no intermediate Stream operations are required.

**Corrected Code:**

```java
complaints.forEach(complaint -> {
    // SLA reporting logic
});
```

**Reason for Correction:**
- Avoids unnecessary Stream creation.
- Improves readability.
- Simplifies collection iteration.

**Verification:**

Run the application and check the SLA compliance report to ensure that complaint details and SLA calculations remain unchanged.

---

## 2. AI-Assisted SQL Corrections

### Correction 1: Removing Redundant HAVING Condition

**File:** `day20_business_reports.sql`

**Problem:**

Report 2 used a HAVING condition to check whether the number of assigned complaints was greater than or equal to one.

**Original SQL:**

```sql
GROUP BY
    fw.worker_id,
    fw.name,
    fw.department

HAVING COUNT(c.complaint_id) >= 1

ORDER BY resolved_complaints DESC;
```

**AI Suggestion:**

Remove the unnecessary HAVING condition because the INNER JOIN already ensures that every returned worker has at least one matching complaint.

**Corrected SQL:**

```sql
GROUP BY
    fw.worker_id,
    fw.name,
    fw.department

ORDER BY resolved_complaints DESC;
```

**Reason for Correction:**
- Removes a redundant filtering condition.
- Simplifies the SQL query.
- Preserves the intended query results.

**Verification:**

Execute the modified Report 2 query in MySQL Workbench and compare its results with the original query.

### Correction 2: Removing an Unnecessary JOIN

**File:** `day20_business_reports.sql`

**Problem:**

Report 5 joined the citizens table even though the complaint_feedback table already contained the citizen_id and complaint_id columns needed for the relationship.

**Original SQL:**

```sql
FROM complaints c

INNER JOIN citizens ci
    ON c.citizen_id = ci.citizen_id

INNER JOIN complaint_feedback cf
    ON c.complaint_id = cf.complaint_id
    AND ci.citizen_id = cf.citizen_id
```

**AI Suggestion:**

Remove the unnecessary citizens JOIN and directly connect complaints with complaint_feedback.

**Corrected SQL:**

```sql
FROM complaints c

INNER JOIN complaint_feedback cf
    ON c.complaint_id = cf.complaint_id
    AND c.citizen_id = cf.citizen_id
```

**Reason for Correction:**
- Reduces unnecessary table joins.
- Simplifies query structure.
- Maintains the citizen and complaint relationship.
- Makes the query easier to maintain.

**Verification:**

Execute the modified Report 5 query in MySQL Workbench and compare the feedback counts and average ratings with the original query.

---

## 3. AI Usage Summary

| Category | Corrections |
|---|---:|
| Java Stream API | 2 |
| SQL Queries | 2 |
| **Total** | **4** |

## 4. Conclusion

AI assistance was used to review Java Stream API operations and SQL reporting queries in the Public Grievance Complaint Redressal Portal.

The suggestions focused on code reusability, collection iteration, removing redundant SQL conditions and simplifying database joins.

All AI suggestions were reviewed against the existing project implementation and database relationships. Final changes were subject to compilation and query execution verification.

---

# Day 34 – AI Usage Documentation

## Field Worker Management Module

### AI Tool Used
- GitHub Copilot

### Purpose
Used GitHub Copilot to generate the boilerplate code for the Field Worker Management module in the Public Grievance Complaint Redressal Portal.

### Files Generated
1. `FieldWorkerRequest.java`
2. `FieldWorkerResponse.java`
3. `FieldWorkerService.java`
4. `FieldWorkerController.java`

### Existing Components Reused
- `FieldWorker.java`
- `FieldWorkerRepository.java`
- `Complaint.java`
- `ComplaintRepository.java`
- `User.java`

### Issues Identified During Code Review

1. **Inefficient duplicate email checking:**

   Copilot used `findAll()` and Stream operations to check whether an email belonged to another worker.

   - **Correction:** Added `existsByEmailAndWorkerIdNot()` to `FieldWorkerRepository`.

2. **Inefficient complaint assignment checking:**

   Copilot loaded all complaints to check whether a worker had assigned complaints before deletion.

   - **Correction:** Added `existsByAssignedWorker_WorkerId()` to `ComplaintRepository`.

3. **Entity update approach:**

   Copilot created a new `FieldWorker` object during updates instead of modifying the existing managed entity.

   - **Correction:** Updated the existing entity using setter methods.

4. **Missing inherited setters:**

   The `User` class did not contain setter methods for `name` and `email`.

   - **Correction:** Added `setName()` and `setEmail()` methods to `User.java`.

### Manual Review and Improvements
- Verified DTO validation annotations.
- Verified constructor-based dependency injection.
- Verified REST endpoint mappings and HTTP response status codes.
- Verified that workers with assigned complaints cannot be deleted.
- Reused existing JPA entities and repositories.
- Used `@Valid` in controller request bodies.

### Testing Performed

| Operation | Endpoint | Expected Result | Actual Result |
|---|---|---|---|
| Register worker | POST `/api/v1/field-workers` | 201 Created | Passed |
| List workers | GET `/api/v1/field-workers` | 200 OK | Passed |
| Find worker | GET `/api/v1/field-workers/{workerId}` | 200 OK | Passed |
| Update worker | PUT `/api/v1/field-workers/{workerId}` | 200 OK | Passed |
| Delete worker | DELETE `/api/v1/field-workers/{workerId}` | 204 No Content | Passed |
| Verify deletion | GET `/api/v1/field-workers/{workerId}` | 404 Not Found | Passed |

### Conclusion

GitHub Copilot helped generate the initial boilerplate code. The generated code was manually reviewed, tested, and improved to follow Spring Boot, REST API, and JPA best practices.

All five Field Worker Management endpoints passed functional testing.