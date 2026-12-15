package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

public record ComplaintUpdateRequest(
        String description,
        String location,
        String priority
) {
}
