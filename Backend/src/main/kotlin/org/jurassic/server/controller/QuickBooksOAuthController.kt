package org.jurassic.server.controller

import org.jurassic.server.dto.QuickBooksOAuthResponse
import org.jurassic.server.dto.QuickBooksTokenResponse
import org.jurassic.server.service.QuickBooksOAuthService
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.beans.factory.annotation.Value
import org.springframework.web.bind.annotation.*
import org.springframework.web.servlet.view.RedirectView
import java.net.URLEncoder
import java.util.*

@RestController
@RequestMapping("/api/quickbooks/oauth")
@CrossOrigin(origins = ["*"])
class QuickBooksOAuthController(
    private val quickBooksOAuthService: QuickBooksOAuthService
) {
    @Value("\${frontend.base-url:http://localhost:3000}")
    private lateinit var frontendBaseUrl: String

    
    private val logger = LoggerFactory.getLogger(QuickBooksOAuthController::class.java)
    
    @GetMapping("/connect")
    fun connectToQuickBooks(): RedirectView {
        logger.info("Initiating QuickBooks OAuth connection")
        
        val clientId = quickBooksOAuthService.getClientId()
        val redirectUri = quickBooksOAuthService.getRedirectUri()
        
        logger.info("Client ID: $clientId")
        logger.info("Redirect URI: $redirectUri")
        
        if (clientId.isBlank()) {
            logger.error("QuickBooks Client ID is empty! Check configuration.")
            throw RuntimeException("QuickBooks Client ID is not configured")
        }
        
        val scopes = "com.intuit.quickbooks.payment com.intuit.quickbooks.accounting"
        val state = UUID.randomUUID().toString()
        
        // Store state for security validation
        quickBooksOAuthService.storeOAuthState(state)
        
        val authUrl = "https://appcenter.intuit.com/connect/oauth2" +
            "?client_id=$clientId" +
            "&response_type=code" +
            "&scope=$scopes" +
            "&redirect_uri=${URLEncoder.encode(redirectUri, "UTF-8")}" +
            "&state=$state"
        
        logger.info("Redirecting to QuickBooks OAuth: $authUrl")
        return RedirectView(authUrl)
    }
    
    @GetMapping("/callback")
    suspend fun handleOAuthCallback(
        @RequestParam code: String,
        @RequestParam realmId: String,
        @RequestParam state: String
    ): Any {
        logger.info("Received OAuth callback - code: $code, realmId: $realmId, state: $state")
        logger.info("Code length: ${code.length}, RealmId length: ${realmId.length}, State length: ${state.length}")
        
        try {
            // Check if authorization code has already been used
            logger.info("Checking if authorization code has been used: ${code.take(10)}...")
            if (quickBooksOAuthService.isAuthCodeUsed(code)) {
                logger.warn("Authorization code has already been used: ${code.take(10)}... Treating as success for UX")
                val url = buildRedirectUrl(
                    success = true,
                    message = "QuickBooks connected successfully",
                    realmId = realmId
                )
                return RedirectView(url)
            }
            logger.info("Authorization code is valid and not used")
            
            // Validate state parameter
            logger.info("Validating OAuth state: ${state.take(10)}...")
            val stateValid = quickBooksOAuthService.validateOAuthState(state)
            logger.info("OAuth state validation result: $stateValid")
            
            if (!stateValid) {
                logger.error("Invalid OAuth state parameter: ${state.take(10)}...")
                val url = buildRedirectUrl(success = false, message = "Invalid OAuth state parameter", realmId = null)
                return RedirectView(url)
            }
            logger.info("OAuth state validation passed")
            
            // Mark authorization code as used before processing
            quickBooksOAuthService.markAuthCodeAsUsed(code)
            logger.info("Authorization code marked as used")
            
            // Exchange authorization code for tokens
            logger.info("Starting token exchange for realm: $realmId")
            val tokenResponse = quickBooksOAuthService.exchangeCodeForTokens(code, realmId)
            logger.info("Token exchange completed successfully")
            
            // Save tokens securely
            quickBooksOAuthService.saveMerchantTokens(realmId, tokenResponse.accessToken, tokenResponse.refreshToken)
            
            logger.info("QuickBooks OAuth completed successfully for realm: $realmId")
            val url = buildRedirectUrl(
                success = true,
                message = "QuickBooks connected successfully",
                realmId = realmId
            )
            return RedirectView(url)
            
        } catch (e: Exception) {
            logger.error("OAuth callback failed: ${e.message}", e)
            val url = buildRedirectUrl(success = false, message = "OAuth callback failed: ${e.message}", realmId = null)
            return RedirectView(url)
        }
    }

    private fun buildRedirectUrl(success: Boolean, message: String, realmId: String?): String {
        val encodedMessage = URLEncoder.encode(message, "UTF-8")
        val realmPart = realmId?.let { "&realmId=" + URLEncoder.encode(it, "UTF-8") } ?: ""
        return "$frontendBaseUrl/admin?tab=merchant&success=$success&message=$encodedMessage$realmPart"
    }
    
    @GetMapping("/status")
    fun getOAuthStatus(): ResponseEntity<org.jurassic.server.dto.QuickBooksOAuthStatus> {
        logger.info("Checking QuickBooks OAuth status")
        
        return try {
            val status = quickBooksOAuthService.getOAuthStatus()
            ResponseEntity.ok(status)
        } catch (e: Exception) {
            logger.error("Failed to get OAuth status: ${e.message}", e)
            ResponseEntity.ok(org.jurassic.server.dto.QuickBooksOAuthStatus(
                isConnected = false,
                message = "Failed to load OAuth status: ${e.message}"
            ))
        }
    }
    
    @GetMapping("/config")
    fun getConfig(): ResponseEntity<Map<String, Any>> {
        logger.info("Checking QuickBooks configuration")
        
        val config = mapOf<String, Any>(
            "clientId" to quickBooksOAuthService.getClientId(),
            "redirectUri" to quickBooksOAuthService.getRedirectUri(),
            "environment" to "sandbox",
            "clientSecretLength" to quickBooksOAuthService.getClientSecret().length,
            "clientSecretMasked" to "*".repeat(quickBooksOAuthService.getClientSecret().length)
        )
        
        return ResponseEntity.ok(config)
    }
    
    @PostMapping("/refresh")
    suspend fun refreshAccessToken(@RequestBody request: Map<String, String>): ResponseEntity<org.jurassic.server.dto.QuickBooksRefreshResponse> {
        val realmId = request["realmId"] ?: throw IllegalArgumentException("realmId is required")
        logger.info("Refreshing access token for realm: $realmId")
        
        try {
            logger.info("Calling refreshAccessToken service method for realm: $realmId")
            val tokenResponse = quickBooksOAuthService.refreshAccessToken(realmId)
            logger.info("Successfully refreshed token for realm: $realmId")
            
            // Get updated status after refresh
            val updatedStatus = quickBooksOAuthService.getOAuthStatus()
            
            return ResponseEntity.ok(org.jurassic.server.dto.QuickBooksRefreshResponse(
                success = true,
                message = "Access token refreshed successfully",
                status = updatedStatus
            ))
        } catch (e: Exception) {
            logger.error("Token refresh failed for realm $realmId: ${e.message}", e)
            return ResponseEntity.status(500).body(
                org.jurassic.server.dto.QuickBooksRefreshResponse(
                    success = false,
                    message = "Token refresh failed: ${e.message}"
                )
            )
        }
    }
    
    @DeleteMapping("/disconnect")
    fun disconnectQuickBooks(@RequestParam realmId: String): ResponseEntity<org.jurassic.server.dto.QuickBooksRefreshResponse> {
        logger.info("Disconnecting QuickBooks for realm: $realmId")
        
        try {
            quickBooksOAuthService.removeMerchantTokens(realmId)
            
            // Get updated status after disconnect (best-effort, avoid failing the whole request)
            val updatedStatus = try {
                quickBooksOAuthService.getOAuthStatus()
            } catch (e: Exception) {
                logger.warn("Failed to load OAuth status after disconnect: ${e.message}", e)
                org.jurassic.server.dto.QuickBooksOAuthStatus(
                    isConnected = false,
                    message = "QuickBooks disconnected"
                )
            }
            
            return ResponseEntity.ok(org.jurassic.server.dto.QuickBooksRefreshResponse(
                success = true,
                message = "QuickBooks disconnected successfully",
                status = updatedStatus
            ))
        } catch (e: Exception) {
            logger.error("Disconnect failed: ${e.message}", e)
            return ResponseEntity.badRequest().body(org.jurassic.server.dto.QuickBooksRefreshResponse(
                success = false,
                message = "Disconnect failed: ${e.message}"
            ))
        }
    }
    
    @PostMapping("/cleanup")
    fun cleanupInvalidTokens(): ResponseEntity<Map<String, Any>> {
        logger.info("Cleaning up invalid QuickBooks tokens")
        
        try {
            val merchants = quickBooksOAuthService.getAllMerchants()
            var cleanedCount = 0
            
            merchants.forEach { merchant ->
                if (merchant.createdAt <= 0L || merchant.expiresAt <= 0L) {
                    logger.info("Removing invalid tokens for realm: ${merchant.realmId}")
                    quickBooksOAuthService.removeMerchantTokens(merchant.realmId)
                    cleanedCount++
                }
            }
            
            return ResponseEntity.ok(mapOf(
                "success" to true,
                "message" to "Cleaned up $cleanedCount invalid tokens",
                "cleanedCount" to cleanedCount
            ))
        } catch (e: Exception) {
            logger.error("Cleanup failed: ${e.message}", e)
            return ResponseEntity.badRequest().body(mapOf(
                "success" to false,
                "message" to "Cleanup failed: ${e.message}"
            ))
        }
    }
    
    @PostMapping("/refresh/auto")
    suspend fun triggerAutoRefresh(): ResponseEntity<Map<String, Any>> {
        logger.info("Manually triggering auto-refresh of QuickBooks tokens")
        
        return try {
            val status = quickBooksOAuthService.getOAuthStatus()
            
            if (status.isConnected && status.needsRefresh && status.realmId != null) {
                logger.info("Auto-refreshing token for realm: ${status.realmId}")
                
                try {
                    quickBooksOAuthService.refreshAccessToken(status.realmId)
                    logger.info("Successfully auto-refreshed token for realm: ${status.realmId}")
                    
                    return ResponseEntity.ok(mapOf(
                        "success" to true,
                        "message" to "Token auto-refreshed successfully",
                        "realmId" to status.realmId
                    ))
                } catch (e: Exception) {
                    logger.error("Failed to auto-refresh token for realm ${status.realmId}: ${e.message}", e)
                    return ResponseEntity.status(500).body(mapOf(
                        "success" to false,
                        "message" to "Auto-refresh failed: ${e.message}"
                    ))
                }
            } else {
                return ResponseEntity.ok(mapOf(
                    "success" to true,
                    "message" to "No tokens need refresh at this time",
                    "needsRefresh" to status.needsRefresh
                ))
            }
        } catch (e: Exception) {
            logger.error("Error during manual auto-refresh: ${e.message}", e)
            return ResponseEntity.status(500).body(mapOf(
                "success" to false,
                "message" to "Auto-refresh check failed: ${e.message}"
            ))
        }
    }
    
    @GetMapping("/refresh/status")
    fun getRefreshStatus(): ResponseEntity<Map<String, Any>> {
        logger.info("Getting QuickBooks token refresh status")
        
        return try {
            val status = quickBooksOAuthService.getOAuthStatus()
            
            val refreshInfo = mapOf<String, Any>(
                "isConnected" to status.isConnected,
                "needsRefresh" to status.needsRefresh,
                "realmId" to (status.realmId ?: ""),
                "lastConnected" to (status.lastConnected ?: ""),
                "tokenExpiresAt" to (status.tokenExpiresAt ?: ""),
                "message" to (status.message ?: ""),
                "autoRefreshEnabled" to true,
                "nextRefreshCheck" to "Every 30 minutes",
                "proactiveRefreshEnabled" to true,
                "proactiveThreshold" to "1 hour before expiry"
            )
            
            ResponseEntity.ok(refreshInfo)
        } catch (e: Exception) {
            logger.error("Failed to get refresh status: ${e.message}", e)
            ResponseEntity.status(500).body(mapOf(
                "error" to "Failed to get refresh status: ${e.message}"
            ))
        }
    }
}
