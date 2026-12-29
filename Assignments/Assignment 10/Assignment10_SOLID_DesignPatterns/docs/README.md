Assignment 10 – SOLID and Design Patterns
Project
Student Registration and Notification Management System

Objective:
Demonstrate the Single Responsibility Principle, Strategy pattern, constructor dependency injection, Factory, Adapter, Repository and Builder patterns using Java 21.

Technologies:
Java 21
Maven
JUnit 5
Run the project
From the project root:

.\mvnw.cmd clean test
If the Maven Wrapper is not present, use:

mvn clean test

Run the main class from IntelliJ IDEA, or use Maven's exec plugin after configuring it. The simplest option is to open Main.java and click the green Run icon.

Expected console output
[EMAIL] To: pranav@example.com | Message: Your registration for Java Full Stack Development is confirmed.

Registered students:
Student{studentId='STU101', name='Pranav', email='pranav@example.com', course='Java Full Stack Development'}

Project structure:
Assignment10_SOLID_DesignPatterns/
├── pom.xml
├── README.md
├── DESIGN_ANALYSIS.md
└── src/
├── main/java/com/hcl/assignment10/
│   ├── Main.java
│   ├── badexample/
│   │   └── LegacyStudentRegistrationManager.java
│   ├── model/
│   │   └── Student.java
│   ├── notification/
│   │   ├── NotificationStrategy.java
│   │   ├── EmailNotificationStrategy.java
│   │   ├── SmsNotificationStrategy.java
│   │   ├── LegacyPushClient.java
│   │   ├── PushNotificationAdapter.java
│   │   └── NotificationFactory.java
│   ├── repository/
│   │   ├── StudentRepository.java
│   │   └── InMemoryStudentRepository.java
│   ├── service/
│   │   └── StudentRegistrationService.java
│   └── validation/
│       └── StudentValidator.java
└── test/java/com/hcl/assignment10/
└── StudentRegistrationServiceTest.java

Pattern demonstrations:
SRP: StudentValidator, StudentRepository implementation and notification strategies have separate responsibilities. LegacyStudentRegistrationManager is the intentionally flawed example.
Strategy: EmailNotificationStrategy and SmsNotificationStrategy implement NotificationStrategy; PushNotificationAdapter also conforms to the same interface.
Dependency Injection: StudentRegistrationService receives StudentRepository, StudentValidator and NotificationStrategy through its constructor.
Factory: NotificationFactory creates the requested notification implementation.
Adapter: PushNotificationAdapter wraps LegacyPushClient and adapts its API to NotificationStrategy.
Repository: StudentRepository abstracts student storage; InMemoryStudentRepository is its concrete implementation.
Builder: Student.builder() provides readable construction of a Student object.

Testing:
Three JUnit tests cover successful registration, invalid email rejection and duplicate student ID rejection.