/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.scheduling.annotation.Scheduled
 *  org.springframework.stereotype.Service
 */
package org.jurassic.server.service;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.config.QuickBooksTokenRefreshConfig;
import org.jurassic.server.dto.QuickBooksTokenResponse;
import org.jurassic.server.entity.QuickBooksMerchantTokens;
import org.jurassic.server.exception.ExpiredRefreshTokenException;
import org.jurassic.server.exception.InvalidGrantException;
import org.jurassic.server.service.QuickBooksOAuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0017J\b\u0010\f\u001a\u00020\u000bH\u0017J\u0019\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0012\u00a2\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u000bH\u0017R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lorg/jurassic/server/service/QuickBooksTokenRefreshService;", "", "quickBooksOAuthService", "Lorg/jurassic/server/service/QuickBooksOAuthService;", "tokenRefreshConfig", "Lorg/jurassic/server/config/QuickBooksTokenRefreshConfig;", "(Lorg/jurassic/server/service/QuickBooksOAuthService;Lorg/jurassic/server/config/QuickBooksTokenRefreshConfig;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "autoRefreshTokens", "", "cleanupExpiredTokens", "parseTokenExpirationTime", "", "tokenExpiresAt", "", "(Ljava/lang/String;)Ljava/lang/Long;", "proactiveTokenRefresh", "server"})
@SourceDebugExtension(value={"SMAP\nQuickBooksTokenRefreshService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickBooksTokenRefreshService.kt\norg/jurassic/server/service/QuickBooksTokenRefreshService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n1855#2,2:186\n1855#2,2:188\n1855#2,2:190\n*S KotlinDebug\n*F\n+ 1 QuickBooksTokenRefreshService.kt\norg/jurassic/server/service/QuickBooksTokenRefreshService\n*L\n41#1:186,2\n74#1:188,2\n117#1:190,2\n*E\n"})
public class QuickBooksTokenRefreshService {
    @NotNull
    private final QuickBooksOAuthService quickBooksOAuthService;
    @NotNull
    private final QuickBooksTokenRefreshConfig tokenRefreshConfig;
    private final Logger logger;

    public QuickBooksTokenRefreshService(@NotNull QuickBooksOAuthService quickBooksOAuthService, @NotNull QuickBooksTokenRefreshConfig tokenRefreshConfig) {
        Intrinsics.checkNotNullParameter((Object)quickBooksOAuthService, (String)"quickBooksOAuthService");
        Intrinsics.checkNotNullParameter((Object)tokenRefreshConfig, (String)"tokenRefreshConfig");
        this.quickBooksOAuthService = quickBooksOAuthService;
        this.tokenRefreshConfig = tokenRefreshConfig;
        this.logger = LoggerFactory.getLogger(QuickBooksTokenRefreshService.class);
    }

