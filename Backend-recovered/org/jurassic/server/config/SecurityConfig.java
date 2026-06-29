/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.servlet.Filter
 *  jakarta.servlet.http.HttpServletRequest
 *  jakarta.servlet.http.HttpServletResponse
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.context.annotation.Bean
 *  org.springframework.context.annotation.Configuration
 *  org.springframework.http.HttpMethod
 *  org.springframework.security.access.AccessDeniedException
 *  org.springframework.security.authentication.AuthenticationManager
 *  org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration
 *  org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity
 *  org.springframework.security.config.annotation.web.builders.HttpSecurity
 *  org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
 *  org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer$AuthorizationManagerRequestMatcherRegistry
 *  org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer$AuthorizedUrl
 *  org.springframework.security.config.annotation.web.configurers.CorsConfigurer
 *  org.springframework.security.config.annotation.web.configurers.CsrfConfigurer
 *  org.springframework.security.config.annotation.web.configurers.ExceptionHandlingConfigurer
 *  org.springframework.security.config.annotation.web.configurers.SessionManagementConfigurer
 *  org.springframework.security.config.http.SessionCreationPolicy
 *  org.springframework.security.core.AuthenticationException
 *  org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
 *  org.springframework.security.crypto.password.PasswordEncoder
 *  org.springframework.security.web.SecurityFilterChain
 *  org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter
 *  org.springframework.web.cors.CorsConfiguration
 *  org.springframework.web.cors.CorsConfigurationSource
 *  org.springframework.web.cors.UrlBasedCorsConfigurationSource
 */
package org.jurassic.server.config;

import jakarta.servlet.Filter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.config.annotation.web.configurers.CorsConfigurer;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.annotation.web.configurers.ExceptionHandlingConfigurer;
import org.springframework.security.config.annotation.web.configurers.SessionManagementConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0017J\b\u0010\f\u001a\u00020\rH\u0017J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0017J\b\u0010\u0012\u001a\u00020\u0013H\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lorg/jurassic/server/config/SecurityConfig;", "", "jwtAuthenticationFilter", "Lorg/jurassic/server/security/JwtAuthenticationFilter;", "frontendBaseUrl", "", "frontendProdUrl", "(Lorg/jurassic/server/security/JwtAuthenticationFilter;Ljava/lang/String;Ljava/lang/String;)V", "authenticationManager", "Lorg/springframework/security/authentication/AuthenticationManager;", "config", "Lorg/springframework/security/config/annotation/authentication/configuration/AuthenticationConfiguration;", "corsConfigurationSource", "Lorg/springframework/web/cors/CorsConfigurationSource;", "filterChain", "Lorg/springframework/security/web/SecurityFilterChain;", "http", "Lorg/springframework/security/config/annotation/web/builders/HttpSecurity;", "passwordEncoder", "Lorg/springframework/security/crypto/password/PasswordEncoder;", "server"})
public class SecurityConfig {
    @NotNull
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    @NotNull
    private final String frontendBaseUrl;
    @NotNull
    private final String frontendProdUrl;

    public SecurityConfig(@NotNull JwtAuthenticationFilter jwtAuthenticationFilter, @Value(value="${frontend.base-url}") @NotNull String frontendBaseUrl, @Value(value="${frontend.prod-url}") @NotNull String frontendProdUrl) {
        Intrinsics.checkNotNullParameter((Object)((Object)jwtAuthenticationFilter), (String)"jwtAuthenticationFilter");
        Intrinsics.checkNotNullParameter((Object)frontendBaseUrl, (String)"frontendBaseUrl");
        Intrinsics.checkNotNullParameter((Object)frontendProdUrl, (String)"frontendProdUrl");
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.frontendBaseUrl = frontendBaseUrl;
        this.frontendProdUrl = frontendProdUrl;
    }

    @Bean
    @NotNull
    public PasswordEncoder passwordEncoder() {
        return (PasswordEncoder)new BCryptPasswordEncoder();
    }

    @Bean
    @NotNull
    public AuthenticationManager authenticationManager(@NotNull AuthenticationConfiguration config) {
        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
        AuthenticationManager authenticationManager = config.getAuthenticationManager();
        Intrinsics.checkNotNullExpressionValue((Object)authenticationManager, (String)"getAuthenticationManager(...)");
        return authenticationManager;
    }

