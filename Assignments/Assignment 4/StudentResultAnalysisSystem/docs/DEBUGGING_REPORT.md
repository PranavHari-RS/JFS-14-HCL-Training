# Debugging Report

## 1. Objective

The objective of this task was to identify and correct a logical error in the Student Result Analysis System using the debugging features available in IntelliJ IDEA.

## 2. Description of the Error

The application calculates the average marks of students using the total marks and the number of students.

An intentional logical error was introduced into the `calculateAverage()` method.

### Incorrect Code

```java
return total / (students.size() - 1);
```

The divisor was incorrectly calculated by subtracting 1 from the total number of students.

As a result, the application generated an incorrect average.

## 3. Debugging Procedure

The following steps were performed using IntelliJ IDEA:

1. Opened `ResultAnalyzer.java`.
2. Introduced the incorrect average calculation.
3. Added a breakpoint beside the statement that calculates the total marks.
4. Opened `Main.java` and started the application using Debug mode.
5. Used Step Over to execute the statements one by one.
6. Inspected the variables using the debugger.
7. Identified the incorrect divisor in the average calculation.

## 4. Variable Inspection

The following values were observed during debugging:

| Variable | Value |
|---|---:|
| Total Marks | 240.0 |
| Number of Students | 3 |
| Incorrect Divisor | 2 |
| Incorrect Average | 120.0 |

The expected average was 80.0, but the incorrect calculation produced 120.0.

## 5. Correction

The logical error was corrected by replacing the incorrect statement with the following:

```java
return total / students.size();
```

This correctly divides the total marks by the number of students.

## 6. Corrected Output

After correcting the code, the application was executed again.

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

## 7. Learning Outcomes

Through this debugging task, I learned:

- How to set breakpoints in IntelliJ IDEA.
- How to execute code step by step using Debug mode.
- How to inspect variable values during program execution.
- How to identify logical errors.
- How to correct a defect and verify the output.

## 8. Conclusion

The logical error in the average calculation was successfully identified and corrected using IntelliJ IDEA Debug mode. This task helped me understand how debugging tools make it easier to locate and resolve logical errors in Java applications.
