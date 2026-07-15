package com.student.StudentManagement.dto.Request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequest2 {

    @NotBlank
    private String name;

    @NotBlank
    private String course;

    @Positive
    private Integer age;

    private String email;

}