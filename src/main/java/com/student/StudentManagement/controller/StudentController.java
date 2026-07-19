package com.student.StudentManagement.controller;

import com.student.StudentManagement.dto.Request.StudentRequest;
import com.student.StudentManagement.dto.Response.StudentResponse;
import com.student.StudentManagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final MessageSource messageSource;

    @PostMapping
    public ResponseEntity<StudentResponse> save(
            @RequestBody StudentRequest request,
            Locale locale) {

        StudentResponse response = studentService.save(request);

        String message = messageSource.getMessage(
                "student.created",
                null,
                locale
        );

        response.setMessage(message);

        return ResponseEntity.ok(response);
    }
}