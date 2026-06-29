/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 */
package org.jurassic.server.controller;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.config.QuickBooksConfig;
import org.jurassic.server.controller.TestController;
import org.jurassic.server.dto.QuickBooksCard;
import org.jurassic.server.dto.QuickBooksCardTokenRequest;
import org.jurassic.server.dto.QuickBooksCardTokenResponse;
import org.jurassic.server.exception.ExpiredAccessTokenException;
import org.jurassic.server.exception.ExpiredRefreshTokenException;
import org.jurassic.server.exception.InvalidGrantException;
import org.jurassic.server.exception.QuickBooksOAuthException;
import org.jurassic.server.service.QuickBooksService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/test"})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001a\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f0\u000bH\u0017J\u001a\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f0\u000bH\u0017J\u001a\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f0\u000bH\u0017J$\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f0\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\rH\u0017J \u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f0\u000bH\u0097@\u00a2\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f0\u000bH\u0097@\u00a2\u0006\u0002\u0010\u0013R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lorg/jurassic/server/controller/TestController;", "", "quickBooksService", "Lorg/jurassic/server/service/QuickBooksService;", "quickBooksConfig", "Lorg/jurassic/server/config/QuickBooksConfig;", "(Lorg/jurassic/server/service/QuickBooksService;Lorg/jurassic/server/config/QuickBooksConfig;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "checkProfile", "Lorg/springframework/http/ResponseEntity;", "", "", "checkQuickBooksConnectivity", "healthCheck", "testOAuthErrorHandling", "errorType", "testPayment", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testPaymentToken", "server"})
public class TestController {
    @NotNull
    private final QuickBooksService quickBooksService;
    @NotNull
    private final QuickBooksConfig quickBooksConfig;
    private final Logger logger;

    public TestController(@NotNull QuickBooksService quickBooksService, @NotNull QuickBooksConfig quickBooksConfig) {
        Intrinsics.checkNotNullParameter((Object)quickBooksService, (String)"quickBooksService");
        Intrinsics.checkNotNullParameter((Object)quickBooksConfig, (String)"quickBooksConfig");
        this.quickBooksService = quickBooksService;
        this.quickBooksConfig = quickBooksConfig;
        this.logger = LoggerFactory.getLogger(TestController.class);
    }

