package org.jurassic.server.service

import org.jurassic.server.dto.AdminUserDto
import org.jurassic.server.dto.AdminBookingDto
import org.jurassic.server.entity.User
import org.jurassic.server.entity.Booking
import org.jurassic.server.entity.BookingStatus
import org.jurassic.server.repository.UserRepository
import org.jurassic.server.repository.BookingRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class AdminService(
    private val userRepository: UserRepository,
    private val bookingRepository: BookingRepository,
    private val enquiryService: org.jurassic.server.service.EnquiryService
) {

    @Transactional(readOnly = true)
    fun getAllUsers(): List<AdminUserDto> {
        val users = userRepository.findAll()
        return users.map { user ->
            val bookingCount = bookingRepository.countByUserId(user.id!!)
            AdminUserDto.fromUser(user, bookingCount)
        }
    }

    @Transactional(readOnly = true)
    fun getAllBookings(): List<AdminBookingDto> {
        val bookings = bookingRepository.findAll()
        return bookings.map { AdminBookingDto.fromBooking(it) }
    }

    @Transactional(readOnly = true)
    fun getDashboardStats(): Map<String, Any> {
        val totalUsers = userRepository.count()
        val totalBookings = bookingRepository.count()
        val activeUsers = userRepository.countByIsActiveTrue()
        val pendingBookings = bookingRepository.countByStatus(BookingStatus.PENDING)
        val confirmedBookings = bookingRepository.countByStatus(BookingStatus.CONFIRMED)
        val completedBookings = bookingRepository.countByStatus(BookingStatus.COMPLETED)
        val cancelledBookings = bookingRepository.countByStatus(BookingStatus.CANCELLED)
        
        // Get enquiry stats
        val enquiryStats = enquiryService.getEnquiryStats()

        return mapOf(
            "totalUsers" to totalUsers,
            "totalBookings" to totalBookings,
            "activeUsers" to activeUsers,
            "pendingBookings" to pendingBookings,
            "confirmedBookings" to confirmedBookings,
            "completedBookings" to completedBookings,
            "cancelledBookings" to cancelledBookings,
            "totalEnquiries" to enquiryStats.totalEnquiries,
            "newEnquiries" to enquiryStats.newEnquiries,
            "inProgressEnquiries" to enquiryStats.inProgressEnquiries,
            "respondedEnquiries" to enquiryStats.respondedEnquiries,
            "closedEnquiries" to enquiryStats.closedEnquiries,
            "spamEnquiries" to enquiryStats.spamEnquiries
        )
    }

    @Transactional
    fun updateUserStatus(userId: Long, isActive: Boolean): AdminUserDto {
        val user = userRepository.findById(userId)
            .orElseThrow { IllegalArgumentException("User not found with id: $userId") }
        
        val updatedUser = user.copy(
            isActive = isActive,
            updatedAt = LocalDateTime.now()
        )
        
        val savedUser = userRepository.save(updatedUser)
        val bookingCount = bookingRepository.countByUserId(savedUser.id!!)
        
        return AdminUserDto.fromUser(savedUser, bookingCount)
    }

    @Transactional
    fun updateBookingStatus(bookingId: Long, status: String): AdminBookingDto {
        val booking = bookingRepository.findById(bookingId)
            .orElseThrow { IllegalArgumentException("Booking not found with id: $bookingId") }
        
        val bookingStatus = try {
            BookingStatus.valueOf(status.uppercase())
        } catch (e: IllegalArgumentException) {
            throw IllegalArgumentException("Invalid booking status: $status")
        }
        
        val updatedBooking = booking.copy(
            status = bookingStatus,
            updatedAt = LocalDateTime.now()
        )
        
        val savedBooking = bookingRepository.save(updatedBooking)
        return AdminBookingDto.fromBooking(savedBooking)
    }
}
