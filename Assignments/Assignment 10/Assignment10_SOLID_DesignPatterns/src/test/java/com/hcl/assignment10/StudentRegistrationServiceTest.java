package com.hcl.assignment10;

import com.hcl.assignment10.model.Student;
import com.hcl.assignment10.notification.NotificationStrategy;
import com.hcl.assignment10.repository.InMemoryStudentRepository;
import com.hcl.assignment10.service.StudentRegistrationService;
import com.hcl.assignment10.validation.StudentValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentRegistrationServiceTest {
    private InMemoryStudentRepository repository;
    private RecordingNotificationStrategy notification;
    private StudentRegistrationService service;

    @BeforeEach
    void setUp() {
        repository = new InMemoryStudentRepository();
        notification = new RecordingNotificationStrategy();
        service = new StudentRegistrationService(repository,
                new StudentValidator(), notification);
    }

    @Test
    void shouldRegisterValidStudentAndSendNotification() {
        Student student = validStudent();
        service.register(student);

        assertTrue(repository.findById("STU101").isPresent());
        assertEquals(1, notification.sentCount);
        assertEquals("pranav@example.com", notification.lastRecipient);
    }

    @Test
    void shouldRejectInvalidEmail() {
        Student student = Student.builder()
                .studentId("STU102").name("Arun")
                .email("invalid-email").course("Java").build();

        assertThrows(IllegalArgumentException.class, () -> service.register(student));
        assertTrue(repository.findAll().isEmpty());
        assertEquals(0, notification.sentCount);
    }

    @Test
    void shouldRejectDuplicateStudentId() {
        service.register(validStudent());
        assertThrows(IllegalArgumentException.class,
                () -> service.register(validStudent()));
        assertEquals(1, repository.findAll().size());
    }

    private Student validStudent() {
        return Student.builder().studentId("STU101").name("Pranav")
                .email("pranav@example.com").course("Java").build();
    }

    private static class RecordingNotificationStrategy implements NotificationStrategy {
        private int sentCount;
        private String lastRecipient;

        @Override
        public void send(String recipient, String message) {
            sentCount++;
            lastRecipient = recipient;
        }

        @Override
        public String getChannelName() {
            return "TEST";
        }
    }
}
