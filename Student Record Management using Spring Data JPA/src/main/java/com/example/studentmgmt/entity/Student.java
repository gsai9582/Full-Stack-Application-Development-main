package com.example.studentmgmt.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is mandatory")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Column(nullable = false)
    private String name;

    @Min(value = 5, message = "Age should not be less than 5")
    @Max(value = 100, message = "Age should not be greater than 100")
    private Integer age;

    @NotBlank(message = "Department is mandatory")
    private String department;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is mandatory")
    @Column(unique = true, nullable = false)
    private String email;

    @DecimalMin(value = 0.0, message = "GPA cannot be less than 0.0")
    @DecimalMax(value = 4.0, message = "GPA cannot be more than 4.0")
    private Double gpa;
}
