package com.student.StudentManagement.controller;

import com.student.StudentManagement.dto.Response.StudentResponseV1;
import com.student.StudentManagement.dto.Response.StudentResponseV2;
import com.student.StudentManagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentVersioningController {

    private final StudentService service;

    @GetMapping(value="/{id}", params="version=1")
    public StudentResponseV1 getStudentV1(
            @PathVariable Long id){

        return service.getStudentV1(id);
    }

    @GetMapping(value="/{id}", params="version=2")
    public StudentResponseV2 getStudentV2(
            @PathVariable Long id){

        return service.getStudentV2(id);
    }

    //Header Versioning

    @GetMapping(value="/header/{id}",headers="X-API-VERSION=1")
    public StudentResponseV1 getHeaderV1(
            @PathVariable Long id){

        return service.getStudentV1(id);
    }

    @GetMapping(value="/header/{id}",headers="X-API-VERSION=2")
    public StudentResponseV2 getHeaderV2(
            @PathVariable Long id){

        return service.getStudentV2(id);
    }

    @GetMapping(
            value="/produces/{id}",
            produces="application/vnd.student.v1+json")
    public StudentResponseV1 getProducesV1(
            @PathVariable Long id){

        return service.getStudentV1(id);
    }

    @GetMapping(
            value="/produces/{id}",
            produces="application/vnd.student.v2+json")
    public StudentResponseV2 getProducesV2(
            @PathVariable Long id){

        return service.getStudentV2(id);
    }
}
