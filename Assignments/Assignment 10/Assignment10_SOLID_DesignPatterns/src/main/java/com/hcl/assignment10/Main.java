package com.hcl.assignment10;

import com.hcl.assignment10.model.Student;
import com.hcl.assignment10.notification.NotificationFactory;
import com.hcl.assignment10.notification.NotificationStrategy;
import com.hcl.assignment10.repository.InMemoryStudentRepository;
import com.hcl.assignment10.repository.StudentRepository;
import com.hcl.assignment10.service.StudentRegistrationService;
import com.hcl.assignment10.validation.StudentValidator;

/** Application entry point demonstrating the refactored design. */
public class Main {
    public static void main(String[] args) {
        // Factory selects the interchangeable strategy.
        NotificationStrategy notification = NotificationFactory.create("EMAIL");

        // Constructor injection: the service receives its dependencies.
        StudentRepository repository = new InMemoryStudentRepository();
        StudentRegistrationService service = new StudentRegistrationService(
                repository, new StudentValidator(), notification);

        Student student = Student.builder()
                .studentId("STU101")
                .name("Pranav")
                .email("pranav@example.com")
                .course("Java Full Stack Development")
                .build();

        service.register(student);

        System.out.println("\nRegistered students:");
        service.getAllStudents().forEach(System.out::println);

        // Switch to SMS or PUSH to demonstrate another strategy:
        // NotificationStrategy sms = NotificationFactory.create("SMS");
        // NotificationStrategy push = NotificationFactory.create("PUSH");
    }
}
