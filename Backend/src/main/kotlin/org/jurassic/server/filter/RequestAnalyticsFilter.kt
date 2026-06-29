package org.jurassic.server.filter

import jakarta.servlet.FilterChain
import jakarta.servlet.http.Cookie
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.jurassic.server.security.CustomUserDetails
import org.jurassic.server.service.AnalyticsService
import org.slf4j.LoggerFactory
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class RequestAnalyticsFilter(
    private val analyticsService: AnalyticsService
) : OncePerRequestFilter() {

    private val logger = LoggerFactory.getLogger(RequestAnalyticsFilter::class.java)

    override fun shouldNotFilter(request: HttpServletRequest): Boolean {
        val path = request.requestURI ?: ""
        // Only track API routes; skip actuator, static assets, etc.
        return !(path.startsWith("/api/") || path == "/api")
    }

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val startNs = System.nanoTime()
        try {
            filterChain.doFilter(request, response)
        } finally {
            if (!analyticsService.isEnabled()) {
                return
            }

            val durationMs = (System.nanoTime() - startNs) / 1_000_000
            val method = request.method ?: "UNKNOWN"
            val path = request.requestURI ?: ""
            val status = response.status

            val principal = SecurityContextHolder.getContext()?.authentication?.principal
            val userId = if (principal is CustomUserDetails) principal.userId.toString() else null

            val clientId = extractClientId(request) ?: "server-${'$'}{System.currentTimeMillis()}"

            val params = mapOf(
                "method" to method,
                "path" to path,
                "status" to status,
                "duration_ms" to durationMs,
                "is_authenticated" to (userId != null)
            )

            try {
                analyticsService.sendEvent(
                    clientId = clientId,
                    userId = userId,
                    name = "api_request",
                    params = params
                )
            } catch (e: Exception) {
                logger.debug("Request analytics send failed: ${'$'}{e.message}")
            }
        }
    }

    private fun extractClientId(request: HttpServletRequest): String? {
        // Prefer explicit header, else GA _ga cookie
        val headerVal = request.getHeader("X-GA-Client-Id")
        if (!headerVal.isNullOrBlank()) return headerVal

        val cookies: Array<Cookie>? = request.cookies
        val gaCookie = cookies?.firstOrNull { it.name == "_ga" }?.value
        return gaCookie
    }
}


