# Student Management System – Questions 1 & 2

## Overview
This program demonstrates Java Records, Collections, Streams, and Functional Interfaces to manage student information and filter students based on their marks.

## Questions Covered

### Question 1: Student Record and Collection
- Created a `Student` record with three fields:
    - Student ID
    - Name
    - Marks
- Stored 10 student records in a collection using `List.of()`.
- Used Java Records to simplify data storage and access.

### Question 2: Functional Interfaces
Implemented three built-in Java functional interfaces:

**1. Predicate<Student>**
- Used to check whether a student scored 50 or above.
- Filters passed students using the `filter()` method.

**2. Function<Student, String>**
- Converts student information into a formatted display string.
- Implemented using the `map()` method.

**3. Consumer<String>**
- Prints the converted student information.
- Implemented using `System.out::println` and `forEach()`.

## Concepts Used
- Java Records
- List Collection
- Lambda Expressions
- Functional Interfaces
- Predicate
- Function
- Consumer
- Stream API
- Method References

## Execution Flow
1. Create student records.
2. Store students in a list.
3. Filter students who scored 50 or above.
4. Convert student details into strings.
5. Print the filtered student information.

## Expected Result
Displays only students who scored 50 or above, along with their ID, name, and marks.

## Technologies
- Java 17 or above
- IntelliJ IDEA / VS Code

## Conclusion
This program demonstrates how Java functional interfaces and Stream API can simplify filtering, transforming, and displaying student data.
