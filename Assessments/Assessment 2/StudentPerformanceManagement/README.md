# Student Performance Analytics and Management System

## 1. Project Overview

The Student Performance Analytics and Management System is a Java-based application developed to manage student academic records and generate performance analytics.

The application maintains student details, subject marks, calculates academic performance, identifies toppers, groups students by departments, and generates department-wise performance reports.

It demonstrates modern Java features from Java 8–21, including Functional Programming, Streams API, Lambda Expressions, Optional, Collectors, Immutable Collections, and CompletableFuture.

## 2. Technologies Used

- Java 21
- Spring Boot
- Maven
- Java Streams API
- Functional Interfaces
- Lambda Expressions
- Method References
- Optional
- Comparator
- Collectors
- CompletableFuture

## 3. Project Structure

```text
StudentPerformanceManagement/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/pgcrp/studentperformancemanagement/
│   │   │       ├── StudentPerformanceManagementApplication.java
│   │   │       ├── Student.java
│   │   │       └── StudentPerformanceService.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## 4. Functionalities Implemented

1. Add and maintain a minimum of 10 student records.
2. Display all student details.
3. Filter students scoring above 75% using Predicate and Streams.
4. Calculate overall average percentage using `mapToDouble()` and `average()`.
5. Identify the student with the highest total marks using Comparator.
6. Group students based on departments using `Collectors.groupingBy()`.
7. Sort students based on total marks in descending order.
8. Search students using student ID and handle unavailable records using Optional.
9. Generate department-wise performance reports containing student count, average percentage, and department topper.
10. Display the top three students based on total marks.
11. Generate department-wise performance reports asynchronously using CompletableFuture.

## 5. Java Concepts Demonstrated

| Java Concept | Implementation |
|---|---|
| Predicate | Filtering students scoring above 75% |
| Lambda Expressions | Filtering and processing student records |
| Method References | Displaying student details |
| Streams API | Processing student records |
| mapToDouble() | Calculating percentage averages |
| Optional | Handling unavailable student records |
| Comparator | Sorting and identifying toppers |
| Collectors.groupingBy() | Department-wise grouping |
| Immutable Collections | List.of() and Stream.toList() |
| CompletableFuture | Asynchronous report generation |

## 6. How to Run the Application

### Prerequisites

- Java 21 or later
- IntelliJ IDEA
- Maven Wrapper

### Step 1: Clone or open the project

Open the StudentPerformanceManagement project in IntelliJ IDEA.

### Step 2: Build the project

Execute the following command in the terminal:

```powershell
.\mvnw.cmd clean test
```

### Step 3: Run the application

Execute:

```powershell
.\mvnw.cmd spring-boot:run
```

The application will start and automatically execute the student management and analytics operations.

## 7. Expected Output

The application generates the following results:

- Complete student records.
- Students scoring above 75%.
- Overall average percentage.
- Highest-scoring student.
- Top three students.
- Department-wise student grouping.
- Students sorted by total marks.
- Student search results.
- Department-wise performance statistics.
- Asynchronously generated performance report.

## 8. Learning Outcomes

- Understanding Java Functional Programming.
- Applying Streams API for data processing.
- Using built-in functional interfaces.
- Implementing sorting and grouping operations.
- Handling missing values using Optional.
- Working with immutable collections.
- Performing asynchronous operations using CompletableFuture.

## 9. Conclusion

The Student Performance Analytics and Management System demonstrates the practical application of modern Java programming features to solve an academic record management problem.

It provides an efficient approach to processing student records, analyzing academic performance, and generating department-wise reports using Java 21 and Spring Boot.