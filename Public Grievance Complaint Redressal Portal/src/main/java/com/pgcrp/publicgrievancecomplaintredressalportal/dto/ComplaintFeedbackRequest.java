package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

public record ComplaintFeedbackRequest(
        int rating,
        String comments
) {
}