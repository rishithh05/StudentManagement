package com.student.StudentManagement.controller;

import com.student.StudentManagement.dto.Request.StudentRequest;
import com.student.StudentManagement.dto.Response.StudentResponseV1;
import com.student.StudentManagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentControllerV1 {

    private final StudentService service;

    @PostMapping("/createStudent")
    public StudentResponseV1 save(@RequestBody StudentRequest request) {
        return service.saveV1(request);
    }

    @GetMapping("/{id}")
    public StudentResponseV1 getStudent(@PathVariable Long id){
        return service.getStudentV1(id);
    }

}
