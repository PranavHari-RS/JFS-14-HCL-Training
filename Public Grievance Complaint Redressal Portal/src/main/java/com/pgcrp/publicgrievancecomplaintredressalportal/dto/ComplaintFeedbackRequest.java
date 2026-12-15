package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record ComplaintFeedbackRequest(

        @Min(value = 1, message = "Rating must be at least 1")
        @Max(value = 5, message = "Rating cannot exceed 5")
        int rating,

        @Size(max = 500, message = "Comments cannot exceed 500 characters")
        String comments

) {
}