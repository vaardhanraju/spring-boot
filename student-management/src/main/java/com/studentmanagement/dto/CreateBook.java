package com.studentmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateBook {

    @NotBlank(message = "Title cannot be blank")
    @Size(min = 5, max = 50, message = "Title must be between 5 and 50 characters")
    private String title;

    @NotBlank(message = "Author cannot be blank")
    @Size(min = 5, max = 30, message = "Author must be between 5 and 30 characters")
    private String author;

    @NotNull(message = "Year is required")
    @Min(value = 1800, message = "Year must be at least 1900")
    @Max(value = 2026, message = "Year cannot exceed 2026")
    private int publicationYear;
}
