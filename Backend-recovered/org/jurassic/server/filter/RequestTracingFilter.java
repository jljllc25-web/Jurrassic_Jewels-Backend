/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.servlet.FilterChain
 *  jakarta.servlet.ServletRequest
 *  jakarta.servlet.ServletResponse
 *  jakarta.servlet.http.HttpServletRequest
 *  jakarta.servlet.http.HttpServletResponse
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.slf4j.MDC
 *  org.springframework.core.annotation.Order
 *  org.springframework.security.core.context.SecurityContext
 *  org.springframework.security.core.context.SecurityContextHolder
 *  org.springframework.stereotype.Component
 *  org.springframework.web.filter.OncePerRequestFilter
 */
package org.jurassic.server.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.security.CustomUserDetails;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@Order(value=-2147483648)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0014R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lorg/jurassic/server/filter/RequestTracingFilter;", "Lorg/springframework/web/filter/OncePerRequestFilter;", "()V", "log", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "doFilterInternal", "", "request", "Ljakarta/servlet/http/HttpServletRequest;", "response", "Ljakarta/servlet/http/HttpServletResponse;", "chain", "Ljakarta/servlet/FilterChain;", "server"})
public class RequestTracingFilter
extends OncePerRequestFilter {
    private final Logger log = LoggerFactory.getLogger(RequestTracingFilter.class);

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void doFilterInternal(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response2, @NotNull FilterChain chain) {
        Object principal;
        String string;
        String[] stringArray;
        Object object;
        String traceId;
        String string2;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        Intrinsics.checkNotNullParameter((Object)response2, (String)"response");
        Intrinsics.checkNotNullParameter((Object)chain, (String)"chain");
        String string3 = request.getHeader("X-Trace-Id");
        if (string3 == null) {
            string3 = request.getHeader("X-Request-Id");
        }
        if ((string2 = string3) == null) {
            String string4 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toString(...)");
            v2 = StringsKt.take((String)StringsKt.replace$default((String)string4, (String)"-", (String)"", (boolean)false, (int)4, null), (int)16);
        } else {
            v2 = traceId = string2;
        }
        if ((object = request.getHeader("X-Forwarded-For")) == null || (object = StringsKt.split$default((CharSequence)((CharSequence)object), (String[])(stringArray = new String[]{","}), (boolean)false, (int)0, (int)6, null)) == null || (object = (String)CollectionsKt.firstOrNull((List)object)) == null || (object = ((Object)StringsKt.trim((CharSequence)((CharSequence)object))).toString()) == null) {
            object = request.getRemoteAddr();
        }
        String clientIp = (string = object) == null ? "unknown" : string;
        MDC.put((String)"traceId", (String)traceId);
        MDC.put((String)"clientIp", (String)clientIp);
        MDC.put((String)"method", (String)request.getMethod());
        MDC.put((String)"path", (String)request.getRequestURI());
        response2.setHeader("X-Trace-Id", traceId);
        long startMs = System.currentTimeMillis();
        try {
            chain.doFilter((ServletRequest)request, (ServletResponse)response2);
        }
        catch (Throwable throwable) {
            Object principal2;
            SecurityContext securityContext = SecurityContextHolder.getContext();
            Object object2 = securityContext != null && (securityContext = securityContext.getAuthentication()) != null ? securityContext.getPrincipal() : (principal2 = null);
            if (principal2 instanceof CustomUserDetails) {
                MDC.put((String)"userId", (String)String.valueOf(((CustomUserDetails)principal2).getUserId()));
            }
            long durationMs = System.currentTimeMillis() - startMs;
            int status = response2.getStatus();
            String string5 = request.getRequestURI();
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"getRequestURI(...)");
            if (StringsKt.startsWith$default((String)string5, (String)"/api/", (boolean)false, (int)2, null)) {
                if (status >= 500) {
                    Object[] objectArray = new Object[]{request.getMethod(), request.getRequestURI(), status, durationMs};
                    this.log.error("HTTP {} {} {} {}ms", objectArray);
                } else if (status >= 400) {
                    Object[] objectArray = new Object[]{request.getMethod(), request.getRequestURI(), status, durationMs};
                    this.log.warn("HTTP {} {} {} {}ms", objectArray);
                } else {
                    Object[] objectArray = new Object[]{request.getMethod(), request.getRequestURI(), status, durationMs};
                    this.log.info("HTTP {} {} {} {}ms", objectArray);
                }
            }
            MDC.clear();
            throw throwable;
        }
        SecurityContext securityContext = SecurityContextHolder.getContext();
        Object object3 = securityContext != null && (securityContext = securityContext.getAuthentication()) != null ? securityContext.getPrincipal() : (principal = null);
        if (principal instanceof CustomUserDetails) {
            MDC.put((String)"userId", (String)String.valueOf(((CustomUserDetails)principal).getUserId()));
        }
        long durationMs = System.currentTimeMillis() - startMs;
        int status = response2.getStatus();
        String string6 = request.getRequestURI();
        Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"getRequestURI(...)");
        if (StringsKt.startsWith$default((String)string6, (String)"/api/", (boolean)false, (int)2, null)) {
            if (status >= 500) {
                Object[] objectArray = new Object[]{request.getMethod(), request.getRequestURI(), status, durationMs};
                this.log.error("HTTP {} {} {} {}ms", objectArray);
            } else if (status >= 400) {
                Object[] objectArray = new Object[]{request.getMethod(), request.getRequestURI(), status, durationMs};
                this.log.warn("HTTP {} {} {} {}ms", objectArray);
            } else {
                Object[] objectArray = new Object[]{request.getMethod(), request.getRequestURI(), status, durationMs};
                this.log.info("HTTP {} {} {} {}ms", objectArray);
            }
        }
        MDC.clear();
    }
}

