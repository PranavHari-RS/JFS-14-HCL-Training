
package com.pgcrp.studentrecordmanagementsystem;

import com.pgcrp.studentrecordmanagementsystem.model.Student;
import com.pgcrp.studentrecordmanagementsystem.service.StudentService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class StudentRecordManagementSystemApplication
        implements CommandLineRunner {

    private final StudentService studentService;

    public StudentRecordManagementSystemApplication(
            StudentService studentService) {
        this.studentService = studentService;
    }

    public static void main(String[] args) {
        SpringApplication.run(
                StudentRecordManagementSystemApplication.class, args);
    }

    @Override
    public void run(String... args) {

        Scanner scanner = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== STUDENT RECORD MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Enter a valid number.");
                scanner.next();
                System.out.print("Enter your choice: ");
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> addStudent(scanner);

                case 2 -> viewStudents();

                case 3 -> searchStudent(scanner);

                case 4 -> searchStudentByName(scanner);

                case 5 -> System.out.println("Application closed.");

                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }

    private void addStudent(Scanner scanner) {

        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();
        scanner.nextLine();

        Student student = new Student(id, name, department, marks);

        if (studentService.addStudent(student)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Student ID already exists!");
        }
    }

    private void viewStudents() {

        if (studentService.getAllStudents().isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        for (Student student : studentService.getAllStudents()) {
            student.displayStudent();
        }
    }

    private void searchStudent(Scanner scanner) {

        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student student = studentService.searchStudentById(id);

        if (student != null) {
            System.out.println("Student found!");
            student.displayStudent();
        } else {
            System.out.println("Student not found!");
        }
    }

    private void searchStudentByName(Scanner scanner) {

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        boolean found = false;

        for (Student student : studentService.getAllStudents()) {

            if (student.getName().equalsIgnoreCase(name)) {

                System.out.println("Student Found!");
                student.displayStudent();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }
}
