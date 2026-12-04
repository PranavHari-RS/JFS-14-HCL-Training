package com.pgcrp.studentresultanalysissystem;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ResultAnalyzerTest {

    private final ResultAnalyzer analyzer =
            new ResultAnalyzer();

    @Test
    void testCalculateAverage() {

        List<Student> students = List.of(
                new Student(101, "Pranav", 80),
                new Student(102, "Arun", 70),
                new Student(103, "Rahul", 90)
        );

        double average = analyzer.calculateAverage(students);

        assertEquals(80.0, average, 0.01);
    }

    @Test
    void testCalculateGrade() {

        String grade = analyzer.calculateGrade(80);

        assertEquals("B", grade);
    }

    @Test
    void testEmptyStudentList() {

        List<Student> students = List.of();

        assertThrows(
                IllegalArgumentException.class,
                () -> analyzer.calculateAverage(students)
        );
    }
}

