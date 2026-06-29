/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.reactive.AwaitKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.reactivestreams.Publisher
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 *  org.springframework.web.reactive.function.client.WebClient
 *  org.springframework.web.reactive.function.client.WebClient$Builder
 *  org.springframework.web.reactive.function.client.WebClient$RequestBodySpec
 *  org.springframework.web.reactive.function.client.WebClientRequestException
 *  org.springframework.web.reactive.function.client.WebClientResponseException
 */
package org.jurassic.server.service;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.reactive.AwaitKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.config.QuickBooksConfig;
import org.jurassic.server.dto.QuickBooksOAuthStatus;
import org.jurassic.server.dto.QuickBooksTokenResponse;
import org.jurassic.server.entity.QuickBooksMerchantTokens;
import org.jurassic.server.exception.ExpiredAccessTokenException;
import org.jurassic.server.exception.ExpiredRefreshTokenException;
import org.jurassic.server.exception.InvalidGrantException;
import org.jurassic.server.exception.QuickBooksOAuthException;
import org.jurassic.server.repository.QuickBooksMerchantRepository;
import org.jurassic.server.service.QuickBooksOAuthService;
import org.jurassic.server.service.TokenEncryptionService;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J\b\u0010\u001e\u001a\u00020\u000eH\u0016J\b\u0010\u001f\u001a\u00020\u000eH\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0019\u001a\u00020\u000eH\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0019\u001a\u00020\u000eH\u0016J\b\u0010\"\u001a\u00020#H\u0017J\b\u0010$\u001a\u00020\u000eH\u0016J\u0018\u0010%\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000eH\u0016J\u0010\u0010*\u001a\u00020+2\u0006\u0010)\u001a\u00020\u000eH\u0016J\u0016\u0010,\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010&J\u0010\u0010-\u001a\u00020+2\u0006\u0010\u0019\u001a\u00020\u000eH\u0017J$\u0010.\u001a\u00020+2\u0006\u0010\u0019\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u000e2\b\u00100\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u00101\u001a\u00020+2\u0006\u00102\u001a\u00020\u000eH\u0016J\u0010\u00103\u001a\u00020(2\u0006\u00102\u001a\u00020\u000eH\u0016R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000RN\u0010\f\u001aB\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u000f0\u000f \u000b* \u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u000f0\u000f\u0018\u00010\r0\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0092D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0092\u0004\u00a2\u0006\u0002\n\u0000RN\u0010\u0013\u001aB\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u000f0\u000f \u000b* \u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u000e0\u000e\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u000f0\u000f\u0018\u00010\r0\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00064"}, d2={"Lorg/jurassic/server/service/QuickBooksOAuthService;", "", "webClientBuilder", "Lorg/springframework/web/reactive/function/client/WebClient$Builder;", "quickBooksConfig", "Lorg/jurassic/server/config/QuickBooksConfig;", "merchantRepository", "Lorg/jurassic/server/repository/QuickBooksMerchantRepository;", "(Lorg/springframework/web/reactive/function/client/WebClient$Builder;Lorg/jurassic/server/config/QuickBooksConfig;Lorg/jurassic/server/repository/QuickBooksMerchantRepository;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "oauthStates", "Lcom/github/benmanes/caffeine/cache/Cache;", "", "", "stateExpiryMs", "tokenEncryptionService", "Lorg/jurassic/server/service/TokenEncryptionService;", "usedAuthCodes", "webClient", "Lorg/springframework/web/reactive/function/client/WebClient;", "exchangeCodeForTokens", "Lorg/jurassic/server/dto/QuickBooksTokenResponse;", "code", "realmId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllMerchants", "", "Lorg/jurassic/server/entity/QuickBooksMerchantTokens;", "getClientId", "getClientSecret", "getDecryptedTokens", "getMerchantTokens", "getOAuthStatus", "Lorg/jurassic/server/dto/QuickBooksOAuthStatus;", "getRedirectUri", "getValidAccessToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAuthCodeUsed", "", "authCode", "markAuthCodeAsUsed", "", "refreshAccessToken", "removeMerchantTokens", "saveMerchantTokens", "accessToken", "refreshToken", "storeOAuthState", "state", "validateOAuthState", "server"})
@SourceDebugExtension(value={"SMAP\nQuickBooksOAuthService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickBooksOAuthService.kt\norg/jurassic/server/service/QuickBooksOAuthService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,427:1\n1855#2,2:428\n*S KotlinDebug\n*F\n+ 1 QuickBooksOAuthService.kt\norg/jurassic/server/service/QuickBooksOAuthService\n*L\n315#1:428,2\n*E\n"})
public class QuickBooksOAuthService {
    @NotNull
    private final WebClient.Builder webClientBuilder;
    @NotNull
    private final QuickBooksConfig quickBooksConfig;
    @NotNull
    private final QuickBooksMerchantRepository merchantRepository;
    private final Logger logger;
    @NotNull
    private final WebClient webClient;
    private final Cache<String, Long> oauthStates;
    private final long stateExpiryMs;
    private final Cache<String, Long> usedAuthCodes;
    @NotNull
    private final TokenEncryptionService tokenEncryptionService;

    public QuickBooksOAuthService(@NotNull WebClient.Builder webClientBuilder, @NotNull QuickBooksConfig quickBooksConfig, @NotNull QuickBooksMerchantRepository merchantRepository) {
        Intrinsics.checkNotNullParameter((Object)webClientBuilder, (String)"webClientBuilder");
        Intrinsics.checkNotNullParameter((Object)quickBooksConfig, (String)"quickBooksConfig");
        Intrinsics.checkNotNullParameter((Object)merchantRepository, (String)"merchantRepository");
        this.webClientBuilder = webClientBuilder;
        this.quickBooksConfig = quickBooksConfig;
        this.merchantRepository = merchantRepository;
        this.logger = LoggerFactory.getLogger(QuickBooksOAuthService.class);
        WebClient webClient = this.webClientBuilder.build();
        Intrinsics.checkNotNullExpressionValue((Object)webClient, (String)"build(...)");
        this.webClient = webClient;
        this.oauthStates = Caffeine.newBuilder().expireAfterWrite(Duration.ofMinutes(10L)).maximumSize(1000L).build();
        this.stateExpiryMs = 600000L;
        this.usedAuthCodes = Caffeine.newBuilder().expireAfterWrite(Duration.ofMinutes(5L)).maximumSize(1000L).build();
        this.tokenEncryptionService = new TokenEncryptionService(null, 1, null);
    }

    @NotNull
    public String getClientId() {
        return this.quickBooksConfig.getClientId();
    }

    @NotNull
    public String getRedirectUri() {
        return this.quickBooksConfig.getRedirectUri();
    }

    @NotNull
    public String getClientSecret() {
        return this.quickBooksConfig.getClientSecret();
    }

    public void storeOAuthState(@NotNull String state) {
        Intrinsics.checkNotNullParameter((Object)state, (String)"state");
        this.oauthStates.put((Object)state, (Object)System.currentTimeMillis());
        this.logger.info("Stored OAuth state: " + state);
    }

    public boolean validateOAuthState(@NotNull String state) {
        boolean isValid;
        Intrinsics.checkNotNullParameter((Object)state, (String)"state");
        this.logger.info("\ud83d\udd0d OAuth State Validation Debug:");
        this.logger.info("   State to validate: " + StringsKt.take((String)state, (int)10) + "...");
        this.logger.info("   QuickBooks environment: '" + this.quickBooksConfig.getEnvironment() + "'");
        this.logger.info("   Is sandbox: " + this.quickBooksConfig.isSandbox());
        this.logger.info("   Available states: " + this.oauthStates.asMap().keySet());
        Long timestamp = (Long)this.oauthStates.getIfPresent((Object)state);
        if (timestamp == null) {
            this.logger.warn("OAuth state not found: " + state);
            if (this.quickBooksConfig.isSandbox()) {
                this.logger.warn("OAuth state not found but allowing callback (sandbox/development mode)");
                return true;
            }
            this.logger.error("OAuth state validation FAILED - not in sandbox mode");
            return false;
        }
        boolean bl = isValid = System.currentTimeMillis() - timestamp < this.stateExpiryMs;
        if (isValid) {
            this.oauthStates.invalidate((Object)state);
            this.logger.info("OAuth state validated and removed: " + state);
        } else {
            this.logger.warn("OAuth state expired: " + state);
            this.oauthStates.invalidate((Object)state);
        }
        return isValid;
    }

    public boolean isAuthCodeUsed(@NotNull String authCode) {
        Intrinsics.checkNotNullParameter((Object)authCode, (String)"authCode");
        return this.usedAuthCodes.getIfPresent((Object)authCode) != null;
    }

    public void markAuthCodeAsUsed(@NotNull String authCode) {
        Intrinsics.checkNotNullParameter((Object)authCode, (String)"authCode");
        this.usedAuthCodes.put((Object)authCode, (Object)System.currentTimeMillis());
        this.logger.info("Marked authorization code as used: " + authCode);
    }

    @Nullable
    public Object exchangeCodeForTokens(@NotNull String code, @NotNull String realmId, @NotNull Continuation<? super QuickBooksTokenResponse> $completion) {
        return QuickBooksOAuthService.exchangeCodeForTokens$suspendImpl(this, code, realmId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object exchangeCodeForTokens$suspendImpl(QuickBooksOAuthService var0, String var1_1, String var2_2, Continuation<? super QuickBooksTokenResponse> var3_3) {
        if (!(var3_3 instanceof exchangeCodeForTokens.1)) ** GOTO lbl-1000
        var15_4 = var3_3;
        if ((var15_4.label & -2147483648) != 0) {
            var15_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var3_3){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksOAuthService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksOAuthService.exchangeCodeForTokens$suspendImpl(this.this$0, null, null, (Continuation<? super QuickBooksTokenResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Exchanging authorization code for tokens");
                tokenUrl = "https://oauth.platform.intuit.com/oauth2/v1/tokens/bearer";
                redirectUri = $this.getRedirectUri();
                clientId = $this.getClientId();
                clientSecret = $this.quickBooksConfig.getClientSecret();
                body = "grant_type=authorization_code&code=" + (String)code + "&redirect_uri=" + URLEncoder.encode(redirectUri, "UTF-8");
                v0 = Base64.getEncoder();
                var10_12 = clientId + ":" + clientSecret;
                v1 = var10_12.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getBytes(...)");
                authHeader = "Basic " + v0.encodeToString(v1);
                $this.logger.info("Token exchange details:");
                $this.logger.info("  Token URL: " + tokenUrl);
                $this.logger.info("  Client ID: " + clientId);
                $this.logger.info("  Redirect URI: " + redirectUri);
                $this.logger.info("  Authorization code: " + (String)code);
                $this.logger.info("  Request body: " + body);
                var13_14 = new String[]{authHeader};
                v2 = (WebClient.RequestBodySpec)((WebClient.RequestBodySpec)$this.webClient.post().uri(tokenUrl, new Object[0])).header("Authorization", var13_14);
                var13_14 = new String[]{"application/x-www-form-urlencoded"};
                v3 = ((WebClient.RequestBodySpec)v2.header("Content-Type", var13_14)).bodyValue((Object)body).retrieve().bodyToMono(QuickBooksTokenResponse.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"bodyToMono(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.label = 1;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var16_6) goto lbl42
lbl41:
                // 1 sources

                return var16_6;
lbl42:
                // 1 sources

                ** GOTO lbl50
            }
            case 1: {
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksOAuthService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl50:
                    // 2 sources

                    response = (QuickBooksTokenResponse)v4;
                    $this.logger.info("Successfully exchanged code for tokens");
                    var10_12 = response;
                    Intrinsics.checkNotNull((Object)var10_12);
                }
                catch (WebClientResponseException e) {
                    $this.logger.error("Failed to exchange code for tokens: " + e.getResponseBodyAsString());
                    $this.logger.error("Response status: " + e.getStatusCode());
                    $this.logger.error("Response headers: " + e.getHeaders());
                    throw new RuntimeException("Token exchange failed: " + e.getMessage());
                }
                catch (WebClientRequestException e) {
                    cause = e.getCause();
                    if (cause instanceof UnknownHostException) ** GOTO lbl66
                    v5 = e.getMessage();
                    v6 = v5 != null ? StringsKt.contains$default((CharSequence)v5, (CharSequence)"Failed to resolve", (boolean)false, (int)2, null) : false;
                    if (!v6) ** GOTO lbl68
lbl66:
                    // 2 sources

                    $this.logger.error("DNS resolution failed while calling QuickBooks OAuth endpoint: " + e.getMessage());
                    throw new QuickBooksOAuthException(realmId, "DNS_RESOLUTION_FAILED", "Unable to reach Intuit OAuth service (DNS resolution failed). Check internet/firewall and try again.");
lbl68:
                    // 1 sources

                    $this.logger.error("Request error during token exchange: " + e.getMessage(), (Throwable)e);
                    throw new QuickBooksOAuthException(realmId, "REQUEST_FAILED", "Request to Intuit OAuth service failed: " + e.getMessage());
                }
                return var10_12;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public void saveMerchantTokens(@NotNull String realmId, @Nullable String accessToken, @Nullable String refreshToken) {
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        if (accessToken == null || refreshToken == null) {
            throw new RuntimeException("Access token and refresh token are required");
        }
        long expiresAt = System.currentTimeMillis() + (long)3600000;
        QuickBooksMerchantTokens existingTokens = this.merchantRepository.findByRealmId(realmId);
        QuickBooksMerchantTokens encryptedTokens = existingTokens != null ? QuickBooksMerchantTokens.copy$default(existingTokens, null, null, this.tokenEncryptionService.encrypt(accessToken), this.tokenEncryptionService.encrypt(refreshToken), expiresAt, 0L, 35, null) : new QuickBooksMerchantTokens(null, realmId, this.tokenEncryptionService.encrypt(accessToken), this.tokenEncryptionService.encrypt(refreshToken), expiresAt, System.currentTimeMillis(), 1, null);
        this.merchantRepository.save(encryptedTokens);
        this.logger.info("Saved encrypted tokens for realm: " + realmId);
    }

    @Nullable
    public QuickBooksMerchantTokens getMerchantTokens(@NotNull String realmId) {
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        return this.merchantRepository.findByRealmId(realmId);
    }

    @NotNull
    public List<QuickBooksMerchantTokens> getAllMerchants() {
        List list = this.merchantRepository.findAll();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"findAll(...)");
        return list;
    }

    @Nullable
    public QuickBooksMerchantTokens getDecryptedTokens(@NotNull String realmId) {
        QuickBooksMerchantTokens quickBooksMerchantTokens;
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        try {
            QuickBooksMerchantTokens quickBooksMerchantTokens2;
            QuickBooksMerchantTokens quickBooksMerchantTokens3 = this.merchantRepository.findByRealmId(realmId);
            if (quickBooksMerchantTokens3 != null) {
                QuickBooksMerchantTokens tokens = quickBooksMerchantTokens3;
                boolean bl = false;
                quickBooksMerchantTokens2 = new QuickBooksMerchantTokens(tokens.getId(), tokens.getRealmId(), this.tokenEncryptionService.decrypt(tokens.getAccessToken()), this.tokenEncryptionService.decrypt(tokens.getRefreshToken()), tokens.getExpiresAt(), tokens.getCreatedAt());
            } else {
                quickBooksMerchantTokens2 = null;
            }
            quickBooksMerchantTokens = quickBooksMerchantTokens2;
        }
        catch (Exception e) {
            this.logger.error("Failed to decrypt tokens for realm " + realmId + ": " + e.getMessage(), (Throwable)e);
            quickBooksMerchantTokens = null;
        }
        return quickBooksMerchantTokens;
    }

    @Nullable
    public Object refreshAccessToken(@NotNull String realmId, @NotNull Continuation<? super QuickBooksTokenResponse> $completion) {
        return QuickBooksOAuthService.refreshAccessToken$suspendImpl(this, realmId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object refreshAccessToken$suspendImpl(QuickBooksOAuthService var0, String var1_1, Continuation<? super QuickBooksTokenResponse> var2_2) {
        if (!(var2_2 instanceof refreshAccessToken.1)) ** GOTO lbl-1000
        var13_3 = var2_2;
        if ((var13_3.label & -2147483648) != 0) {
            var13_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var2_2){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksOAuthService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksOAuthService.refreshAccessToken$suspendImpl(this.this$0, null, (Continuation<? super QuickBooksTokenResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Refreshing access token for realm: " + realmId);
                existingTokens = $this.merchantRepository.findByRealmId(realmId);
                if (existingTokens == null) {
                    $this.logger.error("No tokens found in database for realm: " + realmId);
                    throw new RuntimeException("No tokens found for realm: " + realmId);
                }
                $this.logger.info("Found tokens in database for realm: " + realmId);
                tokens = $this.getDecryptedTokens(realmId);
                if (tokens == null) {
                    $this.logger.error("Failed to decrypt tokens for realm: " + realmId);
                    throw new RuntimeException("Failed to decrypt tokens for realm: " + realmId);
                }
                $this.logger.info("Successfully decrypted tokens for realm: " + realmId);
                tokenUrl = "https://oauth.platform.intuit.com/oauth2/v1/tokens/bearer";
                body = "grant_type=refresh_token&refresh_token=" + tokens.getRefreshToken();
                v0 = Base64.getEncoder();
                var8_10 = $this.getClientId() + ":" + $this.quickBooksConfig.getClientSecret();
                v1 = var8_10.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getBytes(...)");
                authHeader = "Basic " + v0.encodeToString(v1);
                var11_12 = new String[]{authHeader};
                v2 = (WebClient.RequestBodySpec)((WebClient.RequestBodySpec)$this.webClient.post().uri(tokenUrl, new Object[0])).header("Authorization", var11_12);
                var11_12 = new String[]{"application/x-www-form-urlencoded"};
                v3 = ((WebClient.RequestBodySpec)v2.header("Content-Type", var11_12)).bodyValue((Object)body).retrieve().bodyToMono(QuickBooksTokenResponse.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"bodyToMono(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.label = 1;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var14_5) goto lbl43
lbl42:
                // 1 sources

                return var14_5;
lbl43:
                // 1 sources

                ** GOTO lbl51
            }
            case 1: {
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksOAuthService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl51:
                    // 2 sources

                    if ((response = (QuickBooksTokenResponse)v4).getAccessToken() != null && response.getRefreshToken() != null) {
                        $this.saveMerchantTokens(realmId, response.getAccessToken(), response.getRefreshToken());
                    }
                    $this.logger.info("Successfully refreshed access token for realm: " + realmId);
                    var8_10 = response;
                    Intrinsics.checkNotNull((Object)var8_10);
                }
                catch (WebClientResponseException e) {
                    v5 = e.getResponseBodyAsString();
                    Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"getResponseBodyAsString(...)");
                    responseBody = v5;
                    $this.logger.error("Failed to refresh access token: " + responseBody);
                    switch (e.getStatusCode().value()) {
                        case 400: {
                            if (StringsKt.contains$default((CharSequence)responseBody, (CharSequence)"invalid_grant", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)responseBody, (CharSequence)"expired_token", (boolean)false, (int)2, null)) {
                                $this.logger.error("Refresh token expired for realm: " + realmId);
                                throw new ExpiredRefreshTokenException(realmId);
                            }
                            if (StringsKt.contains$default((CharSequence)responseBody, (CharSequence)"invalid_client", (boolean)false, (int)2, null)) {
                                $this.logger.error("Invalid client credentials for realm: " + realmId);
                                throw new InvalidGrantException(realmId);
                            }
                            $this.logger.error("Invalid grant error for realm: " + realmId);
                            throw new InvalidGrantException(realmId);
                        }
                        case 401: {
                            $this.logger.error("Client authentication failed for realm: " + realmId);
                            throw new InvalidGrantException(realmId);
                        }
                        case 403: {
                            $this.logger.error("Insufficient permissions for realm: " + realmId);
                            throw new InvalidGrantException(realmId);
                        }
                    }
                    throw new QuickBooksOAuthException(realmId, "REFRESH_FAILED", "Token refresh failed: " + e.getMessage());
                }
                catch (Exception e) {
                    if (e instanceof ExpiredRefreshTokenException || e instanceof InvalidGrantException || e instanceof QuickBooksOAuthException) {
                        throw e;
                    }
                    $this.logger.error("Unexpected error during token refresh: " + e.getMessage(), (Throwable)e);
                    throw new QuickBooksOAuthException(realmId, "UNEXPECTED_ERROR", "Unexpected error during token refresh: " + e.getMessage());
                }
                return var8_10;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Transactional(readOnly=true)
    @NotNull
    public QuickBooksOAuthStatus getOAuthStatus() {
        QuickBooksOAuthStatus quickBooksOAuthStatus;
        List list = this.merchantRepository.findAll();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"findAll(...)");
        List merchants = list;
        Iterable $this$forEach$iv = merchants;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            QuickBooksMerchantTokens merchant = (QuickBooksMerchantTokens)element$iv;
            boolean bl = false;
            if (merchant.getCreatedAt() > 0L && merchant.getExpiresAt() > 0L) continue;
            this.logger.warn("Found tokens with invalid timestamps for realm " + merchant.getRealmId() + " (createdAt: " + merchant.getCreatedAt() + ", expiresAt: " + merchant.getExpiresAt() + "), removing...");
            this.merchantRepository.deleteByRealmId(merchant.getRealmId());
        }
        List list2 = this.merchantRepository.findAll();
        Intrinsics.checkNotNullExpressionValue((Object)list2, (String)"findAll(...)");
        List validMerchants = list2;
        if (validMerchants.isEmpty()) {
            return new QuickBooksOAuthStatus(false, null, null, null, false, "No QuickBooks merchants connected", 30, null);
        }
        try {
            QuickBooksOAuthStatus quickBooksOAuthStatus2;
            QuickBooksMerchantTokens merchant = (QuickBooksMerchantTokens)CollectionsKt.first((List)validMerchants);
            QuickBooksMerchantTokens tokens = this.getDecryptedTokens(merchant.getRealmId());
            if (tokens != null) {
                String string;
                String lastConnected;
                if (merchant.getCreatedAt() > 0L) {
                    Object date;
                    try {
                        date = new Date(merchant.getCreatedAt());
                        SimpleDateFormat formatter = new SimpleDateFormat("MMM dd, yyyy 'at' HH:mm:ss");
                        date = formatter.format((Date)date);
                    }
                    catch (Exception e) {
                        this.logger.warn("Failed to format createdAt timestamp: " + merchant.getCreatedAt(), (Throwable)e);
                        date = "Unknown";
                    }
                    v2 = date;
                } else {
                    v2 = lastConnected = "Unknown";
                }
                if (merchant.getExpiresAt() > 0L) {
                    String string2;
                    try {
                        Date date = new Date(merchant.getExpiresAt());
                        SimpleDateFormat formatter = new SimpleDateFormat("MMM dd, yyyy 'at' HH:mm:ss");
                        string2 = formatter.format(date);
                    }
                    catch (Exception e) {
                        this.logger.warn("Failed to format expiresAt timestamp: " + merchant.getExpiresAt(), (Throwable)e);
                        string2 = "Unknown";
                    }
                    string = string2;
                } else {
                    string = "Unknown";
                }
                String tokenExpiresAt = string;
                quickBooksOAuthStatus2 = new QuickBooksOAuthStatus(true, merchant.getRealmId(), lastConnected, tokenExpiresAt, System.currentTimeMillis() > merchant.getExpiresAt(), "QuickBooks merchant connected");
            } else {
                quickBooksOAuthStatus2 = new QuickBooksOAuthStatus(false, null, null, null, false, "QuickBooks tokens are invalid or corrupted", 30, null);
            }
            quickBooksOAuthStatus = quickBooksOAuthStatus2;
        }
        catch (Exception e) {
            this.logger.error("Error getting OAuth status: " + e.getMessage(), (Throwable)e);
            quickBooksOAuthStatus = new QuickBooksOAuthStatus(false, null, null, null, false, "Error loading QuickBooks status: " + e.getMessage(), 30, null);
        }
        return quickBooksOAuthStatus;
    }

    @Transactional
    public void removeMerchantTokens(@NotNull String realmId) {
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        QuickBooksMerchantTokens existing = this.merchantRepository.findByRealmId(realmId);
        if (existing != null) {
            this.merchantRepository.delete(existing);
            this.logger.info("Removed tokens for realm: " + realmId);
        } else {
            this.logger.info("No tokens found for realm: " + realmId + "; nothing to delete");
        }
    }

    @Nullable
    public Object getValidAccessToken(@NotNull String realmId, @NotNull Continuation<? super String> $completion) {
        return QuickBooksOAuthService.getValidAccessToken$suspendImpl(this, realmId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object getValidAccessToken$suspendImpl(QuickBooksOAuthService var0, String var1_1, Continuation<? super String> var2_2) {
        if (!(var2_2 instanceof getValidAccessToken.1)) ** GOTO lbl-1000
        var8_3 = var2_2;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var2_2){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksOAuthService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksOAuthService.getValidAccessToken$suspendImpl(this.this$0, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $this.getMerchantTokens(realmId);
                if (v0 == null) {
                    return null;
                }
                tokens = v0;
                fiveMinutesFromNow = System.currentTimeMillis() + (long)300000;
                if (tokens.getExpiresAt() > fiveMinutesFromNow) break;
                $this.logger.info("Access token for realm " + realmId + " is expired or about to expire, refreshing...");
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.label = 1;
                v1 = $this.refreshAccessToken(realmId, (Continuation<? super QuickBooksTokenResponse>)$continuation);
                ** if (v1 != var9_5) goto lbl27
lbl26:
                // 1 sources

                return var9_5;
lbl27:
                // 1 sources

                ** GOTO lbl35
            }
            case 1: {
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksOAuthService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl35:
                    // 2 sources

                    refreshResponse = (QuickBooksTokenResponse)v1;
                    return refreshResponse.getAccessToken();
                }
                catch (ExpiredRefreshTokenException e) {
                    $this.logger.error("Refresh token expired for realm " + realmId + ", user needs to re-authenticate");
                    throw e;
                }
                catch (InvalidGrantException e) {
                    $this.logger.error("Invalid grant for realm " + realmId + ", user needs to re-authorize");
                    throw e;
                }
                catch (QuickBooksOAuthException e) {
                    $this.logger.error("QuickBooks OAuth error for realm " + realmId + ": " + e.getMessage());
                    throw e;
                }
                catch (Exception e) {
                    $this.logger.error("Failed to refresh access token for realm " + realmId + ": " + e.getMessage());
                    throw new ExpiredAccessTokenException(realmId);
                }
            }
        }
        return $this.tokenEncryptionService.decrypt(tokens.getAccessToken());
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

