package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ComplaintStatusUpdateRequest(

        @NotBlank(message = "Status is required")
        @Pattern(
                regexp = "(?i)REGISTERED|ROUTED|ASSIGNED|IN_PROGRESS|RESOLVED|REOPENED",
                message = "Invalid complaint status"
        )
        String status,

        @Size(max = 500,
                message = "Remarks cannot exceed 500 characters")
        String remarks

) {
}