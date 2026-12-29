package com.hcl.assignment10.validation;

import com.hcl.assignment10.model.Student;

/** Owns student input validation only (Single Responsibility Principle). */
public class StudentValidator {
    public void validate(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        requireText(student.getStudentId(), "Student ID");
        requireText(student.getName(), "Student name");
        requireText(student.getCourse(), "Course");
        if (student.getEmail() == null
                || !student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }
    }

    private void requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required.");
        }
    }
}
