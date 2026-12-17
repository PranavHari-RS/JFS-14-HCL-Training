package com.hcl.studentmanagement.controller;

import com.hcl.studentmanagement.dto.StudentPatchDto;
import com.hcl.studentmanagement.dto.StudentRequestDto;
import com.hcl.studentmanagement.dto.StudentResponseDto;
import com.hcl.studentmanagement.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@Tag(name = "Student Management", description = "Operations for managing student records")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    @Operation(summary = "Create a student", description = "Adds a new student after validating the request.")
    public ResponseEntity<StudentResponseDto> createStudent(
            @Valid @RequestBody StudentRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.createStudent(request));
    }

    @GetMapping
    @Operation(summary = "Get all students")
    public ResponseEntity<List<StudentResponseDto>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a student by ID")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Replace a student's complete record")
    public ResponseEntity<StudentResponseDto> replaceStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDto request) {
        return ResponseEntity.ok(studentService.replaceStudent(id, request));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Partially update a student's record")
    public ResponseEntity<StudentResponseDto> updateStudentPartially(
            @PathVariable Long id,
            @Valid @RequestBody StudentPatchDto request) {
        return ResponseEntity.ok(studentService.updateStudentPartially(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a student")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
