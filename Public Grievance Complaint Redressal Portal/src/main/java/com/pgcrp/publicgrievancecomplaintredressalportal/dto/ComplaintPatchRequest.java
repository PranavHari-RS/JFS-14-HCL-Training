
package com.pgcrp.publicgrievancecomplaintredressalportal.dto;

public record ComplaintPatchRequest(
        String description,
        String location,
        String priority
) {
}
