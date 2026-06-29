package org.jurassic.server.service

import org.jurassic.server.config.QuickBooksTokenRefreshConfig
import org.slf4j.LoggerFactory
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import kotlinx.coroutines.runBlocking
import java.util.concurrent.TimeUnit

@Service
class QuickBooksTokenRefreshService(
    private val quickBooksOAuthService: QuickBooksOAuthService,
    private val tokenRefreshConfig: QuickBooksTokenRefreshConfig
) {
    
    private val logger = LoggerFactory.getLogger(QuickBooksTokenRefreshService::class.java)
    
    /**
     * Scheduled task to automatically refresh QuickBooks tokens before they expire
     * Runs every 30 minutes to check for tokens that need refresh
     */
    @Scheduled(fixedRate = 30, timeUnit = TimeUnit.MINUTES)
    fun autoRefreshTokens() {
        if (!tokenRefreshConfig.enabled) {
            logger.debug("Token refresh is disabled, skipping auto-refresh check")
            return
        }
        logger.info("Starting automatic token refresh check")
        
        try {
            val status = quickBooksOAuthService.getOAuthStatus()
            
            if (status.isConnected && status.needsRefresh && status.realmId != null) {
                logger.info("Auto-refreshing token for realm: ${status.realmId}")
                
                try {
                    runBlocking {
                        quickBooksOAuthService.refreshAccessToken(status.realmId)
                    }
                    logger.info("Successfully auto-refreshed token for realm: ${status.realmId}")
                } catch (e: Exception) {
                    logger.error("Failed to auto-refresh token for realm ${status.realmId}: ${e.message}", e)
                }
            } else {
                logger.debug("No tokens need refresh at this time")
            }
        } catch (e: Exception) {
            logger.error("Error during automatic token refresh check: ${e.message}", e)
        }
    }
    
    /**
     * Scheduled task to clean up expired tokens
     * Runs daily at 2 AM
     */
    @Scheduled(cron = "0 0 2 * * ?") // Daily at 2:00 AM
    fun cleanupExpiredTokens() {
        logger.info("Starting daily cleanup of expired QuickBooks tokens")
        
        try {
            val status = quickBooksOAuthService.getOAuthStatus()
            
            if (status.isConnected && status.needsRefresh && status.realmId != null) {
                logger.info("Removing expired tokens for realm: ${status.realmId}")
                quickBooksOAuthService.removeMerchantTokens(status.realmId)
                logger.info("Successfully cleaned up expired tokens for realm: ${status.realmId}")
            }
        } catch (e: Exception) {
            logger.error("Error during token cleanup: ${e.message}", e)
        }
    }
    
    /**
     * Proactive token refresh - refreshes tokens that will expire within the next hour
     * Runs every 15 minutes
     */
    @Scheduled(fixedRate = 15, timeUnit = TimeUnit.MINUTES)
    fun proactiveTokenRefresh() {
        if (!tokenRefreshConfig.enabled) {
            logger.debug("Token refresh is disabled, skipping proactive refresh check")
            return
        }
        logger.debug("Starting proactive token refresh check")
        
        try {
            val status = quickBooksOAuthService.getOAuthStatus()
            
            if (status.isConnected && status.realmId != null) {
                // Check if token expires within the configured threshold
                val thresholdMs = tokenRefreshConfig.proactiveThresholdHours * 60 * 60 * 1000L
                val thresholdTime = System.currentTimeMillis() + thresholdMs
                
                // Parse the token expiration time
                val tokenExpiresAt = parseTokenExpirationTime(status.tokenExpiresAt)
                
                if (tokenExpiresAt != null && tokenExpiresAt <= thresholdTime) {
                    logger.info("Proactively refreshing token for realm ${status.realmId} (expires within 1 hour)")
                    
                    try {
                        runBlocking {
                            quickBooksOAuthService.refreshAccessToken(status.realmId)
                        }
                        logger.info("Successfully proactively refreshed token for realm: ${status.realmId}")
                    } catch (e: Exception) {
                        logger.error("Failed to proactively refresh token for realm ${status.realmId}: ${e.message}", e)
                    }
                }
            }
        } catch (e: Exception) {
            logger.error("Error during proactive token refresh: ${e.message}", e)
        }
    }
    
    /**
     * Parse the token expiration time from the formatted string
     */
    private fun parseTokenExpirationTime(tokenExpiresAt: String?): Long? {
        if (tokenExpiresAt == null || tokenExpiresAt == "Unknown") return null
        
        return try {
            // Parse format like "Sep 01, 2025 at 09:30:34"
            val match = tokenExpiresAt.matches(Regex("""(\w{3})\s+(\d{2}),\s+(\d{4})\s+at\s+(\d{2}):(\d{2}):(\d{2})"""))
            
            if (match) {
                val parts = tokenExpiresAt.split("\\s+".toRegex())
                val month = parts[0]
                val day = parts[1].removeSuffix(",")
                val year = parts[2]
                val time = parts[4]
                
                val monthMap = mapOf(
                    "Jan" to 0, "Feb" to 1, "Mar" to 2, "Apr" to 3, "May" to 4, "Jun" to 5,
                    "Jul" to 6, "Aug" to 7, "Sep" to 8, "Oct" to 9, "Nov" to 10, "Dec" to 11
                )
                
                val timeParts = time.split(":")
                val hour = timeParts[0].toInt()
                val minute = timeParts[1].toInt()
                val second = timeParts[2].toInt()
                
                val date = java.util.Date(
                    year.toInt() - 1900,
                    monthMap[month] ?: 0,
                    day.toInt(),
                    hour,
                    minute,
                    second
                )
                
                date.time
            } else {
                null
            }
        } catch (e: Exception) {
            logger.warn("Failed to parse token expiration time: $tokenExpiresAt", e)
            null
        }
    }
}
