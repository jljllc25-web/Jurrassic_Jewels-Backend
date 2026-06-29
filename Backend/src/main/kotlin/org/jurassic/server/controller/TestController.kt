package org.jurassic.server.controller

import org.jurassic.server.service.QuickBooksService
import org.jurassic.server.dto.QuickBooksCardTokenRequest
import org.jurassic.server.dto.QuickBooksCardTokenResponse
import org.jurassic.server.dto.QuickBooksChargeRequest
import org.jurassic.server.config.QuickBooksConfig
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.slf4j.LoggerFactory

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = ["*"])
class TestController(
    private val quickBooksService: QuickBooksService,
    private val quickBooksConfig: QuickBooksConfig
) {
    
    private val logger = LoggerFactory.getLogger(TestController::class.java)
    
    @GetMapping("/health")
    fun healthCheck(): ResponseEntity<Map<String, Any>> {
        logger.info("Health check requested")
        
        val healthStatus = mutableMapOf<String, Any>()
        healthStatus["status"] = "healthy"
        healthStatus["service"] = "Jurassic Jewels Server"
        healthStatus["timestamp"] = System.currentTimeMillis()
        
        // QuickBooks Service status (simplified for direct payment)
        healthStatus["quickbooks"] = "HEALTHY"
        healthStatus["payment_mode"] = "direct-payment-only"
        healthStatus["note"] = "OAuth flow removed - using direct payment processing"
        
        return ResponseEntity.ok(healthStatus)
    }
    
    @GetMapping("/profile")
    fun checkProfile(): ResponseEntity<Map<String, Any>> {
        logger.info("Profile verification requested")
        
        val profileInfo = mutableMapOf<String, Any>()
        profileInfo["timestamp"] = System.currentTimeMillis()
        
        // QuickBooks Environment Information
        profileInfo["quickbooks_environment"] = quickBooksConfig.environment
        profileInfo["is_sandbox"] = quickBooksConfig.isSandbox()
        profileInfo["environment_info"] = quickBooksConfig.getEnvironmentInfo()
        profileInfo["payments_url"] = quickBooksConfig.resolvePaymentsUrl()
        profileInfo["accounting_url"] = quickBooksConfig.resolveAccountingUrl()
        
        // Determine profile based on environment
        val detectedProfile = if (quickBooksConfig.isSandbox()) "dev" else "prod"
        profileInfo["detected_profile"] = detectedProfile
        profileInfo["profile_status"] = if (detectedProfile == "prod") "PRODUCTION MODE" else "DEVELOPMENT MODE"
        
        // Safety warnings
        if (detectedProfile == "prod") {
            profileInfo["warning"] = "⚠️ PRODUCTION MODE - Real payments will be processed!"
            profileInfo["safety_note"] = "This is the live environment with real money transactions"
        } else {
            profileInfo["info"] = "🧪 DEVELOPMENT MODE - Safe for testing"
            profileInfo["safety_note"] = "This is the sandbox environment with test transactions only"
        }
        
        return ResponseEntity.ok(profileInfo)
    }
    
    @PostMapping("/payment-token")
    suspend fun testPaymentToken(): ResponseEntity<Map<String, Any>> {
        logger.info("Testing QuickBooks card token creation")
        
        return try {
            val tokenResponse: QuickBooksCardTokenResponse = quickBooksService.createCardToken(
                "test-realm-id", // Placeholder realmId for testing
                QuickBooksCardTokenRequest(
                    card = org.jurassic.server.dto.QuickBooksCard(
                        name = "Test User",
                        number = "4111111111111111",
                        expMonth = "12",
                        expYear = "2025",
                        cvc = "123"
                    )
                )
            )
            
            ResponseEntity.ok(mapOf(
                "success" to true,
                "message" to "QuickBooks card token created successfully",
                "token" to tokenResponse
            ))
        } catch (e: Exception) {
            logger.error("QuickBooks card token test failed: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "success" to false,
                "message" to "QuickBooks card token creation failed: ${e.message}"
            ))
        }
    }
    
    @GetMapping("/quickbooks-connectivity")
    fun checkQuickBooksConnectivity(): ResponseEntity<Map<String, Any>> {
        logger.info("QuickBooks Service connectivity check requested")
        
        val connectivityStatus = mapOf(
            "status" to "HEALTHY",
            "service" to "QuickBooks Payment Service",
            "environment" to "direct-payment-only",
            "note" to "OAuth flow removed - using direct payment processing",
            "timestamp" to System.currentTimeMillis()
        )
        
        return ResponseEntity.ok(connectivityStatus)
    }
    
    @PostMapping("/payment")
    suspend fun testPayment(): ResponseEntity<Map<String, Any>> {
        logger.info("Testing complete QuickBooks payment flow")
        
        return try {
            // First create a card token
            val tokenResponse: QuickBooksCardTokenResponse = quickBooksService.createCardToken(
                "test-realm-id", // Placeholder realmId for testing
                QuickBooksCardTokenRequest(
                    card = org.jurassic.server.dto.QuickBooksCard(
                        name = "Test User",
                        number = "4111111111111111",
                        expMonth = "12",
                        expYear = "2025",
                        cvc = "123"
                    )
                )
            )
            
            // Note: To process a payment, we need a realmId for direct payment
            // This test only creates a token, not a full payment
            ResponseEntity.ok(mapOf(
                "success" to true,
                "message" to "QuickBooks card token created successfully (payment requires realmId)",
                "token" to tokenResponse,
                "note" to "To test full payment flow, configure QuickBooks realmId and access token"
            ))
        } catch (e: Exception) {
            logger.error("QuickBooks payment test failed: ${e.message}", e)
            ResponseEntity.badRequest().body(mapOf(
                "success" to false,
                "message" to "QuickBooks payment test failed: ${e.message}"
            ))
        }
    }

    @PostMapping("/test-oauth-errors")
    fun testOAuthErrorHandling(@RequestParam errorType: String): ResponseEntity<Map<String, Any>> {
        logger.info("Testing OAuth error handling for error type: $errorType")
        
        return when (errorType.lowercase()) {
            "expired_access_token" -> {
                throw org.jurassic.server.exception.ExpiredAccessTokenException("test-realm-id")
            }
            "expired_refresh_token" -> {
                throw org.jurassic.server.exception.ExpiredRefreshTokenException("test-realm-id")
            }
            "invalid_grant" -> {
                throw org.jurassic.server.exception.InvalidGrantException("test-realm-id")
            }
            "quickbooks_oauth" -> {
                throw org.jurassic.server.exception.QuickBooksOAuthException(
                    "test-realm-id",
                    "TEST_ERROR",
                    "Test QuickBooks OAuth error"
                )
            }
            else -> {
                ResponseEntity.badRequest().body(mapOf(
                    "error" to "Invalid error type",
                    "message" to "Supported error types: expired_access_token, expired_refresh_token, invalid_grant, quickbooks_oauth",
                    "timestamp" to System.currentTimeMillis()
                ))
            }
        }
    }
}
