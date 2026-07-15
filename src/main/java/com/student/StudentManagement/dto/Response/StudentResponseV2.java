package com.student.StudentManagement.dto.Response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponseV2 {

    private Long id;

    private String name;

    private String course;

    private Integer age;

    private String email;

}
