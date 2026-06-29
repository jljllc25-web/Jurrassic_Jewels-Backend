package org.jurassic.server.dto

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal

// OAuth DTOs removed - not needed for direct payment

// Tokenization DTOs
data class QuickBooksCardTokenRequest(
    val card: QuickBooksCard
)

data class QuickBooksCard(
    val name: String,
    val number: String,
    val expMonth: String,
    val expYear: String,
    val cvc: String,
    val address: QuickBooksAddress? = null
)

data class QuickBooksAddress(
    val postalCode: String? = null,
    val country: String? = null,
    val region: String? = null,
    val streetAddress: String? = null,
    val city: String? = null
)

data class QuickBooksCardTokenResponse(
    val value: String
)

// Charge DTOs
data class QuickBooksChargeRequest(
    val amount: String,
    val currency: String = "USD",
    val token: String,
    val context: QuickBooksContext? = null,
    val description: String? = null
)

data class QuickBooksContext(
    val mobile: Boolean = false,
    val isEcommerce: Boolean = true,
    val deviceInfo: QuickBooksDeviceInfo? = null
)

data class QuickBooksDeviceInfo(
    val ipAddress: String? = null,
    val deviceId: String? = null,
    val type: String? = null,
    val macAddress: String? = null,
    val latitude: String? = null,
    val longitude: String? = null,
    val phoneNumber: String? = null
)

data class QuickBooksChargeResponse(
    val id: String,
    val status: String,
    val amount: String,
    val currency: String,
    val description: String?,
    val context: QuickBooksContext?,
    val card: QuickBooksCardInfo?,
    val created: String,
    val updated: String?
)

data class QuickBooksCardInfo(
    val name: String?,
    val maskedNumber: String?,
    val cardType: String?,
    val expMonth: String?,
    val expYear: String?
)

// Wrapper to include Intuit transaction id from response headers
data class QuickBooksChargeResult(
    val charge: QuickBooksChargeResponse,
    val intuitTid: String?
)

// Generic operation result wrapper for refund/void operations
data class QuickBooksOperationResult(
    val body: Map<String, Any>,
    val intuitTid: String?
)

// Webhook DTOs removed - not needed for direct payment

// Merchant DTOs removed - not needed for direct payment
