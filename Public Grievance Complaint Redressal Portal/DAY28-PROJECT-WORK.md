# Day 28 – First REST API Module Implementation

## Project
Public Grievance Complaint Redressal Portal (PGCRP)

## Objective
Implement the first domain module using Spring Boot REST controllers, DTO records and an in-memory service.

## Implementation Completed

### 1. DTO Records
- ComplaintRequest
- ComplaintResponseDto
- ComplaintUpdateRequest
- ComplaintStatusUpdateRequest

### 2. REST Controller
Created `ComplaintController` with the following endpoints:

| HTTP Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/complaints` | File a complaint |
| GET | `/api/v1/complaints` | Retrieve all complaints |
| GET | `/api/v1/complaints/{complaintId}` | Retrieve complaint by ID |
| PUT | `/api/v1/complaints/{complaintId}` | Update complaint details |
| PATCH | `/api/v1/complaints/{complaintId}/status` | Update complaint status |

### 3. Service Layer
Updated `ComplaintService` to support:
- Filing complaints with priority.
- Retrieving a complaint by ID.
- Retrieving all complaints.
- Updating complaint details.
- Updating complaint status.

### 4. Exception Handling
Created `GlobalExceptionHandler` using `@RestControllerAdvice`.

- ComplaintNotFoundException → HTTP 404
- InvalidComplaintException → HTTP 400

### 5. API Testing

Tested using PowerShell:

- GET all complaints – Successful.
- POST new complaint – Successful.
- GET complaint by ID – Successful.
- PUT complaint details – Successful.
- PATCH complaint status – Successful.
- Invalid complaint ID – HTTP 404.
- Invalid complaint status – HTTP 400.

### 6. Build Verification

Command:
`.\mvnw.cmd clean test`

Result: BUILD SUCCESS.

## Key Learning Outcomes
- REST API development using Spring Boot.
- Controller-Service-Repository architecture.
- Java record-based DTOs.
- HTTP methods and status codes.
- Request body and path variable handling.
- Centralized exception handling.
- API testing using PowerShell.

## Note
The current implementation uses an in-memory repository. Data created through the REST API is not persistent across application restarts.