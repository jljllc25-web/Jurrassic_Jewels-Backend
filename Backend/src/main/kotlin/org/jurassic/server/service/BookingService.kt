package org.jurassic.server.service

import org.jurassic.server.dto.*
import org.jurassic.server.entity.Booking
import org.jurassic.server.entity.BookingStatus
import org.jurassic.server.entity.BookingConfig
import org.jurassic.server.entity.User
import org.jurassic.server.repository.BookingRepository
import org.jurassic.server.repository.BookingHoldRepository
import org.jurassic.server.repository.BookingDateLockRepository
import org.jurassic.server.repository.UserRepository
import org.jurassic.server.repository.BookingConfigRepository
import org.jurassic.server.service.QuickBooksService
import org.jurassic.server.service.QuickBooksAccountingService
import org.jurassic.server.dto.QuickBooksChargeRequest
import org.jurassic.server.dto.QuickBooksContext
import org.jurassic.server.dto.QuickBooksCardTokenRequest
import org.springframework.beans.factory.annotation.Value
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.*
import org.slf4j.LoggerFactory

@Service
class BookingService(
    private val bookingRepository: BookingRepository,
    private val userRepository: UserRepository,
    private val bookingConfigRepository: BookingConfigRepository,
    private val quickBooksService: QuickBooksService,
    private val quickBooksAccountingService: QuickBooksAccountingService,
    private val bookingHoldRepository: BookingHoldRepository,
    private val bookingDateLockRepository: BookingDateLockRepository
) {
    
    private val logger = LoggerFactory.getLogger(BookingService::class.java)
    private val backgroundScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    
    @Value("\${booking.max-capacity:4}")
    private lateinit var defaultMaxCapacity: String
    
    @Value("\${booking.hold-duration-mins:5}")
    private lateinit var defaultHoldDurationMins: String
    
    private val DEPOSIT_PER_GUEST = 350.0
    private val TOTAL_PER_GUEST = 2500.0
    
    private fun getMaxCapacity(): Int {
        // Try to get from database first
        val dbConfig = bookingConfigRepository.findByConfigKey("max_capacity")
        if (dbConfig != null) {
            return try {
                dbConfig.configValue.toInt()
            } catch (e: NumberFormatException) {
                logger.warn("Invalid max capacity in database: ${dbConfig.configValue}, using default value 4")
                4
            }
        }
        
        // Fallback to application.properties
        return try {
            defaultMaxCapacity.toInt()
        } catch (e: NumberFormatException) {
            logger.warn("Invalid max capacity configuration: $defaultMaxCapacity, using default value 4")
            4
        }
    }
    
    fun updateMaxCapacity(newCapacity: Int) {
        val existingConfig = bookingConfigRepository.findByConfigKey("max_capacity")
        
        if (existingConfig != null) {
            val updatedConfig = existingConfig.copy(
                configValue = newCapacity.toString(),
                updatedAt = LocalDateTime.now()
            )
            bookingConfigRepository.save(updatedConfig)
        } else {
            val newConfig = BookingConfig(
                configKey = "max_capacity",
                configValue = newCapacity.toString(),
                description = "Maximum number of anglers allowed per day"
            )
            bookingConfigRepository.save(newConfig)
        }
        
        logger.info("Updated max capacity to: $newCapacity")
    }
    
    fun getHoldDurationMinutes(): Int {
        val dbConfig = bookingConfigRepository.findByConfigKey("hold_duration_minutes")
        if (dbConfig != null) {
            return try {
                dbConfig.configValue.toInt()
            } catch (e: NumberFormatException) {
                logger.warn("Invalid hold duration in database: ${dbConfig.configValue}, using default 5")
                5
            }
        }
        return try {
            defaultHoldDurationMins.toInt()
        } catch (e: NumberFormatException) {
            logger.warn("Invalid hold duration configuration: $defaultHoldDurationMins, using default 5")
            5
        }
    }

    fun updateHoldDurationMinutes(newDuration: Int) {
        val existingConfig = bookingConfigRepository.findByConfigKey("hold_duration_minutes")
        if (existingConfig != null) {
            val updatedConfig = existingConfig.copy(
                configValue = newDuration.toString(),
                updatedAt = LocalDateTime.now()
            )
            bookingConfigRepository.save(updatedConfig)
        } else {
            val newConfig = BookingConfig(
                configKey = "hold_duration_minutes",
                configValue = newDuration.toString(),
                description = "Hold duration for booking holds in minutes"
            )
            bookingConfigRepository.save(newConfig)
        }
        logger.info("Updated hold duration to: $newDuration minutes")
    }
    
    @Transactional
    suspend fun createBookingWithPayment(bookingPaymentRequest: BookingPaymentRequest, userId: Long? = null): BookingPaymentResponse {
        logger.info("Creating booking with payment for ${bookingPaymentRequest.bookingData.numberOfGuests} guests")
        logger.info("User ID provided: $userId")
        
        // If a hold is required/present, ensure it is valid and consume it after successful payment
        val holdId = bookingPaymentRequest.holdId
        
        // Validate booking availability BEFORE payment (excludes the current hold if provided)
        validateBookingAvailability(bookingPaymentRequest.bookingData.selectedDate, bookingPaymentRequest.bookingData.numberOfGuests, holdId)

        // Calculate amounts
        val depositAmount = DEPOSIT_PER_GUEST * bookingPaymentRequest.bookingData.numberOfGuests
        val totalAmount = TOTAL_PER_GUEST * bookingPaymentRequest.bookingData.numberOfGuests

        // Resolve optional user
        val user = userId?.let {
            val foundUser = userRepository.findById(it).orElse(null)
            logger.info("Found user: ${foundUser?.username} (ID: ${foundUser?.id})")
            foundUser
        }
        if (userId != null && user == null) {
            logger.warn("User ID $userId provided but user not found in database")
        }

        // Extract realmId from metadata for QuickBooks processing
        val realmId = bookingPaymentRequest.paymentData.metadata?.get("realmId")
            ?: throw RuntimeException("QuickBooks realmId is required for payment processing")

        // Resolve token: prefer provided paymentToken, else create from card data
        val tokenValue = bookingPaymentRequest.paymentData.paymentToken ?: run {
            val card = bookingPaymentRequest.paymentData.card
                ?: throw RuntimeException("Either paymentToken or card must be provided")
            val tokenResponse = quickBooksService.createCardToken(
                realmId,
                QuickBooksCardTokenRequest(
                    card = card
                )
            )
            tokenResponse.value
        }
        
        val chargeRequest = QuickBooksChargeRequest(
            amount = bookingPaymentRequest.paymentData.amount.toString(),
            currency = bookingPaymentRequest.paymentData.currency,
            token = tokenValue,
            context = bookingPaymentRequest.paymentData.context?.let { context ->
                QuickBooksContext(
                    mobile = context.mobile,
                    isEcommerce = context.isEcommerce,
                    deviceInfo = context.deviceInfo?.let { di ->
                        QuickBooksDeviceInfo(
                            ipAddress = di.ipAddress,
                            deviceId = di.deviceId,
                            type = di.type,
                            macAddress = di.macAddress,
                            latitude = di.latitude,
                            longitude = di.longitude,
                            phoneNumber = di.phoneNumber
                        )
                    }
                )
            },
            description = bookingPaymentRequest.paymentData.description
        )

        val chargeResult = quickBooksService.createCharge(realmId, chargeRequest)

        // Convert QuickBooks response to PaymentResponse format
        val paymentResponse = PaymentResponse(
            id = chargeResult.charge.id,
            amount = chargeResult.charge.amount.toDouble(),
            currency = chargeResult.charge.currency,
            status = chargeResult.charge.status,
            description = chargeResult.charge.description,
            createdAt = chargeResult.charge.created,
            intuitTid = chargeResult.intuitTid
        )

        // Create Sales Receipt asynchronously so the HTTP request returns quickly
        backgroundScope.launch {
            try {
                val customerEmail = bookingPaymentRequest.bookingData.email
                val customerName = listOf(
                    bookingPaymentRequest.bookingData.firstName,
                    bookingPaymentRequest.bookingData.lastName
                )
                    .map { it.trim() }
                    .filter { it.isNotEmpty() }
                    .joinToString(" ")
                    .ifEmpty { customerEmail.substringBefore("@") }
                val salesReceiptDescription = "Fishing Trip - ${bookingPaymentRequest.bookingData.numberOfGuests} guests on ${bookingPaymentRequest.bookingData.selectedDate}"
                val streetLine = listOfNotNull(
                    bookingPaymentRequest.bookingData.addressLine1?.takeIf { it.isNotBlank() },
                    bookingPaymentRequest.bookingData.addressLine2?.takeIf { it.isNotBlank() }
                ).joinToString(", ").ifBlank { null }

                val billAddr = if (streetLine != null || bookingPaymentRequest.bookingData.city != null || bookingPaymentRequest.bookingData.state != null || bookingPaymentRequest.bookingData.country != null) {
                    QuickBooksAccountingAddress(
                        line1 = streetLine,
                        city = bookingPaymentRequest.bookingData.city,
                        countrySubDivisionCode = bookingPaymentRequest.bookingData.state,
                        country = bookingPaymentRequest.bookingData.country,
                        postalCode = bookingPaymentRequest.bookingData.zipCode
                    )
                } else {
                    null
                }
                
                quickBooksAccountingService.createPartialPaymentInvoice(
                    realmId = realmId,
                    customerName = customerName,
                    customerEmail = customerEmail,
                    amount = depositAmount,
                    totalAmount = totalAmount,
                    paymentId = chargeResult.charge.id,
                    description = salesReceiptDescription,
                    bookingDate = bookingPaymentRequest.bookingData.selectedDate.toString(),
                    billAddr = billAddr,
                    billEmail = customerEmail
                )
            } catch (e: Exception) {
                logger.error("Failed to create partial payment invoice for payment: ${chargeResult.charge.id}. Error: ${e.message}", e)
            }
        }

        // Generate confirmation number
        val confirmationNumber = generateConfirmationNumber()

        // Create booking entity ONLY AFTER successful payment
        val booking = Booking(
            user = user,
            selectedDate = bookingPaymentRequest.bookingData.selectedDate,
            numberOfGuests = bookingPaymentRequest.bookingData.numberOfGuests,
            firstName = bookingPaymentRequest.bookingData.firstName,
            lastName = bookingPaymentRequest.bookingData.lastName,
            addressLine1 = bookingPaymentRequest.bookingData.addressLine1,
            addressLine2 = bookingPaymentRequest.bookingData.addressLine2,
            city = bookingPaymentRequest.bookingData.city,
            state = bookingPaymentRequest.bookingData.state,
            country = bookingPaymentRequest.bookingData.country,
            email = bookingPaymentRequest.bookingData.email,
            phone = bookingPaymentRequest.bookingData.phone,
            depositAmount = BigDecimal.valueOf(depositAmount),
            totalAmount = BigDecimal.valueOf(totalAmount),
            paymentId = paymentResponse.id,
            paymentProvider = "quickbooks",
            paymentStatus = paymentResponse.status,
            paymentCurrency = paymentResponse.currency,
            paymentAmount = BigDecimal.valueOf(paymentResponse.amount),
            paymentDescription = paymentResponse.description,
            paymentCreatedAt = paymentResponse.createdAt,
            paymentUpdatedAt = chargeResult.charge.updated,
            paymentRealmId = realmId,
            confirmationNumber = confirmationNumber,
            status = BookingStatus.CONFIRMED
        )

        // Consume hold if provided
        if (holdId != null) {
            try {
                consumeHold(holdId, bookingPaymentRequest.bookingData.selectedDate, bookingPaymentRequest.bookingData.numberOfGuests, userId)
            } catch (e: Exception) {
                logger.warn("Failed to consume hold ${'$'}holdId after payment: ${'$'}{e.message}")
            }
        }

        val savedBooking = bookingRepository.save(booking)

        logger.info("Booking created successfully with ID: ${savedBooking.id}, confirmation number: $confirmationNumber")

        return BookingPaymentResponse(
            bookingId = savedBooking.id!!,
            payment = paymentResponse,
            confirmationNumber = confirmationNumber
        )
    }
    
    fun getBooking(bookingId: Long): BookingResponse? {
        val booking = bookingRepository.findById(bookingId).orElse(null) ?: return null
        
        return booking.toBookingResponse()
    }
    
    fun getBookingByConfirmationNumber(confirmationNumber: String): BookingResponse? {
        val booking = bookingRepository.findByConfirmationNumber(confirmationNumber) ?: return null
        
        return booking.toBookingResponse()
    }
    
    fun getUserBookings(userId: Long): List<BookingResponse> {
        return bookingRepository.findByUserId(userId).map { it.toBookingResponse() }
    }
    
    fun getBookingsByDate(date: LocalDate): List<BookingResponse> {
        return bookingRepository.findBookingsByDate(date).map { it.toBookingResponse() }
    }
    
    fun checkAvailability(date: LocalDate): Map<String, Any> {
        val existingBookedGuests = bookingRepository.sumGuestsByDate(date)
        val activeHoldGuests = bookingHoldRepository.sumActiveGuestHoldsByDate(date, LocalDateTime.now())
        val maxCapacityValue = getMaxCapacity()
        val availableSpots = maxCapacityValue - existingBookedGuests - activeHoldGuests
        
        return mapOf(
            "date" to date.toString(),
            "existingBookings" to existingBookedGuests,
            "maxCapacity" to maxCapacityValue,
            "availableSpots" to availableSpots,
            "isAvailable" to (availableSpots > 0)
        )
    }
    
    fun getAllBookedDates(): Map<String, Int> {
        val startDate = LocalDate.now().plusDays(1) // Start from tomorrow
        val endDate = LocalDate.of(2026, 9, 5) // End of season
        
        val bookedDates = mutableMapOf<String, Int>()
        
        var currentDate = startDate
        while (!currentDate.isAfter(endDate)) {
            val bookedGuests = bookingRepository.sumGuestsByDate(currentDate)
            if (bookedGuests > 0) {
                bookedDates[currentDate.toString()] = bookedGuests
            }
            currentDate = currentDate.plusDays(1)
        }
        
        return bookedDates
    }
    
    fun getAvailabilityForDateRange(startDate: LocalDate, endDate: LocalDate): Map<String, Map<String, Any>> {
        val availability = mutableMapOf<String, Map<String, Any>>()
        val maxCapacityValue = getMaxCapacity()
        
        var currentDate = startDate
        while (!currentDate.isAfter(endDate)) {
            val existingBookedGuests = bookingRepository.sumGuestsByDate(currentDate)
            val activeHoldGuests = bookingHoldRepository.sumActiveGuestHoldsByDate(currentDate, LocalDateTime.now())
            val availableSpots = maxCapacityValue - existingBookedGuests - activeHoldGuests
            
            availability[currentDate.toString()] = mapOf(
                "existingBookings" to existingBookedGuests,
                "maxCapacity" to maxCapacityValue,
                "availableSpots" to availableSpots,
                "isAvailable" to (availableSpots > 0),
                "isAtCapacity" to (existingBookedGuests >= maxCapacityValue)
            )
            
            currentDate = currentDate.plusDays(1)
        }
        
        return availability
    }
    
    fun getBookingConfig(): Map<String, Any> {
        return mapOf(
            "maxCapacity" to getMaxCapacity(),
            "depositPerGuest" to DEPOSIT_PER_GUEST,
            "totalPerGuest" to TOTAL_PER_GUEST,
            "seasonStart" to "2026-05-16",
            "seasonEnd" to "2026-09-05",
            "closedDays" to listOf(0, 3), // Sunday and Wednesday
            "holdDurationMinutes" to getHoldDurationMinutes()
        )
    }

    @Transactional
    fun createHold(selectedDate: LocalDate, numberOfGuests: Int, userId: Long?): Pair<Long, LocalDateTime> {
        val now = LocalDateTime.now()
        var lock = bookingDateLockRepository.lockByDate(selectedDate)
        if (lock == null) {
            bookingDateLockRepository.save(org.jurassic.server.entity.BookingDateLock(lockDate = selectedDate))
            lock = bookingDateLockRepository.lockByDate(selectedDate)
        }

        validateBookingAvailability(selectedDate, numberOfGuests, null)

        val durationMins = getHoldDurationMinutes().toLong()
        val expiresAt = now.plusMinutes(durationMins)
        val user = userId?.let { userRepository.findById(it).orElse(null) }

        if (userId != null) {
            val activeExisting = bookingHoldRepository.findActiveByUserAndDate(userId, selectedDate, now)
            activeExisting.forEach { existing ->
                val updated = existing.copy(status = org.jurassic.server.entity.BookingHoldStatus.CANCELLED, updatedAt = now)
                bookingHoldRepository.save(updated)
            }
        }

        val hold = org.jurassic.server.entity.BookingHold(
            user = user,
            selectedDate = selectedDate,
            numberOfGuests = numberOfGuests,
            status = org.jurassic.server.entity.BookingHoldStatus.ACTIVE,
            expiresAt = expiresAt,
            createdAt = now,
            updatedAt = now
        )
        val saved = bookingHoldRepository.save(hold)
        return saved.id!! to expiresAt
    }

    @Transactional
    fun cancelHold(holdId: Long, userId: Long?): Boolean {
        val now = LocalDateTime.now()
        val hold = bookingHoldRepository.findById(holdId).orElse(null) ?: return false
        if (hold.status != org.jurassic.server.entity.BookingHoldStatus.ACTIVE || hold.expiresAt.isBefore(now)) {
            return false
        }
        if (userId != null && hold.user?.id != userId) {
            throw RuntimeException("You can only cancel your own hold")
        }
        val updated = hold.copy(status = org.jurassic.server.entity.BookingHoldStatus.CANCELLED, updatedAt = now)
        bookingHoldRepository.save(updated)
        return true
    }

    @Transactional
    fun consumeHold(holdId: Long, selectedDate: LocalDate, numberOfGuests: Int, userId: Long?): org.jurassic.server.entity.BookingHold {
        val now = LocalDateTime.now()
        val hold = bookingHoldRepository.findActiveById(holdId, now)
            ?: throw RuntimeException("Hold is not active or has expired")
        if (hold.selectedDate != selectedDate || hold.numberOfGuests != numberOfGuests) {
            throw RuntimeException("Hold does not match booking details")
        }
        if (userId != null && hold.user?.id != userId) {
            throw RuntimeException("Hold does not belong to the current user")
        }
        val updated = hold.copy(status = org.jurassic.server.entity.BookingHoldStatus.CONSUMED, updatedAt = now)
        return bookingHoldRepository.save(updated)
    }
    
    private fun validateBookingAvailability(date: LocalDate, numberOfGuests: Int, excludeHoldId: Long? = null) {
        val existingBookedGuests = bookingRepository.sumGuestsByDate(date)
        val activeHoldGuests = if (excludeHoldId != null) {
            // Exclude the specific hold that's about to be consumed
            val allActiveHolds = bookingHoldRepository.sumActiveGuestHoldsByDate(date, LocalDateTime.now())
            val excludeHold = bookingHoldRepository.findActiveById(excludeHoldId, LocalDateTime.now())
            val excludeHoldGuests = excludeHold?.numberOfGuests ?: 0
            logger.info("Availability check for $date: excluding hold $excludeHoldId with $excludeHoldGuests guests from total active holds $allActiveHolds")
            allActiveHolds - excludeHoldGuests
        } else {
            bookingHoldRepository.sumActiveGuestHoldsByDate(date, LocalDateTime.now())
        }
        val maxCapacityValue = getMaxCapacity()
        val remaining = maxCapacityValue - existingBookedGuests - activeHoldGuests
        logger.info("Availability check for $date: maxCapacity=$maxCapacityValue, existingBookings=$existingBookedGuests, activeHolds=$activeHoldGuests, remaining=$remaining, requested=$numberOfGuests")
        if (numberOfGuests > remaining) {
            throw RuntimeException("Not enough availability for ${numberOfGuests} guests on ${date}. Only ${remaining} spots remaining.")
        }
    }
    
    private fun generateConfirmationNumber(): String {
        val timestamp = System.currentTimeMillis()
        val random = Random().nextInt(1000)
        return "JB${timestamp}${String.format("%03d", random)}"
    }
    
    fun updateBookingStatus(bookingId: Long, newStatus: String, userId: Long): BookingResponse {
        val booking = bookingRepository.findById(bookingId).orElse(null)
            ?: throw RuntimeException("Booking not found")
        
        // Verify the booking belongs to the user
        if (booking.user?.id != userId) {
            throw RuntimeException("You can only update your own bookings")
        }
        
        // Validate status
        val validStatus = try {
            BookingStatus.valueOf(newStatus.uppercase())
        } catch (e: IllegalArgumentException) {
            throw RuntimeException("Invalid status: $newStatus")
        }
        
        val updatedBooking = booking.copy(
            status = validStatus,
            updatedAt = LocalDateTime.now()
        )
        
        val savedBooking = bookingRepository.save(updatedBooking)
        return savedBooking.toBookingResponse()
    }
    
    fun deleteBooking(bookingId: Long, userId: Long) {
        val booking = bookingRepository.findById(bookingId).orElse(null)
            ?: throw RuntimeException("Booking not found")
        
        // Verify the booking belongs to the user
        if (booking.user?.id != userId) {
            throw RuntimeException("You can only delete your own bookings")
        }
        
        // Only allow deletion of pending or cancelled bookings
        if (booking.status == BookingStatus.CONFIRMED || booking.status == BookingStatus.COMPLETED) {
            throw RuntimeException("Cannot delete confirmed or completed bookings")
        }
        
        bookingRepository.delete(booking)
    }
    
    private fun Booking.toBookingResponse(): BookingResponse {
        return BookingResponse(
            id = this.id!!,
            selectedDate = this.selectedDate,
            numberOfGuests = this.numberOfGuests,
            firstName = this.firstName,
            lastName = this.lastName,
            addressLine1 = this.addressLine1,
            addressLine2 = this.addressLine2,
            city = this.city,
            state = this.state,
            country = this.country,
            email = this.email,
            phone = this.phone,
            depositAmount = this.depositAmount,
            totalAmount = this.totalAmount,
            paymentId = this.paymentId,
            confirmationNumber = this.confirmationNumber,
            status = this.status.name,
            createdAt = this.createdAt.toString(),
            updatedAt = this.updatedAt.toString()
        )
    }
}
