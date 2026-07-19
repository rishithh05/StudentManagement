package com.student.StudentManagement.controller;


import com.student.StudentManagement.entity.Student;
import com.student.StudentManagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping(
            value = "/1",
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public Student getStudent() {
        return studentService.getStudent();
    }

    @GetMapping(value="/message",
            produces = MediaType.TEXT_PLAIN_VALUE)
    public String message() {
        return "Student Created Successfully";
    }
    @GetMapping(value="/csv",
            produces = "text/csv")
    public String csv() {

        return """
            Id,Name,Email
            1,Rishi,rishi@gmail.com
            2,Ram,ram@gmail.com
            """;
    }
}
