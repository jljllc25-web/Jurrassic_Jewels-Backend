/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.reactive.AwaitKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.reactivestreams.Publisher
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.http.MediaType
 *  org.springframework.http.ResponseEntity
 *  org.springframework.stereotype.Service
 *  org.springframework.web.reactive.function.client.WebClient
 *  org.springframework.web.reactive.function.client.WebClient$Builder
 *  org.springframework.web.reactive.function.client.WebClient$RequestBodySpec
 *  org.springframework.web.reactive.function.client.WebClientResponseException
 */
package org.jurassic.server.service;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.reactive.AwaitKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.config.QuickBooksConfig;
import org.jurassic.server.dto.QuickBooksCardTokenRequest;
import org.jurassic.server.dto.QuickBooksCardTokenResponse;
import org.jurassic.server.dto.QuickBooksChargeRequest;
import org.jurassic.server.dto.QuickBooksChargeResponse;
import org.jurassic.server.dto.QuickBooksChargeResult;
import org.jurassic.server.dto.QuickBooksOperationResult;
import org.jurassic.server.exception.ExpiredAccessTokenException;
import org.jurassic.server.exception.ExpiredRefreshTokenException;
import org.jurassic.server.exception.InvalidGrantException;
import org.jurassic.server.exception.QuickBooksOAuthException;
import org.jurassic.server.service.QuickBooksOAuthService;
import org.jurassic.server.service.QuickBooksService;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u001cJ6\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0011H\u0096@\u00a2\u0006\u0002\u0010!J\u001e\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u001cR\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2={"Lorg/jurassic/server/service/QuickBooksService;", "", "webClientBuilder", "Lorg/springframework/web/reactive/function/client/WebClient$Builder;", "quickBooksConfig", "Lorg/jurassic/server/config/QuickBooksConfig;", "quickBooksOAuthService", "Lorg/jurassic/server/service/QuickBooksOAuthService;", "(Lorg/springframework/web/reactive/function/client/WebClient$Builder;Lorg/jurassic/server/config/QuickBooksConfig;Lorg/jurassic/server/service/QuickBooksOAuthService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "webClient", "Lorg/springframework/web/reactive/function/client/WebClient;", "createCardToken", "Lorg/jurassic/server/dto/QuickBooksCardTokenResponse;", "realmId", "", "cardTokenRequest", "Lorg/jurassic/server/dto/QuickBooksCardTokenRequest;", "(Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksCardTokenRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCharge", "Lorg/jurassic/server/dto/QuickBooksChargeResult;", "chargeRequest", "Lorg/jurassic/server/dto/QuickBooksChargeRequest;", "(Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksChargeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCharge", "chargeId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refundCharge", "Lorg/jurassic/server/dto/QuickBooksOperationResult;", "amount", "description", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "voidCharge", "server"})
public class QuickBooksService {
    @NotNull
    private final WebClient.Builder webClientBuilder;
    @NotNull
    private final QuickBooksConfig quickBooksConfig;
    @NotNull
    private final QuickBooksOAuthService quickBooksOAuthService;
    private final Logger logger;
    @NotNull
    private final WebClient webClient;

    public QuickBooksService(@NotNull WebClient.Builder webClientBuilder, @NotNull QuickBooksConfig quickBooksConfig, @NotNull QuickBooksOAuthService quickBooksOAuthService) {
        Intrinsics.checkNotNullParameter((Object)webClientBuilder, (String)"webClientBuilder");
        Intrinsics.checkNotNullParameter((Object)quickBooksConfig, (String)"quickBooksConfig");
        Intrinsics.checkNotNullParameter((Object)quickBooksOAuthService, (String)"quickBooksOAuthService");
        this.webClientBuilder = webClientBuilder;
        this.quickBooksConfig = quickBooksConfig;
        this.quickBooksOAuthService = quickBooksOAuthService;
        this.logger = LoggerFactory.getLogger(QuickBooksService.class);
        WebClient webClient = this.webClientBuilder.build();
        Intrinsics.checkNotNullExpressionValue((Object)webClient, (String)"build(...)");
        this.webClient = webClient;
        this.logger.info("\ud83d\ude80 QuickBooks Payment Service initialized");
        this.logger.info("\ud83d\udcca Environment: " + this.quickBooksConfig.getEnvironmentInfo());
        this.logger.info("\ud83c\udf10 Payments URL: " + this.quickBooksConfig.resolvePaymentsUrl());
        this.logger.info("\ud83d\udd10 OAuth URL: " + this.quickBooksConfig.getOAuthBaseUrl());
    }

    @Nullable
    public Object createCardToken(@NotNull String realmId, @NotNull QuickBooksCardTokenRequest cardTokenRequest, @NotNull Continuation<? super QuickBooksCardTokenResponse> $completion) {
        return QuickBooksService.createCardToken$suspendImpl(this, realmId, cardTokenRequest, $completion);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ Object createCardToken$suspendImpl(QuickBooksService var0, String var1_1, QuickBooksCardTokenRequest var2_2, Continuation<? super QuickBooksCardTokenResponse> var3_3) {
        if (!(var3_3 instanceof createCardToken.1)) ** GOTO lbl-1000
        var11_4 = var3_3;
        if ((var11_4.label & -2147483648) != 0) {
            var11_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var3_3){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksService.createCardToken$suspendImpl(this.this$0, null, null, (Continuation<? super QuickBooksCardTokenResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Creating card token for realm: " + realmId);
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = cardTokenRequest;
                $continuation.label = 1;
                v0 = $this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                ** if (v0 != var12_6) goto lbl22
lbl21:
                // 1 sources

                return var12_6;
lbl22:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                cardTokenRequest = (QuickBooksCardTokenRequest)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl31:
                    // 2 sources

                    var5_7 = (String)v0;
                }
                catch (ExpiredAccessTokenException e) {
                    $this.logger.error("Access token expired for realm: " + realmId);
                    throw e;
                }
                catch (ExpiredRefreshTokenException e) {
                    $this.logger.error("Refresh token expired for realm: " + realmId);
                    throw e;
                }
                catch (InvalidGrantException e) {
                    $this.logger.error("Invalid grant for realm: " + realmId);
                    throw e;
                }
                catch (QuickBooksOAuthException e) {
                    $this.logger.error("QuickBooks OAuth error for realm: " + realmId);
                    throw e;
                }
                catch (Exception e) {
                    $this.logger.error("Failed to get valid access token for realm: " + realmId, (Throwable)e);
                    throw new ExpiredAccessTokenException(realmId);
                }
                accessToken = var5_7;
                if (accessToken == null) {
                    $this.logger.error("No valid access token found for realm: " + realmId);
                    throw new ExpiredAccessTokenException(realmId);
                }
                v1 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toString(...)");
                requestId = v1;
                var9_15 = new String[]{"Bearer " + accessToken};
                v2 = (WebClient.RequestBodySpec)((WebClient.RequestBodySpec)$this.webClient.post().uri($this.quickBooksConfig.resolvePaymentsUrl() + "/tokens", new Object[0])).header("Authorization", var9_15);
                var9_15 = new String[]{requestId};
                v3 = ((WebClient.RequestBodySpec)v2.header("Request-Id", var9_15)).contentType(MediaType.APPLICATION_JSON).bodyValue((Object)cardTokenRequest).retrieve().toEntity(QuickBooksCardTokenResponse.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"toEntity(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var12_6) goto lbl69
lbl68:
                // 1 sources

                return var12_6;
lbl69:
                // 1 sources

                ** GOTO lbl77
            }
            case 2: {
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl77:
                    // 2 sources

                    if ((v5 = (entity = (ResponseEntity)v4).getHeaders().getFirst("intuit_tid")) == null) {
                        v5 = entity.getHeaders().getFirst("Intuit-Tid");
                    }
                    if ((intuitTidHeader = v5) != null) {
                        $this.logger.info("Received intuit_tid for token creation: " + intuitTidHeader);
                    }
                    v6 = (QuickBooksCardTokenResponse)entity.getBody();
                    if (v6 == null) {
                        throw new RuntimeException("Empty response from QuickBooks token endpoint");
                    }
                    var6_13 = v6;
                }
                catch (WebClientResponseException e) {
                    $this.logger.error("Failed to create card token: " + e.getResponseBodyAsString());
                    v7 /* !! */  = e.getHeaders();
                    if (v7 /* !! */  == null || (v7 /* !! */  = v7 /* !! */ .getFirst("intuit_tid")) == null) {
                        v8 = e.getHeaders();
                        v7 /* !! */  = v8 != null ? v8.getFirst("Intuit-Tid") : null;
                    }
                    if ((intuitTid /* !! */  = v7 /* !! */ ) != null) {
                        $this.logger.warn("intuit_tid for failed token creation: " + (String)intuitTid /* !! */ );
                    }
                    switch (e.getStatusCode().value()) {
                        case 401: {
                            $this.logger.error("Authentication failed for realm: " + realmId);
                            throw new ExpiredAccessTokenException(realmId);
                        }
                        case 403: {
                            $this.logger.error("Insufficient permissions for realm: " + realmId);
                            throw new InvalidGrantException(realmId);
                        }
                    }
                    throw new QuickBooksOAuthException(realmId, "CARD_TOKEN_FAILED", "Card tokenization failed: " + e.getMessage());
                }
                return var6_13;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object createCharge(@NotNull String realmId, @NotNull QuickBooksChargeRequest chargeRequest, @NotNull Continuation<? super QuickBooksChargeResult> $completion) {
        return QuickBooksService.createCharge$suspendImpl(this, realmId, chargeRequest, $completion);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ Object createCharge$suspendImpl(QuickBooksService var0, String var1_1, QuickBooksChargeRequest var2_2, Continuation<? super QuickBooksChargeResult> var3_3) {
        if (!(var3_3 instanceof createCharge.1)) ** GOTO lbl-1000
        var10_4 = var3_3;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var3_3){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksService.createCharge$suspendImpl(this.this$0, null, null, (Continuation<? super QuickBooksChargeResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Creating charge for realm: " + realmId + ", amount: " + chargeRequest.getAmount());
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = chargeRequest;
                $continuation.label = 1;
                v0 = $this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                ** if (v0 != var11_6) goto lbl22
lbl21:
                // 1 sources

                return var11_6;
lbl22:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                chargeRequest = (QuickBooksChargeRequest)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl31:
                    // 2 sources

                    var5_7 = (String)v0;
                }
                catch (ExpiredAccessTokenException e) {
                    $this.logger.error("Access token expired for realm: " + realmId);
                    throw e;
                }
                catch (ExpiredRefreshTokenException e) {
                    $this.logger.error("Refresh token expired for realm: " + realmId);
                    throw e;
                }
                catch (InvalidGrantException e) {
                    $this.logger.error("Invalid grant for realm: " + realmId);
                    throw e;
                }
                catch (QuickBooksOAuthException e) {
                    $this.logger.error("QuickBooks OAuth error for realm: " + realmId);
                    throw e;
                }
                catch (Exception e) {
                    $this.logger.error("Failed to get valid access token for realm: " + realmId, (Throwable)e);
                    throw new ExpiredAccessTokenException(realmId);
                }
                accessToken = var5_7;
                if (accessToken == null) {
                    $this.logger.error("No valid access token found for realm: " + realmId);
                    throw new ExpiredAccessTokenException(realmId);
                }
                v1 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toString(...)");
                requestId = v1;
                var8_15 = new String[]{"Bearer " + accessToken};
                v2 = (WebClient.RequestBodySpec)((WebClient.RequestBodySpec)$this.webClient.post().uri($this.quickBooksConfig.resolvePaymentsUrl() + "/charges", new Object[0])).header("Authorization", var8_15);
                var8_15 = new String[]{requestId};
                v3 = ((WebClient.RequestBodySpec)v2.header("Request-Id", var8_15)).contentType(MediaType.APPLICATION_JSON).bodyValue((Object)chargeRequest).retrieve().toEntity(QuickBooksChargeResponse.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"toEntity(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var11_6) goto lbl69
lbl68:
                // 1 sources

                return var11_6;
lbl69:
                // 1 sources

                ** GOTO lbl77
            }
            case 2: {
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl77:
                    // 2 sources

                    if ((v5 = (entity = (ResponseEntity)v4).getHeaders().getFirst("intuit_tid")) == null) {
                        v5 = entity.getHeaders().getFirst("Intuit-Tid");
                    }
                    if ((intuitTidHeader = v5) != null) {
                        $this.logger.info("Received intuit_tid for charge: " + intuitTidHeader);
                    }
                    v6 = (QuickBooksChargeResponse)entity.getBody();
                    if (v6 == null) {
                        throw new RuntimeException("Empty response from QuickBooks charges endpoint");
                    }
                    body = v6;
                    var6_13 = new QuickBooksChargeResult(body, intuitTidHeader);
                }
                catch (WebClientResponseException e) {
                    $this.logger.error("Failed to create charge: " + e.getResponseBodyAsString());
                    v7 /* !! */  = e.getHeaders();
                    if (v7 /* !! */  == null || (v7 /* !! */  = v7 /* !! */ .getFirst("intuit_tid")) == null) {
                        v8 = e.getHeaders();
                        v7 /* !! */  = v8 != null ? v8.getFirst("Intuit-Tid") : null;
                    }
                    if ((intuitTid /* !! */  = v7 /* !! */ ) != null) {
                        $this.logger.warn("intuit_tid for failed charge: " + (String)intuitTid /* !! */ );
                    }
                    switch (e.getStatusCode().value()) {
                        case 401: {
                            $this.logger.error("Authentication failed for realm: " + realmId);
                            throw new ExpiredAccessTokenException(realmId);
                        }
                        case 403: {
                            $this.logger.error("Insufficient permissions for realm: " + realmId);
                            throw new InvalidGrantException(realmId);
                        }
                    }
                    throw new QuickBooksOAuthException(realmId, "CHARGE_FAILED", "Charge creation failed: " + e.getMessage());
                }
                return var6_13;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getCharge(@NotNull String realmId, @NotNull String chargeId, @NotNull Continuation<? super QuickBooksChargeResult> $completion) {
        return QuickBooksService.getCharge$suspendImpl(this, realmId, chargeId, $completion);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ Object getCharge$suspendImpl(QuickBooksService var0, String var1_1, String var2_2, Continuation<? super QuickBooksChargeResult> var3_3) {
        if (!(var3_3 instanceof getCharge.1)) ** GOTO lbl-1000
        var9_4 = var3_3;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var3_3){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksService.getCharge$suspendImpl(this.this$0, null, null, (Continuation<? super QuickBooksChargeResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Retrieving charge: " + chargeId + " for realm: " + realmId);
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = chargeId;
                $continuation.label = 1;
                v0 = $this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl27
            }
            case 1: {
                chargeId = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId + ". Please refresh the token.");
                }
                accessToken = v1;
                var7_8 = new String[]{"Bearer " + accessToken};
                v2 = $this.webClient.get().uri($this.quickBooksConfig.resolvePaymentsUrl() + "/charges/" + chargeId, new Object[0]).header("Authorization", var7_8).retrieve().toEntity(QuickBooksChargeResponse.class);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"toEntity(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v3 = AwaitKt.awaitSingle((Publisher)((Publisher)v2), (Continuation)$continuation);
                ** if (v3 != var10_6) goto lbl43
lbl42:
                // 1 sources

                return var10_6;
lbl43:
                // 1 sources

                ** GOTO lbl50
            }
            case 2: {
                $this = (QuickBooksService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl50:
                    // 2 sources

                    if ((v4 = (entity = (ResponseEntity)v3).getHeaders().getFirst("intuit_tid")) == null) {
                        v4 = entity.getHeaders().getFirst("Intuit-Tid");
                    }
                    if ((intuitTidHeader = v4) != null) {
                        $this.logger.info("Received intuit_tid for charge retrieval: " + intuitTidHeader);
                    }
                    v5 = (QuickBooksChargeResponse)entity.getBody();
                    if (v5 == null) {
                        throw new RuntimeException("Empty response from QuickBooks get charge endpoint");
                    }
                    body = v5;
                    var5_10 = new QuickBooksChargeResult(body, intuitTidHeader);
                }
                catch (WebClientResponseException e) {
                    $this.logger.error("Failed to retrieve charge: " + e.getResponseBodyAsString());
                    v6 /* !! */  = e.getHeaders();
                    if (v6 /* !! */  == null || (v6 /* !! */  = v6 /* !! */ .getFirst("intuit_tid")) == null) {
                        v7 = e.getHeaders();
                        v6 /* !! */  = v7 != null ? v7.getFirst("Intuit-Tid") : null;
                    }
                    if ((intuitTid /* !! */  = v6 /* !! */ ) != null) {
                        $this.logger.warn("intuit_tid for failed charge retrieval: " + (String)intuitTid /* !! */ );
                    }
                    throw new RuntimeException("Charge retrieval failed: " + e.getMessage());
                }
                return var5_10;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object voidCharge(@NotNull String realmId, @NotNull String chargeId, @NotNull Continuation<? super QuickBooksOperationResult> $completion) {
        return QuickBooksService.voidCharge$suspendImpl(this, realmId, chargeId, $completion);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ Object voidCharge$suspendImpl(QuickBooksService var0, String var1_1, String var2_2, Continuation<? super QuickBooksOperationResult> var3_3) {
        if (!(var3_3 instanceof voidCharge.1)) ** GOTO lbl-1000
        var10_4 = var3_3;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var3_3){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksService.voidCharge$suspendImpl(this.this$0, null, null, (Continuation<? super QuickBooksOperationResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Voiding charge: " + chargeId + " for realm: " + realmId);
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = chargeId;
                $continuation.label = 1;
                v0 = $this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl27
            }
            case 1: {
                chargeId = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId + ". Please refresh the token.");
                }
                accessToken = v1;
                var7_8 = new String[]{"Bearer " + accessToken};
                v2 = ((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)$this.webClient.post().uri($this.quickBooksConfig.resolvePaymentsUrl() + "/charges/" + chargeId + "/void", new Object[0])).header("Authorization", var7_8)).contentType(MediaType.APPLICATION_JSON).retrieve().toEntity(Map.class);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"toEntity(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v3 = AwaitKt.awaitSingle((Publisher)((Publisher)v2), (Continuation)$continuation);
                ** if (v3 != var11_6) goto lbl43
lbl42:
                // 1 sources

                return var11_6;
lbl43:
                // 1 sources

                ** GOTO lbl50
            }
            case 2: {
                $this = (QuickBooksService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl50:
                    // 2 sources

                    if ((v4 = (entity = (ResponseEntity)v3).getHeaders().getFirst("intuit_tid")) == null) {
                        v4 = entity.getHeaders().getFirst("Intuit-Tid");
                    }
                    if ((intuitTidHeader = v4) != null) {
                        $this.logger.info("Received intuit_tid for void: " + intuitTidHeader);
                    }
                    if ((v5 = (var8_13 = entity.getBody()) instanceof Map != false ? (Map)var8_13 : null) == null) {
                        v5 = MapsKt.emptyMap();
                    }
                    var5_10 = new QuickBooksOperationResult(v5, intuitTidHeader);
                }
                catch (WebClientResponseException e) {
                    $this.logger.error("Failed to void charge: " + e.getResponseBodyAsString());
                    v6 /* !! */  = e.getHeaders();
                    if (v6 /* !! */  == null || (v6 /* !! */  = v6 /* !! */ .getFirst("intuit_tid")) == null) {
                        v7 = e.getHeaders();
                        v6 /* !! */  = v7 != null ? v7.getFirst("Intuit-Tid") : null;
                    }
                    if ((intuitTid /* !! */  = v6 /* !! */ ) != null) {
                        $this.logger.warn("intuit_tid for failed void: " + (String)intuitTid /* !! */ );
                    }
                    throw new RuntimeException("Charge void failed: " + e.getMessage());
                }
                return var5_10;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object refundCharge(@NotNull String realmId, @NotNull String chargeId, @Nullable String amount, @Nullable String description, @NotNull Continuation<? super QuickBooksOperationResult> $completion) {
        return QuickBooksService.refundCharge$suspendImpl(this, realmId, chargeId, amount, description, $completion);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ Object refundCharge$suspendImpl(QuickBooksService var0, String var1_1, String var2_2, String var3_3, String var4_4, Continuation<? super QuickBooksOperationResult> var5_5) {
        if (!(var5_5 instanceof refundCharge.1)) ** GOTO lbl-1000
        var13_6 = var5_5;
        if ((var13_6.label & -2147483648) != 0) {
            var13_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var5_5){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksService.refundCharge$suspendImpl(this.this$0, null, null, null, null, (Continuation<? super QuickBooksOperationResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $this.logger;
                v1 = amount;
                if (v1 == null) {
                    v1 = "FULL";
                }
                v0.info("Refunding charge: " + chargeId + " for realm: " + realmId + " amount: " + v1);
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = chargeId;
                $continuation.L$3 = amount;
                $continuation.L$4 = description;
                $continuation.label = 1;
                v2 = $this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v2 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl35
            }
            case 1: {
                description = (String)$continuation.L$4;
                amount = (String)$continuation.L$3;
                chargeId = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl35:
                // 2 sources

                v3 = (String)v2;
                if (v3 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId + ". Please refresh the token.");
                }
                accessToken = v3;
                payload = new LinkedHashMap<K, V>();
                var8_11 = amount;
                if (!(var8_11 == null || StringsKt.isBlank((CharSequence)var8_11) != false)) {
                    payload.put("amount", amount);
                }
                if (!((var8_11 = (CharSequence)description) == null || StringsKt.isBlank((CharSequence)var8_11) != false)) {
                    payload.put("description", description);
                }
                var10_12 = new String[]{"Bearer " + accessToken};
                v4 = ((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)$this.webClient.post().uri($this.quickBooksConfig.resolvePaymentsUrl() + "/charges/" + chargeId + "/refunds", new Object[0])).header("Authorization", var10_12)).contentType(MediaType.APPLICATION_JSON).bodyValue((Object)payload).retrieve().toEntity(Map.class);
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"toEntity(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v5 = AwaitKt.awaitSingle((Publisher)((Publisher)v4), (Continuation)$continuation);
                ** if (v5 != var14_8) goto lbl61
lbl60:
                // 1 sources

                return var14_8;
lbl61:
                // 1 sources

                ** GOTO lbl68
            }
            case 2: {
                $this = (QuickBooksService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl68:
                    // 2 sources

                    if ((v6 = (entity = (ResponseEntity)v5).getHeaders().getFirst("intuit_tid")) == null) {
                        v6 = entity.getHeaders().getFirst("Intuit-Tid");
                    }
                    if ((intuitTidHeader = v6) != null) {
                        $this.logger.info("Received intuit_tid for refund: " + intuitTidHeader);
                    }
                    if ((v7 = (var11_16 = entity.getBody()) instanceof Map != false ? (Map)var11_16 : null) == null) {
                        v7 = MapsKt.emptyMap();
                    }
                    var8_11 = new QuickBooksOperationResult(v7, intuitTidHeader);
                }
                catch (WebClientResponseException e) {
                    $this.logger.error("Failed to refund charge: " + e.getResponseBodyAsString());
                    v8 /* !! */  = e.getHeaders();
                    if (v8 /* !! */  == null || (v8 /* !! */  = v8 /* !! */ .getFirst("intuit_tid")) == null) {
                        v9 = e.getHeaders();
                        v8 /* !! */  = v9 != null ? v9.getFirst("Intuit-Tid") : null;
                    }
                    if ((intuitTid /* !! */  = v8 /* !! */ ) != null) {
                        $this.logger.warn("intuit_tid for failed refund: " + (String)intuitTid /* !! */ );
                    }
                    throw new RuntimeException("Charge refund failed: " + e.getMessage());
                }
                return var8_11;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object refundCharge$default(QuickBooksService quickBooksService, String string, String string2, String string3, String string4, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refundCharge");
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        return quickBooksService.refundCharge(string, string2, string3, string4, (Continuation<? super QuickBooksOperationResult>)continuation);
    }
}

