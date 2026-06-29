package org.jurassic.server.service

import org.jurassic.server.dto.AuthResponse
import org.jurassic.server.dto.LoginRequest
import org.jurassic.server.dto.RegisterRequest
import org.jurassic.server.dto.UserDto
import org.jurassic.server.entity.User
import org.jurassic.server.entity.UserRole
import org.jurassic.server.repository.UserRepository
import org.jurassic.server.security.JwtTokenProvider
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.Authentication
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtTokenProvider: JwtTokenProvider,
    private val authenticationManager: AuthenticationManager
) {

    fun register(registerRequest: RegisterRequest): AuthResponse {
        // Check if username already exists
        if (userRepository.existsByUsername(registerRequest.username)) {
            throw RuntimeException("Username is already taken!")
        }

        // Check if email already exists
        if (userRepository.existsByEmail(registerRequest.email)) {
            throw RuntimeException("Email is already in use!")
        }

        // Create new user
        val user = User(
            username = registerRequest.username,
            email = registerRequest.email,
            password = passwordEncoder.encode(registerRequest.password),
            firstName = registerRequest.firstName,
            lastName = registerRequest.lastName,
            phoneNumber = registerRequest.phoneNumber,
            role = UserRole.USER
        )

        val savedUser = userRepository.save(user)
        val token = jwtTokenProvider.generateTokenFromUsername(savedUser.username)

        return AuthResponse(
            token = token,
            user = savedUser.toUserDto()
        )
    }

    fun login(loginRequest: LoginRequest): AuthResponse {
        val authentication: Authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(
                loginRequest.usernameOrEmail,
                loginRequest.password
            )
        )

        val token = jwtTokenProvider.generateToken(authentication)
        val user = userRepository.findByUsername(authentication.name)
            .orElseGet { userRepository.findByEmail(authentication.name).orElse(null) }
            ?: throw RuntimeException("User not found")

        return AuthResponse(
            token = token,
            user = user.toUserDto()
        )
    }

    private fun User.toUserDto(): UserDto {
        return UserDto(
            id = this.id!!,
            username = this.username,
            email = this.email,
            firstName = this.firstName,
            lastName = this.lastName,
            phoneNumber = this.phoneNumber,
            role = this.role.name
        )
    }
}
