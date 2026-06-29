package org.jurassic.server.security

import io.jsonwebtoken.*
import io.jsonwebtoken.security.Keys
import org.jurassic.server.entity.User
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.core.Authentication
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Component
import java.util.*
import java.util.Base64

@Component
class JwtTokenProvider {

    @Value("\${jwt.secret}")
    private lateinit var jwtSecret: String

    @Value("\${jwt.expiration}")
    private var jwtExpirationMs: Long = 0

    private val signingKey by lazy {
        try {
            // Try to decode as Base64 first
            val decodedBytes = Base64.getDecoder().decode(jwtSecret)
            Keys.hmacShaKeyFor(decodedBytes)
        } catch (e: IllegalArgumentException) {
            // If not valid Base64, use the string directly but ensure it's long enough
            val keyBytes = jwtSecret.toByteArray()
            if (keyBytes.size < 64) { // HS512 requires at least 512 bits = 64 bytes
                // Pad the key to ensure it's at least 64 bytes
                val paddedKey = ByteArray(64)
                System.arraycopy(keyBytes, 0, paddedKey, 0, minOf(keyBytes.size, 64))
                Keys.hmacShaKeyFor(paddedKey)
            } else {
                Keys.hmacShaKeyFor(keyBytes)
            }
        }
    }

    fun generateToken(authentication: Authentication): String {
        val userPrincipal = authentication.principal as UserDetails
        return generateTokenFromUsername(userPrincipal.username)
    }

    fun generateTokenFromUsername(username: String): String {
        val now = Date()
        val expiryDate = Date(now.time + jwtExpirationMs)

        return Jwts.builder()
            .setSubject(username)
            .setIssuedAt(now)
            .setExpiration(expiryDate)
            .signWith(signingKey, SignatureAlgorithm.HS512)
            .compact()
    }

    fun getUsernameFromJWT(token: String): String {
        val claims = Jwts.parserBuilder()
            .setSigningKey(signingKey)
            .build()
            .parseClaimsJws(token)
            .body

        return claims.subject
    }

    fun validateToken(authToken: String): Boolean {
        return try {
            Jwts.parserBuilder()
                .setSigningKey(signingKey)
                .build()
                .parseClaimsJws(authToken)
            true
        } catch (ex: SignatureException) {
            // Invalid JWT signature
            false
        } catch (ex: MalformedJwtException) {
            // Invalid JWT token
            false
        } catch (ex: ExpiredJwtException) {
            // Expired JWT token
            false
        } catch (ex: UnsupportedJwtException) {
            // Unsupported JWT token
            false
        } catch (ex: IllegalArgumentException) {
            // JWT claims string is empty
            false
        }
    }
}
