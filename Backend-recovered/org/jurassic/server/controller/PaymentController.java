/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.http.ResponseEntity
 *  org.springframework.http.ResponseEntity$BodyBuilder
 *  org.springframework.security.core.Authentication
 *  org.springframework.security.core.context.SecurityContextHolder
 *  org.springframework.validation.annotation.Validated
 *  org.springframework.web.bind.annotation.CrossOrigin
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 */
package org.jurassic.server.controller;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.PaymentContext;
import org.jurassic.server.dto.PaymentDeviceInfo;
import org.jurassic.server.dto.PaymentRequest;
import org.jurassic.server.dto.PaymentResponse;
import org.jurassic.server.dto.QuickBooksCard;
import org.jurassic.server.dto.QuickBooksCardTokenRequest;
import org.jurassic.server.dto.QuickBooksCardTokenResponse;
import org.jurassic.server.dto.QuickBooksChargeRequest;
import org.jurassic.server.dto.QuickBooksChargeResult;
import org.jurassic.server.dto.QuickBooksContext;
import org.jurassic.server.dto.QuickBooksDeviceInfo;
import org.jurassic.server.dto.QuickBooksOperationResult;
import org.jurassic.server.dto.RecaptchaPayload;
import org.jurassic.server.dto.RefundRequest;
import org.jurassic.server.security.CustomUserDetails;
import org.jurassic.server.service.AnalyticsService;
import org.jurassic.server.service.QuickBooksService;
import org.jurassic.server.service.RecaptchaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/payments"})
@CrossOrigin(origins={"*"})
@Validated
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0017J\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0001\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u0014H\u0017J\"\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0001\u0010\u0016\u001a\u00020\u00122\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0017J\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0001\u0010\u0018\u001a\u00020\u0012H\u0017J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0017J\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0001\u0010\u001b\u001a\u00020\u001c2\b\b\u0001\u0010\u001d\u001a\u00020\u001cH\u0017J:\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0001\u0010\u0016\u001a\u00020\u00122\b\b\u0001\u0010\u0011\u001a\u00020\u00122\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u00122\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u0012H\u0017J\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0001\u0010!\u001a\u00020\"H\u0017J\"\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0001\u0010\u0016\u001a\u00020\u00122\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lorg/jurassic/server/controller/PaymentController;", "", "quickBooksService", "Lorg/jurassic/server/service/QuickBooksService;", "recaptchaService", "Lorg/jurassic/server/service/RecaptchaService;", "analyticsService", "Lorg/jurassic/server/service/AnalyticsService;", "(Lorg/jurassic/server/service/QuickBooksService;Lorg/jurassic/server/service/RecaptchaService;Lorg/jurassic/server/service/AnalyticsService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "createPayment", "Lorg/springframework/http/ResponseEntity;", "paymentRequest", "Lorg/jurassic/server/dto/PaymentRequest;", "createPaymentToken", "realmId", "", "tokenRequest", "Lorg/jurassic/server/dto/QuickBooksCardTokenRequest;", "getPayment", "paymentId", "getRefund", "refundId", "healthCheck", "listPayments", "limit", "", "offset", "refundPayment", "amount", "description", "refundRequest", "Lorg/jurassic/server/dto/RefundRequest;", "voidPayment", "server"})
public class PaymentController {
    @NotNull
    private final QuickBooksService quickBooksService;
    @NotNull
    private final RecaptchaService recaptchaService;
    @NotNull
    private final AnalyticsService analyticsService;
    private final Logger logger;

    public PaymentController(@NotNull QuickBooksService quickBooksService, @NotNull RecaptchaService recaptchaService, @NotNull AnalyticsService analyticsService) {
        Intrinsics.checkNotNullParameter((Object)quickBooksService, (String)"quickBooksService");
        Intrinsics.checkNotNullParameter((Object)recaptchaService, (String)"recaptchaService");
        Intrinsics.checkNotNullParameter((Object)analyticsService, (String)"analyticsService");
        this.quickBooksService = quickBooksService;
        this.recaptchaService = recaptchaService;
        this.analyticsService = analyticsService;
        this.logger = LoggerFactory.getLogger(PaymentController.class);
    }