    @GetMapping(value={"/health"})
    @NotNull
    public ResponseEntity<Map<String, Object>> healthCheck() {
        this.logger.info("Health check requested");
        Map healthStatus = new LinkedHashMap();
        healthStatus.put("status", "healthy");
        healthStatus.put("service", "Jurassic Jewels Server");
        healthStatus.put("timestamp", System.currentTimeMillis());
        healthStatus.put("quickbooks", "HEALTHY");
        healthStatus.put("payment_mode", "direct-payment-only");
        healthStatus.put("note", "OAuth flow removed - using direct payment processing");
        ResponseEntity responseEntity = ResponseEntity.ok((Object)healthStatus);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @GetMapping(value={"/profile"})
    @NotNull
    public ResponseEntity<Map<String, Object>> checkProfile() {
        this.logger.info("Profile verification requested");
        Map profileInfo = new LinkedHashMap();
        profileInfo.put("timestamp", System.currentTimeMillis());
        profileInfo.put("quickbooks_environment", this.quickBooksConfig.getEnvironment());
        profileInfo.put("is_sandbox", this.quickBooksConfig.isSandbox());
        profileInfo.put("environment_info", this.quickBooksConfig.getEnvironmentInfo());
        profileInfo.put("payments_url", this.quickBooksConfig.resolvePaymentsUrl());
        profileInfo.put("accounting_url", this.quickBooksConfig.resolveAccountingUrl());
        String detectedProfile = this.quickBooksConfig.isSandbox() ? "dev" : "prod";
        profileInfo.put("detected_profile", detectedProfile);
        profileInfo.put("profile_status", Intrinsics.areEqual((Object)detectedProfile, (Object)"prod") ? "PRODUCTION MODE" : "DEVELOPMENT MODE");
        if (Intrinsics.areEqual((Object)detectedProfile, (Object)"prod")) {
            profileInfo.put("warning", "\u26a0\ufe0f PRODUCTION MODE - Real payments will be processed!");
            profileInfo.put("safety_note", "This is the live environment with real money transactions");
        } else {
            profileInfo.put("info", "\ud83e\uddea DEVELOPMENT MODE - Safe for testing");
            profileInfo.put("safety_note", "This is the sandbox environment with test transactions only");
        }
        ResponseEntity responseEntity = ResponseEntity.ok((Object)profileInfo);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/payment-token"})
    @Nullable
    public Object testPaymentToken(@NotNull Continuation<? super ResponseEntity<Map<String, Object>>> $completion) {
        return TestController.testPaymentToken$suspendImpl(this, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @PostMapping(value={"/payment-token"})
    static /* synthetic */ Object testPaymentToken$suspendImpl(TestController var0, Continuation<? super ResponseEntity<Map<String, Object>>> var1_1) {
        if (!(var1_1 instanceof testPaymentToken.1)) ** GOTO lbl-1000
        var7_2 = var1_1;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var1_1){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ TestController this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TestController.testPaymentToken$suspendImpl(this.this$0, (Continuation<? super ResponseEntity<Map<String, Object>>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Testing QuickBooks card token creation");
                $continuation.L$0 = $this;
                $continuation.label = 1;
                v0 = $this.quickBooksService.createCardToken("test-realm-id", new QuickBooksCardTokenRequest(new QuickBooksCard("Test User", "4111111111111111", "12", "2025", "123", null, 32, null)), (Continuation<? super QuickBooksCardTokenResponse>)$continuation);
                ** if (v0 != var8_4) goto lbl20
lbl19:
                // 1 sources

                return var8_4;
lbl20:
                // 1 sources

                ** GOTO lbl27
            }
            case 1: {
                $this = (TestController)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl27:
                    // 2 sources

                    tokenResponse = (QuickBooksCardTokenResponse)v0;
                    var4_7 = new Pair[]{TuplesKt.to((Object)"success", (Object)Boxing.boxBoolean((boolean)true)), TuplesKt.to((Object)"message", (Object)"QuickBooks card token created successfully"), TuplesKt.to((Object)"token", (Object)tokenResponse)};
                    var2_9 = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])var4_7));
                    Intrinsics.checkNotNull((Object)var2_9);
                }
                catch (Exception e) {
                    $this.logger.error("QuickBooks card token test failed: " + e.getMessage(), (Throwable)e);
                    var5_10 = new Pair[]{TuplesKt.to((Object)"success", (Object)Boxing.boxBoolean((boolean)false)), TuplesKt.to((Object)"message", (Object)("QuickBooks card token creation failed: " + e.getMessage()))};
                    var4_8 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])var5_10));
                    Intrinsics.checkNotNull((Object)var4_8);
                    var2_9 = var4_8;
                }
                return var2_9;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @GetMapping(value={"/quickbooks-connectivity"})
    @NotNull
    public ResponseEntity<Map<String, Object>> checkQuickBooksConnectivity() {
        this.logger.info("QuickBooks Service connectivity check requested");
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"status", (Object)"HEALTHY"), TuplesKt.to((Object)"service", (Object)"QuickBooks Payment Service"), TuplesKt.to((Object)"environment", (Object)"direct-payment-only"), TuplesKt.to((Object)"note", (Object)"OAuth flow removed - using direct payment processing"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
        Map connectivityStatus = MapsKt.mapOf((Pair[])pairArray);
        ResponseEntity responseEntity = ResponseEntity.ok((Object)connectivityStatus);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/payment"})
    @Nullable
    public Object testPayment(@NotNull Continuation<? super ResponseEntity<Map<String, Object>>> $completion) {
        return TestController.testPayment$suspendImpl(this, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @PostMapping(value={"/payment"})
    static /* synthetic */ Object testPayment$suspendImpl(TestController var0, Continuation<? super ResponseEntity<Map<String, Object>>> var1_1) {
        if (!(var1_1 instanceof testPayment.1)) ** GOTO lbl-1000
        var7_2 = var1_1;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var1_1){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ TestController this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TestController.testPayment$suspendImpl(this.this$0, (Continuation<? super ResponseEntity<Map<String, Object>>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Testing complete QuickBooks payment flow");
                $continuation.L$0 = $this;
                $continuation.label = 1;
                v0 = $this.quickBooksService.createCardToken("test-realm-id", new QuickBooksCardTokenRequest(new QuickBooksCard("Test User", "4111111111111111", "12", "2025", "123", null, 32, null)), (Continuation<? super QuickBooksCardTokenResponse>)$continuation);
                ** if (v0 != var8_4) goto lbl20
lbl19:
                // 1 sources

                return var8_4;
lbl20:
                // 1 sources

                ** GOTO lbl27
            }
            case 1: {
                $this = (TestController)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl27:
                    // 2 sources

                    tokenResponse = (QuickBooksCardTokenResponse)v0;
                    var4_7 = new Pair[]{TuplesKt.to((Object)"success", (Object)Boxing.boxBoolean((boolean)true)), TuplesKt.to((Object)"message", (Object)"QuickBooks card token created successfully (payment requires realmId)"), TuplesKt.to((Object)"token", (Object)tokenResponse), TuplesKt.to((Object)"note", (Object)"To test full payment flow, configure QuickBooks realmId and access token")};
                    var2_9 = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])var4_7));
                    Intrinsics.checkNotNull((Object)var2_9);
                }
                catch (Exception e) {
                    $this.logger.error("QuickBooks payment test failed: " + e.getMessage(), (Throwable)e);
                    var5_10 = new Pair[]{TuplesKt.to((Object)"success", (Object)Boxing.boxBoolean((boolean)false)), TuplesKt.to((Object)"message", (Object)("QuickBooks payment test failed: " + e.getMessage()))};
                    var4_8 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])var5_10));
                    Intrinsics.checkNotNull((Object)var4_8);
                    var2_9 = var4_8;
                }
                return var2_9;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @PostMapping(value={"/test-oauth-errors"})
    @NotNull
    public ResponseEntity<Map<String, Object>> testOAuthErrorHandling(@RequestParam @NotNull String errorType) {
        Intrinsics.checkNotNullParameter((Object)errorType, (String)"errorType");
        this.logger.info("Testing OAuth error handling for error type: " + errorType);
        String string = errorType.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
        switch (string) {
            case "expired_access_token": {
                throw new ExpiredAccessTokenException("test-realm-id");
            }
            case "expired_refresh_token": {
                throw new ExpiredRefreshTokenException("test-realm-id");
            }
            case "invalid_grant": {
                throw new InvalidGrantException("test-realm-id");
            }
            case "quickbooks_oauth": {
                throw new QuickBooksOAuthException("test-realm-id", "TEST_ERROR", "Test QuickBooks OAuth error");
            }
        }
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid error type"), TuplesKt.to((Object)"message", (Object)"Supported error types: expired_access_token, expired_refresh_token, invalid_grant, quickbooks_oauth"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
        ResponseEntity responseEntity = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
        Intrinsics.checkNotNull((Object)responseEntity);
        return responseEntity;
    }
}

