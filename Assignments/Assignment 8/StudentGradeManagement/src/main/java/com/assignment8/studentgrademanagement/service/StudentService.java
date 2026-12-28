
package com.assignment8.studentgrademanagement.service;

import com.assignment8.studentgrademanagement.entity.Student;
import com.assignment8.studentgrademanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    private final GradeCalculator gradeCalculator;

    public StudentService(
            StudentRepository studentRepository,
            GradeCalculator gradeCalculator) {

        this.studentRepository = studentRepository;
        this.gradeCalculator = gradeCalculator;
    }

    public Student addStudent(Student student) {

        String grade = gradeCalculator.calculateGrade(
                student.getMarks());

        student.setGrade(grade);

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Student not found with ID: " + id));
    }
}