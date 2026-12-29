package com.hcl.assignment10.badexample;

import com.hcl.assignment10.model.Student;
import java.util.ArrayList;
import java.util.List;

/**
 * Intentionally poor example for Q1. One class validates data, stores it,
 * and sends notifications. Do not use this class in the application flow.
 */
public class LegacyStudentRegistrationManager {
    private final List<Student> database = new ArrayList<>();

    public void register(Student student) {
        if (student == null || student.getName() == null || student.getName().isBlank()
                || student.getEmail() == null || !student.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid student details.");
        }
        database.add(student);
        System.out.println("Sending registration email to " + student.getEmail());
    }
}
