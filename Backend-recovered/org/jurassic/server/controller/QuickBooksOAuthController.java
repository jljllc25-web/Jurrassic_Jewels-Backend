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
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.CrossOrigin
 *  org.springframework.web.bind.annotation.DeleteMapping
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 *  org.springframework.web.servlet.view.RedirectView
 */
package org.jurassic.server.controller;

import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import java.util.UUID;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.controller.QuickBooksOAuthController;
import org.jurassic.server.dto.QuickBooksOAuthStatus;
import org.jurassic.server.dto.QuickBooksRefreshResponse;
import org.jurassic.server.dto.QuickBooksTokenResponse;
import org.jurassic.server.entity.QuickBooksMerchantTokens;
import org.jurassic.server.service.QuickBooksOAuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

@RestController
@RequestMapping(value={"/api/quickbooks/oauth"})
@CrossOrigin(origins={"*"})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0012J\u001a\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00110\u0010H\u0017J\b\u0010\u0012\u001a\u00020\u0013H\u0017J\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\b\b\u0001\u0010\u000e\u001a\u00020\u0006H\u0017J\u001a\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00110\u0010H\u0017J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010H\u0017J\u001a\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00110\u0010H\u0017J,\u0010\u001a\u001a\u00020\u00012\b\b\u0001\u0010\u001b\u001a\u00020\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u00062\b\b\u0001\u0010\u001c\u001a\u00020\u0006H\u0097@\u00a2\u0006\u0002\u0010\u001dJ*\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\u0014\b\u0001\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0011H\u0097@\u00a2\u0006\u0002\u0010 J \u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00110\u0010H\u0097@\u00a2\u0006\u0002\u0010\"R\u0012\u0010\u0005\u001a\u00020\u00068\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2={"Lorg/jurassic/server/controller/QuickBooksOAuthController;", "", "quickBooksOAuthService", "Lorg/jurassic/server/service/QuickBooksOAuthService;", "(Lorg/jurassic/server/service/QuickBooksOAuthService;)V", "frontendBaseUrl", "", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "buildRedirectUrl", "success", "", "message", "realmId", "cleanupInvalidTokens", "Lorg/springframework/http/ResponseEntity;", "", "connectToQuickBooks", "Lorg/springframework/web/servlet/view/RedirectView;", "disconnectQuickBooks", "Lorg/jurassic/server/dto/QuickBooksRefreshResponse;", "getConfig", "getOAuthStatus", "Lorg/jurassic/server/dto/QuickBooksOAuthStatus;", "getRefreshStatus", "handleOAuthCallback", "code", "state", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshAccessToken", "request", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "triggerAutoRefresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "server"})
@SourceDebugExtension(value={"SMAP\nQuickBooksOAuthController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickBooksOAuthController.kt\norg/jurassic/server/controller/QuickBooksOAuthController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,319:1\n1#2:320\n1855#3,2:321\n*S KotlinDebug\n*F\n+ 1 QuickBooksOAuthController.kt\norg/jurassic/server/controller/QuickBooksOAuthController\n*L\n226#1:321,2\n*E\n"})
public class QuickBooksOAuthController {
    @NotNull
    private final QuickBooksOAuthService quickBooksOAuthService;
    @Value(value="${frontend.base-url:http://localhost:3000}")
    private String frontendBaseUrl;
    private final Logger logger;

    public QuickBooksOAuthController(@NotNull QuickBooksOAuthService quickBooksOAuthService) {
        Intrinsics.checkNotNullParameter((Object)quickBooksOAuthService, (String)"quickBooksOAuthService");
        this.quickBooksOAuthService = quickBooksOAuthService;
        this.logger = LoggerFactory.getLogger(QuickBooksOAuthController.class);
    }

    @GetMapping(value={"/connect"})
    @NotNull
    public RedirectView connectToQuickBooks() {
        this.logger.info("Initiating QuickBooks OAuth connection");
        String clientId = this.quickBooksOAuthService.getClientId();
        String redirectUri = this.quickBooksOAuthService.getRedirectUri();
        this.logger.info("Client ID: " + clientId);
        this.logger.info("Redirect URI: " + redirectUri);
        if (StringsKt.isBlank((CharSequence)clientId)) {
            this.logger.error("QuickBooks Client ID is empty! Check configuration.");
            throw new RuntimeException("QuickBooks Client ID is not configured");
        }
        String scopes = "com.intuit.quickbooks.payment com.intuit.quickbooks.accounting";
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        String state = string;
        this.quickBooksOAuthService.storeOAuthState(state);
        String authUrl = "https://appcenter.intuit.com/connect/oauth2?client_id=" + clientId + "&response_type=code&scope=" + scopes + "&redirect_uri=" + URLEncoder.encode(redirectUri, "UTF-8") + "&state=" + state;
        this.logger.info("Redirecting to QuickBooks OAuth: " + authUrl);
        return new RedirectView(authUrl);
    }

