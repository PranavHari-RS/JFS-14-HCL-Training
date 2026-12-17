# Student Management REST API

## Project Overview

This project is developed as part of HCL JFS-14 Assignment 6.

The Student Management REST API is a Spring Boot application that provides RESTful endpoints to create, retrieve, update, partially update, and delete student records.

## Technologies Used

- Java 21
- Spring Boot 4.1.1
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Bean Validation
- Springdoc OpenAPI
- Swagger UI
- Maven

## Project Structure

```text
StudentManagementRESTAPI/
├── src/
│   └── main/
│       ├── java/com/hcl/studentmanagement/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── dto/
│       │   ├── entity/
│       │   ├── exception/
│       │   ├── repository/
│       │   ├── service/
│       │   └── StudentManagementApplication.java
│       └── resources/
│           └── application.properties
├── docs/
│   └── API_DOCUMENTATION.md
├── screenshots/
├── pom.xml
└── README.md
```

## Features

1. Create student records.
2. Retrieve all student records.
3. Retrieve a student by ID.
4. Update complete student details.
5. Partially update student details.
6. Delete student records.
7. Validate student input using Bean Validation.
8. Handle exceptions centrally.
9. Store student records in MySQL.
10. Generate interactive API documentation using Swagger UI.

## Database Configuration

Create the MySQL database:

```sql
CREATE DATABASE student_management_db;
```

Configure the following environment variables before running the application:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"
```

Do not commit your actual database password.

## Running the Application

Open the project directory in PowerShell and execute:

```powershell
.\mvnw.cmd clean test
```

Start the application:

```powershell
.\mvnw.cmd spring-boot:run
```

## Swagger UI

After starting the application, open:

```text
http://localhost:8080/swagger-ui.html
```

OpenAPI JSON:

```text
http://localhost:8080/v3/api-docs
```

## API Endpoints

Base path: `/api/v1/students`

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/v1/students` | Create student |
| GET | `/api/v1/students` | Get all students |
| GET | `/api/v1/students/{id}` | Get student by ID |
| PUT | `/api/v1/students/{id}` | Update student |
| PATCH | `/api/v1/students/{id}` | Partially update student |
| DELETE | `/api/v1/students/{id}` | Delete student |

## Testing

All six API endpoints were tested through Swagger UI. Validation errors and student-not-found exceptions were also tested. Database records were verified using MySQL Workbench.

Screenshots of project setup, API testing, validation, exception handling, and database verification are maintained in the `screenshots` directory.

## Detailed Documentation

Refer to [API Documentation](docs/API_DOCUMENTATION.md) for endpoint details, request and response formats, validation rules, and exception handling.

## Conclusion

This project demonstrates the development of a layered REST API using Spring Boot, Java, and MySQL, with CRUD operations, validation, centralized exception handling, and Swagger-based API documentation.