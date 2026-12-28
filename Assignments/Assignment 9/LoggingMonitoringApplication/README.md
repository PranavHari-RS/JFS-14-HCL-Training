# Logging and Monitoring Application

## Assignment 9 – HCL Java Full Stack

### Project Overview

This project demonstrates structured application logging and basic production monitoring using Spring Boot.

It implements a Task Management REST API with SLF4J, Logback, correlation IDs, exception handling, and Spring Boot Actuator.

### Technologies Used

- Java 21
- Spring Boot 4.2.1
- Maven
- SLF4J
- Logback
- Spring Boot Actuator
- Jakarta Bean Validation
- REST API

### Features

1. SLF4J logging integration.
2. Appropriate logging levels: INFO, DEBUG, WARN and ERROR.
3. Request correlation ID using MDC.
4. Centralized exception handling.
5. Sensitive information protection in logs.
6. Log file generation and rotation.
7. Application health monitoring.
8. Application metrics using Actuator.
9. Production monitoring checklist.

### API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/tasks` | Create a task |
| GET | `/api/v1/tasks` | Retrieve all tasks |
| GET | `/api/v1/tasks/{id}` | Retrieve a task |
| DELETE | `/api/v1/tasks/{id}` | Delete a task |
| GET | `/api/v1/tasks/simulate-failure` | Demonstrate error logging |

### Monitoring Endpoints

| Endpoint | Purpose |
|---|---|
| `/actuator/health` | Application health |
| `/actuator/info` | Application information |
| `/actuator/metrics` | Available application metrics |
| `/actuator/metrics/http.server.requests` | HTTP request metrics |
| `/actuator/metrics/jvm.memory.used` | JVM memory usage |

### Logging Configuration

- INFO: Application startup and normal operations.
- DEBUG: Detailed application diagnostics.
- WARN: Validation failures and missing resources.
- ERROR: Unexpected application failures.

Logs are generated in the `logs/application.log` file.

Every HTTP request is assigned a correlation ID and included in diagnostic log entries.

### Sensitive Information Protection

Passwords, API keys, authentication tokens and unnecessary personal information are excluded from application logs.

### Monitoring Checklist

Refer to `docs/MONITORING-CHECKLIST.md` for the production monitoring checklist covering availability, latency, errors and resource utilization.

### How to Run

1. Clone or download the project.
2. Open it in IntelliJ IDEA.
3. Run:

```powershell
.\mvnw.cmd clean compile
```

4. Start the application:

```powershell
.\mvnw.cmd spring-boot:run
```

5. Test the REST API using Postman.

### Author

Pranav Hari R S

### Assignment

Assignment 9 – Logging and Monitoring