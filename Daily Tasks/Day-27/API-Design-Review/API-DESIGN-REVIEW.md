# Day 27 – Daily Task
# REST API Design Review: School Library Management System

## 1. Introduction

A School Library Management System manages books, students, librarians and book borrowing activities.

The system provides REST APIs that allow students and librarians to access and manage library information using HTTP requests and JSON responses.

### Base URL

```text
http://localhost:8080/api/v1
```

### Data Format

JSON (application/json)

## 2. API Design Table

| Resource | HTTP Method | URL | Request | Response | Status Codes |
|---|---|---|---|---|---|
| Books | GET | `/books` | Optional: `?title=Java` | List of available books | 200 OK |
| Book | GET | `/books/{bookId}` | Path parameter: `bookId=101` | Book details | 200 OK, 404 Not Found |
| Books | POST | `/books` | `{"title":"Java Programming","author":"James Gosling","isbn":"9781234567890","quantity":5}` | Created book details | 201 Created, 400 Bad Request, 409 Conflict |
| Book | PUT | `/books/{bookId}` | `{"title":"Advanced Java","author":"James Gosling","isbn":"9781234567890","quantity":8}` | Updated book details | 200 OK, 400 Bad Request, 404 Not Found |
| Book | DELETE | `/books/{bookId}` | Path parameter: `bookId=101` | No response body | 204 No Content, 404 Not Found, 409 Conflict |
| Students | GET | `/students` | No request body | List of registered students | 200 OK |
| Student | GET | `/students/{studentId}` | Path parameter: `studentId=S101` | Student details | 200 OK, 404 Not Found |
| Student | POST | `/students` | `{"name":"Pranav","email":"pranav@gmail.com","className":"12-A"}` | Created student details | 201 Created, 400 Bad Request, 409 Conflict |
| Book Borrowing | POST | `/loans` | `{"studentId":"S101","bookId":"101"}` | `{"loanId":"L501","status":"BORROWED","dueDate":"2026-12-22"}` | 201 Created, 400 Bad Request, 404 Not Found, 409 Conflict |
| Book Return | PATCH | `/loans/{loanId}/return` | `{"returnDate":"2026-12-20"}` | `{"loanId":"L501","status":"RETURNED"}` | 200 OK, 404 Not Found, 409 Conflict |
| Student Loans | GET | `/students/{studentId}/loans` | Path parameter: `studentId=S101` | List of borrowed and returned books | 200 OK, 404 Not Found |
| Loan Details | GET | `/loans/{loanId}` | Path parameter: `loanId=L501` | Loan details and due date | 200 OK, 404 Not Found |
| Overdue Loans | GET | `/loans/overdue` | Optional: `?studentId=S101` | List of overdue loans | 200 OK |
| Librarian | POST | `/librarians` | `{"name":"Arun","email":"arun@school.edu"}` | Created librarian details | 201 Created, 400 Bad Request, 409 Conflict |
| Book Availability | GET | `/books/{bookId}/availability` | Path parameter: `bookId=101` | `{"bookId":"101","availableCopies":3}` | 200 OK, 404 Not Found |

## 3. Sample Request and Response

### A. Add a New Book

**Request:**

```http
POST /api/v1/books
Content-Type: application/json
```

```json
{
  "title": "Java Programming",
  "author": "James Gosling",
  "isbn": "9781234567890",
  "quantity": 5
}
```

**Response:**

```json
{
  "bookId": 101,
  "title": "Java Programming",
  "author": "James Gosling",
  "quantity": 5,
  "message": "Book added successfully"
}
```

Status: `201 Created`

### B. Borrow a Book

**Request:**

```http
POST /api/v1/loans
Content-Type: application/json
```

```json
{
  "studentId": "S101",
  "bookId": "101"
}
```

**Response:**

```json
{
  "loanId": "L501",
  "studentId": "S101",
  "bookId": "101",
  "status": "BORROWED",
  "dueDate": "2026-12-22"
}
```

Status: `201 Created`

### C. Return a Book

**Request:**

```http
PATCH /api/v1/loans/L501/return
Content-Type: application/json
```

```json
{
  "returnDate": "2026-12-20"
}
```

**Response:**

```json
{
  "loanId": "L501",
  "status": "RETURNED",
  "message": "Book returned successfully"
}
```

