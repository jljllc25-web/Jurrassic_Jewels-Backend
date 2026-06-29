package org.jurassic.server.service

import kotlinx.coroutines.reactive.awaitSingle
import org.jurassic.server.config.QuickBooksConfig
import org.jurassic.server.dto.*
import org.jurassic.server.service.QuickBooksOAuthService
import org.slf4j.LoggerFactory
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.toEntity
import org.springframework.web.reactive.function.client.WebClientResponseException
import java.util.*

@Service
class QuickBooksService(
    private val webClientBuilder: WebClient.Builder,
    private val quickBooksConfig: QuickBooksConfig,
    private val quickBooksOAuthService: QuickBooksOAuthService
) {
    
    private val logger = LoggerFactory.getLogger(QuickBooksService::class.java)
    private val webClient = webClientBuilder.build()
    
    init {
        logger.info("🚀 QuickBooks Payment Service initialized")
        logger.info("📊 Environment: ${quickBooksConfig.getEnvironmentInfo()}")
        logger.info("🌐 Payments URL: ${quickBooksConfig.resolvePaymentsUrl()}")
        logger.info("🔐 OAuth URL: ${quickBooksConfig.getOAuthBaseUrl()}")
    }
    
    // OAuth Flow Methods removed - using direct payment only
    
    // Tokenization Methods
    suspend fun createCardToken(realmId: String, cardTokenRequest: QuickBooksCardTokenRequest): QuickBooksCardTokenResponse {
        logger.info("Creating card token for realm: $realmId")

        // Get valid access token from OAuth service
        val accessToken = try {
            quickBooksOAuthService.getValidAccessToken(realmId)
        } catch (e: org.jurassic.server.exception.ExpiredAccessTokenException) {
            logger.error("Access token expired for realm: $realmId")
            throw e
        } catch (e: org.jurassic.server.exception.ExpiredRefreshTokenException) {
            logger.error("Refresh token expired for realm: $realmId")
            throw e
        } catch (e: org.jurassic.server.exception.InvalidGrantException) {
            logger.error("Invalid grant for realm: $realmId")
            throw e
        } catch (e: org.jurassic.server.exception.QuickBooksOAuthException) {
            logger.error("QuickBooks OAuth error for realm: $realmId")
            throw e
        } catch (e: Exception) {
            logger.error("Failed to get valid access token for realm: $realmId", e)
            throw org.jurassic.server.exception.ExpiredAccessTokenException(realmId)
        }

        if (accessToken == null) {
            logger.error("No valid access token found for realm: $realmId")
            throw org.jurassic.server.exception.ExpiredAccessTokenException(realmId)
        }

        val requestId = UUID.randomUUID().toString()

        return try {
            val entity = webClient.post()
                .uri("${quickBooksConfig.resolvePaymentsUrl()}/tokens")
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .header("Request-Id", requestId)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(cardTokenRequest)
                .retrieve()
                .toEntity(QuickBooksCardTokenResponse::class.java)
                .awaitSingle()

            // Capture and log intuit_tid header if present
            val intuitTidHeader = entity.headers.getFirst("intuit_tid") ?: entity.headers.getFirst("Intuit-Tid")
            if (intuitTidHeader != null) {
                logger.info("Received intuit_tid for token creation: $intuitTidHeader")
            }

            entity.body ?: throw RuntimeException("Empty response from QuickBooks token endpoint")
        } catch (e: WebClientResponseException) {
            logger.error("Failed to create card token: ${e.responseBodyAsString}")
            val intuitTid = e.headers?.getFirst("intuit_tid") ?: e.headers?.getFirst("Intuit-Tid")
            if (intuitTid != null) {
                logger.warn("intuit_tid for failed token creation: $intuitTid")
            }
            
            // Check if it's an authentication error
            when (e.statusCode.value()) {
                401 -> {
                    // Unauthorized - token might be invalid
                    logger.error("Authentication failed for realm: $realmId")
                    throw org.jurassic.server.exception.ExpiredAccessTokenException(realmId)
                }
                403 -> {
                    // Forbidden - insufficient permissions
                    logger.error("Insufficient permissions for realm: $realmId")
                    throw org.jurassic.server.exception.InvalidGrantException(realmId)
                }
                else -> {
                    throw org.jurassic.server.exception.QuickBooksOAuthException(
                        realmId,
                        "CARD_TOKEN_FAILED",
                        "Card tokenization failed: ${e.message}"
                    )
                }
            }
        }
    }
    
    // Charge Methods
    suspend fun createCharge(
        realmId: String,
        chargeRequest: QuickBooksChargeRequest
    ): QuickBooksChargeResult {
        logger.info("Creating charge for realm: $realmId, amount: ${chargeRequest.amount}")
        
        // Get valid access token from OAuth service
        val accessToken = try {
            quickBooksOAuthService.getValidAccessToken(realmId)
        } catch (e: org.jurassic.server.exception.ExpiredAccessTokenException) {
            logger.error("Access token expired for realm: $realmId")
            throw e
        } catch (e: org.jurassic.server.exception.ExpiredRefreshTokenException) {
            logger.error("Refresh token expired for realm: $realmId")
            throw e
        } catch (e: org.jurassic.server.exception.InvalidGrantException) {
            logger.error("Invalid grant for realm: $realmId")
            throw e
        } catch (e: org.jurassic.server.exception.QuickBooksOAuthException) {
            logger.error("QuickBooks OAuth error for realm: $realmId")
            throw e
        } catch (e: Exception) {
            logger.error("Failed to get valid access token for realm: $realmId", e)
            throw org.jurassic.server.exception.ExpiredAccessTokenException(realmId)
        }
        
        if (accessToken == null) {
            logger.error("No valid access token found for realm: $realmId")
            throw org.jurassic.server.exception.ExpiredAccessTokenException(realmId)
        }
        
        val requestId = UUID.randomUUID().toString()
        
        return try {
            val entity = webClient.post()
                .uri("${quickBooksConfig.resolvePaymentsUrl()}/charges")
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .header("Request-Id", requestId)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(chargeRequest)
                .retrieve()
                .toEntity(QuickBooksChargeResponse::class.java)
                .awaitSingle()

            val intuitTidHeader = entity.headers.getFirst("intuit_tid") ?: entity.headers.getFirst("Intuit-Tid")
            if (intuitTidHeader != null) {
                logger.info("Received intuit_tid for charge: $intuitTidHeader")
            }

            val body = entity.body ?: throw RuntimeException("Empty response from QuickBooks charges endpoint")
            QuickBooksChargeResult(charge = body, intuitTid = intuitTidHeader)
        } catch (e: WebClientResponseException) {
            logger.error("Failed to create charge: ${e.responseBodyAsString}")
            val intuitTid = e.headers?.getFirst("intuit_tid") ?: e.headers?.getFirst("Intuit-Tid")
            if (intuitTid != null) {
                logger.warn("intuit_tid for failed charge: $intuitTid")
            }
            
            // Check if it's an authentication error
            when (e.statusCode.value()) {
                401 -> {
                    // Unauthorized - token might be invalid
                    logger.error("Authentication failed for realm: $realmId")
                    throw org.jurassic.server.exception.ExpiredAccessTokenException(realmId)
                }
                403 -> {
                    // Forbidden - insufficient permissions
                    logger.error("Insufficient permissions for realm: $realmId")
                    throw org.jurassic.server.exception.InvalidGrantException(realmId)
                }
                else -> {
                    throw org.jurassic.server.exception.QuickBooksOAuthException(
                        realmId,
                        "CHARGE_FAILED",
                        "Charge creation failed: ${e.message}"
                    )
                }
            }
        }
    }
    
    suspend fun getCharge(realmId: String, chargeId: String): QuickBooksChargeResult {
        logger.info("Retrieving charge: $chargeId for realm: $realmId")
        
        // Get valid access token from OAuth service
        val accessToken = quickBooksOAuthService.getValidAccessToken(realmId)
            ?: throw RuntimeException("No valid access token found for realm: $realmId. Please refresh the token.")
        
        return try {
            val entity = webClient.get()
                .uri("${quickBooksConfig.resolvePaymentsUrl()}/charges/$chargeId")
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .retrieve()
                .toEntity(QuickBooksChargeResponse::class.java)
                .awaitSingle()

            val intuitTidHeader = entity.headers.getFirst("intuit_tid") ?: entity.headers.getFirst("Intuit-Tid")
            if (intuitTidHeader != null) {
                logger.info("Received intuit_tid for charge retrieval: $intuitTidHeader")
            }

            val body = entity.body ?: throw RuntimeException("Empty response from QuickBooks get charge endpoint")
            QuickBooksChargeResult(charge = body, intuitTid = intuitTidHeader)
        } catch (e: WebClientResponseException) {
            logger.error("Failed to retrieve charge: ${e.responseBodyAsString}")
            val intuitTid = e.headers?.getFirst("intuit_tid") ?: e.headers?.getFirst("Intuit-Tid")
            if (intuitTid != null) {
                logger.warn("intuit_tid for failed charge retrieval: $intuitTid")
            }
            throw RuntimeException("Charge retrieval failed: ${e.message}")
        }
    }

    // Void a charge before settlement (typical rule: same-day)
    suspend fun voidCharge(realmId: String, chargeId: String): QuickBooksOperationResult {
        logger.info("Voiding charge: $chargeId for realm: $realmId")

        val accessToken = quickBooksOAuthService.getValidAccessToken(realmId)
            ?: throw RuntimeException("No valid access token found for realm: $realmId. Please refresh the token.")

        return try {
            val entity = webClient.post()
                .uri("${quickBooksConfig.resolvePaymentsUrl()}/charges/$chargeId/void")
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .contentType(MediaType.APPLICATION_JSON)
                .retrieve()
                .toEntity(Map::class.java)
                .awaitSingle()

            val intuitTidHeader = entity.headers.getFirst("intuit_tid") ?: entity.headers.getFirst("Intuit-Tid")
            if (intuitTidHeader != null) {
                logger.info("Received intuit_tid for void: $intuitTidHeader")
            }
            @Suppress("UNCHECKED_CAST")
            QuickBooksOperationResult(body = (entity.body as? Map<String, Any>) ?: emptyMap(), intuitTid = intuitTidHeader)
        } catch (e: WebClientResponseException) {
            logger.error("Failed to void charge: ${e.responseBodyAsString}")
            val intuitTid = e.headers?.getFirst("intuit_tid") ?: e.headers?.getFirst("Intuit-Tid")
            if (intuitTid != null) {
                logger.warn("intuit_tid for failed void: $intuitTid")
            }
            throw RuntimeException("Charge void failed: ${e.message}")
        }
    }

    // Refund a settled charge (full or partial)
    suspend fun refundCharge(
        realmId: String,
        chargeId: String,
        amount: String? = null,
        description: String? = null
    ): QuickBooksOperationResult {
        logger.info("Refunding charge: $chargeId for realm: $realmId amount: ${amount ?: "FULL"}")

        val accessToken = quickBooksOAuthService.getValidAccessToken(realmId)
            ?: throw RuntimeException("No valid access token found for realm: $realmId. Please refresh the token.")

        val payload = mutableMapOf<String, Any>()
        if (!amount.isNullOrBlank()) payload["amount"] = amount
        if (!description.isNullOrBlank()) payload["description"] = description

        return try {
            val entity = webClient.post()
                .uri("${quickBooksConfig.resolvePaymentsUrl()}/charges/$chargeId/refunds")
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(payload)
                .retrieve()
                .toEntity(Map::class.java)
                .awaitSingle()

            val intuitTidHeader = entity.headers.getFirst("intuit_tid") ?: entity.headers.getFirst("Intuit-Tid")
            if (intuitTidHeader != null) {
                logger.info("Received intuit_tid for refund: $intuitTidHeader")
            }
            @Suppress("UNCHECKED_CAST")
            QuickBooksOperationResult(body = (entity.body as? Map<String, Any>) ?: emptyMap(), intuitTid = intuitTidHeader)
        } catch (e: WebClientResponseException) {
            logger.error("Failed to refund charge: ${e.responseBodyAsString}")
            val intuitTid = e.headers?.getFirst("intuit_tid") ?: e.headers?.getFirst("Intuit-Tid")
            if (intuitTid != null) {
                logger.warn("intuit_tid for failed refund: $intuitTid")
            }
            throw RuntimeException("Charge refund failed: ${e.message}")
        }
    }
    
    // OAuth-related methods removed - using direct payment only
}
