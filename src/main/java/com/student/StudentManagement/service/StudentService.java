package com.student.StudentManagement.service;

import com.student.StudentManagement.dto.Request.StudentRequest;
import com.student.StudentManagement.dto.Response.StudentResponse;
import com.student.StudentManagement.entity.Student;
import com.student.StudentManagement.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repository;

    public StudentResponse save(StudentRequest request){

        Student student = Student.builder()
                .name(request.getName())
                .course(request.getCourse())
                .age(request.getAge())
                .build();

        repository.save(student);

        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .course(student.getCourse())
                .age(student.getAge())
                .build();
    }

    public List<StudentResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(student -> StudentResponse.builder()
                        .id(student.getId())
                        .name(student.getName())
                        .course(student.getCourse())
                        .age(student.getAge())
                        .build())
                .toList();
    }

    public StudentResponse getById(Long id) {

        Student student = repository.findById(id)
                .orElseThrow();

        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .course(student.getCourse())
                .age(student.getAge())
                .build();
    }
}