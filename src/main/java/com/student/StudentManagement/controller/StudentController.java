package com.student.StudentManagement.controller;

import com.student.StudentManagement.entity.Student;
import com.student.StudentManagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;


    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Student saveStudent(@RequestBody Student student) {
        return studentService.save(student);
    }


    @GetMapping(
            value = "/{id}",
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public Student getStudent(@PathVariable Long id) {
        return studentService.getStudent(id);
    }

    // Get All Students
    @GetMapping(
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
    @GetMapping(
            value = "/csv",
            produces = "text/csv"
    )
    public String getStudentsCsv() {
        return studentService.getStudentsAsCsv();
    }
}