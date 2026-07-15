package com.student.StudentManagement.controller;

import com.student.StudentManagement.dto.Request.StudentRequest2;
import com.student.StudentManagement.dto.Response.StudentResponseV2;
import com.student.StudentManagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/students")
@RequiredArgsConstructor
public class StudentControllerV2 {

    private final StudentService service;

    @PostMapping("/createStudent")
    public StudentResponseV2 save(@RequestBody StudentRequest2 request) {
        return service.saveV2(request);
    }

    @GetMapping("/{id}")
    public StudentResponseV2 getStudent(@PathVariable Long id){
        return service.getStudentV2(id);
    }
}
