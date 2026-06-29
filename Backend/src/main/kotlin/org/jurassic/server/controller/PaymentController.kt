package org.jurassic.server.controller

import org.jurassic.server.dto.PaymentRequest
import org.jurassic.server.dto.PaymentResponse
import org.jurassic.server.dto.PaymentListResponse
import org.jurassic.server.dto.RefundRequest
import org.jurassic.server.dto.RefundResponse
import org.jurassic.server.dto.PaymentTokenRequest
import org.jurassic.server.dto.PaymentTokenResponse
import org.jurassic.server.dto.QuickBooksChargeRequest
import org.jurassic.server.dto.QuickBooksCardTokenRequest

import org.jurassic.server.service.QuickBooksService
import org.jurassic.server.service.RecaptchaService
import org.jurassic.server.service.AnalyticsService
import org.jurassic.server.security.CustomUserDetails
import org.springframework.http.ResponseEntity
import org.springframework.security.core.Authentication
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.*
import org.springframework.validation.annotation.Validated
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.CrossOrigin
import org.slf4j.LoggerFactory
import org.jurassic.server.dto.QuickBooksContext
import org.jurassic.server.exception.ExpiredAccessTokenException
import org.jurassic.server.exception.ExpiredRefreshTokenException
import org.jurassic.server.exception.InvalidGrantException
import org.jurassic.server.exception.QuickBooksOAuthException
import org.jurassic.server.dto.QuickBooksDeviceInfo

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = ["*"])
@Validated
class PaymentController(
    private val quickBooksService: QuickBooksService,
    private val recaptchaService: RecaptchaService,
    private val analyticsService: AnalyticsService
) {
    
    private val logger = LoggerFactory.getLogger(PaymentController::class.java)
    
    @PostMapping("/tokens")
    suspend fun createPaymentToken(
        @RequestParam realmId: String,
        @Valid @RequestBody tokenRequest: QuickBooksCardTokenRequest
    ): ResponseEntity<Any> {
        logger.info("Received QuickBooks card token creation request for realm: $realmId")
        
        return try {
            val tokenResponse = quickBooksService.createCardToken(realmId, tokenRequest)
            ResponseEntity.ok(tokenResponse)
        } catch (e: ExpiredAccessTokenException) {
            logger.error("Access token expired for realm: $realmId")
            ResponseEntity.status(401).body(mapOf(
                "error" to "Auth Error Access",
                "message" to "Access token has expired. Please refresh your session.",
                "realmId" to realmId,
                "errorCode" to "TOKEN_EXPIRED",
                "timestamp" to System.currentTimeMillis()
            ))
        } catch (e: ExpiredRefreshTokenException) {
            logger.error("Refresh token expired for realm: $realmId")
            ResponseEntity.status(401).body(mapOf(
                "error" to "Auth Error Refresh",
                "message" to "Refresh token has expired. Please re-authenticate with QuickBooks.",
                "realmId" to realmId,
                "errorCode" to "REFRESH_TOKEN_EXPIRED",
                "timestamp" to System.currentTimeMillis()
            ))
        } catch (e: InvalidGrantException) {
            logger.error("Invalid grant for realm: $realmId")
            ResponseEntity.status(401).body(mapOf(
                "error" to "Auth Error Grant",
                "message" to "Invalid grant. Please re-authorize your QuickBooks connection.",
                "realmId" to realmId,
                "errorCode" to "INVALID_GRANT",
                "timestamp" to System.currentTimeMillis()
            ))
        } catch (e: QuickBooksOAuthException) {
            logger.error("QuickBooks OAuth error for realm: $realmId")
            ResponseEntity.status(401).body(mapOf(
                "error" to "QuickBooks OAuth Error",
                "message" to (e.message ?: "QuickBooks authentication failed"),
                "realmId" to realmId,
                "errorCode" to e.errorCode,
                "timestamp" to System.currentTimeMillis()
            ))
        } catch (e: Exception) {
            logger.error("Error creating QuickBooks card token: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "QuickBooks card token creation failed",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @PostMapping
    suspend fun createPayment(@Valid @RequestBody paymentRequest: PaymentRequest): ResponseEntity<Any> {
        logger.info("Received payment creation request for amount: ${paymentRequest.amount} ${paymentRequest.currency}")
        // reCAPTCHA verification
        val recaptchaToken = paymentRequest.recaptcha?.recaptchaToken
        val recaptchaAction = paymentRequest.recaptcha?.recaptchaAction ?: "payment"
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
            logger.warn("No authenticated user found for payment creation")
            null
        }
        
        logger.info("User ID for payment: $userId")
        
        return try {
            // Get connected QuickBooks realmId (this would come from the payment request or user context)
            // For now, using a placeholder - in production this should come from the request or user settings
            val realmId = paymentRequest.realmId ?: "default-realm"

            // Resolve token: prefer provided paymentToken, otherwise create from card
            val tokenValue = paymentRequest.paymentToken ?: run {
                val card = paymentRequest.card ?: throw IllegalArgumentException("Either paymentToken or card must be provided")
                val tokenResponse = quickBooksService.createCardToken(
                    realmId,
                    QuickBooksCardTokenRequest(
                        card = card
                    )
                )
                tokenResponse.value
            }

            // Create charge using the token
            val chargeRequest = QuickBooksChargeRequest(
                amount = paymentRequest.amount.toString(),
                currency = paymentRequest.currency,
                token = tokenValue,
                description = paymentRequest.description ?: "Jurassic Jewels Booking Payment",
                context = paymentRequest.context?.let { ctx ->
                    QuickBooksContext(
                        mobile = ctx.mobile,
                        isEcommerce = ctx.isEcommerce,
                        deviceInfo = ctx.deviceInfo?.let { di ->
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
                }
            )

            val chargeResult = quickBooksService.createCharge(realmId, chargeRequest)
            
            val paymentResponse = PaymentResponse(
                id = chargeResult.charge.id,
                amount = chargeResult.charge.amount.toDouble(),
                currency = chargeResult.charge.currency,
                status = chargeResult.charge.status,
                description = chargeResult.charge.description,
                createdAt = chargeResult.charge.created,
                intuitTid = chargeResult.intuitTid
            )
            
            // Send GA4 purchase event (best-effort, non-blocking)
            try {
                val clientId = (paymentRequest.metadata?.get("ga_client_id")
                    ?: paymentRequest.metadata?.get("client_id")
                    ?: "server-${'$'}{paymentResponse.id}")
                val items = listOf(
                    mapOf(
                        "item_id" to "payment",
                        "item_name" to (paymentRequest.description ?: "Payment"),
                        "quantity" to 1,
                        "price" to paymentResponse.amount
                    )
                )
                analyticsService.sendPurchase(
                    clientId = clientId,
                    userId = userId?.toString(),
                    transactionId = paymentResponse.id,
                    value = paymentResponse.amount,
                    currency = paymentResponse.currency,
                    items = items,
                    additionalParams = mapOf(
                        "coupon" to (paymentRequest.metadata?.get("coupon") ?: null),
                        "affiliation" to "Jurassic Jewels",
                        "payment_type" to (paymentRequest.paymentMethod ?: "card")
                    )
                )
            } catch (_: Exception) { }

            ResponseEntity.ok(paymentResponse)
        } catch (e: ExpiredAccessTokenException) {
            logger.error("Access token expired during payment creation")
            ResponseEntity.status(401).body(mapOf(
                "error" to "Auth Error Access",
                "message" to "Access token has expired. Please refresh your session.",
                "errorCode" to "TOKEN_EXPIRED",
                "timestamp" to System.currentTimeMillis()
            ))
        } catch (e: ExpiredRefreshTokenException) {
            logger.error("Refresh token expired during payment creation")
            ResponseEntity.status(401).body(mapOf(
                "error" to "Auth Error Refresh",
                "message" to "Refresh token has expired. Please re-authenticate with QuickBooks.",
                "errorCode" to "REFRESH_TOKEN_EXPIRED",
                "timestamp" to System.currentTimeMillis()
            ))
        } catch (e: InvalidGrantException) {
            logger.error("Invalid grant during payment creation")
            ResponseEntity.status(401).body(mapOf(
                "error" to "Auth Error Grant",
                "message" to "Invalid grant. Please re-authorize your QuickBooks connection.",
                "errorCode" to "INVALID_GRANT",
                "timestamp" to System.currentTimeMillis()
            ))
        } catch (e: QuickBooksOAuthException) {
            logger.error("QuickBooks OAuth error during payment creation")
            ResponseEntity.status(401).body(mapOf(
                "error" to "QuickBooks OAuth Error",
                "message" to (e.message ?: "QuickBooks authentication failed"),
                "errorCode" to e.errorCode,
                "timestamp" to System.currentTimeMillis()
            ))
        } catch (e: Exception) {
            logger.error("Error creating payment: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Payment creation failed",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/{paymentId}")
    suspend fun getPayment(
        @PathVariable paymentId: String,
        @RequestParam realmId: String
    ): ResponseEntity<Any> {
        logger.info("Received request to retrieve QuickBooks payment with ID: $paymentId")
        
        return try {
            val chargeResult = quickBooksService.getCharge(realmId, paymentId)
            
            // Convert QuickBooks response to our PaymentResponse format
            val paymentResponse = PaymentResponse(
                id = chargeResult.charge.id,
                amount = chargeResult.charge.amount.toDouble(),
                currency = chargeResult.charge.currency,
                status = chargeResult.charge.status,
                description = chargeResult.charge.description,
                createdAt = chargeResult.charge.created,
                intuitTid = chargeResult.intuitTid
            )
            
            ResponseEntity.ok(paymentResponse)
        } catch (e: Exception) {
            logger.error("Error retrieving QuickBooks payment: ${e.message}", e)
            ResponseEntity.status(404).body(mapOf(
                "error" to "QuickBooks payment not found",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping
    fun listPayments(
        @RequestParam(defaultValue = "10") limit: Int,
        @RequestParam(defaultValue = "0") offset: Int
    ): ResponseEntity<Any> {
        logger.info("Received request to list QuickBooks payments - limit: $limit, offset: $offset")
        
        return try {
            // QuickBooks doesn't have a direct list payments endpoint in the same way
            // This would need to be implemented differently, perhaps by storing payment records in our database
            ResponseEntity.ok(mapOf(
                "message" to "QuickBooks payments listing not implemented",
                "note" to "Payments are managed through QuickBooks directly"
            ))
        } catch (e: Exception) {
            logger.error("Error listing QuickBooks payments: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "Failed to list QuickBooks payments",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @PostMapping("/{paymentId}/void")
    suspend fun voidPayment(
        @PathVariable paymentId: String,
        @RequestParam realmId: String
    ): ResponseEntity<Any> {
        logger.info("Received request to void QuickBooks payment with ID: $paymentId")
        
        return try {
            val result = quickBooksService.voidCharge(realmId, paymentId)
            ResponseEntity.ok(mapOf(
                "status" to "voided",
                "paymentId" to paymentId,
                "intuitTid" to result.intuitTid,
                "providerResponse" to result.body
            ))
        } catch (e: Exception) {
            logger.error("Error voiding QuickBooks payment: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "QuickBooks payment void failed",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }

    @PostMapping("/{paymentId}/refund")
    suspend fun refundPayment(
        @PathVariable paymentId: String,
        @RequestParam realmId: String,
        @RequestParam(required = false) amount: String?,
        @RequestParam(required = false) description: String?
    ): ResponseEntity<Any> {
        logger.info("Received request to refund QuickBooks payment with ID: $paymentId amount: ${amount ?: "FULL"}")
        
        return try {
            val result = quickBooksService.refundCharge(realmId, paymentId, amount, description)
            ResponseEntity.ok(mapOf(
                "status" to "refunded",
                "paymentId" to paymentId,
                "amount" to amount,
                "intuitTid" to result.intuitTid,
                "providerResponse" to result.body
            ))
        } catch (e: Exception) {
            logger.error("Error refunding QuickBooks payment: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "QuickBooks payment refund failed",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }

    @PostMapping("/refund")
    fun refundPayment(@Valid @RequestBody refundRequest: RefundRequest): ResponseEntity<Any> {
        logger.info("Received QuickBooks refund request for payment ID: ${refundRequest.paymentId}")
        
        return try {
            // QuickBooks refund functionality would need to be implemented
            // For now, return a placeholder response
            ResponseEntity.ok(mapOf(
                "message" to "QuickBooks refund functionality not implemented",
                "note" to "Refunds should be processed through QuickBooks directly"
            ))
        } catch (e: Exception) {
            logger.error("Error processing QuickBooks refund: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "error" to "QuickBooks refund processing failed",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/refunds/{refundId}")
    fun getRefund(@PathVariable refundId: String): ResponseEntity<Any> {
        logger.info("Received request to retrieve QuickBooks refund with ID: $refundId")
        
        return try {
            // QuickBooks refund retrieval would need to be implemented
            ResponseEntity.ok(mapOf(
                "message" to "QuickBooks refund retrieval not implemented",
                "note" to "Refunds should be managed through QuickBooks directly"
            ))
        } catch (e: Exception) {
            logger.error("Error retrieving QuickBooks refund: ${e.message}", e)
            ResponseEntity.status(404).body(mapOf(
                "error" to "QuickBooks refund not found",
                "message" to (e.message ?: "Unknown error occurred"),
                "timestamp" to System.currentTimeMillis()
            ))
        }
    }
    
    @GetMapping("/health")
    fun healthCheck(): ResponseEntity<Any> {
        return ResponseEntity.ok(mapOf(
            "status" to "HEALTHY",
            "service" to "QuickBooks Payment Service",
            "environment" to "direct-payment-only",
            "timestamp" to System.currentTimeMillis()
        ))
    }
}
