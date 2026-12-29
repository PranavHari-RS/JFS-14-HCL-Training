package com.hcl.assignment10.repository;

import com.hcl.assignment10.model.Student;
import java.util.List;
import java.util.Optional;

/** Persistence abstraction; callers do not depend on storage details. */
public interface StudentRepository {
    void save(Student student);
    Optional<Student> findById(String studentId);
    List<Student> findAll();
}
