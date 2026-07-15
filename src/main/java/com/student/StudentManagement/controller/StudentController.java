package com.student.StudentManagement.controller;



import com.student.StudentManagement.dto.Response.ApiResponse;
import com.student.StudentManagement.service.StudentService;
import com.student.StudentManagement.dto.Request.StudentRequest;
import com.student.StudentManagement.dto.Response.StudentResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
    private final MessageSource messageSource;
    private final StudentService service;

    @PostMapping("/createStudent")
    public ApiResponse saveStudent(
            @RequestBody @Valid StudentRequest request,
            Locale locale){

        StudentResponse response = service.save(request);

        String message =
                messageSource.getMessage(
                        "student.saved",
                        null,
                        locale
                );

        return ApiResponse.builder()
                .message(message)
                .data(response)
                .build();
    }

    @GetMapping(
            value = "/getAll",
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public List<StudentResponse> getAll() {
        return service.getAll();
    }
    @GetMapping(
            value = "/{id}",
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public StudentResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }


}