    @PostMapping(value={"/tokens"})
    @NotNull
    public ResponseEntity<Object> createPaymentToken(@RequestParam @NotNull String realmId, @Valid @RequestBody @NotNull QuickBooksCardTokenRequest tokenRequest) {
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        Intrinsics.checkNotNullParameter((Object)tokenRequest, (String)"tokenRequest");
        this.logger.info("Received QuickBooks card token creation request for realm: " + realmId);
        QuickBooksCardTokenResponse tokenResponse2 = (QuickBooksCardTokenResponse)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksCardTokenResponse>, Object>(this, realmId, tokenRequest, null){
            int label;
            final /* synthetic */ PaymentController this$0;
            final /* synthetic */ String $realmId;
            final /* synthetic */ QuickBooksCardTokenRequest $tokenRequest;
            {
                this.this$0 = $receiver;
                this.$realmId = $realmId;
                this.$tokenRequest = $tokenRequest;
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
                        Object object3 = PaymentController.access$getQuickBooksService$p(this.this$0).createCardToken(this.$realmId, this.$tokenRequest, (Continuation<? super QuickBooksCardTokenResponse>)((Continuation)this));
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
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksCardTokenResponse> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
        ResponseEntity responseEntity = ResponseEntity.ok((Object)tokenResponse2);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    /*
     * WARNING - void declaration
     */
    @PostMapping
    @NotNull
    public ResponseEntity<Object> createPayment(@Valid @RequestBody @NotNull PaymentRequest paymentRequest) {
        QuickBooksContext quickBooksContext;
        QuickBooksCard card;
        Object $this$createPayment_u24lambda_u240;
        String string;
        String realmId;
        Long l;
        Authentication authentication;
        Object recaptchaAction;
        Intrinsics.checkNotNullParameter((Object)paymentRequest, (String)"paymentRequest");
        this.logger.info("Received payment creation request for amount: " + paymentRequest.getAmount() + " " + paymentRequest.getCurrency());
        RecaptchaPayload recaptchaPayload = paymentRequest.getRecaptcha();
        String recaptchaToken = recaptchaPayload != null ? recaptchaPayload.getRecaptchaToken() : null;
        Object object = paymentRequest.getRecaptcha();
        if (object == null || (object = ((RecaptchaPayload)object).getRecaptchaAction()) == null) {
            object = "payment";
        }
        if (!((Boolean)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, recaptchaToken, (String)(recaptchaAction = object), null){
            int label;
            final /* synthetic */ PaymentController this$0;
            final /* synthetic */ String $recaptchaToken;
            final /* synthetic */ String $recaptchaAction;
            {
                this.this$0 = $receiver;
                this.$recaptchaToken = $recaptchaToken;
                this.$recaptchaAction = $recaptchaAction;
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
                        Object object3 = PaymentController.access$getRecaptchaService$p(this.this$0).verify(this.$recaptchaToken, this.$recaptchaAction, (Continuation<? super Boolean>)((Continuation)this));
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
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null)).booleanValue()) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"reCAPTCHA verification failed"), TuplesKt.to((Object)"message", (Object)"Unable to verify you are human. Please try again."), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity = ResponseEntity.status((int)400).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
            return responseEntity;
        }
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if ((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails) {
            Object object2 = authentication.getPrincipal();
            Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
            l = ((CustomUserDetails)object2).getUserId();
        } else {
            this.logger.warn("No authenticated user found for payment creation");
            l = null;
        }
        Long userId = l;
        this.logger.info("User ID for payment: " + userId);
        String string2 = paymentRequest.getRealmId();
        if (string2 == null) {
            string2 = realmId = "default-realm";
        }
        if ((string = paymentRequest.getPaymentToken()) == null) {
            $this$createPayment_u24lambda_u240 = this;
            boolean bl = false;
            QuickBooksCard quickBooksCard = paymentRequest.getCard();
            if (quickBooksCard == null) {
                throw new IllegalArgumentException("Either paymentToken or card must be provided");
            }
            card = quickBooksCard;
            QuickBooksCardTokenResponse tokenResponse2 = (QuickBooksCardTokenResponse)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksCardTokenResponse>, Object>((PaymentController)$this$createPayment_u24lambda_u240, realmId, card, null){
                int label;
                final /* synthetic */ PaymentController $this_run;
                final /* synthetic */ String $realmId;
                final /* synthetic */ QuickBooksCard $card;
                {
                    this.$this_run = $receiver;
                    this.$realmId = $realmId;
                    this.$card = $card;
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
                            Object object3 = PaymentController.access$getQuickBooksService$p(this.$this_run).createCardToken(this.$realmId, new QuickBooksCardTokenRequest(this.$card), (Continuation<? super QuickBooksCardTokenResponse>)((Continuation)this));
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
                public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksCardTokenResponse> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
            string = tokenResponse2.getValue();
        }
        String tokenValue2 = string;
        String string3 = String.valueOf(paymentRequest.getAmount());
        $this$createPayment_u24lambda_u240 = paymentRequest.getCurrency();
        String string4 = paymentRequest.getDescription();
        if (string4 == null) {
            string4 = "Jurassic Jewels Booking Payment";
        }
        String bl = string4;
        PaymentContext paymentContext = paymentRequest.getContext();
        if (paymentContext != null) {
            QuickBooksDeviceInfo quickBooksDeviceInfo;
            PaymentContext ctx = paymentContext;
            boolean bl2 = false;
            boolean bl3 = ctx.getMobile();
            boolean bl4 = ctx.isEcommerce();
            PaymentDeviceInfo paymentDeviceInfo = ctx.getDeviceInfo();
            if (paymentDeviceInfo != null) {
                void di;
                PaymentDeviceInfo paymentDeviceInfo2 = paymentDeviceInfo;
                boolean bl5 = bl4;
                boolean bl6 = bl3;
                boolean bl7 = false;
                QuickBooksDeviceInfo quickBooksDeviceInfo2 = new QuickBooksDeviceInfo(di.getIpAddress(), di.getDeviceId(), di.getType(), di.getMacAddress(), di.getLatitude(), di.getLongitude(), di.getPhoneNumber());
                bl3 = bl6;
                bl4 = bl5;
                quickBooksDeviceInfo = quickBooksDeviceInfo2;
            } else {
                quickBooksDeviceInfo = null;
            }
            QuickBooksDeviceInfo quickBooksDeviceInfo3 = quickBooksDeviceInfo;
            boolean bl8 = bl4;
            boolean bl9 = bl3;
            quickBooksContext = new QuickBooksContext(bl9, bl8, quickBooksDeviceInfo3);
        } else {
            quickBooksContext = null;
        }
        card = quickBooksContext;
        QuickBooksChargeRequest chargeRequest = new QuickBooksChargeRequest(string3, (String)$this$createPayment_u24lambda_u240, tokenValue2, (QuickBooksContext)((Object)card), bl);
        QuickBooksChargeResult chargeResult2 = (QuickBooksChargeResult)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksChargeResult>, Object>(this, realmId, chargeRequest, null){
            int label;
            final /* synthetic */ PaymentController this$0;
            final /* synthetic */ String $realmId;
            final /* synthetic */ QuickBooksChargeRequest $chargeRequest;
            {
                this.this$0 = $receiver;
                this.$realmId = $realmId;
                this.$chargeRequest = $chargeRequest;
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
                        Object object3 = PaymentController.access$getQuickBooksService$p(this.this$0).createCharge(this.$realmId, this.$chargeRequest, (Continuation<? super QuickBooksChargeResult>)((Continuation)this));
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
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksChargeResult> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
        PaymentResponse paymentResponse = new PaymentResponse(chargeResult2.getCharge().getId(), Double.parseDouble(chargeResult2.getCharge().getAmount()), chargeResult2.getCharge().getCurrency(), chargeResult2.getCharge().getStatus(), chargeResult2.getCharge().getDescription(), chargeResult2.getCharge().getCreated(), chargeResult2.getIntuitTid());
        try {
            Object object3 = paymentRequest.getMetadata();
            if (object3 == null || (object3 = object3.get("ga_client_id")) == null) {
                Map<String, String> map = paymentRequest.getMetadata();
                object3 = map != null ? map.get("client_id") : null;
                if (object3 == null) {
                    object3 = "server-${paymentResponse.id}";
                }
            }
            Map<String, String> clientId = object3;
            Pair[] pairArray = new Pair[4];
            pairArray[0] = TuplesKt.to((Object)"item_id", (Object)"payment");
            String string5 = paymentRequest.getDescription();
            if (string5 == null) {
                string5 = "Payment";
            }
            pairArray[1] = TuplesKt.to((Object)"item_name", (Object)string5);
            pairArray[2] = TuplesKt.to((Object)"quantity", (Object)1);
            pairArray[3] = TuplesKt.to((Object)"price", (Object)paymentResponse.getAmount());
            List items = CollectionsKt.listOf((Object)MapsKt.mapOf((Pair[])pairArray));
            Long l2 = userId;
            String string6 = l2 != null ? l2.toString() : null;
            String string7 = paymentResponse.getId();
            double d = paymentResponse.getAmount();
            String string8 = paymentResponse.getCurrency();
            pairArray = new Pair[3];
            Map<String, String> map = paymentRequest.getMetadata();
            if (map == null || (map = map.get("coupon")) == null) {
                map = null;
            }
            pairArray[0] = TuplesKt.to((Object)"coupon", map);
            pairArray[1] = TuplesKt.to((Object)"affiliation", (Object)"Jurassic Jewels");
            String string9 = paymentRequest.getPaymentMethod();
            if (string9 == null) {
                string9 = "card";
            }
            pairArray[2] = TuplesKt.to((Object)"payment_type", (Object)string9);
            this.analyticsService.sendPurchase((String)((Object)clientId), string6, string7, d, string8, items, MapsKt.mapOf((Pair[])pairArray));
        }
        catch (Exception e) {
            this.logger.warn("Failed to send analytics for payment: " + e.getMessage());
        }
        ResponseEntity responseEntity = ResponseEntity.ok((Object)paymentResponse);
        Intrinsics.checkNotNull((Object)responseEntity);
        return responseEntity;
    }

    @GetMapping(value={"/{paymentId}"})
    @NotNull
    public ResponseEntity<Object> getPayment(@PathVariable @NotNull String paymentId, @RequestParam @NotNull String realmId) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)paymentId, (String)"paymentId");
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        this.logger.info("Received request to retrieve QuickBooks payment with ID: " + paymentId);
        try {
            QuickBooksChargeResult chargeResult2 = (QuickBooksChargeResult)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksChargeResult>, Object>(this, realmId, paymentId, null){
                int label;
                final /* synthetic */ PaymentController this$0;
                final /* synthetic */ String $realmId;
                final /* synthetic */ String $paymentId;
                {
                    this.this$0 = $receiver;
                    this.$realmId = $realmId;
                    this.$paymentId = $paymentId;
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
                            Object object3 = PaymentController.access$getQuickBooksService$p(this.this$0).getCharge(this.$realmId, this.$paymentId, (Continuation<? super QuickBooksChargeResult>)((Continuation)this));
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
                public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksChargeResult> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
            PaymentResponse paymentResponse = new PaymentResponse(chargeResult2.getCharge().getId(), Double.parseDouble(chargeResult2.getCharge().getAmount()), chargeResult2.getCharge().getCurrency(), chargeResult2.getCharge().getStatus(), chargeResult2.getCharge().getDescription(), chargeResult2.getCharge().getCreated(), chargeResult2.getIntuitTid());
            responseEntity = ResponseEntity.ok((Object)paymentResponse);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error retrieving QuickBooks payment: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.status((int)404);
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"QuickBooks payment not found");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping
    @NotNull
    public ResponseEntity<Object> listPayments(@RequestParam(defaultValue="10") int limit, @RequestParam(defaultValue="0") int offset) {
        ResponseEntity responseEntity;
        this.logger.info("Received request to list QuickBooks payments - limit: " + limit + ", offset: " + offset);
        try {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"message", (Object)"QuickBooks payments listing not implemented"), TuplesKt.to((Object)"note", (Object)"Payments are managed through QuickBooks directly")};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error listing QuickBooks payments: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to list QuickBooks payments");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @PostMapping(value={"/{paymentId}/void"})
    @NotNull
    public ResponseEntity<Object> voidPayment(@PathVariable @NotNull String paymentId, @RequestParam @NotNull String realmId) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)paymentId, (String)"paymentId");
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        this.logger.info("Received request to void QuickBooks payment with ID: " + paymentId);
        try {
            QuickBooksOperationResult result2 = (QuickBooksOperationResult)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksOperationResult>, Object>(this, realmId, paymentId, null){
                int label;
                final /* synthetic */ PaymentController this$0;
                final /* synthetic */ String $realmId;
                final /* synthetic */ String $paymentId;
                {
                    this.this$0 = $receiver;
                    this.$realmId = $realmId;
                    this.$paymentId = $paymentId;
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
                            Object object3 = PaymentController.access$getQuickBooksService$p(this.this$0).voidCharge(this.$realmId, this.$paymentId, (Continuation<? super QuickBooksOperationResult>)((Continuation)this));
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
                public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksOperationResult> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"status", (Object)"voided"), TuplesKt.to((Object)"paymentId", (Object)paymentId), TuplesKt.to((Object)"intuitTid", (Object)result2.getIntuitTid()), TuplesKt.to((Object)"providerResponse", result2.getBody())};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error voiding QuickBooks payment: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"QuickBooks payment void failed");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @PostMapping(value={"/{paymentId}/refund"})
    @NotNull
    public ResponseEntity<Object> refundPayment(@PathVariable @NotNull String paymentId, @RequestParam @NotNull String realmId, @RequestParam(required=false) @Nullable String amount, @RequestParam(required=false) @Nullable String description) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)paymentId, (String)"paymentId");
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        String string = amount;
        if (string == null) {
            string = "FULL";
        }
        this.logger.info("Received request to refund QuickBooks payment with ID: " + paymentId + " amount: " + string);
        try {
            QuickBooksOperationResult result2 = (QuickBooksOperationResult)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksOperationResult>, Object>(this, realmId, paymentId, amount, description, null){
                int label;
                final /* synthetic */ PaymentController this$0;
                final /* synthetic */ String $realmId;
                final /* synthetic */ String $paymentId;
                final /* synthetic */ String $amount;
                final /* synthetic */ String $description;
                {
                    this.this$0 = $receiver;
                    this.$realmId = $realmId;
                    this.$paymentId = $paymentId;
                    this.$amount = $amount;
                    this.$description = $description;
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
                            Object object3 = PaymentController.access$getQuickBooksService$p(this.this$0).refundCharge(this.$realmId, this.$paymentId, this.$amount, this.$description, (Continuation<? super QuickBooksOperationResult>)((Continuation)this));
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
                public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksOperationResult> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"status", (Object)"refunded"), TuplesKt.to((Object)"paymentId", (Object)paymentId), TuplesKt.to((Object)"amount", (Object)amount), TuplesKt.to((Object)"intuitTid", (Object)result2.getIntuitTid()), TuplesKt.to((Object)"providerResponse", result2.getBody())};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error refunding QuickBooks payment: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"QuickBooks payment refund failed");
            String string2 = e.getMessage();
            if (string2 == null) {
                string2 = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string2);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @PostMapping(value={"/refund"})
    @NotNull
    public ResponseEntity<Object> refundPayment(@Valid @RequestBody @NotNull RefundRequest refundRequest) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)refundRequest, (String)"refundRequest");
        this.logger.info("Received QuickBooks refund request for payment ID: " + refundRequest.getPaymentId());
        try {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"message", (Object)"QuickBooks refund functionality not implemented"), TuplesKt.to((Object)"note", (Object)"Refunds should be processed through QuickBooks directly")};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error processing QuickBooks refund: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"QuickBooks refund processing failed");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/refunds/{refundId}"})
    @NotNull
    public ResponseEntity<Object> getRefund(@PathVariable @NotNull String refundId) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)refundId, (String)"refundId");
        this.logger.info("Received request to retrieve QuickBooks refund with ID: " + refundId);
        try {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"message", (Object)"QuickBooks refund retrieval not implemented"), TuplesKt.to((Object)"note", (Object)"Refunds should be managed through QuickBooks directly")};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error retrieving QuickBooks refund: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.status((int)404);
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"QuickBooks refund not found");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/health"})
    @NotNull
    public ResponseEntity<Object> healthCheck() {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"status", (Object)"HEALTHY"), TuplesKt.to((Object)"service", (Object)"QuickBooks Payment Service"), TuplesKt.to((Object)"environment", (Object)"direct-payment-only"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
        ResponseEntity responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    public static final /* synthetic */ QuickBooksService access$getQuickBooksService$p(PaymentController $this) {
        return $this.quickBooksService;
    }

    public static final /* synthetic */ RecaptchaService access$getRecaptchaService$p(PaymentController $this) {
        return $this.recaptchaService;
    }
}

