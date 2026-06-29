package org.jurassic.server.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class QuickBooksOAuthResponse(
    val success: Boolean,
    val message: String,
    val realmId: String?,
    val accessToken: String?
)

data class QuickBooksTokenResponse(
    @JsonProperty("access_token")
    val accessToken: String?,
    @JsonProperty("refresh_token")
    val refreshToken: String?,
    @JsonProperty("expires_in")
    val expiresIn: Int,
    @JsonProperty("token_type")
    val tokenType: String = "bearer",
    val error: String? = null
)

data class QuickBooksOAuthStatus(
    val isConnected: Boolean,
    val realmId: String? = null,
    val lastConnected: String? = null,
    val tokenExpiresAt: String? = null,
    val needsRefresh: Boolean = false,
    val message: String? = null
)

data class QuickBooksRefreshResponse(
    val success: Boolean,
    val message: String,
    val status: QuickBooksOAuthStatus? = null
)


