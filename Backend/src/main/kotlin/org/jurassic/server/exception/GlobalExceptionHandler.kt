package org.jurassic.server.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.validation.FieldError
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.LocalDateTime

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException::class)
    fun handleRuntimeException(ex: RuntimeException): ResponseEntity<ErrorResponse> {
        val errorResponse = ErrorResponse(
            timestamp = LocalDateTime.now(),
            status = HttpStatus.BAD_REQUEST.value(),
            error = "Bad Request",
            message = ex.message ?: "An error occurred",
            path = ""
        )
        return ResponseEntity.badRequest().body(errorResponse)
    }

    @ExceptionHandler(BadCredentialsException::class)
    fun handleBadCredentialsException(ex: BadCredentialsException): ResponseEntity<ErrorResponse> {
        val errorResponse = ErrorResponse(
            timestamp = LocalDateTime.now(),
            status = HttpStatus.UNAUTHORIZED.value(),
            error = "Unauthorized",
            message = "Invalid username or password",
            path = ""
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationExceptions(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val errors = ex.bindingResult.fieldErrors.associate { 
            it.field to (it.defaultMessage ?: "Invalid value") 
        }
        
        val errorResponse = ErrorResponse(
            timestamp = LocalDateTime.now(),
            status = HttpStatus.BAD_REQUEST.value(),
            error = "Validation Error",
            message = "Validation failed",
            path = "",
            details = errors
        )
        return ResponseEntity.badRequest().body(errorResponse)
    }

    // OAuth and QuickBooks specific error handlers
    @ExceptionHandler(ExpiredAccessTokenException::class)
    fun handleExpiredAccessTokenException(ex: ExpiredAccessTokenException): ResponseEntity<ErrorResponse> {
        val errorResponse = ErrorResponse(
            timestamp = LocalDateTime.now(),
            status = HttpStatus.UNAUTHORIZED.value(),
            error = "Auth Error Access",
            message = "Access token has expired. Please refresh your session.",
            path = "",
            details = mapOf("realmId" to ex.realmId, "errorCode" to "TOKEN_EXPIRED")
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse)
    }

    @ExceptionHandler(ExpiredRefreshTokenException::class)
    fun handleExpiredRefreshTokenException(ex: ExpiredRefreshTokenException): ResponseEntity<ErrorResponse> {
        val errorResponse = ErrorResponse(
            timestamp = LocalDateTime.now(),
            status = HttpStatus.UNAUTHORIZED.value(),
            error = "Auth Error Refresh",
            message = "Refresh token has expired. Please re-authenticate with QuickBooks.",
            path = "",
            details = mapOf("realmId" to ex.realmId, "errorCode" to "REFRESH_TOKEN_EXPIRED")
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse)
    }

    @ExceptionHandler(InvalidGrantException::class)
    fun handleInvalidGrantException(ex: InvalidGrantException): ResponseEntity<ErrorResponse> {
        val errorResponse = ErrorResponse(
            timestamp = LocalDateTime.now(),
            status = HttpStatus.UNAUTHORIZED.value(),
            error = "Auth Error Grant",
            message = "Invalid grant. Please re-authorize your QuickBooks connection.",
            path = "",
            details = mapOf("realmId" to ex.realmId, "errorCode" to "INVALID_GRANT")
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse)
    }

    @ExceptionHandler(QuickBooksOAuthException::class)
    fun handleQuickBooksOAuthException(ex: QuickBooksOAuthException): ResponseEntity<ErrorResponse> {
        val errorResponse = ErrorResponse(
            timestamp = LocalDateTime.now(),
            status = HttpStatus.UNAUTHORIZED.value(),
            error = "QuickBooks OAuth Error",
            message = ex.message ?: "QuickBooks authentication failed",
            path = "",
            details = mapOf("realmId" to ex.realmId, "errorCode" to ex.errorCode)
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse)
    }

    @ExceptionHandler(Exception::class)
    fun handleGenericException(ex: Exception): ResponseEntity<ErrorResponse> {
        val errorResponse = ErrorResponse(
            timestamp = LocalDateTime.now(),
            status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
            error = "Internal Server Error",
            message = "An unexpected error occurred",
            path = ""
        )
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse)
    }
}

data class ErrorResponse(
    val timestamp: LocalDateTime,
    val status: Int,
    val error: String,
    val message: String,
    val path: String,
    val details: Map<String, String>? = null
)

// Custom exceptions for OAuth errors
class ExpiredAccessTokenException(val realmId: String) : RuntimeException("Access token expired for realm: $realmId")
class ExpiredRefreshTokenException(val realmId: String) : RuntimeException("Refresh token expired for realm: $realmId")
class InvalidGrantException(val realmId: String) : RuntimeException("Invalid grant for realm: $realmId")
class QuickBooksOAuthException(val realmId: String, val errorCode: String, override val message: String?) : RuntimeException(message)
