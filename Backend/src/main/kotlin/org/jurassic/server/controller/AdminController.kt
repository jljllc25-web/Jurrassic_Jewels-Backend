package org.jurassic.server.controller

import org.jurassic.server.dto.AdminUserDto
import org.jurassic.server.dto.AdminBookingDto
import org.jurassic.server.service.AdminService
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = ["*"])
class AdminController(
    private val adminService: AdminService
) {

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    fun getAllUsers(): ResponseEntity<List<AdminUserDto>> {
        val users = adminService.getAllUsers()
        return ResponseEntity.ok(users)
    }

    @GetMapping("/bookings")
    @PreAuthorize("hasRole('ADMIN')")
    fun getAllBookings(): ResponseEntity<List<AdminBookingDto>> {
        val bookings = adminService.getAllBookings()
        return ResponseEntity.ok(bookings)
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    fun getDashboardStats(): ResponseEntity<Map<String, Any>> {
        val stats = adminService.getDashboardStats()
        return ResponseEntity.ok(stats)
    }

    @PutMapping("/users/{userId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    fun updateUserStatus(
        @PathVariable userId: Long,
        @RequestParam isActive: Boolean
    ): ResponseEntity<AdminUserDto> {
        val updatedUser = adminService.updateUserStatus(userId, isActive)
        return ResponseEntity.ok(updatedUser)
    }

    @PutMapping("/bookings/{bookingId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    fun updateBookingStatus(
        @PathVariable bookingId: Long,
        @RequestParam status: String
    ): ResponseEntity<AdminBookingDto> {
        val updatedBooking = adminService.updateBookingStatus(bookingId, status)
        return ResponseEntity.ok(updatedBooking)
    }
}
