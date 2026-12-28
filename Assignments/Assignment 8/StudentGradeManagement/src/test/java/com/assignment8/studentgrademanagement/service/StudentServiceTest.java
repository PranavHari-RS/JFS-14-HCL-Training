
package com.assignment8.studentgrademanagement.service;

import com.assignment8.studentgrademanagement.entity.Student;
import com.assignment8.studentgrademanagement.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private GradeCalculator gradeCalculator;

    @InjectMocks
    private StudentService studentService;

    @Test
    void testAddStudent() {

        Student student = new Student("Pranav", 85, null);

        when(gradeCalculator.calculateGrade(85))
                .thenReturn("B");

        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> {
                    Student savedStudent = invocation.getArgument(0);
                    savedStudent.setId(1L);
                    return savedStudent;
                });

        Student result = studentService.addStudent(student);

        assertEquals(1L, result.getId());
        assertEquals("Pranav", result.getName());
        assertEquals("B", result.getGrade());

        verify(gradeCalculator).calculateGrade(85);
        verify(studentRepository).save(student);
    }

    @Test
    void testGetStudentById() {

        Student student = new Student("Pranav", 85, "B");
        student.setId(1L);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertEquals("Pranav", result.getName());
        assertEquals("B", result.getGrade());

        verify(studentRepository).findById(1L);
    }

    @Test
    void testStudentNotFound() {

        when(studentRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                IllegalArgumentException.class,
                () -> studentService.getStudentById(99L)
        );

        verify(studentRepository).findById(99L);
    }
}