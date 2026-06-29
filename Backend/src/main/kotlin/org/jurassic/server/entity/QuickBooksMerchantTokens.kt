package org.jurassic.server.entity

import jakarta.persistence.*

@Entity
@Table(name = "quickbooks_merchant_tokens")
data class QuickBooksMerchantTokens(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    
    @Column(name = "realm_id", unique = true, nullable = false)
    val realmId: String = "",
    
    @Column(name = "access_token", nullable = false, columnDefinition = "TEXT")
    val accessToken: String = "",
    
    @Column(name = "refresh_token", nullable = false, columnDefinition = "TEXT")
    val refreshToken: String = "",
    
    @Column(name = "expires_at", nullable = false)
    val expiresAt: Long = 0L,
    
    @Column(name = "created_at", nullable = false)
    val createdAt: Long = 0L
)
