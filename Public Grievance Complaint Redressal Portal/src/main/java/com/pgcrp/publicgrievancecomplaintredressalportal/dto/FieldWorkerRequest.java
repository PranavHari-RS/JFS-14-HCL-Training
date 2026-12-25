package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record FieldWorkerRequest(

        @NotBlank(message = "Worker ID is required")
        @Size(max = 20, message = "Worker ID cannot exceed 20 characters")
        String workerId,

        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name cannot exceed 100 characters")
        String name,

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Size(max = 100, message = "Email cannot exceed 100 characters")
        String email,

        @NotBlank(message = "Department is required")
        @Size(max = 100, message = "Department cannot exceed 100 characters")
        String department,

        @Size(max = 15, message = "Phone number cannot exceed 15 characters")
        @Pattern(
                regexp = "[+0-9()\\- ]*",
                message = "Phone number contains invalid characters"
        )
        String phoneNumber,

        @NotNull(message = "Availability is required")
        Boolean available
) {
}
