# Day 27 – REST API Design
## Public Grievance Complaint Redressal Portal (PGCRP)

### 1. Introduction

The Public Grievance Complaint Redressal Portal (PGCRP) provides REST APIs to manage citizen complaints, route complaints to departments, assign field workers, update complaint statuses, escalate delayed complaints, collect feedback and generate administrative reports.

The APIs follow REST architectural principles and use JSON for request and response data.

### 2. API Base URL

```text
http://localhost:8080/api/v1
```

**Data format:** JSON (`application/json`)

**API version:** v1

### 3. API Design Table

#### A. Citizen Management APIs

| Resource | Method | URL | Request | Response | Status Codes |
|---|---|---|---|---|---|
| Citizen | POST | `/citizens` | `{"name":"Pranav","email":"pranav@gmail.com","phone":"9876543210","address":"Karur"}` | `{"citizenId":"C101","message":"Citizen registered successfully"}` | 201 Created, 400 Bad Request, 409 Conflict |
| Citizen | GET | `/citizens/{citizenId}` | Path parameter: `citizenId=C101` | `{"citizenId":"C101","name":"Pranav","email":"pranav@gmail.com","address":"Karur"}` | 200 OK, 404 Not Found |
| Citizen | GET | `/citizens` | No request body | `{"citizens":[{"citizenId":"C101","name":"Pranav"}]}` | 200 OK |

#### B. Complaint Management APIs

| Resource | Method | URL | Request | Response | Status Codes |
|---|---|---|---|---|---|
| Complaint | POST | `/complaints` | `{"citizenId":"C101","category":"Road","description":"Damaged road","location":"Karur","priority":"HIGH"}` | `{"complaintId":"C105","status":"REGISTERED","message":"Complaint registered successfully"}` | 201 Created, 400 Bad Request, 404 Not Found |
| Complaint | GET | `/complaints/{complaintId}` | Path parameter: `complaintId=C105` | `{"complaintId":"C105","category":"Road","status":"REGISTERED","priority":"HIGH","location":"Karur"}` | 200 OK, 404 Not Found |
| Complaint | GET | `/complaints` | Optional query parameters: `?status=REGISTERED&category=Road` | `{"complaints":[{"complaintId":"C105","category":"Road","status":"REGISTERED"}]}` | 200 OK, 400 Bad Request |
| Complaint | PUT | `/complaints/{complaintId}` | `{"description":"Major road damage","location":"Karur Main Road","priority":"HIGH"}` | `{"complaintId":"C105","message":"Complaint details updated successfully"}` | 200 OK, 400 Bad Request, 404 Not Found |
| Complaint | DELETE | `/complaints/{complaintId}` | Path parameter: `complaintId=C105` | `{"message":"Complaint deleted successfully"}` | 204 No Content, 404 Not Found, 409 Conflict |

#### C. Complaint Routing APIs

| Resource | Method | URL | Request | Response | Status Codes |
|---|---|---|---|---|---|
| Complaint Routing | POST | `/complaints/{complaintId}/route` | `{"strategy":"CATEGORY_BASED"}` | `{"complaintId":"C105","department":"Roads Department","status":"ROUTED","message":"Complaint routed successfully"}` | 200 OK, 400 Bad Request, 404 Not Found, 409 Conflict |

#### D. Field Worker Management APIs

| Resource | Method | URL | Request | Response | Status Codes |
|---|---|---|---|---|---|
| Field Worker | GET | `/workers` | Optional query parameter: `?department=Roads` | `{"workers":[{"workerId":"F101","name":"Arun","department":"Roads","availability":"AVAILABLE"}]}` | 200 OK |
| Field Worker Assignment | PUT | `/complaints/{complaintId}/assign` | `{"workerId":"F101"}` | `{"complaintId":"C105","assignedWorkerId":"F101","status":"ASSIGNED","message":"Worker assigned successfully"}` | 200 OK, 400 Bad Request, 404 Not Found, 409 Conflict |

#### E. Complaint Status and Tracking APIs

| Resource | Method | URL | Request | Response | Status Codes |
|---|---|---|---|---|---|
| Complaint Status | PATCH | `/complaints/{complaintId}/status` | `{"status":"IN_PROGRESS","remarks":"Repair work started"}` | `{"complaintId":"C105","status":"IN_PROGRESS","message":"Status updated successfully"}` | 200 OK, 400 Bad Request, 404 Not Found, 409 Conflict |
| Complaint Tracking | GET | `/complaints/{complaintId}/track` | Path parameter: `complaintId=C105` | `{"complaintId":"C105","status":"IN_PROGRESS","assignedWorkerId":"F101","escalated":false}` | 200 OK, 404 Not Found |

#### F. Complaint Escalation APIs

