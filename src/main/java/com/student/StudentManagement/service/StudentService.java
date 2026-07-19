package com.student.StudentManagement.service;
import com.student.StudentManagement.entity.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public Student getStudent() {
        return new Student(
                1L,
                "Rishi",
                "rishi@gmail.com"
        );
    }
}