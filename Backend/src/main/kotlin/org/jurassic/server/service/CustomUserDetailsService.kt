package org.jurassic.server.service

import org.jurassic.server.entity.User
import org.jurassic.server.security.CustomUserDetails
import org.jurassic.server.repository.UserRepository
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class CustomUserDetailsService(
    private val userRepository: UserRepository
) : UserDetailsService {

    override fun loadUserByUsername(usernameOrEmail: String): UserDetails {
        val user = userRepository.findByUsername(usernameOrEmail)
            .orElseGet { userRepository.findByEmail(usernameOrEmail).orElse(null) }
            ?: throw UsernameNotFoundException("User not found with username or email: $usernameOrEmail")

        return CustomUserDetails(user)
    }
}
