package org.example.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddStudentDtoRequest {
    @NotBlank(message = "Name is required!")
    @Size(min=3, max=30, message = "Name should be within 3 to 30 characters!")
    private String name;

    @Email
    @NotBlank(message = "Email cannot be blank!")
    private String email;
}