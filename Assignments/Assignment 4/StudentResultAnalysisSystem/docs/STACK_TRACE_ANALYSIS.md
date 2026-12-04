# Stack Trace Analysis Report

## 1. Objective

The objective of this task was to generate and analyze a Java exception stack trace to understand how exceptions are reported and how their source can be identified.

## 2. Exception Scenario

An empty student list was passed to the `calculateAverage()` method in `ResultAnalyzer.java`.

The method validates the input and throws an exception when the student list is empty.

### Exception Generated

```text
Exception in thread "main" java.lang.IllegalArgumentException:
Student list cannot be empty.

at com.pgcrp.studentresultanalysissystem.ResultAnalyzer.calculateAverage(ResultAnalyzer.java:10)

at com.pgcrp.studentresultanalysissystem.Main.main(Main.java:12)
```

## 3. Exception Details

| Property | Details |
|---|---|
| Exception Type | IllegalArgumentException |
| Error Message | Student list cannot be empty. |
| Source Class | ResultAnalyzer |
| Source Method | calculateAverage() |
| Source Location | ResultAnalyzer.java:10 |
| Calling Method | Main.main() |
| Calling Location | Main.java:12 |

## 4. Cause of the Exception

The exception occurred because an empty list was passed to the `calculateAverage()` method.

The application requires at least one student to calculate an average.

Instead of performing an invalid calculation, the method throws an IllegalArgumentException with a meaningful error message.

## 5. Steps Followed to Analyze the Stack Trace

1. Executed the application with an empty student list.
2. Observed the exception in the IntelliJ IDEA console.
3. Identified the exception type as `IllegalArgumentException`.
4. Read the error message to understand the reason for the exception.
5. Inspected the stack trace to locate `ResultAnalyzer.calculateAverage()`.
6. Identified `Main.main()` as the method that called the failing method.

## 6. Next Debugging Steps

If this issue occurred during normal application usage, the following steps would be taken:

- Inspect the student list before calling `calculateAverage()`.
- Check why the list contains no student records.
- Ensure that valid student data is provided.
- Handle empty input appropriately before performing the calculation.

## 7. Learning Outcomes

Through this task, I learned:

- How Java displays exception stack traces.
- How to identify exception types and error messages.
- How to locate the source of an exception.
- How to trace method calls using stack trace information.
- How input validation helps prevent invalid calculations.

## 8. Conclusion

The stack trace was successfully generated and analyzed. The exception helped identify that an empty student list was passed to the average calculation method. This task improved my understanding of Java exception handling and debugging.
