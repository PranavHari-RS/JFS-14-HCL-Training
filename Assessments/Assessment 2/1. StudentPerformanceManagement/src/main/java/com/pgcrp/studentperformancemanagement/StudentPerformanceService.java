
package com.pgcrp.studentperformancemanagement;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
public class StudentPerformanceService {

    private final List<Student> students = List.of(

            new Student(101, "Pranav", "IT", 6, 85, 90, 88),
            new Student(102, "Arun", "CSE", 6, 70, 75, 80),
            new Student(103, "Bala", "ECE", 6, 60, 65, 70),
            new Student(104, "Charan", "IT", 6, 95, 92, 98),
            new Student(105, "Deepak", "CSE", 6, 88, 85, 90),
            new Student(106, "Elango", "ECE", 6, 72, 78, 75),
            new Student(107, "Gokul", "IT", 6, 68, 70, 65),
            new Student(108, "Hari", "CSE", 6, 92, 94, 96),
            new Student(109, "Karthik", "ECE", 6, 82, 80, 85),
            new Student(110, "Manoj", "IT", 6, 76, 78, 80)

    );

    public void displayAllStudents() {

        System.out.println("\n===== ALL STUDENT RECORDS =====");

        students.forEach(System.out::println);
    }

    public void displayHighPerformers() {

        System.out.println("\n===== STUDENTS ABOVE 75% =====");

        Predicate<Student> highPerformer =
                student -> student.getPercentage() > 75;

        students.stream()
                .filter(highPerformer)
                .forEach(System.out::println);
    }

    public void calculateAverageMarks() {

        double average = students.stream()
                .mapToDouble(Student::getPercentage)
                .average()
                .orElse(0.0);

        System.out.printf(
                "\nOverall Average Percentage: %.2f%%\n",
                average
        );
    }

    public void displayTopper() {

        Optional<Student> topper = students.stream()
                .max(Comparator.comparingInt(Student::getTotalMarks));

        System.out.println("\n===== TOPPER =====");

        topper.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("No student records found.")
        );
    }

    public void groupByDepartment() {

        Map<String, List<Student>> departmentGroups =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment
                        ));

        System.out.println("\n===== DEPARTMENT-WISE STUDENTS =====");

        departmentGroups.forEach((department, studentList) -> {

            System.out.println("\nDepartment: " + department);

            studentList.forEach(System.out::println);
        });
    }

    public void sortStudentsByMarks() {

        System.out.println("\n===== STUDENTS SORTED BY TOTAL MARKS =====");

        List<Student> sortedStudents = students.stream()
                .sorted(
                        Comparator.comparingInt(Student::getTotalMarks)
                                .reversed()
                )
                .toList();

        sortedStudents.forEach(System.out::println);
    }


    public void searchStudent(int studentId) {

        System.out.println("\n===== STUDENT SEARCH =====");

        Optional<Student> student = students.stream()
                .filter(s -> s.getStudentId() == studentId)
                .findFirst();

        student.ifPresentOrElse(
                System.out::println,
                () -> System.out.println(
                        "Student with ID " + studentId + " not found."
                )
        );
    }


    public String generateDepartmentReport() {

        Map<String, List<Student>> departmentGroups =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment
                        ));

        StringBuilder report = new StringBuilder();

        report.append("\n===== DEPARTMENT-WISE PERFORMANCE REPORT =====\n");

        departmentGroups.forEach((department, studentList) -> {

            double average = studentList.stream()
                    .mapToDouble(Student::getPercentage)
                    .average()
                    .orElse(0.0);

            Optional<Student> departmentTopper = studentList.stream()
                    .max(Comparator.comparingInt(Student::getTotalMarks));

            report.append("\nDepartment: ").append(department);
            report.append("\nTotal Students: ").append(studentList.size());

            report.append(String.format(
                    "\nAverage Percentage: %.2f%%", average
            ));

            report.append("\nDepartment Topper: ");

            report.append(
                    departmentTopper
                            .map(Student::getStudentName)
                            .orElse("Not Available")
            );

            report.append("\n------------------------------------\n");
        });

        return report.toString();
    }


    public CompletableFuture<String> generateReportAsync() {

        return CompletableFuture.supplyAsync(
                this::generateDepartmentReport
        );
    }


    public void displayTopThreeStudents() {

        System.out.println("\n===== TOP 3 STUDENTS =====");

        students.stream()
                .sorted(
                        Comparator.comparingInt(Student::getTotalMarks)
                                .reversed()
                )
                .limit(3)
                .forEach(System.out::println);
    }

}



