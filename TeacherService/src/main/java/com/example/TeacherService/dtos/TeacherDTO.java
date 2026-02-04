package com.example.TeacherService.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeacherDTO {

    private Long id;

    @NotBlank(message = "Name is required")
    private String name;


    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    private String email;


    @NotBlank(message = "Subject is required")
    private String subject;


    @Positive(message = "Experience must be positive")
    private Integer experience;

    private boolean active;

    private List<Long> studentIds;
}