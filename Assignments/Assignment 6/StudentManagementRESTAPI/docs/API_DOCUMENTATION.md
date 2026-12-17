# Student Management REST API – API Documentation

## 1. Project Overview

The Student Management REST API is a Spring Boot application developed to perform CRUD (Create, Read, Update, Delete) operations on student records.

The application follows a layered architecture with separate responsibilities for Controller, Service, Repository, Entity, DTO, and Exception Handling.

### Technologies Used
- Java 21
- Spring Boot 4.1.1
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Bean Validation
- Springdoc OpenAPI / Swagger UI
- Maven

## 2. Base URL

```text
http://localhost:8080
```

**Base API Path:**

```text
/api/v1/students
```

## 3. Swagger UI and OpenAPI

Swagger UI provides an interactive interface to view and test the API endpoints.

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## 4. API Endpoints

| HTTP Method | Endpoint | Description | Success Status |
|---|---|---|---|
| POST | `/api/v1/students` | Create a student | 201 Created |
| GET | `/api/v1/students` | Retrieve all students | 200 OK |
| GET | `/api/v1/students/{id}` | Retrieve a student by ID | 200 OK |
| PUT | `/api/v1/students/{id}` | Update all student details | 200 OK |
| PATCH | `/api/v1/students/{id}` | Partially update student details | 200 OK |
| DELETE | `/api/v1/students/{id}` | Delete a student | 204 No Content |

## 5. Request and Response Formats

### 5.1 Create Student – POST

**Endpoint:**
```http
POST /api/v1/students
```

**Request Body:**
```json
{
  "name": "Arun Kumar",
  "email": "arun@example.com",
  "age": 21,
  "course": "Information Technology"
}
```

**Expected Response:** `201 Created`

The response contains the created student's details.

### 5.2 Get All Students – GET

**Endpoint:**
```http
GET /api/v1/students
```

**Expected Response:** `200 OK`

Returns a list of all student records.

### 5.3 Get Student by ID – GET

**Endpoint:**
```http
GET /api/v1/students/1
```

**Expected Response:** `200 OK`

Returns the student record matching the specified ID.

### 5.4 Update Student – PUT

**Endpoint:**
```http
PUT /api/v1/students/1
```

**Request Body:**
```json
{
  "name": "Arun Kumar",
  "email": "arun@example.com",
  "age": 22,
  "course": "Computer Science"
}
```

**Expected Response:** `200 OK`

Replaces the student's details with the supplied values.

### 5.5 Partially Update Student – PATCH

**Endpoint:**
```http
PATCH /api/v1/students/1
```

**Request Body:**
```json
{
  "course": "Information Technology"
}
```

**Expected Response:** `200 OK`

Updates only the supplied fields and retains the other existing values.

### 5.6 Delete Student – DELETE

**Endpoint:**
```http
DELETE /api/v1/students/1
```

**Expected Response:** `204 No Content`

Deletes the student record with the specified ID.

## 6. Data Validation

Bean Validation is used to validate incoming student data.

| Field | Validation Rules |
|---|---|
| name | Must not be blank; maximum 100 characters |
| email | Must not be blank; must be a valid email; maximum 150 characters |
| age | Required; minimum 16 and maximum 100 |
| course | Must not be blank; maximum 100 characters |

The `@Valid` annotation triggers validation of request DTOs.

**Invalid Request Example:**

```json
{
  "name": "",
  "email": "invalid-email",
  "age": 12,
  "course": ""
}
```

**Expected Status:** `400 Bad Request`

The response contains validation error details.

## 7. Exception Handling

Centralized exception handling is implemented using `@RestControllerAdvice`.

| Exception / Error | HTTP Status | Description |
|---|---|---|
| StudentNotFoundException | 404 Not Found | Student record does not exist |
| MethodArgumentNotValidException | 400 Bad Request | Request validation failed |
| DataIntegrityViolationException | 409 Conflict | Database constraint violation |
| HttpMessageNotReadableException | 400 Bad Request | Invalid request body |
| General Exception | 500 Internal Server Error | Unexpected server error |

**Example – Student Not Found:**

```http
GET /api/v1/students/9999
```

**Expected Status:** `404 Not Found`

Example response:

```json
{
  "message": "Student not found with ID: 9999"
}
```

## 8. Database Details

**Database Name:** `student_management_db`

**Table:** `students`

Student records are stored in the MySQL database using Spring Data JPA and Hibernate.

The database table is automatically created or updated through the configured JPA schema setting.

## 9. Application Architecture

The project follows a layered architecture:

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and responses |
| Service | Contains business logic |
| Repository | Performs database operations |
| Entity | Represents the student database table |
| DTO | Transfers and validates request/response data |
| Exception | Handles application-specific errors |
| Config | Contains OpenAPI configuration |

## 10. Testing

The API endpoints were tested using Swagger UI.

The following operations and scenarios were verified:

1. Create a student using POST.
2. Retrieve all students using GET.
3. Retrieve a student by ID.
4. Update student details using PUT.
5. Partially update student details using PATCH.
6. Delete a student using DELETE.
7. Verify deletion using GET.
8. Test invalid input and Bean Validation.
9. Test centralized exception handling with a non-existing student ID.
10. Verify student records directly in MySQL Workbench.

## 11. Conclusion

The Student Management REST API demonstrates RESTful web service development using Spring Boot. It implements CRUD operations, layered architecture, DTO-based data transfer, Bean Validation, centralized exception handling, MySQL database integration, and interactive API documentation through Swagger UI.