Status: `200 OK`

## 4. Task 2 – Critique 10 Badly Designed API Endpoints

The following endpoints demonstrate common REST API design mistakes and their corrected versions.

| No. | Badly Designed Endpoint | Problem | Corrected Endpoint |
|---|---|---|---|
| 1 | `GET /deleteBook?id=5` | Uses GET to delete a resource. GET should retrieve data. | `DELETE /books/5` |
| 2 | `GET /getAllBooks` | Uses an unnecessary action word in the URL. | `GET /books` |
| 3 | `POST /createStudent` | Uses an action word instead of a resource name. | `POST /students` |
| 4 | `GET /updateBook?id=10` | Uses GET for updating information. | `PUT /books/10` |
| 5 | `POST /books/10/delete` | Uses POST instead of the appropriate HTTP method for deletion. | `DELETE /books/10` |
| 6 | `GET /book` | Does not identify a specific book when retrieving an individual book. | `GET /books/10` |
| 7 | `POST /borrowBook?studentId=S101&bookId=5` | Uses an action-oriented URL and places operation data in query parameters. | `POST /loans` |
| 8 | `GET /students/101/getBorrowedBooks` | Uses an unnecessary action word in the URL. | `GET /students/101/loans` |
| 9 | `GET /books?delete=true` | Attempts to perform a destructive operation through a GET query parameter. | `DELETE /books/10` |
| 10 | `POST /returnBook/501` | Uses an action-oriented endpoint instead of representing the loan resource and its state change. | `PATCH /loans/501/return` |

## 5. Explanation of the API Design Mistakes

### Mistake 1: Using GET for deletion

Bad:

```http
GET /deleteBook?id=5
```

Problem: GET requests are intended to retrieve information and should not cause destructive changes.

Correct:

```http
DELETE /books/5
```

### Mistake 2: Using action words in URLs

Bad:

```http
GET /getAllBooks
```

Problem: The word `get` is unnecessary because the GET HTTP method already describes the operation.

Correct:

```http
GET /books
```

### Mistake 3: Using POST instead of PUT for complete updates

Bad:

```http
POST /updateBook?id=10
```

Problem: The URL uses an action word and does not clearly identify the resource being updated.

Correct:

```http
PUT /books/10
```

### Mistake 4: Using query parameters for resource identification

Bad:

```http
GET /book?id=10
```

Problem: For an individual resource, a path parameter provides a clearer resource-oriented URL.

Correct:

```http
GET /books/10
```

### General Problems Identified

1. Using HTTP methods incorrectly.
2. Including unnecessary action verbs in URLs.
3. Not following resource-oriented URL structures.
4. Using GET requests for operations that modify data.
5. Using query parameters unnecessarily for individual resource identification.
6. Not clearly separating books, students and loans as resources.

## 6. REST API Design Best Practices

1. Use nouns instead of verbs in resource URLs.
2. Use plural resource names such as `/books` and `/students`.
3. Use GET for retrieving resources.
4. Use POST for creating resources.
5. Use PUT for complete resource updates.
6. Use PATCH for partial updates.
7. Use DELETE for removing resources.
8. Use appropriate HTTP status codes.
9. Use JSON for request and response bodies.
10. Use path parameters to identify individual resources and query parameters for filtering.

## 7. Important HTTP Status Codes

| Status Code | Meaning | Library Example |
|---|---|---|
| 200 OK | Request successful | Retrieve book details |
| 201 Created | Resource created successfully | Add a new book |
| 204 No Content | Successful operation without response body | Delete a book |
| 400 Bad Request | Invalid request data | Missing book title |
| 401 Unauthorized | Authentication required or invalid | Student is not logged in |
| 403 Forbidden | Access denied | Student tries to add a book |
| 404 Not Found | Resource does not exist | Book ID does not exist |
| 409 Conflict | Operation conflicts with existing data or resource state | Borrowing an unavailable book |

## 8. Conclusion

This task helped me understand how to design REST APIs for a School Library Management System.

I learned how to identify resources, select appropriate HTTP methods, design resource-oriented URLs, define request and response structures and select suitable HTTP status codes.

I also reviewed 10 poorly designed endpoints, identified their problems and corrected them using REST API design principles.

This knowledge will help me design clean, maintainable and scalable REST APIs using Spring Boot.