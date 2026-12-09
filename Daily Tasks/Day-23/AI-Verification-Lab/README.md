# Day 23 – AI Verification Lab

## Project Overview
This project demonstrates how GitHub Copilot can generate Java Stream API pipelines and SQL reports from written requirements. Each generated solution is verified using a predefined test dataset with known expected results.

## Technologies Used
- Java 21
- Spring Boot
- Maven
- IntelliJ IDEA
- GitHub Copilot
- MySQL 8
- MySQL Workbench

## Test Dataset
Database: `day23_ai_verification_db`

Table: `complaints`

Total records: 6

## Java Stream Pipelines
1. Filter HIGH-priority complaints, sort by complaint ID, and collect IDs.
2. Group complaints by status and count them.
3. Group complaints by category and count them.

## SQL Reports
1. Department-wise complaint summary.
2. Status-wise complaint summary.
3. High-priority complaints that are not resolved.

## Verification Process
1. Provide written requirements to GitHub Copilot.
2. Generate Java pipelines and SQL queries.
3. Verify the generated code against known expected results.
4. Execute Java pipelines and SQL queries.
5. Record errors and corrections in `AI-VERIFICATION-LOG.md`.

## Verification Results
- Java Pipelines: 3/3 passed.
- SQL Reports: 3/3 passed.
- Total: 6/6 passed.
- Errors identified: 0.
- Corrections required: 0.

## Project Structure
```text
AI-Verification-Lab/
├── src/
│   ├── main/
│   └── test/
├── SQL-Reports/
│   └── day23_ai_verification.sql
├── output/
├── AI-VERIFICATION-LOG.md
├── README.md
└── pom.xml
```

## Conclusion
All six AI-generated solutions were verified against the predefined test dataset. Every actual result matched its expected result.
