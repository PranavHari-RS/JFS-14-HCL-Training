# Assignment 10 – Design Analysis

## Question 1 – Single Responsibility Principle

### Original violation
`LegacyStudentRegistrationManager` has three separate reasons to change:
1. Validation rules may change.
2. Database/storage technology may change.
3. Email delivery requirements may change.

This violates the Single Responsibility Principle because one class owns multiple responsibilities.

### Refactoring
- `StudentValidator` validates student details.
- `StudentRepository` defines storage operations, while `InMemoryStudentRepository` stores student records.
- `NotificationStrategy` implementations handle notification delivery.
- `StudentRegistrationService` coordinates the registration use case.

Each class now has a focused responsibility.

## Question 2 – Strategy Pattern

`NotificationStrategy` defines a common `send()` operation. `EmailNotificationStrategy` and `SmsNotificationStrategy` implement different algorithms behind the same interface. The application can select a strategy without changing the registration service.

To try SMS, change `NotificationFactory.create("EMAIL")` to `NotificationFactory.create("SMS")` in `Main.java`.

## Question 3 – Constructor Dependency Injection

`StudentRegistrationService` receives a `StudentRepository`, `StudentValidator` and `NotificationStrategy` through its constructor. It depends on the repository and notification abstractions rather than a concrete storage or notification implementation.

This improves loose coupling, testability and replaceability. The test supplies a recording notification strategy without sending a real notification.

## Question 4 – Appropriate pattern use cases

| Pattern | Example in this project | Appropriate use case |
|---|---|---|
| Factory | `NotificationFactory` | Select and create a notification implementation based on a channel |
| Adapter | `PushNotificationAdapter` | Integrate a third-party service whose method names/API differ from the application's interface |
| Repository | `StudentRepository` | Keep persistence operations separate from business logic and allow storage implementations to be replaced |
| Builder | `Student.Builder` | Construct an object with several fields in a readable, controlled sequence |

## Question 5 – Why not introduce patterns unnecessarily?

A design pattern is a tool, not a goal. Adding a pattern without a real design problem can create extra interfaces, classes, indirection and files. Developers then have more code to understand, test and maintain.

For example, if an application has only one simple notification method and no realistic possibility of switching channels, creating many strategy and factory classes may be unnecessary. Start with the simplest design that meets the requirements. Introduce a pattern when it solves a genuine problem such as changing algorithms, isolating external APIs, or separating persistence from business logic.

## Conclusion

This project demonstrates how SOLID principles and design patterns can make software easier to extend, test and maintain when they are applied to real design needs.
