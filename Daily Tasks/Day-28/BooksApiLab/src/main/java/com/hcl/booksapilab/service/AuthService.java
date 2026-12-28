
package com.hcl.booksapilab.service;

import com.hcl.booksapilab.dto.AuthResponse;
import com.hcl.booksapilab.model.RevokedToken;
import com.hcl.booksapilab.repository.RevokedTokenRepository;
import com.hcl.booksapilab.security.JwtService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RevokedTokenRepository revokedTokenRepository;
    private final UserDetailsService userDetailsService;
    private final long accessTokenExpiration;

    public AuthService(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            RevokedTokenRepository revokedTokenRepository,
            UserDetailsService userDetailsService,
            @Value("${app.jwt.access-token-expiration}")
            long accessTokenExpiration) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.revokedTokenRepository = revokedTokenRepository;
        this.userDetailsService = userDetailsService;
        this.accessTokenExpiration = accessTokenExpiration;
    }

    public AuthResponse login(String username, String password) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        username,
                        password
                )
        );

        return createAuthResponse(username);
    }

    @Transactional
    public AuthResponse refresh(String refreshToken) {

        if (!jwtService.isRefreshTokenValid(refreshToken)) {
            throw new IllegalArgumentException("Invalid or expired refresh token");
        }

        String tokenId = jwtService.extractTokenId(refreshToken);

        if (revokedTokenRepository.existsByTokenId(tokenId)) {
            throw new IllegalArgumentException("Refresh token has been revoked");
        }

        String username = jwtService.extractUsername(refreshToken);

        UserDetails userDetails =
                userDetailsService.loadUserByUsername(username);

        if (!userDetails.isEnabled()) {
            throw new IllegalArgumentException("User account is disabled");
        }

        revokedTokenRepository.save(
                new RevokedToken(
                        tokenId,
                        jwtService.extractExpiration(refreshToken).toInstant()
                )
        );

        return createAuthResponse(username);
    }

    private AuthResponse createAuthResponse(String username) {

        String accessToken =
                jwtService.generateAccessToken(username);

        String refreshToken =
                jwtService.generateRefreshToken(username);

        return new AuthResponse(
                accessToken,
                refreshToken,
                "Bearer",
                accessTokenExpiration
        );
    }


    @Transactional
    public void logout(String accessToken, String refreshToken) {

        if (!jwtService.isTokenValid(accessToken)) {
            throw new IllegalArgumentException("Invalid or expired access token");
        }

        if (!jwtService.isRefreshTokenValid(refreshToken)) {
            throw new IllegalArgumentException("Invalid or expired refresh token");
        }

        String accessUsername = jwtService.extractUsername(accessToken);
        String refreshUsername = jwtService.extractUsername(refreshToken);

        if (!accessUsername.equals(refreshUsername)) {
            throw new IllegalArgumentException("Tokens belong to different users");
        }

        String accessTokenId = jwtService.extractTokenId(accessToken);
        String refreshTokenId = jwtService.extractTokenId(refreshToken);

        if (revokedTokenRepository.existsByTokenId(accessTokenId)
                || revokedTokenRepository.existsByTokenId(refreshTokenId)) {
            throw new IllegalArgumentException("One or more tokens are already revoked");
        }

        revokedTokenRepository.save(
                new RevokedToken(
                        accessTokenId,
                        jwtService.extractExpiration(accessToken).toInstant()
                )
        );

        revokedTokenRepository.save(
                new RevokedToken(
                        refreshTokenId,
                        jwtService.extractExpiration(refreshToken).toInstant()
                )
        );
    }
}
