package com.studentmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateStudent {

    @NotBlank(message = "First name cannot be blank")
    @Size(min = 3, max = 20, message = "First name must be between 3 and 25 characters")
    private String firstName;
    @Size(max = 10, message = "First name must be between 3 and 25 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Size(min = 8, max = 25, message = "Email must be between 8 and 25 characters")
    @Email
    private String email;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Phone number is required")
    @Size(min = 10, max = 10, message = "Phone number must be 10 characters")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Invalid phone number format"
    )
    private String phoneNumber;
}
