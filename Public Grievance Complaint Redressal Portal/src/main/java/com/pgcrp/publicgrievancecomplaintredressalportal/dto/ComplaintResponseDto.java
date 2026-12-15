
package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

import com.pgcrp.publicgrievancecomplaintredressalportal.model.ComplaintStatus;

public record ComplaintResponseDto(
        String complaintId,
        String citizenId,
        String category,
        String description,
        String location,
        ComplaintStatus status,
        String priority,
        String assignedWorkerId,
        boolean escalated,
        int rating
) {
}
