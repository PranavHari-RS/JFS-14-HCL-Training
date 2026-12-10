
package com.pgcrp.studentperformancemanagement;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StudentPerformanceManagementApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                StudentPerformanceManagementApplication.class,
                args
        );
    }

    @Bean
    public CommandLineRunner run(
            StudentPerformanceService service) {

        return args -> {

            System.out.println("\n======================================");
            System.out.println(" STUDENT PERFORMANCE ANALYTICS SYSTEM");
            System.out.println("======================================");

            // 1. Display all students
            service.displayAllStudents();

            // 2. Students scoring above 75%
            service.displayHighPerformers();

            // 3. Calculate average marks
            service.calculateAverageMarks();

            // 4. Identify topper
            service.displayTopper();

            service.displayTopThreeStudents();

            // 5. Group students by department
            service.groupByDepartment();

            // 6. Sort students by total marks
            service.sortStudentsByMarks();

            // 7. Search student
            service.searchStudent(101);

            // 8. Search unavailable student
            service.searchStudent(999);

            // 9. Generate asynchronous report
            System.out.println(
                    "\n===== ASYNCHRONOUS REPORT GENERATION ====="
            );

            String report = service.generateReportAsync().join();

            System.out.println(report);

            System.out.println("\n===== APPLICATION COMPLETED =====");
        };
    }
}
