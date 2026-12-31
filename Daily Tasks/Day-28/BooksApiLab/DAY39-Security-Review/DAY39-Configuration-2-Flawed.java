
package com.hcl.booksapilab.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class FlawedJwtService {

    private static final String SECRET =
            "mysecret123";

    // 1. Generate JWT without expiration
    public String generateToken(String username) {

        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .signWith(
                        io.jsonwebtoken.security.Keys
                                .hmacShaKeyFor(
                                        SECRET.getBytes()
                                )
                )
                .compact();
    }

    // 2. Extract username without validating signature
    public String extractUsername(String token) {

        Claims claims = Jwts.parser()
                .build()
                .parseUnsecuredClaims(token)
                .getPayload();

        return claims.getSubject();
    }

    // 3. Validate token using only username
    public boolean validateToken(
            String token,
            String username) {

        try {

            String extractedUsername =
                    extractUsername(token);

            return extractedUsername.equals(username);

        } catch (Exception exception) {

            return true;
        }
    }

    // 4. No revoked-token verification
    public boolean isTokenRevoked(String token) {

        return false;
    }
}
