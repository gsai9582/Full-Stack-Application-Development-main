package com.example.studentmgmt.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentDTO {
    private Long id;

    @NotBlank(message = "Name is mandatory")
    @Size(min = 2, max = 100)
    private String name;

    @Min(5) @Max(100)
    private Integer age;

    @NotBlank(message = "Department is mandatory")
    private String department;

    @Email @NotBlank
    private String email;

    @DecimalMin("0.0") @DecimalMax("4.0")
    private Double gpa;
}
