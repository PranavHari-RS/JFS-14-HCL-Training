package com.pgcrp.studentresultanalysissystem;

import java.util.List;

public class ResultAnalyzer {

    public double calculateAverage(List<Student> students) {

        if (students == null || students.isEmpty()) {
            throw new IllegalArgumentException(
                    "Student list cannot be empty."
            );
        }

        double total = 0;

        for (Student student : students) {
            total += student.getMarks();
        }

        // Corrected logical calculation
        return total / students.size();
    }

    public String calculateGrade(double average) {

        if (average >= 90) {
            return "A";
        } else if (average >= 75) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 40) {
            return "D";
        } else {
            return "F";
        }
    }

    public void displayResults(List<Student> students) {

        System.out.println("===== STUDENT RESULTS =====");

        for (Student student : students) {
            System.out.println(
                    "ID: " + student.getId()
                            + " | Name: " + student.getName()
                            + " | Marks: " + student.getMarks()
            );
        }

        double average = calculateAverage(students);
        String grade = calculateGrade(average);

        System.out.println("---------------------------");
        System.out.printf("Average Marks: %.2f%n", average);
        System.out.println("Overall Grade: " + grade);
        System.out.println("===========================");
    }
}

