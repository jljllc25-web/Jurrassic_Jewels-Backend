/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.servlet.FilterChain
 *  jakarta.servlet.ServletRequest
 *  jakarta.servlet.ServletResponse
 *  jakarta.servlet.http.Cookie
 *  jakarta.servlet.http.HttpServletRequest
 *  jakarta.servlet.http.HttpServletResponse
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.security.core.context.SecurityContext
 *  org.springframework.security.core.context.SecurityContextHolder
 *  org.springframework.stereotype.Component
 *  org.springframework.web.filter.OncePerRequestFilter
 */
package org.jurassic.server.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.security.CustomUserDetails;
import org.jurassic.server.service.AnalyticsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u000bH\u0012J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000bH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lorg/jurassic/server/filter/RequestAnalyticsFilter;", "Lorg/springframework/web/filter/OncePerRequestFilter;", "analyticsService", "Lorg/jurassic/server/service/AnalyticsService;", "(Lorg/jurassic/server/service/AnalyticsService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "doFilterInternal", "", "request", "Ljakarta/servlet/http/HttpServletRequest;", "response", "Ljakarta/servlet/http/HttpServletResponse;", "filterChain", "Ljakarta/servlet/FilterChain;", "extractClientId", "", "shouldNotFilter", "", "server"})
@SourceDebugExtension(value={"SMAP\nRequestAnalyticsFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestAnalyticsFilter.kt\norg/jurassic/server/filter/RequestAnalyticsFilter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,83:1\n1282#2,2:84\n*S KotlinDebug\n*F\n+ 1 RequestAnalyticsFilter.kt\norg/jurassic/server/filter/RequestAnalyticsFilter\n*L\n77#1:84,2\n*E\n"})
public class RequestAnalyticsFilter
extends OncePerRequestFilter {
    @NotNull
    private final AnalyticsService analyticsService;
    private final Logger logger;

    public RequestAnalyticsFilter(@NotNull AnalyticsService analyticsService) {
        Intrinsics.checkNotNullParameter((Object)analyticsService, (String)"analyticsService");
        this.analyticsService = analyticsService;
        this.logger = LoggerFactory.getLogger(RequestAnalyticsFilter.class);
    }

    protected boolean shouldNotFilter(@NotNull HttpServletRequest request) {
        String path;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        String string = request.getRequestURI();
        if (string == null) {
            string = "";
        }
        return !StringsKt.startsWith$default((String)(path = string), (String)"/api/", (boolean)false, (int)2, null) && !Intrinsics.areEqual((Object)path, (Object)"/api");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void doFilterInternal(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response2, @NotNull FilterChain filterChain) {
        String string;
        String method;
        long startNs;
        block13: {
            Intrinsics.checkNotNullParameter((Object)request, (String)"request");
            Intrinsics.checkNotNullParameter((Object)response2, (String)"response");
            Intrinsics.checkNotNullParameter((Object)filterChain, (String)"filterChain");
            startNs = System.nanoTime();
            try {
                filterChain.doFilter((ServletRequest)request, (ServletResponse)response2);
                if (this.analyticsService.isEnabled()) break block13;
                return;
            }
            catch (Throwable throwable) {
                String string2;
                String method2;
                if (!this.analyticsService.isEnabled()) {
                    return;
                }
                long durationMs = (System.nanoTime() - startNs) / (long)1000000;
                String string3 = request.getMethod();
                if (string3 == null) {
                    string3 = method2 = "UNKNOWN";
                }
                if ((string2 = request.getRequestURI()) == null) {
                    string2 = "";
                }
                String path = string2;
                int status = response2.getStatus();
                SecurityContext securityContext = SecurityContextHolder.getContext();
                Object principal = securityContext != null && (securityContext = securityContext.getAuthentication()) != null ? securityContext.getPrincipal() : null;
                String userId = principal instanceof CustomUserDetails ? String.valueOf(((CustomUserDetails)principal).getUserId()) : null;
                String string4 = this.extractClientId(request);
                if (string4 == null) {
                    string4 = "server-${System.currentTimeMillis()}";
                }
                String clientId = string4;
                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"method", (Object)method2), TuplesKt.to((Object)"path", (Object)path), TuplesKt.to((Object)"status", (Object)status), TuplesKt.to((Object)"duration_ms", (Object)durationMs), TuplesKt.to((Object)"is_authenticated", (Object)(userId != null ? 1 : 0))};
                Map params = MapsKt.mapOf((Pair[])pairArray);
                try {
                    this.analyticsService.sendEvent(clientId, userId, "api_request", params);
                }
                catch (Exception e) {
                    this.logger.debug((Object)"Request analytics send failed: ${e.message}");
                }
                throw throwable;
            }
        }
        long durationMs = (System.nanoTime() - startNs) / (long)1000000;
        String string5 = request.getMethod();
        if (string5 == null) {
            string5 = method = "UNKNOWN";
        }
        if ((string = request.getRequestURI()) == null) {
            string = "";
        }
        String path = string;
        int status = response2.getStatus();
        SecurityContext securityContext = SecurityContextHolder.getContext();
        Object principal = securityContext != null && (securityContext = securityContext.getAuthentication()) != null ? securityContext.getPrincipal() : null;
        String userId = principal instanceof CustomUserDetails ? String.valueOf(((CustomUserDetails)principal).getUserId()) : null;
        String string6 = this.extractClientId(request);
        if (string6 == null) {
            string6 = "server-${System.currentTimeMillis()}";
        }
        String clientId = string6;
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"method", (Object)method), TuplesKt.to((Object)"path", (Object)path), TuplesKt.to((Object)"status", (Object)status), TuplesKt.to((Object)"duration_ms", (Object)durationMs), TuplesKt.to((Object)"is_authenticated", (Object)(userId != null ? 1 : 0))};
        Map params = MapsKt.mapOf((Pair[])pairArray);
        try {
            this.analyticsService.sendEvent(clientId, userId, "api_request", params);
        }
        catch (Exception e) {
            this.logger.debug((Object)"Request analytics send failed: ${e.message}");
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String extractClientId(HttpServletRequest request) {
        Cookie element$iv;
        Cookie[] cookieArray;
        block3: {
            Cookie[] cookies;
            String headerVal = request.getHeader("X-GA-Client-Id");
            CharSequence charSequence = headerVal;
            if (!(charSequence == null || StringsKt.isBlank((CharSequence)charSequence))) {
                return headerVal;
            }
            cookieArray = cookies = request.getCookies();
            if (cookies == null) return null;
            Cookie[] $this$firstOrNull$iv = cookieArray;
            boolean $i$f$firstOrNull = false;
            int n = 0;
            int n2 = $this$firstOrNull$iv.length;
            while (n < n2) {
                Cookie it = element$iv = $this$firstOrNull$iv[n];
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.getName(), (Object)"_ga")) {
                    ++n;
                    continue;
                }
                break block3;
            }
            return null;
        }
        Cookie cookie = element$iv;
        cookieArray = cookie;
        if (cookie == null) return null;
        String string = cookieArray.getValue();
        return string;
    }
}

