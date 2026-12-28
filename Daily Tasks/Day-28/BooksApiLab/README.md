# BooksApiLab – Day 38: JWT Authentication and Token Management

## Project Overview

BooksApiLab is a RESTful Spring Boot application for managing books and authors. This project implements JWT-based authentication and authorization to secure API endpoints.

Day 38 focuses on JWT authentication, access tokens, refresh tokens, token validation, and logout using token revocation.

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Spring Security
- Spring Data JPA
- MySQL 8
- Maven
- Flyway
- JJWT 0.13.0
- Swagger / OpenAPI
- BCrypt Password Encoding

## Day 38 – Topics Covered

1. JWT structure and digital signatures.
2. JWT signing key generation.
3. User authentication using login credentials.
4. Access token generation and validation.
5. Refresh token generation and rotation.
6. JWT authentication using `OncePerRequestFilter`.
7. Stateless session management.
8. Token revocation during logout.
9. Swagger integration with Bearer authentication.

## Features Implemented

### 1. User Login

- Authenticates users using username and password.
- Uses Spring Security AuthenticationManager.
- Generates access and refresh tokens after successful authentication.

**Endpoint:** `POST /api/auth/login`

### 2. JWT Access Token

- Generates signed JWT access tokens.
- Uses HMAC signing.
- Includes username, token ID, token type, issue