package org.jurassic.server.dto

import org.jurassic.server.entity.Booking
import org.jurassic.server.entity.BookingStatus
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

data class AdminBookingDto(
    val id: Long,
    val userId: Long?,
    val userEmail: String?,
    val userFullName: String?,
    val selectedDate: LocalDate,
    val numberOfGuests: Int,
    val firstName: String,
    val lastName: String,
    val addressLine1: String?,
    val addressLine2: String?,
    val city: String?,
    val state: String?,
    val country: String?,
    val email: String,
    val phone: String,
    val depositAmount: BigDecimal,
    val totalAmount: BigDecimal,
    val paymentId: String?,
    val confirmationNumber: String?,
    val status: BookingStatus,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    companion object {
        fun fromBooking(booking: Booking): AdminBookingDto {
            return AdminBookingDto(
                id = booking.id!!,
                userId = booking.user?.id,
                userEmail = booking.user?.email,
                userFullName = booking.user?.let { "${it.firstName ?: ""} ${it.lastName ?: ""}".trim() },
                selectedDate = booking.selectedDate,
                numberOfGuests = booking.numberOfGuests,
                firstName = booking.firstName,
                lastName = booking.lastName,
                addressLine1 = booking.addressLine1,
                addressLine2 = booking.addressLine2,
                city = booking.city,
                state = booking.state,
                country = booking.country,
                email = booking.email,
                phone = booking.phone,
                depositAmount = booking.depositAmount,
                totalAmount = booking.totalAmount,
                paymentId = booking.paymentId,
                confirmationNumber = booking.confirmationNumber,
                status = booking.status,
                createdAt = booking.createdAt,
                updatedAt = booking.updatedAt
            )
        }
    }
}
