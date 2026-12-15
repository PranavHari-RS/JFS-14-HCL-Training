package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ComplaintPatchRequest(

        @Size(min = 10, max = 1000,
                message = "Description must be between 10 and 1000 characters")
        String description,

        @Size(max = 200,
                message = "Location cannot exceed 200 characters")
        String location,

        @Pattern(
                regexp = "(?i)LOW|MEDIUM|HIGH",
                message = "Priority must be LOW, MEDIUM or HIGH"
        )
        String priority

) {
}