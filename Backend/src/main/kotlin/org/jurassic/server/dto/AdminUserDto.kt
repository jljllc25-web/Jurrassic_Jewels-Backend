package org.jurassic.server.dto

import org.jurassic.server.entity.User
import org.jurassic.server.entity.UserRole
import java.time.LocalDateTime

data class AdminUserDto(
    val id: Long,
    val username: String,
    val email: String,
    val firstName: String?,
    val lastName: String?,
    val phoneNumber: String?,
    val role: UserRole,
    val isActive: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime?,
    val bookingCount: Long = 0
) {
    companion object {
        fun fromUser(user: User, bookingCount: Long = 0): AdminUserDto {
            return AdminUserDto(
                id = user.id!!,
                username = user.username,
                email = user.email,
                firstName = user.firstName,
                lastName = user.lastName,
                phoneNumber = user.phoneNumber,
                role = user.role,
                isActive = user.isActive,
                createdAt = user.createdAt,
                updatedAt = user.updatedAt,
                bookingCount = bookingCount
            )
        }
    }
}
