# Day 25 – Notification Lab

## Objective
Demonstrate Spring Core concepts using a Notification Lab application.

## Technologies
- Java 21
- Spring Boot
- Maven
- IntelliJ IDEA

## Concepts Implemented
1. NotificationSender interface.
2. Email and SMS notification implementations.
3. Constructor-based Dependency Injection.
4. @Qualifier and @Primary annotations.
5. Bean lifecycle using @PostConstruct and @PreDestroy.
6. Singleton and Prototype bean scopes.
7. Object identity comparison using System.identityHashCode().

## Execution
Run the application using:

```powershell
.\mvnw.cmd spring-boot:run
```

## Verification
- Email notification executed successfully.
- SMS notification executed successfully.
- Singleton returned the same object instance.
- Prototype returned different object instances.
- Bean creation and destruction lifecycle messages were displayed.
  - Maven build completed successfully.