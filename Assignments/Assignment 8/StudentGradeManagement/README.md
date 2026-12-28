# Student Grade Management

## Assignment 8 — Backend Testing and Code Quality

### 1. Project Overview

Student Grade Management is a RESTful backend application developed using Java and Spring Boot. It manages student information, calculates grades based on marks, and demonstrates backend testing techniques and code-quality practices.

The project focuses on unit testing, parameterized testing, mocking dependencies, REST API integration testing, code coverage analysis, and static code-quality analysis.

### 2. Technologies Used

- Java 21
- Spring Boot
- Maven
- JUnit 5
- Mockito
- Spring Boot Test
- MockMvc
- JaCoCo
- Checkstyle
- IntelliJ IDEA
- Git and GitHub

### 3. Project Structure

```text
StudentGradeManagement/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/assignment8/studentgrademanagement/
│   │           ├── controller/
│   │           │   └── StudentController.java
│   │           ├── entity/
│   │           ├── exception/
│   │           │   └── GlobalExceptionHandler.java
│   │           ├── service/
│   │           │   ├── StudentService.java
│   │           │   └── GradeCalculator.java
│   │           └── StudentGradeManagementApplication.java
│   │
│   └── test/
│       └── java/
│           └── com/assignment8/studentgrademanagement/
│               ├── controller/
│               │   └── StudentControllerIntegrationTest.java
│               └── service/
│                   ├── GradeCalculatorTest.java
│                   └── StudentServiceTest.java
│
├── config/
│   └── checkstyle/
│       └── checkstyle.xml
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

### 4. Features

- Student registration and retrieval.
- Automatic grade calculation.
- Input validation.
- RESTful API endpoints.
- Centralized exception handling.
- Unit and integration testing.
- Code coverage analysis.
- Static code-quality checking.

### 5. API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Add a new student |
| GET | `/api/students` | Retrieve all students |
| GET | `/api/students/{id}` | Retrieve a student by ID |

### 6. Backend Testing

#### 6.1 JUnit 5 Unit Testing

JUnit 5 is used to test individual components independently.

The GradeCalculator functionality is tested to verify that marks are converted into the appropriate grades.

#### 6.2 Parameterized Testing

Parameterized tests are used to test multiple input values using a single test method.

Boundary marks tested include:

- 0
- 49
- 50
- 74
- 75
- 100

These test cases verify grade calculation at important boundary values.

#### 6.3 Mockito Testing

Mockito is used to create mock repository dependencies for testing StudentService.

It verifies:

- Student creation.
- Student retrieval.
- Repository interactions.
- Service behaviour when student records are unavailable.

#### 6.4 MockMvc Integration Testing

Spring MockMvc is used to test REST API endpoints without requiring an external server.

The integration tests verify:

- Student registration.
- Retrieving all students.
- Retrieving students by ID.
- Handling invalid or unavailable student IDs.
- HTTP response status codes.

### 7. Code Coverage Analysis — JaCoCo

JaCoCo is used to measure how much of the application code is executed during testing.

**Final JaCoCo Results:**

| Metric | Coverage |
|---|---:|
| Instruction Coverage | 97% |
| Branch Coverage | 100% |
| Line Coverage | 60/62 |
| Method Coverage | 25/26 |
| Class Coverage | 6/6 |

The service, entity, exception, and controller packages achieved 100% instruction coverage.

**What code coverage proves:**

- Identifies which instructions and branches were executed during testing.
- Helps identify untested portions of the application.
- Provides an overview of test coverage.

**What code coverage does not prove:**

- It does not guarantee that the application is free from bugs.
- It does not prove that every possible input has been tested.
- It does not guarantee correct business logic.
- It does not measure application performance or security.

### 8. Code Quality Analysis — Checkstyle

Checkstyle was used to identify coding-standard violations and improve code readability.

**Initial findings:**

| Violation | Severity | Resolution |
|---|---|---|
| Wildcard import | Low | Replaced with explicit imports |
| Missing blank-line separation | Low | Corrected formatting |

**Final Result:**

- Initial violations: 2
- Violations fixed: 2
- Remaining violations: 0
- Final build status: BUILD SUCCESS

### 9. How to Run the Project

**Prerequisites:**

- Java 21 or compatible configured JDK.
- Maven Wrapper included in the project.
- IntelliJ IDEA or another Java IDE.

**Step 1: Clone the repository**

```bash
git clone <your-github-repository-url>
```

**Step 2: Navigate to the project directory**

```bash
cd "Assignment 8/StudentGradeManagement"
```

**Step 3: Run the application**

```powershell
.\mvnw.cmd spring-boot:run
```

**Step 4: Run all tests**

```powershell
.\mvnw.cmd clean test
```

**Step 5: Generate the JaCoCo coverage report**

```powershell
.\mvnw.cmd clean verify
```

Open the generated report:

```powershell
start .\target\site\jacoco\index.html
```

**Step 6: Run Checkstyle**

```powershell
.\mvnw.cmd checkstyle:check
```

### 10. Conclusion

The Student Grade Management project successfully demonstrates backend testing and code-quality practices using Java and Spring Boot.

JUnit 5, Mockito, and MockMvc were used to validate application functionality. JaCoCo achieved 97% instruction coverage and 100% branch coverage. Checkstyle identified two initial coding-standard violations, both of which were resolved, resulting in zero remaining violations.

This project demonstrates the importance of writing reliable, maintainable, readable, and testable backend applications.

---

**Assignment:** 8 — Backend Testing and Code Quality

**Project:** Student Grade Management

**Language:** Java