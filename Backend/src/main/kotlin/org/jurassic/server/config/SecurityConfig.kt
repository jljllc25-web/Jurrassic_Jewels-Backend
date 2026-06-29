package org.jurassic.server.config

import org.jurassic.server.security.JwtAuthenticationFilter
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.CorsConfigurationSource
import org.springframework.web.cors.UrlBasedCorsConfigurationSource

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
class SecurityConfig(
    private val jwtAuthenticationFilter: JwtAuthenticationFilter
) {

    @Bean
    fun passwordEncoder(): PasswordEncoder {
        return BCryptPasswordEncoder()
    }

    @Bean
    fun authenticationManager(config: AuthenticationConfiguration): AuthenticationManager {
        return config.authenticationManager
    }

    @Bean
    fun filterChain(http: HttpSecurity): SecurityFilterChain {
        http
            .csrf { it.disable() }
            .cors { it.configurationSource(corsConfigurationSource()) }
            .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }
            .exceptionHandling { exceptions ->
                exceptions.authenticationEntryPoint { _, response, _ ->
                    response.status = 401
                    response.contentType = "application/json"
                    response.writer.write("{\"error\":\"Unauthorized\",\"message\":\"Authentication required\"}")
                }
                exceptions.accessDeniedHandler { _, response, _ ->
                    response.status = 403
                    response.contentType = "application/json"
                    response.writer.write("{\"error\":\"Forbidden\",\"message\":\"Access denied\"}")
                }
            }
            .authorizeHttpRequests { auth ->
                auth.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll() // Allow all preflight requests
                auth.requestMatchers("/api/auth/**").permitAll()
                    .requestMatchers("/api/public/**").permitAll()
                    .requestMatchers("/api/quickbooks/oauth/**").permitAll() // Allow QuickBooks OAuth endpoints
                    .requestMatchers("/api/payments/health").permitAll()
                    .requestMatchers(HttpMethod.POST, "/api/payments/tokens").permitAll() // Allow tokenization without auth
                    // Allow read-only payment lookup by ID for verification
                    .requestMatchers(HttpMethod.GET, "/api/payments/*").permitAll()
                    .requestMatchers(HttpMethod.POST, "/api/bookings/payment").permitAll() // Allow booking payment creation without auth (user association optional)
                    // Public booking reads used by the Booking modal (no auth required)
                    .requestMatchers(HttpMethod.GET, 
                        "/api/bookings/health",
                        "/api/bookings/booked-dates",
                        "/api/bookings/config",
                        "/api/bookings/availability/**"
                    ).permitAll()
                    .requestMatchers("/api/admin/**").hasRole("ADMIN") // Require ADMIN role for admin endpoints
                    .requestMatchers("/api/bookings/**").authenticated() // Require authentication for booking endpoints
                    .requestMatchers("/api/payments/**").authenticated() // Require authentication for payment endpoints
                    .anyRequest().authenticated()
            }
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter::class.java)

        return http.build()
    }
    
    @Bean
    fun corsConfigurationSource(): CorsConfigurationSource {
        val configuration = CorsConfiguration()
        
        // Allow all origins for development (restrict in production)
        configuration.allowedOriginPatterns = listOf("*")
        
        // Allow common HTTP methods
        configuration.allowedMethods = listOf("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH")
        
        // Allow all headers
        configuration.allowedHeaders = listOf("*")
        
        // Allow credentials (cookies, authorization headers)
        configuration.allowCredentials = true
        
        // Set max age for preflight requests
        configuration.maxAge = 3600L
        
        val source = UrlBasedCorsConfigurationSource()
        source.registerCorsConfiguration("/**", configuration)
        
        return source
    }
}