| Resource | Method | URL | Request | Response | Status Codes |
|---|---|---|---|---|---|
| Complaint Escalation | POST | `/complaints/{complaintId}/escalate` | `{"reason":"SLA deadline exceeded"}` | `{"complaintId":"C105","escalated":true,"message":"Complaint escalated successfully"}` | 200 OK, 400 Bad Request, 404 Not Found, 409 Conflict |

#### G. Complaint Feedback APIs

| Resource | Method | URL | Request | Response | Status Codes |
|---|---|---|---|---|---|
| Complaint Feedback | POST | `/complaints/{complaintId}/feedback` | `{"rating":5,"comments":"Excellent service"}` | `{"complaintId":"C105","rating":5,"message":"Feedback submitted successfully"}` | 201 Created, 400 Bad Request, 404 Not Found, 409 Conflict |
| Complaint Reopening | POST | `/complaints/{complaintId}/reopen` | `{"reason":"Issue not completely resolved"}` | `{"complaintId":"C105","status":"REOPENED","message":"Complaint reopened successfully"}` | 200 OK, 400 Bad Request, 404 Not Found, 409 Conflict |

#### H. Administrative and Reporting APIs

| Resource | Method | URL | Request | Response | Status Codes |
|---|---|---|---|---|---|
| SLA Configuration | PUT | `/admin/sla/{department}` | `{"allowedHours":48}` | `{"department":"Roads","allowedHours":48,"message":"SLA updated successfully"}` | 200 OK, 400 Bad Request, 403 Forbidden, 404 Not Found |
| SLA Compliance Report | GET | `/admin/reports/sla` | Optional query parameter: `?department=Roads` | `{"totalComplaints":20,"compliant":15,"breached":5,"compliancePercentage":75.0}` | 200 OK, 403 Forbidden |
| Complaint Statistics | GET | `/admin/reports/complaints` | Optional query parameter: `?department=Roads` | `{"totalComplaints":20,"registered":5,"inProgress":8,"resolved":7}` | 200 OK, 403 Forbidden |

### 4. HTTP Status Codes

| Status Code | Meaning | Usage in PGCRP |
|---|---|---|
| 200 OK | Request successful | Retrieve or update complaint information |
| 201 Created | Resource successfully created | Register a citizen or submit a complaint |
| 204 No Content | Request successful without response body | Delete a complaint |
| 400 Bad Request | Invalid request data | Invalid priority, rating or missing fields |
| 403 Forbidden | Access denied | Citizen attempts to access an admin-only operation |
| 404 Not Found | Resource not found | Invalid complaint ID or citizen ID |
| 409 Conflict | Resource state conflict | Duplicate feedback or invalid status transition |

### 5. Common API Response Format

**Successful Response:**

```json
{
  "success": true,
  "message": "Complaint registered successfully",
  "data": {
    "complaintId": "C105",
    "status": "REGISTERED"
  }
}
```

**Error Response:**

```json
{
  "success": false,
  "message": "Complaint not found",
  "error": "COMPLAINT_NOT_FOUND"
}
```

### 6. REST API Design Principles

1. Use resource-based URLs such as `/complaints` and `/citizens`.
2. Use HTTP methods according to their intended operations.
3. Use JSON for request and response bodies.
4. Use appropriate HTTP status codes.
5. Use path variables to identify individual resources.
6. Use query parameters for filtering and searching.
7. Validate incoming request data.
8. Handle exceptions and return meaningful error responses.
9. Restrict administrative operations to authorized administrators.
10. Maintain consistent API versioning using `/api/v1`.

### 7. Mapping APIs to Existing Project Modules

| Existing Project Component | Corresponding API Functionality |
|---|---|
| `Citizen.java` | Citizen Management APIs |
| `Complaint.java` | Complaint Management and Tracking APIs |
| `FieldWorker.java` | Field Worker Management APIs |
| `ComplaintService.java` | Complaint Processing APIs |
| `ComplaintRepository.java` | Complaint Data Access |
| `ComplaintFeedbackRepository.java` | Feedback APIs |
| `CategoryBasedRouting.java` | Category-Based Routing API |
| `LeastLoadedRouting.java` | Least-Loaded Routing API |
| `ComplaintStatus.java` | Complaint Status API |
| `ConsoleMenu.java` | Existing Console Interface (to be complemented by REST APIs) |

### 8. Conclusion

The proposed REST API design provides a structured interface for the Public Grievance Complaint Redressal Portal.

It covers citizen registration, complaint creation, complaint routing, field worker assignment, status tracking, SLA escalation, feedback management and administrative reporting.

This design can be used as the foundation for implementing REST controllers and connecting the PGCRP backend with web or mobile applications in future development.
