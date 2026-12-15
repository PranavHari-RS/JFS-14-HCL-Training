
package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import com.pgcrp.publicgrievancecomplaintredressalportal.validation.ValidComplaintCategory;

public record ComplaintRequest(

        @NotBlank(message = "Citizen ID is required")
        @Size(max = 20, message = "Citizen ID cannot exceed 20 characters")
        String citizenId,

        @NotBlank(message = "Category is required")
        @Size(max = 50, message = "Category cannot exceed 50 characters")
        @ValidComplaintCategory(
                message = "Category must be WATER, ROADS, ELECTRICITY, SANITATION or DRAINAGE"
        )
        String category,

        @NotBlank(message = "Description is required")
        @Size(min = 10, max = 1000,
                message = "Description must be between 10 and 1000 characters")
        String description,

        @NotBlank(message = "Location is required")
        @Size(max = 200, message = "Location cannot exceed 200 characters")
        String location,

        @NotBlank(message = "Priority is required")
        @Pattern(
                regexp = "(?i)LOW|MEDIUM|HIGH",
                message = "Priority must be LOW, MEDIUM or HIGH"
        )
        String priority

) {
}
