package com.hcl.assignment10.service;

import com.hcl.assignment10.model.Student;
import com.hcl.assignment10.notification.NotificationStrategy;
import com.hcl.assignment10.repository.StudentRepository;
import com.hcl.assignment10.validation.StudentValidator;
import java.util.List;

/**
 * Coordinates registration. Dependencies are abstractions/injected through
 * the constructor rather than created inside this service.
 */
public class StudentRegistrationService {
    private final StudentRepository studentRepository;
    private final StudentValidator studentValidator;
    private final NotificationStrategy notificationStrategy;

    public StudentRegistrationService(StudentRepository studentRepository,
                                      StudentValidator studentValidator,
                                      NotificationStrategy notificationStrategy) {
        this.studentRepository = studentRepository;
        this.studentValidator = studentValidator;
        this.notificationStrategy = notificationStrategy;
    }

    public void register(Student student) {
        studentValidator.validate(student);
        if (studentRepository.findById(student.getStudentId()).isPresent()) {
            throw new IllegalArgumentException("Student ID already exists: "
                    + student.getStudentId());
        }
        studentRepository.save(student);
        notificationStrategy.send(student.getEmail(),
                "Your registration for " + student.getCourse() + " is confirmed.");
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
