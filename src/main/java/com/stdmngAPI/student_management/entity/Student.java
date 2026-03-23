package com.stdmngAPI.student_management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;     // Student ID is assigned here

    @NotBlank(message = "Name is required")
    private String name;    //Student name

    @Email(message = "Invalid Email format")
    @NotBlank(message = "Email is required")
    @Column(unique = true)
    private String email;       //Student email id

    @NotNull(message = "Marks cannot be null")
    @Min(value = 0, message = "Marks cannot be less than zero")
    @Max(value = 100, message = "Marks cannot be greater than 100")
    private int marks;      //Student marks (0 - 100)
}
