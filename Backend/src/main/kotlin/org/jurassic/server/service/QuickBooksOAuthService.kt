package org.jurassic.server.service

import kotlinx.coroutines.reactive.awaitSingle
import org.jurassic.server.config.QuickBooksConfig
import org.jurassic.server.entity.QuickBooksMerchantTokens
import org.jurassic.server.dto.QuickBooksOAuthStatus
import org.jurassic.server.dto.QuickBooksTokenResponse
import org.jurassic.server.repository.QuickBooksMerchantRepository
import org.slf4j.LoggerFactory
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.reactive.function.client.WebClientResponseException
import org.springframework.web.reactive.function.client.WebClientRequestException
import java.util.*
import java.util.concurrent.ConcurrentHashMap
import java.util.Base64
import java.util.Date

@Service
class QuickBooksOAuthService(
    private val webClientBuilder: WebClient.Builder,
    private val quickBooksConfig: QuickBooksConfig,
    private val merchantRepository: QuickBooksMerchantRepository
) {
    
    private val logger = LoggerFactory.getLogger(QuickBooksOAuthService::class.java)
    private val webClient = webClientBuilder.build()
    
    // In-memory storage for OAuth state (in production, use Redis or database)
    private val oauthStates = ConcurrentHashMap<String, Long>()
    private val stateExpiryMs = 10 * 60 * 1000L // 10 minutes
    
    // Track used authorization codes to prevent duplicate processing
    private val usedAuthCodes = ConcurrentHashMap<String, Long>()
    private val authCodeExpiryMs = 5 * 60 * 1000L // 5 minutes
    
    // Token encryption service
    private val tokenEncryptionService = TokenEncryptionService()
    
    fun getClientId(): String {
        return quickBooksConfig.clientId
    }
    
    fun getRedirectUri(): String {
        return quickBooksConfig.redirectUri
    }
    
    fun getClientSecret(): String {
        return quickBooksConfig.clientSecret
    }
    
    fun storeOAuthState(state: String) {
        oauthStates[state] = System.currentTimeMillis()
        logger.info("Stored OAuth state: $state")
    }
    
    fun validateOAuthState(state: String): Boolean {
        val timestamp = oauthStates[state]
        if (timestamp == null) {
            logger.warn("OAuth state not found: $state")
            logger.info("Available states: ${oauthStates.keys}")
            
            // For development, allow any state if no states are stored (server restart scenario)
            if (oauthStates.isEmpty()) {
                logger.warn("No OAuth states found - allowing callback (development mode)")
                return true
            }
            return false
        }
        
        val isValid = System.currentTimeMillis() - timestamp < stateExpiryMs
        if (isValid) {
            oauthStates.remove(state) // Clean up used state
            logger.info("OAuth state validated and removed: $state")
        } else {
            logger.warn("OAuth state expired: $state")
        }
        
        return isValid
    }
    
    fun isAuthCodeUsed(authCode: String): Boolean {
        val timestamp = usedAuthCodes[authCode]
        if (timestamp == null) {
            return false
        }
        
        val isExpired = System.currentTimeMillis() - timestamp > authCodeExpiryMs
        if (isExpired) {
            usedAuthCodes.remove(authCode) // Clean up expired code
            return false
        }
        
        return true
    }
    
    fun markAuthCodeAsUsed(authCode: String) {
        usedAuthCodes[authCode] = System.currentTimeMillis()
        logger.info("Marked authorization code as used: $authCode")
    }
    
    suspend fun exchangeCodeForTokens(code: String, realmId: String): QuickBooksTokenResponse {
        logger.info("Exchanging authorization code for tokens")
        
        val tokenUrl = "https://oauth.platform.intuit.com/oauth2/v1/tokens/bearer"
        val redirectUri = getRedirectUri()
        val clientId = getClientId()
        val clientSecret = quickBooksConfig.clientSecret
        
        val body = "grant_type=authorization_code&code=$code&redirect_uri=${java.net.URLEncoder.encode(redirectUri, "UTF-8")}"
        val authHeader = "Basic " + Base64.getEncoder().encodeToString("$clientId:$clientSecret".toByteArray())
        
        logger.info("Token exchange details:")
        logger.info("  Token URL: $tokenUrl")
        logger.info("  Client ID: $clientId")
        logger.info("  Redirect URI: $redirectUri")
        logger.info("  Authorization code: $code")
        logger.info("  Request body: $body")
        
        return try {
            val response = webClient.post()
                .uri(tokenUrl)
                .header(HttpHeaders.AUTHORIZATION, authHeader)
                .header(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(QuickBooksTokenResponse::class.java)
                .awaitSingle()
                
            logger.info("Successfully exchanged code for tokens")
            response
        } catch (e: WebClientResponseException) {
            logger.error("Failed to exchange code for tokens: ${e.responseBodyAsString}")
            logger.error("Response status: ${e.statusCode}")
            logger.error("Response headers: ${e.headers}")
            throw RuntimeException("Token exchange failed: ${e.message}")
        } catch (e: WebClientRequestException) {
            val cause = e.cause
            if (cause is java.net.UnknownHostException || (e.message?.contains("Failed to resolve") == true)) {
                logger.error("DNS resolution failed while calling QuickBooks OAuth endpoint: ${e.message}")
                throw org.jurassic.server.exception.QuickBooksOAuthException(
                    realmId,
                    "DNS_RESOLUTION_FAILED",
                    "Unable to reach Intuit OAuth service (DNS resolution failed). Check internet/firewall and try again."
                )
            }
            logger.error("Request error during token exchange: ${e.message}", e)
            throw org.jurassic.server.exception.QuickBooksOAuthException(
                realmId,
                "REQUEST_FAILED",
                "Request to Intuit OAuth service failed: ${e.message}"
            )
        }
    }
    
    fun saveMerchantTokens(realmId: String, accessToken: String?, refreshToken: String?) {
        if (accessToken == null || refreshToken == null) {
            throw RuntimeException("Access token and refresh token are required")
        }
        
        val expiresAt = System.currentTimeMillis() + (3600 * 1000) // 1 hour from now
        
        // Check if tokens already exist for this realm
        val existingTokens = merchantRepository.findByRealmId(realmId)
        
        val encryptedTokens = if (existingTokens != null) {
            // Update existing tokens
            existingTokens.copy(
                accessToken = tokenEncryptionService.encrypt(accessToken),
                refreshToken = tokenEncryptionService.encrypt(refreshToken),
                expiresAt = expiresAt
            )
        } else {
            // Create new tokens
            QuickBooksMerchantTokens(
                realmId = realmId,
                accessToken = tokenEncryptionService.encrypt(accessToken),
                refreshToken = tokenEncryptionService.encrypt(refreshToken),
                expiresAt = expiresAt,
                createdAt = System.currentTimeMillis()
            )
        }
        
        merchantRepository.save(encryptedTokens)
        logger.info("Saved encrypted tokens for realm: $realmId")
    }
    
    fun getMerchantTokens(realmId: String): QuickBooksMerchantTokens? {
        return merchantRepository.findByRealmId(realmId)
    }
    
    fun getAllMerchants(): List<QuickBooksMerchantTokens> {
        return merchantRepository.findAll()
    }
    
    fun getDecryptedTokens(realmId: String): QuickBooksMerchantTokens? {
        return try {
            merchantRepository.findByRealmId(realmId)?.let { tokens ->
                QuickBooksMerchantTokens(
                    id = tokens.id,
                    realmId = tokens.realmId,
                    accessToken = tokenEncryptionService.decrypt(tokens.accessToken),
                    refreshToken = tokenEncryptionService.decrypt(tokens.refreshToken),
                    expiresAt = tokens.expiresAt,
                    createdAt = tokens.createdAt
                )
            }
        } catch (e: Exception) {
            logger.error("Failed to decrypt tokens for realm $realmId: ${e.message}", e)
            null
        }
    }
    
    suspend fun refreshAccessToken(realmId: String): QuickBooksTokenResponse {
        logger.info("Refreshing access token for realm: $realmId")
        
        // First check if tokens exist in database
        val existingTokens = merchantRepository.findByRealmId(realmId)
        if (existingTokens == null) {
            logger.error("No tokens found in database for realm: $realmId")
            throw RuntimeException("No tokens found for realm: $realmId")
        }
        
        logger.info("Found tokens in database for realm: $realmId")
        
        val tokens = getDecryptedTokens(realmId)
        if (tokens == null) {
            logger.error("Failed to decrypt tokens for realm: $realmId")
            throw RuntimeException("Failed to decrypt tokens for realm: $realmId")
        }
        
        logger.info("Successfully decrypted tokens for realm: $realmId")
        
        val tokenUrl = "https://oauth.platform.intuit.com/oauth2/v1/tokens/bearer"
        val body = "grant_type=refresh_token&refresh_token=${tokens.refreshToken}"
        val authHeader = "Basic " + Base64.getEncoder().encodeToString("${getClientId()}:${quickBooksConfig.clientSecret}".toByteArray())
        
        return try {
            val response = webClient.post()
                .uri(tokenUrl)
                .header(HttpHeaders.AUTHORIZATION, authHeader)
                .header(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(QuickBooksTokenResponse::class.java)
                .awaitSingle()
            
            // Save the new tokens (QuickBooks issues a fresh refresh token)
            if (response.accessToken != null && response.refreshToken != null) {
                saveMerchantTokens(realmId, response.accessToken, response.refreshToken)
            }
            
            logger.info("Successfully refreshed access token for realm: $realmId")
            response
        } catch (e: WebClientResponseException) {
            val responseBody = e.responseBodyAsString
            logger.error("Failed to refresh access token: $responseBody")
            
            // Parse the error response to determine the specific issue
            when (e.statusCode.value()) {
                400 -> {
                    // Bad request - could be invalid grant or expired refresh token
                    if (responseBody.contains("invalid_grant") || responseBody.contains("expired_token")) {
                        logger.error("Refresh token expired for realm: $realmId")
                        throw org.jurassic.server.exception.ExpiredRefreshTokenException(realmId)
                    } else if (responseBody.contains("invalid_client")) {
                        logger.error("Invalid client credentials for realm: $realmId")
                        throw org.jurassic.server.exception.InvalidGrantException(realmId)
                    } else {
                        logger.error("Invalid grant error for realm: $realmId")
                        throw org.jurassic.server.exception.InvalidGrantException(realmId)
                    }
                }
                401 -> {
                    // Unauthorized - client credentials issue
                    logger.error("Client authentication failed for realm: $realmId")
                    throw org.jurassic.server.exception.InvalidGrantException(realmId)
                }
                403 -> {
                    // Forbidden - scope or permission issue
                    logger.error("Insufficient permissions for realm: $realmId")
                    throw org.jurassic.server.exception.InvalidGrantException(realmId)
                }
                else -> {
                    // Other errors
                    throw org.jurassic.server.exception.QuickBooksOAuthException(
                        realmId, 
                        "REFRESH_FAILED", 
                        "Token refresh failed: ${e.message}"
                    )
                }
            }
        } catch (e: Exception) {
            if (e is org.jurassic.server.exception.ExpiredRefreshTokenException ||
                e is org.jurassic.server.exception.InvalidGrantException ||
                e is org.jurassic.server.exception.QuickBooksOAuthException) {
                throw e
            }
            logger.error("Unexpected error during token refresh: ${e.message}", e)
            throw org.jurassic.server.exception.QuickBooksOAuthException(
                realmId, 
                "UNEXPECTED_ERROR", 
                "Unexpected error during token refresh: ${e.message}"
            )
        }
    }
    
    fun getOAuthStatus(): org.jurassic.server.dto.QuickBooksOAuthStatus {
        val merchants = merchantRepository.findAll()
        
        // Clean up any tokens with invalid timestamps (from before the entity fix)
        merchants.forEach { merchant ->
            if (merchant.createdAt <= 0L || merchant.expiresAt <= 0L) {
                logger.warn("Found tokens with invalid timestamps for realm ${merchant.realmId} (createdAt: ${merchant.createdAt}, expiresAt: ${merchant.expiresAt}), removing...")
                merchantRepository.deleteByRealmId(merchant.realmId)
            }
        }
        
        val validMerchants = merchantRepository.findAll()
        
        if (validMerchants.isEmpty()) {
            return org.jurassic.server.dto.QuickBooksOAuthStatus(
                isConnected = false,
                message = "No QuickBooks merchants connected"
            )
        }
        
        return try {
            val merchant = validMerchants.first()
            val tokens = getDecryptedTokens(merchant.realmId)
            
            if (tokens != null) {
                // Validate timestamps before converting to dates
                val lastConnected = if (merchant.createdAt > 0) {
                    try {
                        val date = Date(merchant.createdAt)
                        val formatter = java.text.SimpleDateFormat("MMM dd, yyyy 'at' HH:mm:ss")
                        formatter.format(date)
                    } catch (e: Exception) {
                        logger.warn("Failed to format createdAt timestamp: ${merchant.createdAt}", e)
                        "Unknown"
                    }
                } else {
                    "Unknown"
                }
                
                val tokenExpiresAt = if (merchant.expiresAt > 0) {
                    try {
                        val date = Date(merchant.expiresAt)
                        val formatter = java.text.SimpleDateFormat("MMM dd, yyyy 'at' HH:mm:ss")
                        formatter.format(date)
                    } catch (e: Exception) {
                        logger.warn("Failed to format expiresAt timestamp: ${merchant.expiresAt}", e)
                        "Unknown"
                    }
                } else {
                    "Unknown"
                }
                
                org.jurassic.server.dto.QuickBooksOAuthStatus(
                    isConnected = true,
                    realmId = merchant.realmId,
                    lastConnected = lastConnected,
                    tokenExpiresAt = tokenExpiresAt,
                    needsRefresh = System.currentTimeMillis() > merchant.expiresAt,
                    message = "QuickBooks merchant connected"
                )
            } else {
                org.jurassic.server.dto.QuickBooksOAuthStatus(
                    isConnected = false,
                    message = "QuickBooks tokens are invalid or corrupted"
                )
            }
        } catch (e: Exception) {
            logger.error("Error getting OAuth status: ${e.message}", e)
            org.jurassic.server.dto.QuickBooksOAuthStatus(
                isConnected = false,
                message = "Error loading QuickBooks status: ${e.message}"
            )
        }
    }
    
    @Transactional
    fun removeMerchantTokens(realmId: String) {
        val existing = merchantRepository.findByRealmId(realmId)
        if (existing != null) {
            merchantRepository.delete(existing)
            logger.info("Removed tokens for realm: $realmId")
        } else {
            logger.info("No tokens found for realm: $realmId; nothing to delete")
        }
    }
    
    suspend fun getValidAccessToken(realmId: String): String? {
        val tokens = getMerchantTokens(realmId) ?: return null
        
        // Check if token is expired or about to expire (within 5 minutes)
        val fiveMinutesFromNow = System.currentTimeMillis() + (5 * 60 * 1000)
        
        if (tokens.expiresAt <= fiveMinutesFromNow) {
            logger.info("Access token for realm $realmId is expired or about to expire, refreshing...")
            try {
                val refreshResponse = refreshAccessToken(realmId)
                return refreshResponse.accessToken
            } catch (e: org.jurassic.server.exception.ExpiredRefreshTokenException) {
                logger.error("Refresh token expired for realm $realmId, user needs to re-authenticate")
                throw e
            } catch (e: org.jurassic.server.exception.InvalidGrantException) {
                logger.error("Invalid grant for realm $realmId, user needs to re-authorize")
                throw e
            } catch (e: org.jurassic.server.exception.QuickBooksOAuthException) {
                logger.error("QuickBooks OAuth error for realm $realmId: ${e.message}")
                throw e
            } catch (e: Exception) {
                logger.error("Failed to refresh access token for realm $realmId: ${e.message}")
                throw org.jurassic.server.exception.ExpiredAccessTokenException(realmId)
            }
        }
        
        // Token is still valid, return decrypted access token
        return tokenEncryptionService.decrypt(tokens.accessToken)
    }
}
