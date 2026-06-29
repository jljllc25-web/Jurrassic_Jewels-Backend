package org.jurassic.server.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class LoginRequest(
    @NotBlank(message = "Username or email is required")
    val usernameOrEmail: String,

    @NotBlank(message = "Password is required")
    val password: String
)

data class RegisterRequest(
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    val username: String,

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    val email: String,

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    val password: String,

    val firstName: String? = null,
    val lastName: String? = null,
    
    @NotBlank(message = "Phone number is required")
    val phoneNumber: String
)

data class AuthResponse(
    val token: String,
    val type: String = "Bearer",
    val user: UserDto
)

data class UserDto(
    val id: Long,
    val username: String,
    val email: String,
    val firstName: String?,
    val lastName: String?,
    val phoneNumber: String?,
    val role: String
)
