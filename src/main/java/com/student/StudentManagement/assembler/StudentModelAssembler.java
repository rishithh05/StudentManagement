package com.student.StudentManagement.assembler;



import com.student.StudentManagement.controller.StudentController;
import com.student.StudentManagement.controller.StudentHateoasController;
import com.student.StudentManagement.dto.Response.StudentResponse;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class StudentModelAssembler
        implements RepresentationModelAssembler<StudentResponse, EntityModel<StudentResponse>> {

    @Override
    public EntityModel<StudentResponse> toModel(StudentResponse student) {

        return EntityModel.of(student,

                linkTo(methodOn(StudentHateoasController.class)
                        .getStudent(student.getId()))
                        .withSelfRel(),

                linkTo(methodOn(StudentController.class)
                        .getAll())
                        .withRel("allStudents"),

                linkTo(methodOn(StudentController.class)
                        .getById(student.getId()))
                        .withRel("viewStudent")

        );

    }

}
