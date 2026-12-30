# BooksApiLab – Day 38: JWT Authentication and Token Management

## Project Overview

BooksApiLab is a RESTful Spring Boot application for managing books and authors. It implements JWT-based authentication and authorization to secure API endpoints.

Day 38 focuses on JWT authentication, access tokens, refresh tokens, token validation, refresh token rotation, and logout using token revocation.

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
9. Secure API endpoint authorization.
10. Swagger integration with Bearer authentication.

## Features Implemented

### 1. User Login

- Authenticates users using username and password.
- Uses Spring Security `AuthenticationManager`.
- Generates access and refresh tokens after successful authentication.
- Returns the token pair in the authentication response.

**Endpoint:** `POST /api/auth/login`

### 2. JWT Access Token

- Generates digitally signed JWT access tokens using HMAC.
- Includes the username, unique token ID (`jti`), token type, issued-at timestamp, and expiration timestamp.
- Validates the token signature and expiration.
- Uses access tokens to authenticate protected API requests.

### 3. Refresh Token and Token Rotation

- Generates refresh tokens with a separate expiration period.
- Allows users to obtain a new access token without logging in again.
- Validates the refresh token before issuing a new token pair.
- Revokes the previously used refresh token during rotation.
- Prevents reuse of revoked refresh tokens.

**Endpoint:** `POST /api/auth/refresh`

### 4. JWT Authentication Filter

- Implements `OncePerRequestFilter`.
- Extracts JWT access tokens from the HTTP Authorization header.
- Validates the token and checks whether it has been revoked.
- Loads the corresponding user details.
- Sets the authenticated user in the Spring Security context.
- Continues the filter chain after processing authentication.

**Authorization Header:**

`Authorization: Bearer <access_token>`

### 5. Stateless Session Management

- Configures Spring Security to use stateless session management.
- Does not maintain server-side HTTP sessions for authentication.
- Uses JWT access tokens to authenticate incoming requests.

### 6. Token Revocation and Logout

- Implements a revoked-token mechanism using a MySQL database table.
- Stores revoked token IDs and their expiration timestamps.
- Revokes both access and refresh tokens during logout.
- Prevents logged-out tokens from being used for subsequent authentication or refresh operations.

**Endpoint:** `POST /api/auth/logout`

### 7. Swagger Bearer Authentication

- Configures HTTP Bearer authentication in OpenAPI.
- Adds the JWT security scheme to Swagger UI.
- Allows users to authorize requests using an access token.
- Makes it easier to test secured API endpoints.

**Swagger URL:** `http://localhost:8080/swagger-ui/index.html`

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/login` | Authenticate user and generate tokens |
| POST | `/api/auth/refresh` | Generate new tokens using refresh token |
| POST | `/api/auth/logout` | Revoke access and refresh tokens |
| GET | `/api/v1/books/{id}` | Retrieve a book using authentication |

## Database Changes

A new database table named `revoked_tokens` was introduced to support JWT token revocation.

**Flyway Migration:**

`V4__create_revoked_tokens_table.sql`

The table stores token IDs and expiration timestamps to prevent revoked tokens from being reused.

## Configuration

The application uses environment variables for sensitive configuration.

Required environment variables:

- `DB_PASSWORD` – MySQL database password.
- `JWT_SECRET` – Base64-encoded JWT signing secret.

The application configuration uses placeholders instead of hardcoded credentials or signing secrets.

**Example configuration:**

```properties
spring.datasource.password=${DB_PASSWORD}
app.jwt.secret=${JWT_SECRET}
```

Never commit actual database passwords, JWT signing secrets, or authentication tokens to GitHub.

## Testing and Validation

The following scenarios were tested successfully:

| Test Scenario | Expected Result | Actual Result |
|---|---|---|
| User login with valid credentials | 200 OK | Passed |
| Access protected API using valid JWT | 200 OK | Passed |
| Refresh token to generate new tokens | 200 OK | Passed |
| Logout with valid tokens | 204 No Content | Passed |
| Access protected API using revoked access token | 401 Unauthorized | Passed |
| Reuse revoked refresh token | 401 Unauthorized | Passed |

## Build and Execution

### Build the application

```powershell
.\mvnw.cmd clean verify
```

### Run the application

```powershell
.\mvnw.cmd spring-boot:run
```

Make sure the required environment variables are configured before starting the application.

## Learning Outcomes

After completing Day 38, the following concepts were practised:

- Understanding JWT authentication and authorization.
- Generating and validating signed JWT tokens.
- Implementing access and refresh token mechanisms.
- Applying refresh token rotation.
- Creating a custom JWT authentication filter.
- Configuring stateless Spring Security.
- Implementing token revocation during logout.
- Integrating JWT authentication with Swagger UI.
- Securing REST API endpoints using Spring Security.

## Build Status

**Build Result:** `BUILD SUCCESS`

The application successfully passed the Maven `clean verify` build.

---

**Day 38 Status:** Completed

**Project:** BooksApiLab

**Focus:** JWT Authentication and Token Management