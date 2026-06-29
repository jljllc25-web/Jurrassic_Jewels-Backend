package org.jurassic.server.controller

import org.jurassic.server.dto.*
import org.jurassic.server.service.BookingService
import org.jurassic.server.entity.UserRole
import org.jurassic.server.repository.UserRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.validation.annotation.Validated
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.CrossOrigin
import org.slf4j.LoggerFactory
import java.time.LocalDate
import org.springframework.security.core.Authentication
import org.springframework.security.core.context.SecurityContextHolder
import org.jurassic.server.service.RecaptchaService
import org.jurassic.server.service.AnalyticsService
import org.jurassic.server.security.CustomUserDetails
import org.jurassic.server.dto.CreateHoldRequest
import org.jurassic.server.dto.CreateHoldResponse
import java.time.LocalDateTime

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = ["*"])
@Validated
class BookingController(
    private val bookingService: BookingService,
    private val userRepository: UserRepository,
    private val recaptchaService: RecaptchaService,
    private val analyticsService: AnalyticsService
) {
    
    private val logger = LoggerFactory.getLogger(BookingController::class.java)
    
    @PostMapping("/payment")
    suspend fun createBookingWithPayment(@Valid @RequestBody bookingPaymentRequest: BookingPaymentRequest): ResponseEntity<Any> {
        logger.info("Received booking payment request for ${bookingPaymentRequest.bookingData.numberOfGuests} guests")
        // reCAPTCHA verification
        val recaptchaToken = bookingPaymentRequest.recaptcha?.recaptchaToken
        val recaptchaAction = bookingPaymentRequest.recaptcha?.recaptchaAction ?: "booking_payment"
        if (!recaptchaService.verify(recaptchaToken, recaptchaAction)) {
            return ResponseEntity.status(400).body(mapOf(
                "error" to "reCAPTCHA verification failed",
                "message" to "Unable to verify you are human. Please try again.",
                "timestamp" to System.currentTimeMillis()
            ))
        }
        
        // Extract user ID from authentication context
        val authentication: Authentication? = SecurityContextHolder.getContext().authentication
        val userId: Long? = if (authentication?.principal is CustomUserDetails) {
            (authentication.principal as CustomUserDetails).userId
        } else {
            logger.warn("No authenticated user found, creating booking without user association")
            null
        }
        
        logger.info("Creating booking for user ID: $userId")
        
        return try {
            val response = bookingService.createBookingWithPayment(bookingPaymentRequest, userId)

            // Send GA4 purchase event (best-effort, non-blocking)
            try {
                val clientId = (bookingPaymentRequest.paymentData.metadata?.get("ga_client_id")
                    ?: bookingPaymentRequest.paymentData.metadata?.get("client_id")
                    ?: "server-${'$'}{response.confirmationNumber}")
                val items = listOf(
                    mapOf(
                        "item_id" to "fishing_trip",
                        "item_name" to "Guided Fishing Trip",
                        "quantity" to bookingPaymentRequest.bookingData.numberOfGuests,
                        "price" to bookingPaymentRequest.paymentData.amount
                    )
                )
                analyticsService.sendPurchase(
                    clientId = clientId,
                    userId = userId?.toString(),
                    transactionId = response.payment.id,
                    value = response.payment.amount,
                    currency = response.payment.currency,
                    items = items,
                    additionalParams = mapOf(
                        "coupon" to (bookingPaymentRequest.paymentData.metadata?.get("coupon") ?: null),
                        "affiliation" to "Jurassic Jewels",
                        "payment_type" to (bookingPaymentRequest.paymentData.paymentMethod ?: "card")
                    )
                )
            } catch (ignored: Exception) { }

            ResponseEntity.ok(response)
        } catch (e: Exception) {
            logger.error("Error creating booking with payment: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Booking payment failed",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }

    @PostMapping("/holds")
    fun createHold(@Valid @RequestBody request: CreateHoldRequest): ResponseEntity<Any> {
        val authentication: Authentication? = SecurityContextHolder.getContext().authentication
        val userId: Long? = if (authentication?.principal is CustomUserDetails) {
            (authentication.principal as CustomUserDetails).userId
        } else null

        if (userId == null) {
            return ResponseEntity.status(401).body(mapOf("error" to "Authentication required", "timestamp" to System.currentTimeMillis()))
        }

        return try {
            val (holdId, expiresAt) = bookingService.createHold(request.selectedDate, request.numberOfGuests, userId)
            val response = CreateHoldResponse(
                holdId = holdId,
                expiresAt = expiresAt.toString(),
                holdDurationMinutes = bookingService.getHoldDurationMinutes()
            )
            ResponseEntity.ok(response)
        } catch (e: Exception) {
            ResponseEntity.badRequest().body(mapOf("error" to (e.message ?: "Failed to create hold"), "timestamp" to System.currentTimeMillis()))
        }
    }

    @DeleteMapping("/holds/{holdId}")
    fun cancelHold(@PathVariable holdId: Long): ResponseEntity<Any> {
        val authentication: Authentication? = SecurityContextHolder.getContext().authentication
        val userId: Long? = if (authentication?.principal is CustomUserDetails) {
            (authentication.principal as CustomUserDetails).userId
        } else null

        if (userId == null) {
            return ResponseEntity.status(401).body(mapOf("error" to "Authentication required", "timestamp" to System.currentTimeMillis()))
        }

        return try {
            val ok = bookingService.cancelHold(holdId, userId)
            if (ok) ResponseEntity.ok(mapOf("message" to "Hold cancelled")) else ResponseEntity.badRequest().body(mapOf("error" to "Hold not active"))
        } catch (e: Exception) {
            ResponseEntity.badRequest().body(mapOf("error" to (e.message ?: "Failed to cancel hold"), "timestamp" to System.currentTimeMillis()))
        }
    }
    
    @GetMapping("/{bookingId}")
    fun getBooking(@PathVariable bookingId: Long): ResponseEntity<Any> {
        logger.info("Retrieving booking with ID: $bookingId")
        
        return try {
            val booking = bookingService.getBooking(bookingId)
            if (booking != null) {
                ResponseEntity.ok(booking)
            } else {
                ResponseEntity.notFound().build()
            }
        } catch (e: Exception) {
            logger.error("Error retrieving booking: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to retrieve booking",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/confirmation/{confirmationNumber}")
    fun getBookingByConfirmationNumber(@PathVariable confirmationNumber: String): ResponseEntity<Any> {
        logger.info("Retrieving booking with confirmation number: $confirmationNumber")
        
        return try {
            val booking = bookingService.getBookingByConfirmationNumber(confirmationNumber)
            if (booking != null) {
                ResponseEntity.ok(booking)
            } else {
                ResponseEntity.notFound().build()
            }
        } catch (e: Exception) {
            logger.error("Error retrieving booking by confirmation number: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to retrieve booking",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/user/{userId}")
    fun getUserBookings(@PathVariable userId: Long): ResponseEntity<Any> {
        logger.info("Retrieving bookings for user ID: $userId")
        
        return try {
            val bookings = bookingService.getUserBookings(userId)
            ResponseEntity.ok(bookings)
        } catch (e: Exception) {
            logger.error("Error retrieving user bookings: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to retrieve user bookings",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/user/me")
    fun getCurrentUserBookings(): ResponseEntity<Any> {
        val authentication: Authentication? = SecurityContextHolder.getContext().authentication
        val userId: Long? = if (authentication?.principal is CustomUserDetails) {
            (authentication.principal as CustomUserDetails).userId
        } else {
            logger.warn("No authenticated user found")
            return ResponseEntity.status(401).body(mapOf(
                "error" to "Authentication required",
                "message" to "User must be logged in to view bookings",
                "timestamp" to System.currentTimeMillis()
            ))
        }
        
        logger.info("Retrieving bookings for current user ID: $userId")
        
        return try {
            val bookings = bookingService.getUserBookings(userId!!)
            ResponseEntity.ok(bookings)
        } catch (e: Exception) {
            logger.error("Error retrieving current user bookings: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to retrieve user bookings",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/availability/{date}")
    fun checkAvailability(@PathVariable date: String): ResponseEntity<Any> {
        logger.info("Checking availability for date: $date")
        
        return try {
            val localDate = LocalDate.parse(date)
            val availability = bookingService.checkAvailability(localDate)
            ResponseEntity.ok(availability)
        } catch (e: Exception) {
            logger.error("Error checking availability: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to check availability",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/date/{date}")
    fun getBookingsByDate(@PathVariable date: String): ResponseEntity<Any> {
        logger.info("Retrieving bookings for date: $date")
        
        return try {
            val localDate = LocalDate.parse(date)
            val bookings = bookingService.getBookingsByDate(localDate)
            ResponseEntity.ok(bookings)
        } catch (e: Exception) {
            logger.error("Error retrieving bookings by date: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to retrieve bookings by date",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/health")
    fun healthCheck(): ResponseEntity<Map<String, String>> {
        return ResponseEntity.ok(mapOf("status" to "healthy", "service" to "Booking API"))
    }
    
    @GetMapping("/booked-dates")
    fun getAllBookedDates(): ResponseEntity<Any> {
        logger.info("Retrieving all booked dates")
        
        return try {
            val bookedDates = bookingService.getAllBookedDates()
            ResponseEntity.ok(bookedDates)
        } catch (e: Exception) {
            logger.error("Error retrieving booked dates: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to retrieve booked dates",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/availability/range")
    fun getAvailabilityForDateRange(
        @RequestParam startDate: String,
        @RequestParam endDate: String
    ): ResponseEntity<Any> {
        logger.info("Retrieving availability for date range: $startDate to $endDate")
        
        return try {
            val start = LocalDate.parse(startDate)
            val end = LocalDate.parse(endDate)
            val availability = bookingService.getAvailabilityForDateRange(start, end)
            ResponseEntity.ok(availability)
        } catch (e: Exception) {
            logger.error("Error retrieving availability for date range: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to retrieve availability",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/config")
    fun getBookingConfig(): ResponseEntity<Any> {
        logger.info("Retrieving booking configuration")
        
        return try {
            val config = bookingService.getBookingConfig()
            ResponseEntity.ok(config)
        } catch (e: Exception) {
            logger.error("Error retrieving booking configuration: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to retrieve booking configuration",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @PutMapping("/config/max-capacity")
    fun updateMaxCapacity(@RequestBody request: Map<String, Int>): ResponseEntity<Any> {
        val authentication: Authentication? = SecurityContextHolder.getContext().authentication
        val userId: Long? = if (authentication?.principal is CustomUserDetails) {
            (authentication.principal as CustomUserDetails).userId
        } else {
            logger.warn("No authenticated user found")
            return ResponseEntity.status(401).body(mapOf(
                "error" to "Authentication required",
                "message" to "User must be logged in to update configuration",
                "timestamp" to System.currentTimeMillis()
            ))
        }
        
        // Check if user is admin
        val user = userRepository.findById(userId!!).orElse(null)
        if (user?.role != UserRole.ADMIN) {
            logger.warn("Non-admin user ${user?.username} attempted to update max capacity")
            return ResponseEntity.status(403).body(mapOf(
                "error" to "Access denied",
                "message" to "Only administrators can update booking configuration",
                "timestamp" to System.currentTimeMillis()
            ))
        }
        
        val newCapacity = request["maxCapacity"] ?: return ResponseEntity.badRequest().body(mapOf(
            "error" to "Invalid request",
            "message" to "maxCapacity field is required",
            "timestamp" to System.currentTimeMillis()
        ))
        
        if (newCapacity < 1 || newCapacity > 10) {
            return ResponseEntity.badRequest().body(mapOf(
                "error" to "Invalid capacity",
                "message" to "Max capacity must be between 1 and 10",
                "timestamp" to System.currentTimeMillis()
            ))
        }
        
        logger.info("Updating max capacity to $newCapacity by admin user: ${user.username}")
        
        return try {
            bookingService.updateMaxCapacity(newCapacity)
            ResponseEntity.ok(mapOf(
                "message" to "Max capacity updated successfully",
                "newCapacity" to newCapacity,
                "timestamp" to System.currentTimeMillis()
            ))
        } catch (e: Exception) {
            logger.error("Error updating max capacity: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to update max capacity",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }

    @PutMapping("/config/hold-duration")
    fun updateHoldDuration(@RequestBody request: Map<String, Int>): ResponseEntity<Any> {
        val authentication: Authentication? = SecurityContextHolder.getContext().authentication
        val userId: Long? = if (authentication?.principal is CustomUserDetails) {
            (authentication.principal as CustomUserDetails).userId
        } else {
            logger.warn("No authenticated user found")
            return ResponseEntity.status(401).body(mapOf(
                "error" to "Authentication required",
                "message" to "User must be logged in to update configuration",
                "timestamp" to System.currentTimeMillis()
            ))
        }

        // Check if user is admin
        val user = userRepository.findById(userId!!).orElse(null)
        if (user?.role != UserRole.ADMIN) {
            logger.warn("Non-admin user ${user?.username} attempted to update hold duration")
            return ResponseEntity.status(403).body(mapOf(
                "error" to "Access denied",
                "message" to "Only administrators can update booking configuration",
                "timestamp" to System.currentTimeMillis()
            ))
        }

        val newDuration = request["holdDurationMinutes"] ?: return ResponseEntity.badRequest().body(mapOf(
            "error" to "Invalid request",
            "message" to "holdDurationMinutes field is required",
            "timestamp" to System.currentTimeMillis()
        ))

        if (newDuration < 1 || newDuration > 60) {
            return ResponseEntity.badRequest().body(mapOf(
                "error" to "Invalid duration",
                "message" to "Hold duration must be between 1 and 60 minutes",
                "timestamp" to System.currentTimeMillis()
            ))
        }

        logger.info("Updating hold duration to $newDuration by admin user: ${user.username}")

        return try {
            bookingService.updateHoldDurationMinutes(newDuration)
            ResponseEntity.ok(mapOf(
                "message" to "Hold duration updated successfully",
                "holdDurationMinutes" to newDuration,
                "timestamp" to System.currentTimeMillis()
            ))
        } catch (e: Exception) {
            logger.error("Error updating hold duration: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to update hold duration",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/test-auth")
    fun testAuthentication(): ResponseEntity<Any> {
        val authentication: Authentication? = SecurityContextHolder.getContext().authentication
        val userId: Long? = if (authentication?.principal is CustomUserDetails) {
            (authentication.principal as CustomUserDetails).userId
        } else {
            null
        }
        
        val authInfo = mapOf(
            "authenticated" to (authentication?.isAuthenticated ?: false),
            "principal" to (authentication?.principal?.javaClass?.simpleName ?: "null"),
            "userId" to userId,
            "username" to (authentication?.name ?: "null"),
            "authorities" to (authentication?.authorities?.map { it.authority } ?: emptyList<String>())
        )
        
        logger.info("Authentication test result: $authInfo")
        
        return ResponseEntity.ok(authInfo)
    }
    
    @PatchMapping("/{bookingId}/status")
    fun updateBookingStatus(
        @PathVariable bookingId: Long,
        @RequestBody statusUpdate: Map<String, String>
    ): ResponseEntity<Any> {
        val authentication: Authentication? = SecurityContextHolder.getContext().authentication
        val userId: Long? = if (authentication?.principal is CustomUserDetails) {
            (authentication.principal as CustomUserDetails).userId
        } else {
            logger.warn("No authenticated user found")
            return ResponseEntity.status(401).body(mapOf(
                "error" to "Authentication required",
                "message" to "User must be logged in to update booking status",
                "timestamp" to System.currentTimeMillis()
            ))
        }
        
        val newStatus = statusUpdate["status"] ?: return ResponseEntity.badRequest().body(mapOf(
            "error" to "Invalid request",
            "message" to "Status field is required",
            "timestamp" to System.currentTimeMillis()
        ))
        
        logger.info("Updating booking $bookingId status to $newStatus for user ID: $userId")
        
        return try {
            val updatedBooking = bookingService.updateBookingStatus(bookingId, newStatus, userId!!)
            ResponseEntity.ok(updatedBooking)
        } catch (e: Exception) {
            logger.error("Error updating booking status: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to update booking status",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @DeleteMapping("/{bookingId}")
    fun deleteBooking(@PathVariable bookingId: Long): ResponseEntity<Any> {
        val authentication: Authentication? = SecurityContextHolder.getContext().authentication
        val userId: Long? = if (authentication?.principal is CustomUserDetails) {
            (authentication.principal as CustomUserDetails).userId
        } else {
            logger.warn("No authenticated user found")
            return ResponseEntity.status(401).body(mapOf(
                "error" to "Authentication required",
                "message" to "User must be logged in to delete booking",
                "timestamp" to System.currentTimeMillis()
            ))
        }
        
        logger.info("Deleting booking $bookingId for user ID: ${userId}")
        
        return try {
            bookingService.deleteBooking(bookingId, userId!!)
            ResponseEntity.ok(mapOf(
                "message" to "Booking deleted successfully",
                "timestamp" to System.currentTimeMillis()
            ))
        } catch (e: Exception) {
            logger.error("Error deleting booking: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to delete booking",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
}
