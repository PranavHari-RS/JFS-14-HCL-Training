package com.hcl.studentmanagement.service;

import com.hcl.studentmanagement.dto.StudentPatchDto;
import com.hcl.studentmanagement.dto.StudentRequestDto;
import com.hcl.studentmanagement.dto.StudentResponseDto;
import com.hcl.studentmanagement.entity.Student;
import com.hcl.studentmanagement.exception.StudentNotFoundException;
import com.hcl.studentmanagement.repository.StudentRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentResponseDto createStudent(StudentRequestDto request) {
        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new DataIntegrityViolationException("A student with this email already exists");
        }

        Student student = new Student(
                request.getName(), request.getEmail(), request.getAge(), request.getCourse());

        return toResponse(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public List<StudentResponseDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentResponseDto getStudentById(Long id) {
        return toResponse(findStudent(id));
    }

    public StudentResponseDto replaceStudent(Long id, StudentRequestDto request) {
        Student student = findStudent(id);

        if (studentRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
            throw new DataIntegrityViolationException("A student with this email already exists");
        }

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setAge(request.getAge());
        student.setCourse(request.getCourse());

        return toResponse(studentRepository.save(student));
    }

    public StudentResponseDto updateStudentPartially(Long id, StudentPatchDto request) {
        Student student = findStudent(id);

        if (request.getName() != null) {
            student.setName(request.getName());
        }

        if (request.getEmail() != null) {
            if (studentRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
                throw new DataIntegrityViolationException("A student with this email already exists");
            }
            student.setEmail(request.getEmail());
        }

        if (request.getAge() != null) {
            student.setAge(request.getAge());
        }

        if (request.getCourse() != null) {
            student.setCourse(request.getCourse());
        }

        return toResponse(studentRepository.save(student));
    }

    public void deleteStudent(Long id) {
        Student student = findStudent(id);
        studentRepository.delete(student);
    }

    private Student findStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    private StudentResponseDto toResponse(Student student) {
        return new StudentResponseDto(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.getCourse()
        );
    }
}
