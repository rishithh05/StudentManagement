package com.student.StudentManagement.controller;



import com.student.StudentManagement.assembler.StudentModelAssembler;

import com.student.StudentManagement.dto.Response.StudentResponse;
import com.student.StudentManagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hateoas/students")
@RequiredArgsConstructor
public class StudentHateoasController {

    private final StudentService service;
    private final StudentModelAssembler assembler;

    @GetMapping("/{id}")
    public EntityModel<StudentResponse> getStudent(@PathVariable Long id) {

        StudentResponse response = service.getStudentResponse(id);

        return assembler.toModel(response);
    }
}