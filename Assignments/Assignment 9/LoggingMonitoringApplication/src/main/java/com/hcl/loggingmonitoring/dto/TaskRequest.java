package com.hcl.loggingmonitoring.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequest(

        @NotBlank(message = "Task title is required")
        @Size(max = 100, message = "Title cannot exceed 100 characters")
        String title,

        @NotBlank(message = "Task description is required")
        @Size(max = 300, message = "Description cannot exceed 300 characters")
        String description

) {
}