
# JWT Authentication and Authorization

## Assignment 7

### Project Description

This project demonstrates token-based authentication and role-based authorization using Java, Spring Boot, Spring Security and JSON Web Tokens (JWT).

The application authenticates users using username and password and generates JWT access tokens for successful login requests.

### Technologies Used

- Java 21
- Spring Boot
- Spring Security
- JWT
- Maven
- BCrypt
- Swagger UI

### Project Features

1. JWT-based user authentication.
2. Public REST endpoint.
3. Protected REST endpoints.
4. ADMIN and STUDENT role-based authorization.
5. JWT signature validation.
6. Token expiration.
7. Security configuration review.

### Demo Credentials

| Role | Username | Password |
|---|---|---|
| ADMIN | admin | admin123 |
| STUDENT | student | student123 |

These credentials are for local demonstration only.

### API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/auth/login | User login |
| GET | /api/v1/public/info | Public information |
| GET | /api/v1/student/profile | Student profile |
| GET | /api/v1/admin/dashboard | Admin dashboard |

### How to Run

1. Clone or download the project.
2. Open it in IntelliJ IDEA.
3. Ensure Java 21 is configured.
4. Reload Maven dependencies.
5. Run the following command:

```bash
./mvnw clean install
```

On Windows PowerShell:

```powershell
.\mvnw.cmd clean install
```

6. Start the application:

```powershell
.\mvnw.cmd spring-boot:run
```

### Swagger Documentation

Open:

http://localhost:8080/swagger-ui/index.html

### Documentation

- docs/LOGIN_FLOW.md
- docs/SECURITY_REVIEW.md

### Conclusion

This project demonstrates how JWT authentication and Spring Security authorization can be implemented to protect REST APIs and control access based on user roles.
