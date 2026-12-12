
# Day 25 - Spring Beans and Dependency Injection Plan

## 1. Project Overview

Project: Public Grievance Complaint Redressal Portal (PGCRP)

Objective:
Identify the Spring beans required by the application
and define how their dependencies will be injected.

## 2. Service Beans

| Class | Annotation | Responsibility |
|---|---|---|
| ComplaintService | @Service | Complaint business operations |
| WorkerAvailabilityService | @Service | Worker availability checking |
| NotificationTemplate | @Component | Notification template management |

## 3. Repository Beans

| Class | Annotation / Approach | Responsibility |
|---|---|---|
| CitizenRepository | @Repository on implementation | Citizen data access |
| ComplaintRepository | @Repository on implementation | Complaint data access |
| FieldWorkerRepository | @Repository on implementation | Worker data access |
| ComplaintFeedbackRepository | @Repository on implementation | Feedback data access |

Note: Actual repository implementations must be verified
before applying annotations.

## 4. Strategy Beans

| Class | Annotation | Responsibility |
|---|---|---|
| CategoryBasedRouting | @Component | Category-based complaint routing |
| LeastLoadedRouting | @Component | Least-loaded worker routing |

Both implement ComplaintRoutingStrategy.

## 5. Other Potential Beans

| Class | Annotation / Approach |
|---|---|
| ConsoleMenu | @Component if Spring-managed |
| CsvDataLoader | @Component if Spring-managed |
| SampleData | Only if dependency injection is required |

Comparators, model classes, constants and exceptions
do not need to be Spring beans by default.

## 6. Dependency Injection Plan

| Consumer | Dependencies |
|---|---|
| ConsoleMenu | ComplaintService |
| ComplaintService | ComplaintRepository |
| ComplaintService | CitizenRepository |
| ComplaintService | FieldWorkerRepository |
| ComplaintService | ComplaintFeedbackRepository |
| ComplaintService | WorkerAvailabilityService |
| ComplaintService | ComplaintRoutingStrategy implementations |
| CsvDataLoader | Required repository beans, if applicable |

Dependencies will be injected using constructor injection.

## 7. Strategy Injection

The ComplaintService can receive multiple implementations
of ComplaintRoutingStrategy through constructor injection
using List<ComplaintRoutingStrategy>.

The appropriate strategy will be selected based on
the complaint routing requirements.

## 8. Dependency Injection Approach

1. Use @Service for business logic classes.
2. Use @Repository for repository implementations.
3. Use @Component for strategy implementations.
4. Prefer constructor injection over field injection.
5. Avoid unnecessary Spring beans.
6. Resolve multiple strategy implementations explicitly.

## 9. Expected Outcome

The PGCRP application will have a clearly defined
Spring bean architecture with loosely coupled components,
better testability and maintainable dependency management.
