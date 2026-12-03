# Student Management System – Questions 3, 4 & 5

## Overview
This program extends the Student Management System by implementing Stream API operations, Optional handling, Java Text Blocks, and Switch Expressions to generate student performance statistics and reports.

## Questions Covered

### Question 3: Stream API – Student Performance
Used Java Stream API to calculate student performance statistics.

**Operations Implemented:**
- `filter()` – Filters students who scored 50 or above.
- `count()` – Calculates the total number of passed students.
- `mapToDouble()` – Extracts student marks as double values.
- `summaryStatistics()` – Calculates statistical information.
- `getMax()` – Retrieves the highest mark.
- `getAverage()` – Calculates the average marks.

### Question 4: Optional – Student Search
Implemented Java Optional to safely search for a student using their ID.

**Operations Implemented:**
- `Optional<Student>` – Stores the search result.
- `findFirst()` – Retrieves the matching student.
- `map()` – Converts student information into a display message.
- `orElse()` – Displays a default message if the student is not found.

### Question 5: Text Blocks and Switch Expressions

**1. Text Blocks**
- Used Java Text Blocks (`"""`) to create a multiline student report.
- Used `.formatted()` to insert student information into the report.

**2. Switch Expressions**
- Implemented a switch expression to calculate student grades based on marks.
- Used arrow labels (`->`) for cleaner syntax.
- Included validation for marks outside the range of 0 to 100.

**Grade Mapping:**

| Marks | Grade |
|---|---|
| 90–100 | A |
| 80–89 | B |
| 70–79 | C |
| 60–69 | D |
| 50–59 | E |
| 0–49 | F |

## Expected Performance Results

| Metric | Result |
|---|---:|
| Total Students | 10 |
| Passed Students | 7 |
| Highest Mark | 92 |
| Average Mark | 63.20 |

## Concepts Used
- Stream API
- DoubleSummaryStatistics
- Optional Class
- Lambda Expressions
- Method References
- Java Text Blocks
- String Formatting
- Switch Expressions
- Java Records

## Execution Flow
1. Calculate the number of passed students.
2. Find the highest mark and average mark.
3. Search for a student using their ID.
4. Handle search results safely using Optional.
5. Generate individual student reports.
6. Assign grades using a switch expression.

## Technologies
- Java 17 or above
- IntelliJ IDEA / VS Code

## Conclusion
This implementation demonstrates modern Java features for data processing, safe handling of missing values, statistical calculations, and formatted report generation.
