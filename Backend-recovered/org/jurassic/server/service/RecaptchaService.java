/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.http.MediaType
 *  org.springframework.stereotype.Service
 *  org.springframework.web.reactive.function.BodyInserter
 *  org.springframework.web.reactive.function.BodyInserters
 *  org.springframework.web.reactive.function.client.WebClient
 *  org.springframework.web.reactive.function.client.WebClient$Builder
 *  org.springframework.web.reactive.function.client.WebClient$RequestBodySpec
 *  reactor.core.publisher.Mono
 */
package org.jurassic.server.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.config.RecaptchaConfig;
import org.jurassic.server.service.RecaptchaVerifyResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserter;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0016J$\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0011R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lorg/jurassic/server/service/RecaptchaService;", "", "recaptchaConfig", "Lorg/jurassic/server/config/RecaptchaConfig;", "webClientBuilder", "Lorg/springframework/web/reactive/function/client/WebClient$Builder;", "(Lorg/jurassic/server/config/RecaptchaConfig;Lorg/springframework/web/reactive/function/client/WebClient$Builder;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "verifyUrl", "", "isEnabled", "", "verify", "token", "expectedAction", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "server"})
@SourceDebugExtension(value={"SMAP\nRecaptchaService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecaptchaService.kt\norg/jurassic/server/service/RecaptchaService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
public class RecaptchaService {
    @NotNull
    private final RecaptchaConfig recaptchaConfig;
    @NotNull
    private final WebClient.Builder webClientBuilder;
    private final Logger logger;
    @NotNull
    private final String verifyUrl;

    public RecaptchaService(@NotNull RecaptchaConfig recaptchaConfig, @NotNull WebClient.Builder webClientBuilder) {
        Intrinsics.checkNotNullParameter((Object)recaptchaConfig, (String)"recaptchaConfig");
        Intrinsics.checkNotNullParameter((Object)webClientBuilder, (String)"webClientBuilder");
        this.recaptchaConfig = recaptchaConfig;
        this.webClientBuilder = webClientBuilder;
        this.logger = LoggerFactory.getLogger(RecaptchaService.class);
        this.verifyUrl = "https://www.google.com/recaptcha/api/siteverify";
    }

    public boolean isEnabled() {
        return this.recaptchaConfig.getEnabled() && !StringsKt.isBlank((CharSequence)this.recaptchaConfig.getSecretKey());
    }

    @Nullable
    public Object verify(@Nullable String token, @Nullable String expectedAction, @NotNull Continuation<? super Boolean> $completion) {
        return RecaptchaService.verify$suspendImpl(this, token, expectedAction, $completion);
    }

    static /* synthetic */ Object verify$suspendImpl(RecaptchaService $this, String token, String expectedAction, Continuation<? super Boolean> $completion) {
        boolean bl;
        if (!$this.isEnabled()) {
            return Boxing.boxBoolean((boolean)true);
        }
        CharSequence charSequence = token;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            return Boxing.boxBoolean((boolean)false);
        }
        try {
            boolean result2;
            boolean bl2;
            boolean scoreOk;
            WebClient webClient = $this.webClientBuilder.build();
            Intrinsics.checkNotNullExpressionValue((Object)webClient, (String)"build(...)");
            WebClient client = webClient;
            RecaptchaVerifyResponse response2 = (RecaptchaVerifyResponse)((WebClient.RequestBodySpec)client.post().uri($this.verifyUrl, new Object[0])).contentType(MediaType.APPLICATION_FORM_URLENCODED).body((BodyInserter)BodyInserters.fromFormData((String)"secret", (String)$this.recaptchaConfig.getSecretKey()).with("response", (Object)token)).retrieve().bodyToMono(RecaptchaVerifyResponse.class).onErrorResume(arg_0 -> RecaptchaService.verify$lambda$0((Function1)new Function1<Throwable, Mono<? extends RecaptchaVerifyResponse>>($this){
                final /* synthetic */ RecaptchaService this$0;
                {
                    this.this$0 = $receiver;
                    super(1);
                }

                public final Mono<? extends RecaptchaVerifyResponse> invoke(Throwable ex) {
                    RecaptchaService.access$getLogger$p(this.this$0).error("reCAPTCHA verification call failed: " + ex.getMessage(), ex);
                    return Mono.just((Object)new RecaptchaVerifyResponse(false, null, null, null, null, null, 62, null));
                }
            }, arg_0)).block();
            Object object = response2;
            if (object != null && (object = ((RecaptchaVerifyResponse)object).getScore()) != null) {
                double it = ((Number)object).doubleValue();
                boolean bl3 = false;
                v2 = it >= $this.recaptchaConfig.getMinimumScore();
            } else {
                v2 = scoreOk = true;
            }
            if ($this.recaptchaConfig.getEnforceAction()) {
                String string = expectedAction;
                if (string != null) {
                    String it = string;
                    boolean bl4 = false;
                    RecaptchaVerifyResponse recaptchaVerifyResponse = response2;
                    bl2 = Intrinsics.areEqual((Object)it, (Object)(recaptchaVerifyResponse != null ? recaptchaVerifyResponse.getAction() : null));
                } else {
                    bl2 = true;
                }
            } else {
                bl2 = true;
            }
            boolean actionOk = bl2;
            RecaptchaVerifyResponse recaptchaVerifyResponse = response2;
            boolean bl5 = result2 = (recaptchaVerifyResponse != null ? recaptchaVerifyResponse.getSuccess() : false) && scoreOk && actionOk;
            if (!result2) {
                RecaptchaVerifyResponse recaptchaVerifyResponse2 = response2;
                RecaptchaVerifyResponse recaptchaVerifyResponse3 = response2;
                RecaptchaVerifyResponse recaptchaVerifyResponse4 = response2;
                RecaptchaVerifyResponse recaptchaVerifyResponse5 = response2;
                $this.logger.warn("reCAPTCHA failed: success=" + (recaptchaVerifyResponse2 != null ? Boxing.boxBoolean((boolean)recaptchaVerifyResponse2.getSuccess()) : null) + " score=" + (recaptchaVerifyResponse3 != null ? recaptchaVerifyResponse3.getScore() : null) + " action=" + (recaptchaVerifyResponse4 != null ? recaptchaVerifyResponse4.getAction() : null) + " errors=" + (recaptchaVerifyResponse5 != null ? recaptchaVerifyResponse5.getErrorCodes() : null));
            } else {
                RecaptchaVerifyResponse recaptchaVerifyResponse6 = response2;
                RecaptchaVerifyResponse recaptchaVerifyResponse7 = response2;
                $this.logger.info("reCAPTCHA ok: score=" + (recaptchaVerifyResponse6 != null ? recaptchaVerifyResponse6.getScore() : null) + " action=" + (recaptchaVerifyResponse7 != null ? recaptchaVerifyResponse7.getAction() : null));
            }
            bl = result2;
        }
        catch (Exception e) {
            $this.logger.error("reCAPTCHA verification exception: " + e.getMessage(), (Throwable)e);
            bl = false;
        }
        return Boxing.boxBoolean((boolean)bl);
    }

    public static /* synthetic */ Object verify$default(RecaptchaService recaptchaService, String string, String string2, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: verify");
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        return recaptchaService.verify(string, string2, (Continuation<? super Boolean>)continuation);
    }

    private static final Mono verify$lambda$0(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (Mono)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ Logger access$getLogger$p(RecaptchaService $this) {
        return $this.logger;
    }
}

