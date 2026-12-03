
package com.pgcrp.studentrecordmanagementsystem.service;

import com.pgcrp.studentrecordmanagementsystem.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public boolean addStudent(Student student) {

        for (Student existing : students) {
            if (existing.getId() == student.getId()) {
                return false;
            }
        }

        students.add(student);
        return true;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student searchStudentById(int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }
}
