# Spring Boot JWT Authentication Project

## Overview

This project is a **Spring Boot-based REST API** that provides **user authentication and authorization** using **JWT (JSON Web Tokens)**. It allows users to register, log in, and access secured endpoints with a valid JWT token.

The application follows a clean and layered architecture with **Controller**, **Service**, **Repository**, and **Security** layers. It ensures security by integrating **Spring Security** with JWT for stateless authentication.

---

## Architecture

### 1. **Controller Layer**
- **AuthController** handles authentication-related requests (register, login).
- **UserController** provides secured endpoints for authenticated users.
- Uses `@RestController` and maps HTTP requests to services.

### 2. **Service Layer**
- **ImplementedUserDetailsService** loads user details from the database.
- **AuthService** handles registration, login, and JWT token generation.

### 3. **Repository Layer**
- **UserRepository** extends `JpaRepository` for CRUD operations on the `User` entity.

### 4. **Entity Layer**
- **User**: Represents the database table for storing user details such as username, password, and phone number.

### 5. **Security Layer**
- **SecurityConfig**: Configures Spring Security (password encoder, authentication manager, JWT filter).
- **JwtUtil**: Utility class for generating and validating JWT tokens.
- **JwtRequestFilter**: Intercepts incoming requests, validates the JWT, and sets authentication in the security context.

---

## Workflow

1. **User Registration**
   - Endpoint: `POST /auth/register`
   - A new user is created and stored in the database.

2. **User Login**
   - Endpoint: `POST /auth/login`
   - User provides `username` and `password`.
   - If valid, server generates a **JWT token** and returns it.

3. **Access Secured Endpoints**
   - The client must include the JWT token in the request headers:
     ```http
     Authorization: Bearer <your_token>
     ```
   - The **JwtRequestFilter** extracts and validates the token.
   - If valid, request proceeds to the controller.

4. **Token Expiration**
   - JWT tokens have expiration time.
   - Once expired, the client must re-login to get a new token.

---

## Endpoints

### **Authentication**
- `POST /auth/register` → Register a new user
- `POST /auth/login` → Authenticate user and return JWT

### **User API (Protected)**
- `GET /secure` → (requires valid JWT)

---

## Example Usage

### **Register**
```json
POST /auth/register
{
  "username": "mohammed",
  "password": "12345",
  "phoneNumber": "01012345678"
}
```

### **Login**
```json
POST /auth/login
{
  "username": "mohammed",
  "password": "12345"
}
```
Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### **Access Secured Endpoint**
Request with headers:
```http
GET /secure
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

Response:
```json
{
 This is a secure endpoint
}
```

---

## Technologies Used
- Java 17+
- Spring Boot 3+
- Spring Security
- Spring Data JPA
- H2 / MySQL Database
- JWT (JSON Web Tokens)

---

## How to Run

1. Clone the repository
   ```bash
   git clone https://github.com/yourusername/jwt-auth-springboot.git
   cd jwt-auth-springboot
   ```

2. Run the application
   ```bash
   mvn spring-boot:run
   ```

3. Access APIs via **Postman** or **cURL**

---

## Future Improvements
- Refresh tokens
- Role-based authorization (Admin/User)
- Logout functionality (blacklisting tokens)
- Docker support

---

## License
This project is licensed under the MIT License.