    @Scheduled(fixedRate=30L, timeUnit=TimeUnit.MINUTES)
    public void autoRefreshTokens() {
        if (!this.tokenRefreshConfig.getEnabled()) {
            this.logger.debug("Token refresh is disabled, skipping auto-refresh check");
            return;
        }
        this.logger.info("Starting automatic token refresh check");
        long now = System.currentTimeMillis();
        long fiveMinutesFromNow = now + 300000L;
        try {
            List<QuickBooksMerchantTokens> merchants = this.quickBooksOAuthService.getAllMerchants();
            if (merchants.isEmpty()) {
                this.logger.debug("No QuickBooks merchants found; skipping auto-refresh");
                return;
            }
            Iterable $this$forEach$iv = merchants;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                QuickBooksMerchantTokens merchant = (QuickBooksMerchantTokens)element$iv;
                boolean bl = false;
                try {
                    if (merchant.getExpiresAt() > fiveMinutesFromNow) continue;
                    this.logger.info("Auto-refreshing token for realm: " + merchant.getRealmId());
                    BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksTokenResponse>, Object>(this, merchant, null){
                        int label;
                        final /* synthetic */ QuickBooksTokenRefreshService this$0;
                        final /* synthetic */ QuickBooksMerchantTokens $merchant;
                        {
                            this.this$0 = $receiver;
                            this.$merchant = $merchant;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         * Enabled force condition propagation
                         * Lifted jumps to return sites
                         */
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object object) {
                            Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)object);
                                    this.label = 1;
                                    Object object3 = QuickBooksTokenRefreshService.access$getQuickBooksOAuthService$p(this.this$0).refreshAccessToken(this.$merchant.getRealmId(), (Continuation<? super QuickBooksTokenResponse>)((Continuation)this));
                                    if (object3 != object2) return object3;
                                    return object2;
                                }
                                case 1: {
                                    void $result;
                                    ResultKt.throwOnFailure((Object)$result);
                                    Object object3 = $result;
                                    return object3;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksTokenResponse> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)1, null);
                    this.logger.info("Successfully auto-refreshed token for realm: " + merchant.getRealmId());
                }
                catch (ExpiredRefreshTokenException e) {
                    this.logger.error("Refresh token expired for realm " + merchant.getRealmId() + "; will require re-authentication");
                }
                catch (InvalidGrantException e) {
                    this.logger.error("Invalid grant while auto-refreshing realm " + merchant.getRealmId() + "; will require re-authorization");
                }
                catch (Exception e) {
                    this.logger.error("Failed to auto-refresh token for realm " + merchant.getRealmId() + ": " + e.getMessage(), (Throwable)e);
                }
            }
        }
        catch (Exception e) {
            this.logger.error("Error during automatic token refresh check: " + e.getMessage(), (Throwable)e);
        }
    }

    @Scheduled(cron="0 0 2 * * ?")
    public void cleanupExpiredTokens() {
        this.logger.info("Starting daily cleanup of expired QuickBooks tokens");
        try {
            List<QuickBooksMerchantTokens> merchants = this.quickBooksOAuthService.getAllMerchants();
            Iterable $this$forEach$iv = merchants;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                QuickBooksMerchantTokens merchant = (QuickBooksMerchantTokens)element$iv;
                boolean bl = false;
                if (merchant.getExpiresAt() > System.currentTimeMillis()) continue;
                this.logger.info("Token expired for realm " + merchant.getRealmId() + "; attempting refresh before cleanup");
                try {
                    BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksTokenResponse>, Object>(this, merchant, null){
                        int label;
                        final /* synthetic */ QuickBooksTokenRefreshService this$0;
                        final /* synthetic */ QuickBooksMerchantTokens $merchant;
                        {
                            this.this$0 = $receiver;
                            this.$merchant = $merchant;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         * Enabled force condition propagation
                         * Lifted jumps to return sites
                         */
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object object) {
                            Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)object);
                                    this.label = 1;
                                    Object object3 = QuickBooksTokenRefreshService.access$getQuickBooksOAuthService$p(this.this$0).refreshAccessToken(this.$merchant.getRealmId(), (Continuation<? super QuickBooksTokenResponse>)((Continuation)this));
                                    if (object3 != object2) return object3;
                                    return object2;
                                }
                                case 1: {
                                    void $result;
                                    ResultKt.throwOnFailure((Object)$result);
                                    Object object3 = $result;
                                    return object3;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksTokenResponse> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)1, null);
                    this.logger.info("Successfully refreshed expired token for realm: " + merchant.getRealmId());
                }
                catch (ExpiredRefreshTokenException e) {
                    this.logger.warn("Refresh token expired for realm " + merchant.getRealmId() + "; removing tokens (re-auth required)");
                    this.quickBooksOAuthService.removeMerchantTokens(merchant.getRealmId());
                }
                catch (InvalidGrantException e) {
                    this.logger.warn("Invalid grant for realm " + merchant.getRealmId() + "; removing tokens (re-authorization required)");
                    this.quickBooksOAuthService.removeMerchantTokens(merchant.getRealmId());
                }
                catch (Exception e) {
                    this.logger.error("Failed to refresh token for realm " + merchant.getRealmId() + ": " + e.getMessage() + "; leaving tokens in place", (Throwable)e);
                }
            }
        }
        catch (Exception e) {
            this.logger.error("Error during token cleanup: " + e.getMessage(), (Throwable)e);
        }
    }

    @Scheduled(fixedRate=15L, timeUnit=TimeUnit.MINUTES)
    public void proactiveTokenRefresh() {
        if (!this.tokenRefreshConfig.getEnabled()) {
            this.logger.debug("Token refresh is disabled, skipping proactive refresh check");
            return;
        }
        this.logger.debug("Starting proactive token refresh check");
        try {
            List<QuickBooksMerchantTokens> merchants = this.quickBooksOAuthService.getAllMerchants();
            if (merchants.isEmpty()) {
                return;
            }
            long thresholdMs = (long)(this.tokenRefreshConfig.getProactiveThresholdHours() * 60 * 60) * 1000L;
            long thresholdTime = System.currentTimeMillis() + thresholdMs;
            Iterable $this$forEach$iv = merchants;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                QuickBooksMerchantTokens merchant = (QuickBooksMerchantTokens)element$iv;
                boolean bl = false;
                long l = merchant.getExpiresAt();
                boolean bl2 = 1L <= l ? l <= thresholdTime : false;
                if (!bl2) continue;
                this.logger.info("Proactively refreshing token for realm " + merchant.getRealmId() + " (expires within " + this.tokenRefreshConfig.getProactiveThresholdHours() + "h)");
                try {
                    BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksTokenResponse>, Object>(this, merchant, null){
                        int label;
                        final /* synthetic */ QuickBooksTokenRefreshService this$0;
                        final /* synthetic */ QuickBooksMerchantTokens $merchant;
                        {
                            this.this$0 = $receiver;
                            this.$merchant = $merchant;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         * Enabled force condition propagation
                         * Lifted jumps to return sites
                         */
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object object) {
                            Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)object);
                                    this.label = 1;
                                    Object object3 = QuickBooksTokenRefreshService.access$getQuickBooksOAuthService$p(this.this$0).refreshAccessToken(this.$merchant.getRealmId(), (Continuation<? super QuickBooksTokenResponse>)((Continuation)this));
                                    if (object3 != object2) return object3;
                                    return object2;
                                }
                                case 1: {
                                    void $result;
                                    ResultKt.throwOnFailure((Object)$result);
                                    Object object3 = $result;
                                    return object3;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksTokenResponse> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)1, null);
                    this.logger.info("Successfully proactively refreshed token for realm: " + merchant.getRealmId());
                }
                catch (ExpiredRefreshTokenException e) {
                    this.logger.warn("Proactive refresh failed; refresh token expired for realm " + merchant.getRealmId());
                }
                catch (InvalidGrantException e) {
                    this.logger.warn("Proactive refresh failed; invalid grant for realm " + merchant.getRealmId());
                }
                catch (Exception e) {
                    this.logger.error("Failed to proactively refresh token for realm " + merchant.getRealmId() + ": " + e.getMessage(), (Throwable)e);
                }
            }
        }
        catch (Exception e) {
            this.logger.error("Error during proactive token refresh: " + e.getMessage(), (Throwable)e);
        }
    }

    private Long parseTokenExpirationTime(String tokenExpiresAt) {
        Long l;
        if (tokenExpiresAt == null || Intrinsics.areEqual((Object)tokenExpiresAt, (Object)"Unknown")) {
            return null;
        }
        try {
            Long l2;
            CharSequence charSequence = tokenExpiresAt;
            boolean match = new Regex("(\\w{3})\\s+(\\d{2}),\\s+(\\d{4})\\s+at\\s+(\\d{2}):(\\d{2}):(\\d{2})").matches(charSequence);
            if (match) {
                CharSequence charSequence2 = tokenExpiresAt;
                Regex regex = new Regex("\\s+");
                int n = 0;
                List parts = regex.split(charSequence2, n);
                String month = (String)parts.get(0);
                String day = StringsKt.removeSuffix((String)((String)parts.get(1)), (CharSequence)",");
                String year = (String)parts.get(2);
                String time = (String)parts.get(4);
                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"Jan", (Object)0), TuplesKt.to((Object)"Feb", (Object)1), TuplesKt.to((Object)"Mar", (Object)2), TuplesKt.to((Object)"Apr", (Object)3), TuplesKt.to((Object)"May", (Object)4), TuplesKt.to((Object)"Jun", (Object)5), TuplesKt.to((Object)"Jul", (Object)6), TuplesKt.to((Object)"Aug", (Object)7), TuplesKt.to((Object)"Sep", (Object)8), TuplesKt.to((Object)"Oct", (Object)9), TuplesKt.to((Object)"Nov", (Object)10), TuplesKt.to((Object)"Dec", (Object)11)};
                Map monthMap = MapsKt.mapOf((Pair[])pairArray);
                String[] stringArray = new String[]{":"};
                List timeParts = StringsKt.split$default((CharSequence)time, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
                int hour = Integer.parseInt((String)timeParts.get(0));
                int minute = Integer.parseInt((String)timeParts.get(1));
                int second = Integer.parseInt((String)timeParts.get(2));
                Integer n2 = (Integer)monthMap.get(month);
                Date date = new Date(Integer.parseInt(year) - 1900, n2 != null ? n2 : 0, Integer.parseInt(day), hour, minute, second);
                l2 = date.getTime();
            } else {
                l2 = null;
            }
            l = l2;
        }
        catch (Exception e) {
            this.logger.warn("Failed to parse token expiration time: " + tokenExpiresAt, (Throwable)e);
            l = null;
        }
        return l;
    }

    public static final /* synthetic */ QuickBooksOAuthService access$getQuickBooksOAuthService$p(QuickBooksTokenRefreshService $this) {
        return $this.quickBooksOAuthService;
    }
}

