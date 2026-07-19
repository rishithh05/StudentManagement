package com.student.StudentManagement.dto.Response;


import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JacksonXmlRootElement(localName = "student")
public class StudentResponse {

    private Long id;

    private String name;

    private String course;

    private Integer age;
    private String message;
}
