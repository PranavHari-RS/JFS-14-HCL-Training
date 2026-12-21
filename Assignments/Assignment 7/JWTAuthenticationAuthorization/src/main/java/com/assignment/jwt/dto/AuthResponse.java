
package com.assignment.jwt.dto;

public record AuthResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {}
