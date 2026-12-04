
package com.pgcrp.studentresultanalysissystem;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Student> students = List.of(
                new Student(101, "Pranav", 80),
                new Student(102, "Arun", 70),
                new Student(103, "Rahul", 90)
        );

        ResultAnalyzer analyzer = new ResultAnalyzer();

        analyzer.displayResults(students);
    }
}
