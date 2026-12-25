package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

public record FieldWorkerResponse(
        String workerId,
        String name,
        String email,
        String department,
        String phoneNumber,
        boolean available,
        int activeComplaintCount
) {
}
