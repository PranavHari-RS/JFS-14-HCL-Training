package com.hcl.loggingmonitoring.dto;

public record TaskResponse(

        Long id,
        String title,
        String description,
        String status

) {
}