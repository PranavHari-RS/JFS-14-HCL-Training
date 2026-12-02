
package com.pgcrp.publicgrievancecomplaintredressalportal.model;

public record ComplaintResponse(
        String complaintId,
        String category,
        String location,
        ComplaintStatus status,
        String assignedWorkerId
) {
}
