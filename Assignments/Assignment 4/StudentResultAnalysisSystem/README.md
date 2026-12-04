# Student Result Analysis System

## Assignment 4 – Maven Build, Debugging and Stack Trace Analysis

### Student Details
- **Name:** Pranav Hari R S
- **Degree:** B.Tech Information Technology
- **College:** Bannari Amman Institute of Technology
- **Training Program:** HCL JFS-14

## 1. Project Description

The Student Result Analysis System is a Java-based Maven project developed to manage student marks and analyze academic results.

The application:
- Stores student details such as ID, name and marks.
- Calculates the average marks of students.
- Assigns grades based on average marks.
- Displays student results in the console.
- Handles invalid input using exception handling.

## 2. Technologies Used

- Java 21
- Apache Maven
- JUnit 5
- IntelliJ IDEA

## 3. Maven Project Structure

```text
StudentResultAnalysisSystem/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/pgcrp/studentresultanalysissystem/
│   │           ├── Main.java
│   │           ├── Student.java
│   │           └── ResultAnalyzer.java
│   │
│   └── test/
│       └── java/
│           └── com/pgcrp/studentresultanalysissystem/
│               └── ResultAnalyzerTest.java
│
├── docs/
│   ├── DEBUGGING_REPORT.md
│   └── STACK_TRACE_ANALYSIS.md
│
├── output/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## 4. External Dependency

The project uses JUnit Jupiter 5.11.4 as an external dependency.

JUnit is used to perform automated unit testing. It helps verify that the application's methods produce the expected results.

The dependency is configured in the `pom.xml` file with test scope because it is required only during testing.

## 5. Maven Build Lifecycle

The following Maven commands were executed successfully:

| Command | Purpose |
|---|---|
| `.\mvnw.cmd clean compile` | Removes previous build files and compiles the source code |
| `.\mvnw.cmd test` | Executes the JUnit test cases |
| `.\mvnw.cmd package` | Packages the compiled application into a JAR file |

## 6. Unit Testing

Three JUnit test cases were implemented:

1. Verify that the average of 80, 70 and 90 is 80.0.
2. Verify that an average of 80 produces grade B.
3. Verify that an empty student list throws an IllegalArgumentException.

All three test cases passed successfully.

## 7. Debugging

A logical error was intentionally introduced into the average calculation.

Incorrect statement:

```java
return total / (students.size() - 1);
```

The application produced an incorrect average because the divisor was wrong.

Using IntelliJ IDEA Debug mode, a breakpoint was added and variables were inspected to identify the defect.

The statement was corrected to:

```java
return total / students.size();
```

After correction, the application produced an average of 80.00 and grade B.

Detailed explanation: `docs/DEBUGGING_REPORT.md`

## 8. Stack Trace Analysis

An empty student list was passed to the `calculateAverage()` method to test exception handling.

The application generated:

```text
java.lang.IllegalArgumentException:
Student list cannot be empty.
```

The stack trace helped identify the exception type, error message and source method.

Detailed explanation: `docs/STACK_TRACE_ANALYSIS.md`

## 9. Application Output

Expected output:

```text
===== STUDENT RESULTS =====
ID: 101 | Name: Pranav | Marks: 80.0
ID: 102 | Name: Arun | Marks: 70.0
ID: 103 | Name: Rahul | Marks: 90.0
---------------------------
Average Marks: 80.00
Overall Grade: B
===========================
```

## 10. Learning Outcomes

Through this assignment, I learned:

- How to create and organize a standard Maven project.
- How to add and use external dependencies.
- How to execute Maven build lifecycle phases.
- How to write and execute JUnit test cases.
- How to debug logical errors using breakpoints and variable inspection.
- How to analyze Java exception stack traces.
- How to identify and correct errors in Java applications.

## 11. Conclusion

The Student Result Analysis System was successfully developed and tested using Java and Maven. The assignment provided practical experience with Maven project management, dependency configuration, automated testing, debugging and exception analysis.
