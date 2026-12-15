
package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

public record ComplaintRequest(
        String citizenId,
        String category,
        String description,
        String location,
        String priority
) {
}
