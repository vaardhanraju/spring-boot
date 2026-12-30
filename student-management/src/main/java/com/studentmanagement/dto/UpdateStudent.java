package com.studentmanagement.dto;

import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateStudent {

    @Size(min = 3, max = 20, message = "First name must be between 3 and 25 characters")
    private String firstName;
    @Size(max = 10, message = "First name must be between 3 and 25 characters")
    private String lastName;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @Size(min = 10, max = 10, message = "Phone number must be 10 characters")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Invalid phone number format"
    )
    private String phoneNumber;
}
