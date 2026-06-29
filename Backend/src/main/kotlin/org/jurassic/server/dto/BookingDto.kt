package org.jurassic.server.dto

import jakarta.validation.constraints.*
import jakarta.validation.Valid
import java.math.BigDecimal
import java.time.LocalDate

data class BookingRequest(
    @NotNull(message = "Selected date is required")
    val selectedDate: LocalDate,
    
    @NotNull(message = "Number of guests is required")
    @Min(value = 1, message = "Number of guests must be at least 1")
    @Max(value = 4, message = "Number of guests cannot exceed 4")
    val numberOfGuests: Int,
    
    @NotBlank(message = "First name is required")
    val firstName: String,
    
    @NotBlank(message = "Last name is required")
    val lastName: String,
    
    val addressLine1: String? = null,
    
    val addressLine2: String? = null,
    
    val city: String? = null,
    
    val state: String? = null,
    
    val country: String? = null,

    val zipCode: String? = null,
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    val email: String,
    
    @NotBlank(message = "Phone is required")
    val phone: String
)

data class BookingPaymentRequest(
    @Valid
    val bookingData: BookingRequest,
    
    @Valid
    val paymentData: PaymentRequest,
    val holdId: Long? = null,
    val recaptcha: RecaptchaPayload? = null
)

data class BookingResponse(
    val id: Long,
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
    val status: String,
    val createdAt: String,
    val updatedAt: String
)

data class BookingPaymentResponse(
    val bookingId: Long,
    val payment: PaymentResponse,
    val confirmationNumber: String
)

data class BookingListResponse(
    val bookings: List<BookingResponse>,
    val totalCount: Int,
    val page: Int,
    val pageSize: Int
)
