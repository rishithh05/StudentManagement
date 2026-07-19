package com.student.StudentManagement.service;

import com.student.StudentManagement.entity.Student;
import com.student.StudentManagement.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public Student save(Student student) {
        return studentRepository.save(student);
    }

    public Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public String getStudentsAsCsv() {

        List<Student> students = studentRepository.findAll();

        StringBuilder csv = new StringBuilder();

        csv.append("Id,Name,Email\n");

        for (Student student : students) {
            csv.append(student.getId()).append(",")
                    .append(student.getName()).append(",")
                    .append(student.getEmail()).append("\n");
        }

        return csv.toString();
    }
}