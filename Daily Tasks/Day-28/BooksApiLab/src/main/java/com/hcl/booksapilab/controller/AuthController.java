
package com.hcl.booksapilab.controller;

import com.hcl.booksapilab.dto.AuthResponse;
import com.hcl.booksapilab.dto.LoginRequest;
import com.hcl.booksapilab.dto.RefreshTokenRequest;
import com.hcl.booksapilab.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public AuthResponse login(
            @Valid @RequestBody LoginRequest request) {

        return authService.login(
                request.username(),
                request.password()
        );
    }

    @PostMapping("/refresh")
    @ResponseStatus(HttpStatus.OK)
    public AuthResponse refresh(
            @Valid @RequestBody RefreshTokenRequest request) {

        return authService.refresh(request.refreshToken());
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout(
            @org.springframework.web.bind.annotation.RequestHeader("Authorization")
            String authorizationHeader,
            @Valid @RequestBody RefreshTokenRequest request) {

        if (authorizationHeader == null
                || !authorizationHeader.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Bearer access token is required");
        }

        String accessToken = authorizationHeader.substring(7);

        authService.logout(accessToken, request.refreshToken());
    }

}
