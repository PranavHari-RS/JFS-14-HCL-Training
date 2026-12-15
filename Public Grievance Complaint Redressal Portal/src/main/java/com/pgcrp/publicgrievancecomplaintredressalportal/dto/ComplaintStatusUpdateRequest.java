package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

public record ComplaintStatusUpdateRequest(
        String status,
        String remarks
) {
}
