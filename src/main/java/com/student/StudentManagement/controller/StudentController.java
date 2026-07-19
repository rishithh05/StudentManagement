package com.student.StudentManagement.controller;


import com.student.StudentManagement.entity.Student;
import com.student.StudentManagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    // Create Student
    @PostMapping("/createStudent")
    public EntityModel<Student> createStudent(@RequestBody Student student) {

        Student savedStudent = studentService.createStudent(student);

        return EntityModel.of(
                savedStudent,
                linkTo(methodOn(StudentController.class)
                        .getStudent(savedStudent.getId()))
                        .withSelfRel(),

                linkTo(methodOn(StudentController.class)
                        .getAllStudents())
                        .withRel("all-students")
        );
    }

    // Get Student By Id
    @GetMapping("/{id}")
    public EntityModel<Student> getStudent(@PathVariable Long id) {

        Student student = studentService.getStudent(id);

        return EntityModel.of(
                student,
                linkTo(methodOn(StudentController.class)
                        .getStudent(id))
                        .withSelfRel(),

                linkTo(methodOn(StudentController.class)
                        .getAllStudents())
                        .withRel("all-students")
        );
    }

    // Get All Students
    @GetMapping("/getAllStudents")
    public CollectionModel<Student> getAllStudents() {

        List<Student> students = studentService.getAllStudents();

        return CollectionModel.of(
                students,
                linkTo(methodOn(StudentController.class)
                        .getAllStudents())
                        .withSelfRel()
        );
    }
}