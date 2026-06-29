package org.jurassic.server.dto

import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.AssertTrue

data class PaymentRequest(
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    val amount: Double,
    
    @NotBlank(message = "Currency is required")
    val currency: String = "USD",
    
    // Either paymentToken OR card must be provided
    val paymentToken: String? = null,
    val card: QuickBooksCard? = null,
    
    val description: String? = null,
    
    val paymentMethod: String? = null,
    
    val customerId: String? = null,
    
    val metadata: Map<String, String>? = null,
    
    // QuickBooks specific fields
    val realmId: String? = null,
    
    val capture: Boolean = true,
    
    val context: PaymentContext? = null,
    val recaptcha: RecaptchaPayload? = null
) {
    @AssertTrue(message = "Either paymentToken or card must be provided")
    fun isCardOrTokenProvided(): Boolean = (paymentToken != null) || (card != null)
}

// Optional reCAPTCHA token for fraud prevention
data class RecaptchaPayload(
    val recaptchaToken: String? = null,
    val recaptchaAction: String? = null
)

data class PaymentContext(
    val mobile: Boolean = false,
    val isEcommerce: Boolean = true,
    val deviceInfo: PaymentDeviceInfo? = null
)

// Device info structure matching QuickBooks expectations

data class PaymentDeviceInfo(
    val ipAddress: String? = null,
    val deviceId: String? = null,
    val type: String? = null,
    val macAddress: String? = null,
    val latitude: String? = null,
    val longitude: String? = null,
    val phoneNumber: String? = null
)

data class PaymentResponse(
    val id: String,
    val amount: Double,
    val currency: String,
    val status: String,
    val description: String?,
    val createdAt: String,
    val intuitTid: String? = null
)

data class PaymentListResponse(
    val payments: List<PaymentResponse>,
    val total: Int,
    val limit: Int,
    val offset: Int
)

data class RefundRequest(
    @NotNull(message = "Payment ID is required")
    val paymentId: String,
    
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    val amount: Double,
    
    val description: String? = null
)

data class RefundResponse(
    val id: String,
    val paymentId: String,
    val amount: Double,
    val currency: String,
    val status: String,
    val description: String?,
    val createdAt: String
)

// Payment token creation DTOs
data class PaymentTokenRequest(
    @NotNull(message = "Card number is required")
    val cardNumber: String,
    
    @NotNull(message = "Expiration month is required")
    val expirationMonth: String,
    
    @NotNull(message = "Expiration year is required")
    val expirationYear: String,
    
    @NotNull(message = "CVV is required")
    val cvv: String,
    
    val name: String? = null,
    
    val address: Address? = null
)

data class Address(
    val line1: String? = null,
    val line2: String? = null,
    val city: String? = null,
    val state: String? = null,
    val postalCode: String? = null,
    val country: String? = null
)

data class PaymentTokenResponse(
    val value: String, // The payment token
    val nameOnAcct: String?,
    val acctNum: String?, // Masked account number
    val cardType: String?,
    val expMonth: String?,
    val expYear: String?
)