    @Bean
    @NotNull
    public SecurityFilterChain filterChain(@NotNull HttpSecurity http) {
        Intrinsics.checkNotNullParameter((Object)http, (String)"http");
        http.csrf(SecurityConfig::filterChain$lambda$0).cors(arg_0 -> SecurityConfig.filterChain$lambda$1(this, arg_0)).sessionManagement(SecurityConfig::filterChain$lambda$2).exceptionHandling(SecurityConfig::filterChain$lambda$5).authorizeHttpRequests(SecurityConfig::filterChain$lambda$6).addFilterBefore((Filter)this.jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        Object object = http.build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (SecurityFilterChain)object;
    }

    @Bean
    @NotNull
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        Object[] objectArray = new String[]{"http://localhost:3000", "http://localhost:8080", "https://jewels-jurassic.web.app", "https://jurassiclivingjewelsusa.com", this.frontendBaseUrl, this.frontendProdUrl};
        configuration.setAllowedOrigins(CollectionsKt.distinct((Iterable)CollectionsKt.listOf((Object[])objectArray)));
        objectArray = new String[]{"GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"};
        configuration.setAllowedMethods(CollectionsKt.listOf((Object[])objectArray));
        configuration.setAllowedHeaders(CollectionsKt.listOf((Object)"*"));
        configuration.setAllowCredentials(Boolean.valueOf(true));
        configuration.setMaxAge(Long.valueOf(3600L));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return (CorsConfigurationSource)source;
    }

    private static final void filterChain$lambda$0(CsrfConfigurer it) {
        it.disable();
    }

    private static final void filterChain$lambda$1(SecurityConfig this$0, CorsConfigurer it) {
        Intrinsics.checkNotNullParameter((Object)this$0, (String)"this$0");
        it.configurationSource(this$0.corsConfigurationSource());
    }

    private static final void filterChain$lambda$2(SessionManagementConfigurer it) {
        it.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
    }

    private static final void filterChain$lambda$5$lambda$3(HttpServletRequest httpServletRequest, HttpServletResponse response2, AuthenticationException authenticationException) {
        response2.setStatus(401);
        response2.setContentType("application/json");
        response2.getWriter().write("{\"error\":\"Unauthorized\",\"message\":\"Authentication required\"}");
    }

    private static final void filterChain$lambda$5$lambda$4(HttpServletRequest httpServletRequest, HttpServletResponse response2, AccessDeniedException accessDeniedException) {
        response2.setStatus(403);
        response2.setContentType("application/json");
        response2.getWriter().write("{\"error\":\"Forbidden\",\"message\":\"Access denied\"}");
    }

    private static final void filterChain$lambda$5(ExceptionHandlingConfigurer exceptions) {
        exceptions.authenticationEntryPoint(SecurityConfig::filterChain$lambda$5$lambda$3);
        exceptions.accessDeniedHandler(SecurityConfig::filterChain$lambda$5$lambda$4);
    }

    private static final void filterChain$lambda$6(AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry auth) {
        String[] stringArray = new String[]{"/**"};
        ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)auth.requestMatchers(HttpMethod.OPTIONS, stringArray)).permitAll();
        stringArray = new String[]{"/", "/index.html", "/manifest.json", "/favicon.ico", "/static/**"};
        ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)auth.requestMatchers(stringArray)).permitAll();
        stringArray = new String[]{"/api/auth/**"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)auth.requestMatchers(stringArray)).permitAll();
        stringArray = new String[]{"/api/public/**"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry2 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry.requestMatchers(stringArray)).permitAll();
        stringArray = new String[]{"/api/site-config/gallery/public"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry3 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry2.requestMatchers(HttpMethod.GET, stringArray)).permitAll();
        stringArray = new String[]{"/api/site-config"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry4 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry3.requestMatchers(HttpMethod.GET, stringArray)).permitAll();
        stringArray = new String[]{"/api/site-config/instagram"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry5 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry4.requestMatchers(HttpMethod.GET, stringArray)).permitAll();
        stringArray = new String[]{"/api/enquiries/**"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry6 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry5.requestMatchers(stringArray)).permitAll();
        stringArray = new String[]{"/api/quickbooks/oauth/**"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry7 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry6.requestMatchers(stringArray)).permitAll();
        stringArray = new String[]{"/api/payments/health"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry8 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry7.requestMatchers(stringArray)).permitAll();
        stringArray = new String[]{"/api/payments/tokens"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry9 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry8.requestMatchers(HttpMethod.POST, stringArray)).permitAll();
        stringArray = new String[]{"/api/payments/*"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry10 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry9.requestMatchers(HttpMethod.GET, stringArray)).permitAll();
        stringArray = new String[]{"/api/bookings/payment"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry11 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry10.requestMatchers(HttpMethod.POST, stringArray)).permitAll();
        stringArray = new String[]{"/api/bookings/health", "/api/bookings/booked-dates", "/api/bookings/config", "/api/bookings/availability/**"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry12 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry11.requestMatchers(HttpMethod.GET, stringArray)).permitAll();
        stringArray = new String[]{"/api/admin/**"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry13 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry12.requestMatchers(stringArray)).hasRole("ADMIN");
        stringArray = new String[]{"/api/bookings/**"};
        AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry14 = ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry13.requestMatchers(stringArray)).authenticated();
        stringArray = new String[]{"/api/payments/**"};
        ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)authorizationManagerRequestMatcherRegistry14.requestMatchers(stringArray)).authenticated().anyRequest()).authenticated();
    }
}