    @GetMapping(value={"/callback"})
    @Nullable
    public Object handleOAuthCallback(@RequestParam @NotNull String code, @RequestParam @NotNull String realmId, @RequestParam @NotNull String state, @NotNull Continuation<Object> $completion) {
        return QuickBooksOAuthController.handleOAuthCallback$suspendImpl(this, code, realmId, state, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @GetMapping(value={"/callback"})
    static /* synthetic */ Object handleOAuthCallback$suspendImpl(QuickBooksOAuthController var0, @RequestParam String var1_1, @RequestParam String var2_2, @RequestParam String var3_3, Continuation<Object> var4_4) {
        if (!(var4_4 instanceof handleOAuthCallback.1)) ** GOTO lbl-1000
        var9_5 = var4_4;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var4_4){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksOAuthController this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksOAuthController.handleOAuthCallback$suspendImpl(this.this$0, null, null, null, (Continuation<Object>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Received OAuth callback - code: " + (String)code + ", realmId: " + realmId + ", state: " + (String)state);
                $this.logger.info("Code length: " + code.length() + ", RealmId length: " + realmId.length() + ", State length: " + state.length());
                $this.logger.info("Checking if authorization code has been used: " + StringsKt.take((String)code, (int)10) + "...");
                if ($this.quickBooksOAuthService.isAuthCodeUsed((String)code)) {
                    $this.logger.warn("Authorization code has already been used: " + StringsKt.take((String)code, (int)10) + "... Treating as success for UX");
                    url = $this.buildRedirectUrl(true, "QuickBooks connected successfully", realmId);
                    return new RedirectView(url);
                }
                $this.logger.info("Authorization code is valid and not used");
                $this.logger.info("Validating OAuth state: " + StringsKt.take((String)state, (int)10) + "...");
                stateValid = $this.quickBooksOAuthService.validateOAuthState((String)state);
                $this.logger.info("OAuth state validation result: " + (stateValid != false));
                if (!stateValid) {
                    $this.logger.error("Invalid OAuth state parameter: " + StringsKt.take((String)state, (int)10) + "...");
                    url = $this.buildRedirectUrl(false, "Invalid OAuth state parameter", null);
                    return new RedirectView(url);
                }
                $this.logger.info("OAuth state validation passed");
                $this.quickBooksOAuthService.markAuthCodeAsUsed((String)code);
                $this.logger.info("Authorization code marked as used");
                $this.logger.info("Starting token exchange for realm: " + realmId);
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.label = 1;
                v0 = $this.quickBooksOAuthService.exchangeCodeForTokens((String)code, realmId, (Continuation<? super QuickBooksTokenResponse>)$continuation);
                ** if (v0 != var10_7) goto lbl39
lbl38:
                // 1 sources

                return var10_7;
lbl39:
                // 1 sources

                ** GOTO lbl47
            }
            case 1: {
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksOAuthController)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl47:
                    // 2 sources

                    tokenResponse = (QuickBooksTokenResponse)v0;
                    $this.logger.info("Token exchange completed successfully");
                    $this.quickBooksOAuthService.saveMerchantTokens(realmId, tokenResponse.getAccessToken(), tokenResponse.getRefreshToken());
                    $this.logger.info("QuickBooks OAuth completed successfully for realm: " + realmId);
                    url = $this.buildRedirectUrl(true, "QuickBooks connected successfully", var2_2);
                    return new RedirectView(url);
                }
                catch (Exception e) {
                    $this.logger.error("OAuth callback failed: " + e.getMessage(), (Throwable)e);
                    url = $this.buildRedirectUrl(false, "OAuth callback failed: " + e.getMessage(), null);
                    return new RedirectView(url);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private String buildRedirectUrl(boolean success, String message, String realmId) {
        String string;
        String realmPart;
        String encodedMessage;
        block5: {
            Object object;
            block4: {
                encodedMessage = URLEncoder.encode(message, "UTF-8");
                object = realmId;
                if (object == null) break block4;
                String it = object;
                boolean bl = false;
                String string2 = "&realmId=" + URLEncoder.encode(it, "UTF-8");
                object = string2;
                if (string2 != null) break block5;
            }
            object = realmPart = "";
        }
        if ((string = this.frontendBaseUrl) == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"frontendBaseUrl");
            string = null;
        }
        return string + "/admin?tab=merchant&success=" + success + "&message=" + encodedMessage + realmPart;
    }

    @GetMapping(value={"/status"})
    @NotNull
    public ResponseEntity<QuickBooksOAuthStatus> getOAuthStatus() {
        ResponseEntity responseEntity;
        this.logger.info("Checking QuickBooks OAuth status");
        try {
            QuickBooksOAuthStatus status = this.quickBooksOAuthService.getOAuthStatus();
            responseEntity = ResponseEntity.ok((Object)status);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to get OAuth status: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.ok((Object)new QuickBooksOAuthStatus(false, null, null, null, false, "Failed to load OAuth status: " + e.getMessage(), 30, null));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/config"})
    @NotNull
    public ResponseEntity<Map<String, Object>> getConfig() {
        this.logger.info("Checking QuickBooks configuration");
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"clientId", (Object)this.quickBooksOAuthService.getClientId()), TuplesKt.to((Object)"redirectUri", (Object)this.quickBooksOAuthService.getRedirectUri()), TuplesKt.to((Object)"environment", (Object)"sandbox"), TuplesKt.to((Object)"clientSecretLength", (Object)this.quickBooksOAuthService.getClientSecret().length()), TuplesKt.to((Object)"clientSecretMasked", (Object)StringsKt.repeat((CharSequence)"*", (int)this.quickBooksOAuthService.getClientSecret().length()))};
        Map config = MapsKt.mapOf((Pair[])pairArray);
        ResponseEntity responseEntity = ResponseEntity.ok((Object)config);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/refresh"})
    @Nullable
    public Object refreshAccessToken(@RequestBody @NotNull Map<String, String> request, @NotNull Continuation<? super ResponseEntity<QuickBooksRefreshResponse>> $completion) {
        return QuickBooksOAuthController.refreshAccessToken$suspendImpl(this, request, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @PostMapping(value={"/refresh"})
    static /* synthetic */ Object refreshAccessToken$suspendImpl(QuickBooksOAuthController var0, @RequestBody Map<String, String> var1_1, Continuation<? super ResponseEntity<QuickBooksRefreshResponse>> var2_2) {
        if (!(var2_2 instanceof refreshAccessToken.1)) ** GOTO lbl-1000
        var7_3 = var2_2;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var2_2){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksOAuthController this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksOAuthController.refreshAccessToken$suspendImpl(this.this$0, null, (Continuation<? super ResponseEntity<QuickBooksRefreshResponse>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = (String)request.get("realmId");
                if (v0 == null) {
                    throw new IllegalArgumentException("realmId is required");
                }
                realmId = v0;
                $this.logger.info("Refreshing access token for realm: " + realmId);
                $this.logger.info("Calling refreshAccessToken service method for realm: " + realmId);
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.label = 1;
                v1 = $this.quickBooksOAuthService.refreshAccessToken(realmId, (Continuation<? super QuickBooksTokenResponse>)$continuation);
                ** if (v1 != var8_5) goto lbl26
lbl25:
                // 1 sources

                return var8_5;
lbl26:
                // 1 sources

                ** GOTO lbl34
            }
            case 1: {
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksOAuthController)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl34:
                    // 2 sources

                    (QuickBooksTokenResponse)v1;
                    $this.logger.info("Successfully refreshed token for realm: " + realmId);
                    updatedStatus = $this.quickBooksOAuthService.getOAuthStatus();
                    v2 = ResponseEntity.ok((Object)new QuickBooksRefreshResponse(true, "Access token refreshed successfully", updatedStatus));
                    Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"ok(...)");
                    return v2;
                }
                catch (Exception e) {
                    $this.logger.error("Token refresh failed for realm " + realmId + ": " + e.getMessage(), (Throwable)e);
                    v3 = ResponseEntity.status((int)500).body((Object)new QuickBooksRefreshResponse(false, "Token refresh failed: " + e.getMessage(), null, 4, null));
                    Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"body(...)");
                    return v3;
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DeleteMapping(value={"/disconnect"})
    @NotNull
    public ResponseEntity<QuickBooksRefreshResponse> disconnectQuickBooks(@RequestParam @NotNull String realmId) {
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        this.logger.info("Disconnecting QuickBooks for realm: " + realmId);
        try {
            QuickBooksOAuthStatus quickBooksOAuthStatus;
            this.quickBooksOAuthService.removeMerchantTokens(realmId);
            try {
                quickBooksOAuthStatus = this.quickBooksOAuthService.getOAuthStatus();
            }
            catch (Exception e) {
                this.logger.warn("Failed to load OAuth status after disconnect: " + e.getMessage(), (Throwable)e);
                quickBooksOAuthStatus = new QuickBooksOAuthStatus(false, null, null, null, false, "QuickBooks disconnected", 30, null);
            }
            QuickBooksOAuthStatus updatedStatus = quickBooksOAuthStatus;
            ResponseEntity responseEntity = ResponseEntity.ok((Object)new QuickBooksRefreshResponse(true, "QuickBooks disconnected successfully", updatedStatus));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
            return responseEntity;
        }
        catch (Exception e) {
            this.logger.error("Disconnect failed: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity = ResponseEntity.badRequest().body((Object)new QuickBooksRefreshResponse(false, "Disconnect failed: " + e.getMessage(), null, 4, null));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
            return responseEntity;
        }
    }

    @PostMapping(value={"/cleanup"})
    @NotNull
    public ResponseEntity<Map<String, Object>> cleanupInvalidTokens() {
        this.logger.info("Cleaning up invalid QuickBooks tokens");
        try {
            List<QuickBooksMerchantTokens> merchants = this.quickBooksOAuthService.getAllMerchants();
            int cleanedCount = 0;
            Iterable $this$forEach$iv = merchants;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                QuickBooksMerchantTokens merchant = (QuickBooksMerchantTokens)element$iv;
                boolean bl = false;
                if (merchant.getCreatedAt() > 0L && merchant.getExpiresAt() > 0L) continue;
                this.logger.info("Removing invalid tokens for realm: " + merchant.getRealmId());
                this.quickBooksOAuthService.removeMerchantTokens(merchant.getRealmId());
                ++cleanedCount;
            }
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"success", (Object)true), TuplesKt.to((Object)"message", (Object)("Cleaned up " + cleanedCount + " invalid tokens")), TuplesKt.to((Object)"cleanedCount", (Object)cleanedCount)};
            ResponseEntity responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
            return responseEntity;
        }
        catch (Exception e) {
            this.logger.error("Cleanup failed: " + e.getMessage(), (Throwable)e);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"success", (Object)false), TuplesKt.to((Object)"message", (Object)("Cleanup failed: " + e.getMessage()))};
            ResponseEntity responseEntity = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
            return responseEntity;
        }
    }

    @PostMapping(value={"/refresh/auto"})
    @Nullable
    public Object triggerAutoRefresh(@NotNull Continuation<? super ResponseEntity<Map<String, Object>>> $completion) {
        return QuickBooksOAuthController.triggerAutoRefresh$suspendImpl(this, $completion);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @PostMapping(value={"/refresh/auto"})
    static /* synthetic */ Object triggerAutoRefresh$suspendImpl(QuickBooksOAuthController var0, Continuation<? super ResponseEntity<Map<String, Object>>> var1_1) {
        if (!(var1_1 instanceof triggerAutoRefresh.1)) ** GOTO lbl-1000
        var8_2 = var1_1;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var1_1){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksOAuthController this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksOAuthController.triggerAutoRefresh$suspendImpl(this.this$0, (Continuation<? super ResponseEntity<Map<String, Object>>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Manually triggering auto-refresh of QuickBooks tokens");
                try {
                    status = $this.quickBooksOAuthService.getOAuthStatus();
                    if (!status.isConnected() || !status.getNeedsRefresh() || status.getRealmId() == null) break;
                    $this.logger.info("Auto-refreshing token for realm: " + status.getRealmId());
                    try {
                        $continuation.L$0 = $this;
                        $continuation.L$1 = status;
                        $continuation.label = 1;
                        v0 = $this.quickBooksOAuthService.refreshAccessToken(status.getRealmId(), (Continuation<? super QuickBooksTokenResponse>)$continuation);
                    }
                    catch (Exception e) {
                        $this.logger.error("Failed to auto-refresh token for realm " + status.getRealmId() + ": " + e.getMessage(), (Throwable)e);
                        var6_9 = new Pair[]{TuplesKt.to((Object)"success", (Object)Boxing.boxBoolean((boolean)false)), TuplesKt.to((Object)"message", (Object)("Auto-refresh failed: " + e.getMessage()))};
                        v1 = ResponseEntity.status((int)500).body((Object)MapsKt.mapOf((Pair[])var6_9));
                        Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"body(...)");
                        return v1;
                    }
                }
                catch (Exception e) {
                    $this.logger.error("Error during manual auto-refresh: " + e.getMessage(), (Throwable)e);
                    var5_11 = new Pair[]{TuplesKt.to((Object)"success", (Object)Boxing.boxBoolean((boolean)false)), TuplesKt.to((Object)"message", (Object)("Auto-refresh check failed: " + e.getMessage()))};
                    v2 = ResponseEntity.status((int)500).body((Object)MapsKt.mapOf((Pair[])var5_11));
                    Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"body(...)");
                    return v2;
                }
                v3 = v0;
                if (v0 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl47
            }
            case 1: {
                status = (QuickBooksOAuthStatus)$continuation.L$1;
                $this = (QuickBooksOAuthController)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl47:
                    // 2 sources

                    $this.logger.info("Successfully auto-refreshed token for realm: " + status.getRealmId());
                    var4_6 = new Pair[]{TuplesKt.to((Object)"success", (Object)Boxing.boxBoolean((boolean)true)), TuplesKt.to((Object)"message", (Object)"Token auto-refreshed successfully"), TuplesKt.to((Object)"realmId", (Object)status.getRealmId())};
                    v4 = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])var4_6));
                    Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"ok(...)");
                    return v4;
                }
            }
        }
        var4_8 = new Pair[]{TuplesKt.to((Object)"success", (Object)Boxing.boxBoolean((boolean)true)), TuplesKt.to((Object)"message", (Object)"No tokens need refresh at this time"), TuplesKt.to((Object)"needsRefresh", (Object)Boxing.boxBoolean((boolean)status.getNeedsRefresh()))};
        v5 = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])var4_8));
        Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"ok(...)");
        return v5;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @GetMapping(value={"/refresh/status"})
    @NotNull
    public ResponseEntity<Map<String, Object>> getRefreshStatus() {
        ResponseEntity responseEntity;
        this.logger.info("Getting QuickBooks token refresh status");
        try {
            QuickBooksOAuthStatus status = this.quickBooksOAuthService.getOAuthStatus();
            Pair[] pairArray = new Pair[10];
            pairArray[0] = TuplesKt.to((Object)"isConnected", (Object)status.isConnected());
            pairArray[1] = TuplesKt.to((Object)"needsRefresh", (Object)status.getNeedsRefresh());
            String string = status.getRealmId();
            if (string == null) {
                string = "";
            }
            pairArray[2] = TuplesKt.to((Object)"realmId", (Object)string);
            String string2 = status.getLastConnected();
            if (string2 == null) {
                string2 = "";
            }
            pairArray[3] = TuplesKt.to((Object)"lastConnected", (Object)string2);
            String string3 = status.getTokenExpiresAt();
            if (string3 == null) {
                string3 = "";
            }
            pairArray[4] = TuplesKt.to((Object)"tokenExpiresAt", (Object)string3);
            String string4 = status.getMessage();
            if (string4 == null) {
                string4 = "";
            }
            pairArray[5] = TuplesKt.to((Object)"message", (Object)string4);
            pairArray[6] = TuplesKt.to((Object)"autoRefreshEnabled", (Object)true);
            pairArray[7] = TuplesKt.to((Object)"nextRefreshCheck", (Object)"Every 30 minutes");
            pairArray[8] = TuplesKt.to((Object)"proactiveRefreshEnabled", (Object)true);
            pairArray[9] = TuplesKt.to((Object)"proactiveThreshold", (Object)"1 hour before expiry");
            Map refreshInfo = MapsKt.mapOf((Pair[])pairArray);
            responseEntity = ResponseEntity.ok((Object)refreshInfo);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to get refresh status: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.status((int)500).body((Object)MapsKt.mapOf((Pair)TuplesKt.to((Object)"error", (Object)("Failed to get refresh status: " + e.getMessage()))));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }
}

