/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  jakarta.servlet.FilterChain
 *  jakarta.servlet.ServletRequest
 *  jakarta.servlet.ServletResponse
 *  jakarta.servlet.http.HttpServletRequest
 *  jakarta.servlet.http.HttpServletResponse
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.core.annotation.Order
 *  org.springframework.stereotype.Component
 *  org.springframework.web.filter.OncePerRequestFilter
 */
package org.jurassic.server.filter;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.Duration;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.filter.RateLimitFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@Order(value=-2147483647)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005\u00a2\u0006\u0002\u0010\u0002J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0092\u0004\u00a2\u0006\u0002\n\u0000Rf\u0010\u0006\u001aZ\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\b0\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\n \u0005*\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\t \u0005*,\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\b0\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\n \u0005*\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\t\u0018\u00010\u00070\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lorg/jurassic/server/filter/RateLimitFilter;", "Lorg/springframework/web/filter/OncePerRequestFilter;", "()V", "log", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "requestLog", "Lcom/github/benmanes/caffeine/cache/Cache;", "", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "", "doFilterInternal", "", "request", "Ljakarta/servlet/http/HttpServletRequest;", "response", "Ljakarta/servlet/http/HttpServletResponse;", "chain", "Ljakarta/servlet/FilterChain;", "Companion", "server"})
@SourceDebugExtension(value={"SMAP\nRateLimitFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RateLimitFilter.kt\norg/jurassic/server/filter/RateLimitFilter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public class RateLimitFilter
extends OncePerRequestFilter {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final Logger log = LoggerFactory.getLogger(RateLimitFilter.class);
    private final Cache<String, ConcurrentLinkedDeque<Long>> requestLog = Caffeine.newBuilder().expireAfterAccess(Duration.ofMinutes(2L)).maximumSize(10000L).build();
    private static final int PUBLIC_LIMIT = 60;
    private static final int PAYMENT_LIMIT = 10;
    private static final long WINDOW_MS = 60000L;

    protected void doFilterInternal(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response2, @NotNull FilterChain chain) {
        int n;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        Intrinsics.checkNotNullParameter((Object)response2, (String)"response");
        Intrinsics.checkNotNullParameter((Object)chain, (String)"chain");
        String path = request.getRequestURI();
        String string = request.getRemoteAddr();
        if (string == null) {
            string = "unknown";
        }
        String ip = string;
        Intrinsics.checkNotNull((Object)path);
        if (StringsKt.startsWith$default((String)path, (String)"/api/payments", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)path, (String)"/api/bookings/payment", (boolean)false, (int)2, null)) {
            n = 10;
        } else if (StringsKt.startsWith$default((String)path, (String)"/api/public", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)path, (String)"/api/enquiries", (boolean)false, (int)2, null)) {
            n = 60;
        } else {
            chain.doFilter((ServletRequest)request, (ServletResponse)response2);
            return;
        }
        int limit = n;
        String key = ip + ":" + path;
        Object object = this.requestLog.get((Object)key, arg_0 -> RateLimitFilter.doFilterInternal$lambda$0(doFilterInternal.timestamps.1.INSTANCE, arg_0));
        Intrinsics.checkNotNull((Object)object);
        ConcurrentLinkedDeque timestamps2 = (ConcurrentLinkedDeque)object;
        long now = System.currentTimeMillis();
        long cutoff = now - 60000L;
        while (true) {
            boolean bl;
            Long l = (Long)timestamps2.peekFirst();
            if (l != null) {
                long it = ((Number)l).longValue();
                boolean bl2 = false;
                bl = it < cutoff;
            } else {
                bl = false;
            }
            if (!bl) break;
            timestamps2.pollFirst();
        }
        if (timestamps2.size() >= limit) {
            this.log.warn("Rate limit exceeded for " + ip + " on " + path + " (" + timestamps2.size() + "/" + limit + " per minute)");
            response2.setStatus(429);
            response2.setContentType("application/json");
            response2.getWriter().write("{\"error\":\"Too Many Requests\",\"message\":\"Rate limit exceeded. Please try again later.\"}");
            return;
        }
        timestamps2.addLast(now);
        chain.doFilter((ServletRequest)request, (ServletResponse)response2);
    }

    private static final ConcurrentLinkedDeque doFilterInternal$lambda$0(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (ConcurrentLinkedDeque)$tmp0.invoke(p0);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lorg/jurassic/server/filter/RateLimitFilter$Companion;", "", "()V", "PAYMENT_LIMIT", "", "PUBLIC_LIMIT", "WINDOW_MS", "", "server"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

