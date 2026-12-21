
# Login-to-Protected-Request Flow

## Authentication Flow

1. User enters username and password.
2. Client sends login request to the server.
3. Spring Security AuthenticationManager receives credentials.
4. UserDetailsService loads the user details.
5. BCrypt verifies the password.
6. If credentials are valid, the server generates a JWT.
7. Server returns the JWT to the client.
8. Client stores the token securely.
9. Client sends a protected request with the JWT in the Authorization header.
10. JWT Authentication Filter extracts the token.
11. JwtService validates the token signature and expiry.
12. Spring Security checks the user's role.
13. If authorized, the server returns the requested resource.
14. Otherwise, the server returns 401 or 403.

## Flow Diagram

```mermaid
flowchart TD
    A[User] --> B[Enter Username and Password]
    B --> C[POST Login Request]
    C --> D[AuthenticationManager]
    D --> E[UserDetailsService]
    E --> F[BCrypt Password Verification]
    F --> G{Credentials Valid?}
    G -->|No| H[401 Unauthorized]
    G -->|Yes| I[Generate JWT Token]
    I --> J[Return JWT to Client]
    J --> K[Request Protected Resource]
    K --> L[Authorization Header Bearer Token]
    L --> M[JWT Authentication Filter]
    M --> N[Validate Signature and Expiry]
    N --> O{Token Valid?}
    O -->|No| P[401 Unauthorized]
    O -->|Yes| Q[Check User Role]
    Q --> R{Role Authorized?}
    R -->|No| S[403 Forbidden]
    R -->|Yes| T[Access Granted - 200 OK]
```


# Public and Protected Endpoints

## Public Endpoint

GET /api/v1/public/info

- Does not require authentication.
- Accessible to all users.
- Does not require a JWT token.

## Protected Endpoints

GET /api/v1/student/profile

- Requires a valid JWT token.
- Only STUDENT role is permitted.

GET /api/v1/admin/dashboard

- Requires a valid JWT token.
- Only ADMIN role is permitted.

## Login Endpoint

POST /api/v1/auth/login

- Accepts username and password.
- Validates credentials.
- Generates a JWT token after successful authentication.


# Role-Based Authorization

This application implements two roles.

## ADMIN

Username: admin

Password: admin123

Permissions:
- Access the admin dashboard.
- Cannot access the student-only endpoint.

## STUDENT

Username: student

Password: student123

Permissions:
- Access the student profile.
- Cannot access the admin-only endpoint.

## Authorization Rules

| Endpoint | ADMIN | STUDENT |
|---|---|---|
| Public Info | Allowed | Allowed |
| Student Profile | Denied | Allowed |
| Admin Dashboard | Allowed | Denied |

## Implementation

Spring Security uses:

hasRole("ADMIN")

and

hasRole("STUDENT")

to restrict access based on the authenticated user's role.

The application uses stateless authentication, meaning it does not maintain an HTTP login session.


# JWT Security Concepts

## 1. Token Expiry

JWT tokens contain an expiration time represented by the exp claim.

In this application, the access token expires after one hour.

Expiration helps reduce the risk of unauthorized access if a token is stolen.

After expiration, the user must authenticate again to obtain a new access token.

## 2. Signature Validation

A JWT signature verifies that the token was created by a trusted issuer and has not been modified.

This application uses the HMAC SHA-256 signing algorithm.

The server validates the signature using its secret key.

If someone modifies the token, signature validation fails and the request is rejected.

A JWT signature does not encrypt the token payload. Therefore, sensitive information must not be stored in JWT claims.

## 3. Refresh Token Risks

A refresh token is a longer-lived credential used to obtain a new access token without requiring the user to log in again.

Possible risks include:

- Token theft can allow attackers to obtain new access tokens.
- Long-lived refresh tokens increase the impact of compromise.
- Reuse of stolen refresh tokens can lead to unauthorized access.
- Inadequate token storage can expose refresh tokens.
- Missing token rotation and revocation mechanisms increase security risks.

## Recommended Refresh Token Security

- Store refresh tokens securely.
- Use refresh token rotation.
- Detect reuse of previously rotated tokens.
- Revoke tokens during logout or suspected compromise.
- Use short-lived access tokens.
- Protect token transmission using HTTPS.

## Conclusion

JWT provides stateless authentication and allows secure access to protected resources when implemented with proper signature validation, expiration and authorization controls.
