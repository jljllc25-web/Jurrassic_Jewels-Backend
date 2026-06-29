/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.reactive.AwaitKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.reactivestreams.Publisher
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.http.MediaType
 *  org.springframework.stereotype.Service
 *  org.springframework.web.reactive.function.client.WebClient
 *  org.springframework.web.reactive.function.client.WebClient$Builder
 *  org.springframework.web.reactive.function.client.WebClient$RequestBodySpec
 *  org.springframework.web.reactive.function.client.WebClientResponseException
 *  org.springframework.web.util.UriBuilder
 */
package org.jurassic.server.service;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.reactive.AwaitKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.config.QuickBooksConfig;
import org.jurassic.server.dto.QuickBooksAccountingAddress;
import org.jurassic.server.dto.QuickBooksCustomerCreate;
import org.jurassic.server.dto.QuickBooksCustomerResponse;
import org.jurassic.server.dto.QuickBooksCustomerWrapper;
import org.jurassic.server.dto.QuickBooksEmailAddress;
import org.jurassic.server.dto.QuickBooksInvoiceResponse;
import org.jurassic.server.dto.QuickBooksItem;
import org.jurassic.server.dto.QuickBooksItemResponse;
import org.jurassic.server.dto.QuickBooksItemWrapper;
import org.jurassic.server.dto.QuickBooksLinkedTxn;
import org.jurassic.server.dto.QuickBooksPayment;
import org.jurassic.server.dto.QuickBooksPaymentLine;
import org.jurassic.server.dto.QuickBooksPaymentResponse;
import org.jurassic.server.dto.QuickBooksPaymentWrapper;
import org.jurassic.server.dto.QuickBooksReference;
import org.jurassic.server.service.QuickBooksAccountingService;
import org.jurassic.server.service.QuickBooksOAuthService;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.util.UriBuilder;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ.\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0092@\u00a2\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0015H\u0012J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010\u001eJr\u0010\u001f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00112\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0011H\u0092@\u00a2\u0006\u0002\u0010-Jj\u0010.\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00112\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0011H\u0096@\u00a2\u0006\u0002\u00103J@\u00104\u001a\u0002052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u00010\u0011H\u0092@\u00a2\u0006\u0002\u00107J\u001e\u00108\u001a\u0002092\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010:J\u0016\u0010;\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\u0011H\u0092@\u00a2\u0006\u0002\u0010<J&\u0010=\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u0011H\u0092@\u00a2\u0006\u0002\u0010@J\b\u0010A\u001a\u00020\u0011H\u0012J\b\u0010B\u001a\u00020\u0011H\u0012J\u0016\u0010C\u001a\u00020D2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010<J\u0016\u0010E\u001a\u00020D2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010<J \u0010F\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u0011H\u0092@\u00a2\u0006\u0002\u0010:J(\u0010G\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010H2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010:J\u001e\u0010I\u001a\u00020J2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010K\u001a\u00020\u0011H\u0092@\u00a2\u0006\u0002\u0010:R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006L"}, d2={"Lorg/jurassic/server/service/QuickBooksAccountingService;", "", "webClientBuilder", "Lorg/springframework/web/reactive/function/client/WebClient$Builder;", "quickBooksConfig", "Lorg/jurassic/server/config/QuickBooksConfig;", "quickBooksOAuthService", "Lorg/jurassic/server/service/QuickBooksOAuthService;", "(Lorg/springframework/web/reactive/function/client/WebClient$Builder;Lorg/jurassic/server/config/QuickBooksConfig;Lorg/jurassic/server/service/QuickBooksOAuthService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "webClient", "Lorg/springframework/web/reactive/function/client/WebClient;", "addDiscountOffsetEqualToTax", "", "realmId", "", "invoiceId", "syncToken", "discountAmount", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "computeTaxInclusiveSubtotal", "targetTotal", "rate", "createCustomer", "Lorg/jurassic/server/dto/QuickBooksCustomerResponse;", "customer", "Lorg/jurassic/server/dto/QuickBooksCustomerCreate;", "(Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksCustomerCreate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createInvoiceWithDepositLines", "Lorg/jurassic/server/dto/QuickBooksInvoiceResponse;", "customerRef", "Lorg/jurassic/server/dto/QuickBooksReference;", "tripItemRef", "depositItemRef", "partialAmount", "totalAmount", "paymentRefNum", "description", "bookingDate", "billAddr", "Lorg/jurassic/server/dto/QuickBooksAccountingAddress;", "billEmail", "(Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksReference;Lorg/jurassic/server/dto/QuickBooksReference;Lorg/jurassic/server/dto/QuickBooksReference;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksAccountingAddress;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPartialPaymentInvoice", "customerName", "customerEmail", "amount", "paymentId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksAccountingAddress;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPaymentForInvoice", "Lorg/jurassic/server/dto/QuickBooksPaymentResponse;", "txnDate", "(Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksReference;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadInvoicePdf", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findIncomeAccountRef", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findOrCreateCustomerRef", "displayName", "email", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAccountingBaseUrl", "getAccountingHost", "getOrCreateDepositItem", "Lorg/jurassic/server/dto/QuickBooksItemResponse;", "getOrCreateFishingTripItem", "queryCustomerRefByDisplayName", "sendInvoice", "", "verifyAccountExists", "", "accountId", "server"})
@SourceDebugExtension(value={"SMAP\nQuickBooksAccountingService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickBooksAccountingService.kt\norg/jurassic/server/service/QuickBooksAccountingService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,675:1\n1549#2:676\n1620#2,3:677\n1#3:680\n*S KotlinDebug\n*F\n+ 1 QuickBooksAccountingService.kt\norg/jurassic/server/service/QuickBooksAccountingService\n*L\n95#1:676\n95#1:677,3\n*E\n"})
public class QuickBooksAccountingService {
    @NotNull
    private final WebClient.Builder webClientBuilder;
    @NotNull
    private final QuickBooksConfig quickBooksConfig;
    @NotNull
    private final QuickBooksOAuthService quickBooksOAuthService;
    private final Logger logger;
    @NotNull
    private final WebClient webClient;

    public QuickBooksAccountingService(@NotNull WebClient.Builder webClientBuilder, @NotNull QuickBooksConfig quickBooksConfig, @NotNull QuickBooksOAuthService quickBooksOAuthService) {
        Intrinsics.checkNotNullParameter((Object)webClientBuilder, (String)"webClientBuilder");
        Intrinsics.checkNotNullParameter((Object)quickBooksConfig, (String)"quickBooksConfig");
        Intrinsics.checkNotNullParameter((Object)quickBooksOAuthService, (String)"quickBooksOAuthService");
        this.webClientBuilder = webClientBuilder;
        this.quickBooksConfig = quickBooksConfig;
        this.quickBooksOAuthService = quickBooksOAuthService;
        this.logger = LoggerFactory.getLogger(QuickBooksAccountingService.class);
        WebClient webClient = this.webClientBuilder.build();
        Intrinsics.checkNotNullExpressionValue((Object)webClient, (String)"build(...)");
        this.webClient = webClient;
        this.logger.info("\ud83d\ude80 QuickBooks Accounting Service initialized");
        this.logger.info("\ud83d\udcca Environment: " + this.quickBooksConfig.getEnvironmentInfo());
        this.logger.info("\ud83c\udf10 Payments URL: " + this.quickBooksConfig.resolvePaymentsUrl());
        this.logger.info("\ud83d\udcda Accounting URL: " + this.quickBooksConfig.resolveAccountingUrl());
        this.logger.info("\ud83d\udd10 OAuth URL: " + this.quickBooksConfig.getOAuthBaseUrl());
    }

    private String getAccountingBaseUrl() {
        return this.quickBooksConfig.resolveAccountingUrl();
    }

    private String getAccountingHost() {
        return StringsKt.removePrefix((String)this.quickBooksConfig.resolveAccountingUrl(), (CharSequence)"https://");
    }

    /*
     * Unable to fully structure code
     */
    private Object verifyAccountExists(String var1_1, String var2_2, Continuation<? super Boolean> var3_3) {
        if (!(var3_3 instanceof verifyAccountExists.1)) ** GOTO lbl-1000
        var8_4 = var3_3;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, var3_3){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksAccountingService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksAccountingService.access$verifyAccountExists(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = accountId;
                $continuation.label = 1;
                v0 = this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                accountId = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId);
                }
                accessToken = v1;
                var6_8 = new String[]{"Bearer " + accessToken};
                v2 = this.webClient.get().uri(this.getAccountingBaseUrl() + "/v3/company/" + realmId + "/account/" + accountId, new Object[0]).header("Authorization", var6_8);
                var6_8 = new String[]{"application/json"};
                v3 = v2.header("Accept", var6_8).retrieve().bodyToMono(Map.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"bodyToMono(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = accountId;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var9_6) goto lbl44
lbl43:
                // 1 sources

                return var9_6;
lbl44:
                // 1 sources

                ** GOTO lbl52
            }
            case 2: {
                accountId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl52:
                    // 2 sources

                    var5_10 = true;
                }
                catch (Exception e) {
                    this.logger.warn("Account verification failed for ID " + accountId + ": " + e.getMessage());
                    var5_10 = false;
                }
                return Boxing.boxBoolean((boolean)(var5_10 != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private double computeTaxInclusiveSubtotal(double targetTotal, double rate) {
        BigDecimal target = new BigDecimal(targetTotal).setScale(2, RoundingMode.HALF_UP);
        BigDecimal s = null;
        s = new BigDecimal(targetTotal / (1.0 + rate)).setScale(2, RoundingMode.HALF_UP);
        int n = 5;
        for (int i = 0; i < n; ++i) {
            int it = i;
            boolean bl = false;
            BigDecimal tax = s.multiply(new BigDecimal(rate)).setScale(2, RoundingMode.HALF_UP);
            BigDecimal total = s.add(tax).setScale(2, RoundingMode.HALF_UP);
            if (Intrinsics.areEqual((Object)total, (Object)target)) {
                return s.doubleValue();
            }
            if (total.compareTo(target) < 0) {
                s = s.add(new BigDecimal("0.01"));
                continue;
            }
            s = s.subtract(new BigDecimal("0.01"));
        }
        return s.doubleValue();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private Object findIncomeAccountRef(String var1_1, Continuation<? super QuickBooksReference> var2_2) {
        if (!(var2_2 instanceof findIncomeAccountRef.1)) ** GOTO lbl-1000
        var20_3 = var2_2;
        if ((var20_3.label & -2147483648) != 0) {
            var20_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, var2_2){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksAccountingService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksAccountingService.access$findIncomeAccountRef(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var21_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = realmId;
                $continuation.label = 1;
                v0 = this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var21_5) {
                    return var21_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                realmId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId);
                }
                accessToken = v1;
                incomeQuery = "SELECT Id, Name, AccountSubType, Active FROM Account WHERE AccountType = 'Income' AND Active = true ORDER BY Name";
                var7_8 /* !! */  = new String[]{"Bearer " + accessToken};
                v2 = this.webClient.get().uri((Function<UriBuilder, URI>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, findIncomeAccountRef$lambda$1(org.jurassic.server.service.QuickBooksAccountingService java.lang.String java.lang.String org.springframework.web.util.UriBuilder ), (Lorg/springframework/web/util/UriBuilder;)Ljava/net/URI;)((QuickBooksAccountingService)this, (String)realmId, (String)incomeQuery)).header("Authorization", var7_8 /* !! */ );
                var7_8 /* !! */  = new String[]{"application/json"};
                v3 = v2.header("Accept", var7_8 /* !! */ ).retrieve().bodyToMono(Map.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"bodyToMono(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = realmId;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                if (v4 == var21_5) {
                    return var21_5;
                }
                ** GOTO lbl46
            }
            case 2: {
                realmId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl46:
                // 2 sources

                fallbackResp = (Map)v4;
                Intrinsics.checkNotNull((Object)fallbackResp);
                var9_10 /* !! */  = fallbackResp.get("QueryResponse");
                v5 = var9_10 /* !! */  instanceof Map != false ? (Map)var9_10 /* !! */  : null;
                var7_8 /* !! */  = v5 != null ? v5.get("Account") : null;
                accounts = var7_8 /* !! */  instanceof List != false ? (List)var7_8 /* !! */  : null;
                v6 = this.logger;
                v7 = accounts;
                v8 = v7 != null ? v7.size() : 0;
                v9 = accounts;
                if (v9 != null) {
                    var7_8 /* !! */  = v9;
                    var17_12 = v8;
                    var16_13 = v6;
                    $i$f$map = false;
                    var9_10 /* !! */  = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (V item$iv$iv : $this$mapTo$iv$iv) {
                        var14_23 /* !! */  = (Map)item$iv$iv /* !! */ ;
                        var18_26 = destination$iv$iv;
                        $i$a$-map-QuickBooksAccountingService$findIncomeAccountRef$2 = false;
                        var18_26.add((CallSite)(it.get("Name") + " (Id=" + it.get("Id") + ", Active=" + it.get("Active") + ", SubType=" + it.get("AccountSubType") + ")"));
                    }
                    var18_26 = (List)destination$iv$iv;
                    v6 = var16_13;
                    v8 = var17_12;
                    v10 = var18_26;
                } else {
                    v10 = null;
                }
                v6.info("Income account query returned " + v8 + " accounts: " + v10);
                $this$map$iv = accounts;
                if ($this$map$iv == null || $this$map$iv.isEmpty() != false) {
                    throw new RuntimeException("No active income accounts found in QuickBooks company");
                }
                $i$f$map /* !! */  = new String[]{"Sales of Product Income", "Service/Fee Income", "Service Income"};
                preferredNames = SetsKt.setOf((Object[])$i$f$map /* !! */ );
                $i$f$map /* !! */  = accounts.iterator();
lbl84:
                // 5 sources

                while ($i$f$map /* !! */ .hasNext()) {
                    account = (Map)$i$f$map /* !! */ .next();
                    var12_21 /* !! */  = account.get("Name");
                    if ((var12_21 /* !! */  instanceof String != false ? (String)var12_21 /* !! */  : null) == null) continue;
                    accountName = accountName;
                    item$iv$iv /* !! */  = account.get("Id");
                    if ((item$iv$iv /* !! */  instanceof String != false ? (String)item$iv$iv /* !! */  : null) == null) continue;
                    accountId = accountId;
                    if (!preferredNames.contains(accountName)) continue;
                    this.logger.info("Checking preferred account: " + accountName + " (Id=" + accountId + ")");
                    $continuation.L$0 = this;
                    $continuation.L$1 = realmId;
                    $continuation.L$2 = accounts;
                    $continuation.L$3 = preferredNames;
                    $continuation.L$4 = $i$f$map /* !! */ ;
                    $continuation.L$5 = accountName;
                    $continuation.L$6 = accountId;
                    $continuation.label = 3;
                    v11 = this.verifyAccountExists(realmId, accountId, (Continuation<? super Boolean>)$continuation);
                    if (v11 == var21_5) {
                        return var21_5;
                    }
                    ** GOTO lbl117
                }
                break;
            }
            case 3: {
                accountId = (String)$continuation.L$6;
                accountName = (String)$continuation.L$5;
                $i$f$map /* !! */  = (Object[])$continuation.L$4;
                preferredNames = (Set)$continuation.L$3;
                accounts = (List)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v11 = $result;
lbl117:
                // 2 sources

                if (((Boolean)v11).booleanValue()) {
                    chosen /* !! */  = new QuickBooksReference(accountId, accountName);
                    this.logger.info("Using verified preferred income account: " + chosen /* !! */ .getName() + " (Id=" + chosen /* !! */ .getValue() + ")");
                    return chosen /* !! */ ;
                }
                this.logger.warn("Preferred account " + accountName + " (Id=" + accountId + ") failed verification, trying next...");
                ** GOTO lbl84
            }
        }
        var9_10 /* !! */  = new String[]{"ServiceFeeIncome", "SalesOfProductIncome", "OtherPrimaryIncome"};
        preferredSubtypes = SetsKt.setOf((Object[])var9_10 /* !! */ );
        var9_10 /* !! */  = accounts.iterator();
lbl126:
        // 5 sources

        while (var9_10 /* !! */ .hasNext()) {
            account = (Map)var9_10 /* !! */ .next();
            chosen /* !! */  = account.get("AccountSubType");
            accountSubType = chosen /* !! */  instanceof String != false ? (String)chosen /* !! */  : null;
            it = account.get("Name");
            if ((it instanceof String != false ? (String)it : null) == null) continue;
            accountName = accountName;
            var15_25 = account.get("Id");
            if ((var15_25 instanceof String != false ? (String)var15_25 : null) == null) continue;
            accountId /* !! */  = accountId /* !! */ ;
            if (!CollectionsKt.contains((Iterable)preferredSubtypes, (Object)accountSubType)) continue;
            this.logger.info("Checking preferred subtype account: " + accountName + " (Id=" + accountId /* !! */  + ")");
            $continuation.L$0 = this;
            $continuation.L$1 = realmId;
            $continuation.L$2 = accounts;
            $continuation.L$3 = preferredSubtypes;
            $continuation.L$4 = var9_10 /* !! */ ;
            $continuation.L$5 = accountName;
            $continuation.L$6 = accountId /* !! */ ;
            $continuation.label = 4;
            v12 = this.verifyAccountExists(realmId, accountId /* !! */ , (Continuation<? super Boolean>)$continuation);
            if (v12 == var21_5) {
                return var21_5;
            }
            ** GOTO lbl161
        }
        {
            break;
            case 4: {
                accountId /* !! */  = (String)$continuation.L$6;
                accountName = (String)$continuation.L$5;
                var9_10 /* !! */  = (Iterator)$continuation.L$4;
                preferredSubtypes = (Set)$continuation.L$3;
                accounts = (List)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v12 = $result;
lbl161:
                // 2 sources

                if (!((Boolean)v12).booleanValue()) ** GOTO lbl126
                chosen = new QuickBooksReference(accountId /* !! */ , accountName);
                this.logger.info("Using verified subtype income account: " + chosen.getName() + " (Id=" + chosen.getValue() + ")");
                return chosen;
            }
        }
        var9_10 /* !! */  = accounts.iterator();
lbl166:
        // 4 sources

        while (var9_10 /* !! */ .hasNext()) {
            account = (Map)var9_10 /* !! */ .next();
            accountId /* !! */  = account.get("Name");
            if ((accountId /* !! */  instanceof String != false ? accountId /* !! */  : null) == null) continue;
            accountName = accountName;
            var14_23 /* !! */  = account.get("Id");
            if ((var14_23 /* !! */  instanceof String != false ? (String)var14_23 /* !! */  : null) == null) continue;
            accountId = accountId;
            this.logger.info("Checking any income account: " + accountName + " (Id=" + accountId + ")");
            $continuation.L$0 = this;
            $continuation.L$1 = realmId;
            $continuation.L$2 = var9_10 /* !! */ ;
            $continuation.L$3 = accountName;
            $continuation.L$4 = accountId;
            $continuation.L$5 = null;
            $continuation.L$6 = null;
            $continuation.label = 5;
            v13 = this.verifyAccountExists(realmId, accountId, (Continuation<? super Boolean>)$continuation);
            if (v13 == var21_5) {
                return var21_5;
            }
            ** GOTO lbl196
        }
        {
            break;
            case 5: {
                accountId = (String)$continuation.L$4;
                accountName = (String)$continuation.L$3;
                var9_10 /* !! */  = (Iterator)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v13 = $result;
lbl196:
                // 2 sources

                if (!((Boolean)v13).booleanValue()) ** GOTO lbl166
                chosen = new QuickBooksReference(accountId, accountName);
                this.logger.info("Using any verified income account: " + chosen.getName() + " (Id=" + chosen.getValue() + ")");
                return chosen;
            }
        }
        throw new RuntimeException("No verifiable income accounts found in QuickBooks company");
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private Object queryCustomerRefByDisplayName(String var1_1, String var2_2, Continuation<? super QuickBooksReference> var3_3) {
        if (!(var3_3 instanceof queryCustomerRefByDisplayName.1)) ** GOTO lbl-1000
        var13_4 = var3_3;
        if ((var13_4.label & -2147483648) != 0) {
            var13_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, var3_3){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksAccountingService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksAccountingService.access$queryCustomerRefByDisplayName(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = displayName;
                $continuation.label = 1;
                v0 = this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var14_6) {
                    return var14_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                displayName = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId);
                }
                accessToken = v1;
                safeName = StringsKt.replace$default((String)displayName, (String)"'", (String)"''", (boolean)false, (int)4, null);
                query = "SELECT Id, DisplayName FROM Customer WHERE DisplayName = '" + safeName + "'";
                var9_10 /* !! */  = new String[]{"Bearer " + accessToken};
                v2 = this.webClient.get().uri((Function<UriBuilder, URI>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, queryCustomerRefByDisplayName$lambda$3(org.jurassic.server.service.QuickBooksAccountingService java.lang.String java.lang.String org.springframework.web.util.UriBuilder ), (Lorg/springframework/web/util/UriBuilder;)Ljava/net/URI;)((QuickBooksAccountingService)this, (String)realmId, (String)query)).header("Authorization", var9_10 /* !! */ );
                var9_10 /* !! */  = new String[]{"application/json"};
                v3 = v2.header("Accept", var9_10 /* !! */ ).retrieve().bodyToMono(Map.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"bodyToMono(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var14_6) goto lbl46
lbl45:
                // 1 sources

                return var14_6;
lbl46:
                // 1 sources

                ** GOTO lbl53
            }
            case 2: {
                this = (QuickBooksAccountingService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl53:
                    // 2 sources

                    queryResponse = (Map)v4;
                    Intrinsics.checkNotNull((Object)queryResponse);
                    var11_12 = queryResponse.get("QueryResponse");
                    v5 = var11_12 instanceof Map != false ? (Map)var11_12 : null;
                    var9_10 /* !! */  = v5 != null ? v5.get("Customer") : null;
                    customers = var9_10 /* !! */  instanceof List != false ? (List)var9_10 /* !! */  : null;
                    v6 = customers;
                    if (v6 == null || (v6 = (Map)CollectionsKt.firstOrNull((List)v6)) == null) {
                        return null;
                    }
                    first = v6;
                    v7 = first.get("Id");
                    Intrinsics.checkNotNull(v7, (String)"null cannot be cast to non-null type kotlin.String");
                    var10_15 = first.get("DisplayName");
                    var7_11 = new QuickBooksReference((String)v7, var10_15 instanceof String != false ? (String)var10_15 : null);
                }
                catch (WebClientResponseException e) {
                    this.logger.error("Failed to query customer by DisplayName: " + e.getResponseBodyAsString());
                    var7_11 = null;
                }
                return var7_11;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private Object findOrCreateCustomerRef(String var1_1, String var2_2, String var3_3, Continuation<? super QuickBooksReference> var4_4) {
        block17: {
            block18: {
                if (!(var4_4 instanceof findOrCreateCustomerRef.1)) ** GOTO lbl-1000
                var10_5 = var4_4;
                if ((var10_5.label & -2147483648) != 0) {
                    var10_5.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, var4_4){
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        /* synthetic */ Object result;
                        final /* synthetic */ QuickBooksAccountingService this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return QuickBooksAccountingService.access$findOrCreateCustomerRef(this.this$0, null, null, null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var11_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $continuation.L$0 = this;
                        $continuation.L$1 = realmId;
                        $continuation.L$2 = displayName;
                        $continuation.L$3 = email;
                        $continuation.label = 1;
                        v0 = this.queryCustomerRefByDisplayName(realmId, displayName, (Continuation<? super QuickBooksReference>)$continuation);
                        if (v0 == var11_7) {
                            return var11_7;
                        }
                        ** GOTO lbl28
                    }
                    case 1: {
                        email = (String)$continuation.L$3;
                        displayName = (String)$continuation.L$2;
                        realmId = (String)$continuation.L$1;
                        this = (QuickBooksAccountingService)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl28:
                        // 2 sources

                        v1 = (QuickBooksReference)v0;
                        if (v1 != null) {
                            it = v1;
                            $i$a$-let-QuickBooksAccountingService$findOrCreateCustomerRef$2 = false;
                            return it;
                        }
                        $continuation.L$0 = this;
                        $continuation.L$1 = realmId;
                        $continuation.L$2 = displayName;
                        $continuation.L$3 = null;
                        $continuation.label = 2;
                        v2 = this.createCustomer(realmId, new QuickBooksCustomerCreate(displayName, new QuickBooksEmailAddress(email), null, 4, null), (Continuation<? super QuickBooksCustomerResponse>)$continuation);
                        ** if (v2 != var11_7) goto lbl43
lbl42:
                        // 1 sources

                        return var11_7;
lbl43:
                        // 1 sources

                        ** GOTO lbl52
                    }
                    case 2: {
                        displayName = (String)$continuation.L$2;
                        realmId = (String)$continuation.L$1;
                        this = (QuickBooksAccountingService)$continuation.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v2 = $result;
lbl52:
                            // 2 sources

                            created = (QuickBooksCustomerResponse)v2;
                            var5_10 = new QuickBooksReference(created.getId(), created.getDisplayName());
                            break block17;
                        }
                        catch (RuntimeException e) {
                            v3 = e.getMessage();
                            if (!(v3 != null ? StringsKt.contains((CharSequence)v3, (CharSequence)"Duplicate Name Exists", (boolean)true) : false)) {
                                v4 = e.getMessage();
                                v5 = v4 != null ? StringsKt.contains((CharSequence)v4, (CharSequence)"code:\"6240\"", (boolean)true) : false;
                                if (!v5) break;
                            }
                            $continuation.L$0 = e;
                            $continuation.L$1 = null;
                            $continuation.L$2 = null;
                            $continuation.L$3 = null;
                            $continuation.label = 3;
                            v6 = this.queryCustomerRefByDisplayName(realmId, displayName, (Continuation<? super QuickBooksReference>)$continuation);
                            if (v6 == var11_7) {
                                return var11_7;
                            }
                            ** GOTO lbl74
                        }
                    }
                    case 3: {
                        e = (RuntimeException)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl74:
                        // 2 sources

                        v7 = (QuickBooksReference)v6;
                        if (v7 == null) {
                            throw e;
                        }
                        break block18;
                    }
                }
                throw e;
            }
            var5_10 = v7;
        }
        return var5_10;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object createCustomer(@NotNull String realmId, @NotNull QuickBooksCustomerCreate customer, @NotNull Continuation<? super QuickBooksCustomerResponse> $completion) {
        return QuickBooksAccountingService.createCustomer$suspendImpl(this, realmId, customer, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object createCustomer$suspendImpl(QuickBooksAccountingService var0, String var1_1, QuickBooksCustomerCreate var2_2, Continuation<? super QuickBooksCustomerResponse> var3_3) {
        if (!(var3_3 instanceof createCustomer.1)) ** GOTO lbl-1000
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
                final /* synthetic */ QuickBooksAccountingService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksAccountingService.createCustomer$suspendImpl(this.this$0, null, null, (Continuation<? super QuickBooksCustomerResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Creating customer in QuickBooks for realm: " + realmId);
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = customer;
                $continuation.label = 1;
                v0 = $this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl27
            }
            case 1: {
                customer = (QuickBooksCustomerCreate)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId);
                }
                accessToken = v1;
                var7_8 = new String[]{"Bearer " + accessToken};
                v2 = (WebClient.RequestBodySpec)((WebClient.RequestBodySpec)$this.webClient.post().uri($this.getAccountingBaseUrl() + "/v3/company/" + realmId + "/customer", new Object[0])).header("Authorization", var7_8);
                var7_8 = new String[]{"application/json"};
                v3 = ((WebClient.RequestBodySpec)v2.header("Accept", var7_8)).contentType(MediaType.APPLICATION_JSON).bodyValue((Object)customer).retrieve().bodyToMono(QuickBooksCustomerWrapper.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"bodyToMono(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var10_6) goto lbl45
lbl44:
                // 1 sources

                return var10_6;
lbl45:
                // 1 sources

                ** GOTO lbl52
            }
            case 2: {
                $this = (QuickBooksAccountingService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl52:
                    // 2 sources

                    response = (QuickBooksCustomerWrapper)v4;
                    var5_9 = response.getCustomer();
                }
                catch (WebClientResponseException e) {
                    $this.logger.error("Failed to create customer: " + e.getResponseBodyAsString());
                    throw new RuntimeException("Customer creation failed: " + e.getMessage());
                }
                return var5_9;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getOrCreateFishingTripItem(@NotNull String realmId, @NotNull Continuation<? super QuickBooksItemResponse> $completion) {
        return QuickBooksAccountingService.getOrCreateFishingTripItem$suspendImpl(this, realmId, $completion);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ Object getOrCreateFishingTripItem$suspendImpl(QuickBooksAccountingService var0, String var1_1, Continuation<? super QuickBooksItemResponse> var2_2) {
        if (!(var2_2 instanceof getOrCreateFishingTripItem.1)) ** GOTO lbl-1000
        var13_3 = var2_2;
        if ((var13_3.label & -2147483648) != 0) {
            var13_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var2_2){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksAccountingService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksAccountingService.getOrCreateFishingTripItem$suspendImpl(this.this$0, null, (Continuation<? super QuickBooksItemResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Getting or creating fishing trip item for realm: " + realmId);
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.label = 1;
                v0 = $this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId);
                }
                accessToken = v1;
                queryString = "SELECT Id, Name, SyncToken FROM Item WHERE Name = 'Fishing Trip'";
                var7_8 = new String[]{"Bearer " + accessToken};
                v2 = $this.webClient.get().uri((Function<UriBuilder, URI>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, getOrCreateFishingTripItem$lambda$5(org.jurassic.server.service.QuickBooksAccountingService java.lang.String java.lang.String org.springframework.web.util.UriBuilder ), (Lorg/springframework/web/util/UriBuilder;)Ljava/net/URI;)((QuickBooksAccountingService)$this, (String)realmId, (String)queryString)).header("Authorization", (String[])var7_8);
                var7_8 = new String[]{"application/json"};
                v3 = v2.header("Accept", (String[])var7_8).retrieve().bodyToMono(Map.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"bodyToMono(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = accessToken;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var14_5) goto lbl44
lbl43:
                // 1 sources

                return var14_5;
lbl44:
                // 1 sources

                ** GOTO lbl53
            }
            case 2: {
                accessToken = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl53:
                // 2 sources

                queryResponse = (Map)v4;
                Intrinsics.checkNotNull((Object)queryResponse);
                var9_12 = queryResponse.get("QueryResponse");
                v5 = var9_12 instanceof Map != false ? (Map)var9_12 : null;
                var7_8 = v5 != null ? v5.get("Item") : null;
                existingItems = var7_8 instanceof List != false ? (List)var7_8 : null;
                $this.logger.info("Existing item query returned: " + existingItems);
                var7_8 = existingItems;
                if (!(var7_8 == null || var7_8.isEmpty() != false)) {
                    itemData = (Map)CollectionsKt.first((List)existingItems);
                    var9_12 = itemData.get("Id");
                    id = var9_12 instanceof String != false ? (String)var9_12 : null;
                    var10_15 = itemData.get("Name");
                    name = var10_15 instanceof String != false ? (String)var10_15 : null;
                    var11_16 /* !! */  = itemData.get("SyncToken");
                    v6 = syncToken = var11_16 /* !! */  instanceof String != false ? (String)var11_16 /* !! */  : null;
                    if (id != null && name != null && syncToken != null) {
                        $this.logger.info("Found existing fishing trip item: " + name + " (Id=" + id + ")");
                        return new QuickBooksItemResponse(id, name, syncToken, "QBO", false);
                    }
                    $this.logger.warn("Existing item found but has null fields: id=" + id + ", name=" + name + ", syncToken=" + syncToken);
                } else {
                    $this.logger.info("No existing fishing trip item found, will create new one");
                }
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = accessToken;
                $continuation.label = 3;
                v7 = $this.findIncomeAccountRef(realmId, (Continuation<? super QuickBooksReference>)$continuation);
                ** if (v7 != var14_5) goto lbl82
lbl81:
                // 1 sources

                return var14_5;
lbl82:
                // 1 sources

                ** GOTO lbl91
            }
            case 3: {
                accessToken = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl91:
                // 2 sources

                incomeRef = (QuickBooksReference)v7;
                $this.logger.info("Creating item with IncomeAccountRef: " + incomeRef.getName() + " (Id=" + incomeRef.getValue() + ")");
                newItem = new QuickBooksItem("Fishing Trip", "Service", incomeRef);
                $this.logger.info("Item creation payload: " + newItem);
                var11_16 /* !! */  = new String[]{"Bearer " + accessToken};
                v8 = (WebClient.RequestBodySpec)((WebClient.RequestBodySpec)$this.webClient.post().uri($this.getAccountingBaseUrl() + "/v3/company/" + realmId + "/item", new Object[0])).header("Authorization", var11_16 /* !! */ );
                var11_16 /* !! */  = new String[]{"application/json"};
                v9 = ((WebClient.RequestBodySpec)v8.header("Accept", var11_16 /* !! */ )).contentType(MediaType.APPLICATION_JSON).bodyValue((Object)newItem).retrieve().bodyToMono(QuickBooksItemWrapper.class);
                Intrinsics.checkNotNullExpressionValue((Object)v9, (String)"bodyToMono(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v10 = AwaitKt.awaitSingle((Publisher)((Publisher)v9), (Continuation)$continuation);
                ** if (v10 != var14_5) goto lbl107
lbl106:
                // 1 sources

                return var14_5;
lbl107:
                // 1 sources

                ** GOTO lbl114
            }
            case 4: {
                $this = (QuickBooksAccountingService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v10 = $result;
lbl114:
                    // 2 sources

                    if ((createResponse = (QuickBooksItemWrapper)v10).getItem() == null) {
                        throw new RuntimeException("QuickBooks item creation response is null");
                    }
                    $this.logger.info("Successfully created new fishing trip item: " + createResponse.getItem().getName() + " (Id=" + createResponse.getItem().getId() + ")");
                    var4_7 = createResponse.getItem();
                }
                catch (WebClientResponseException e) {
                    $this.logger.error("Failed to get or create item: " + e.getResponseBodyAsString());
                    $this.logger.error("Response status: " + e.getStatusCode());
                    $this.logger.error("Response headers: " + e.getHeaders());
                    throw new RuntimeException("Item creation failed: " + e.getMessage() + " - Status: " + e.getStatusCode());
                }
                catch (Exception e) {
                    $this.logger.error("Unexpected error in getOrCreateFishingTripItem: " + e.getMessage(), (Throwable)e);
                    throw new RuntimeException("Item creation failed: " + e.getMessage());
                }
                return var4_7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getOrCreateDepositItem(@NotNull String realmId, @NotNull Continuation<? super QuickBooksItemResponse> $completion) {
        return QuickBooksAccountingService.getOrCreateDepositItem$suspendImpl(this, realmId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object getOrCreateDepositItem$suspendImpl(QuickBooksAccountingService var0, String var1_1, Continuation<? super QuickBooksItemResponse> var2_2) {
        if (!(var2_2 instanceof getOrCreateDepositItem.1)) ** GOTO lbl-1000
        var13_3 = var2_2;
        if ((var13_3.label & -2147483648) != 0) {
            var13_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var2_2){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksAccountingService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksAccountingService.getOrCreateDepositItem$suspendImpl(this.this$0, null, (Continuation<? super QuickBooksItemResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Getting or creating Deposit item for realm: " + realmId);
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.label = 1;
                v0 = $this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId);
                }
                accessToken = v1;
                itemName = "Deposit Paid";
                queryString = "SELECT Id, Name, SyncToken FROM Item WHERE Name = '" + itemName + "'";
                var8_9 = new String[]{"Bearer " + accessToken};
                v2 = $this.webClient.get().uri((Function<UriBuilder, URI>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, getOrCreateDepositItem$lambda$6(org.jurassic.server.service.QuickBooksAccountingService java.lang.String java.lang.String org.springframework.web.util.UriBuilder ), (Lorg/springframework/web/util/UriBuilder;)Ljava/net/URI;)((QuickBooksAccountingService)$this, (String)realmId, (String)queryString)).header("Authorization", (String[])var8_9);
                var8_9 = new String[]{"application/json"};
                v3 = v2.header("Accept", (String[])var8_9).retrieve().bodyToMono(Map.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"bodyToMono(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = accessToken;
                $continuation.L$3 = itemName;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var14_5) goto lbl46
lbl45:
                // 1 sources

                return var14_5;
lbl46:
                // 1 sources

                ** GOTO lbl56
            }
            case 2: {
                itemName = (String)$continuation.L$3;
                accessToken = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl56:
                // 2 sources

                queryResponse = (Map)v4;
                Intrinsics.checkNotNull((Object)queryResponse);
                var10_12 = queryResponse.get("QueryResponse");
                v5 = var10_12 instanceof Map != false ? (Map)var10_12 : null;
                var8_9 = v5 != null ? v5.get("Item") : null;
                existingItems = var8_9 instanceof List != false ? (List)var8_9 : null;
                var8_9 = existingItems;
                if (!(var8_9 == null || var8_9.isEmpty() != false)) {
                    itemData = (Map)CollectionsKt.first((List)existingItems);
                    v6 = itemData.get("Id");
                    Intrinsics.checkNotNull(v6, (String)"null cannot be cast to non-null type kotlin.String");
                    v7 = (String)v6;
                    v8 = itemData.get("Name");
                    Intrinsics.checkNotNull(v8, (String)"null cannot be cast to non-null type kotlin.String");
                    v9 = (String)v8;
                    v10 = itemData.get("SyncToken");
                    Intrinsics.checkNotNull(v10, (String)"null cannot be cast to non-null type kotlin.String");
                    return new QuickBooksItemResponse(v7, v9, (String)v10, "QBO", false);
                }
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = accessToken;
                $continuation.L$3 = itemName;
                $continuation.label = 3;
                v11 = $this.findIncomeAccountRef(realmId, (Continuation<? super QuickBooksReference>)$continuation);
                ** if (v11 != var14_5) goto lbl82
lbl81:
                // 1 sources

                return var14_5;
lbl82:
                // 1 sources

                ** GOTO lbl92
            }
            case 3: {
                itemName = (String)$continuation.L$3;
                accessToken = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v11 = $result;
lbl92:
                // 2 sources

                incomeRef = (QuickBooksReference)v11;
                newItem = new QuickBooksItem(itemName, "Service", incomeRef);
                var11_15 = new String[]{"Bearer " + accessToken};
                v12 = (WebClient.RequestBodySpec)((WebClient.RequestBodySpec)$this.webClient.post().uri($this.getAccountingBaseUrl() + "/v3/company/" + realmId + "/item", new Object[0])).header("Authorization", var11_15);
                var11_15 = new String[]{"application/json"};
                v13 = ((WebClient.RequestBodySpec)v12.header("Accept", var11_15)).contentType(MediaType.APPLICATION_JSON).bodyValue((Object)newItem).retrieve().bodyToMono(QuickBooksItemWrapper.class);
                Intrinsics.checkNotNullExpressionValue((Object)v13, (String)"bodyToMono(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v14 = AwaitKt.awaitSingle((Publisher)((Publisher)v13), (Continuation)$continuation);
                ** if (v14 != var14_5) goto lbl107
lbl106:
                // 1 sources

                return var14_5;
lbl107:
                // 1 sources

                ** GOTO lbl114
            }
            case 4: {
                $this = (QuickBooksAccountingService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v14 = $result;
lbl114:
                    // 2 sources

                    createResponse = (QuickBooksItemWrapper)v14;
                    v15 = createResponse.getItem();
                    if (v15 == null) {
                        throw new RuntimeException("QuickBooks item creation response is null");
                    }
                    var5_8 = v15;
                }
                catch (WebClientResponseException e) {
                    $this.logger.error("Failed to get or create deposit item: " + e.getResponseBodyAsString());
                    throw new RuntimeException("Deposit item handling failed: " + e.getMessage());
                }
                return var5_8;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object createPartialPaymentInvoice(@NotNull String realmId, @NotNull String customerName, @NotNull String customerEmail, double amount, double totalAmount, @NotNull String paymentId, @NotNull String description, @Nullable String bookingDate, @Nullable QuickBooksAccountingAddress billAddr, @Nullable String billEmail, @NotNull Continuation<? super QuickBooksInvoiceResponse> $completion) {
        return QuickBooksAccountingService.createPartialPaymentInvoice$suspendImpl(this, realmId, customerName, customerEmail, amount, totalAmount, paymentId, description, bookingDate, billAddr, billEmail, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object createPartialPaymentInvoice$suspendImpl(QuickBooksAccountingService var0, String var1_1, String var2_2, String var3_3, double var4_4, double var6_5, String var8_6, String var9_7, String var10_8, QuickBooksAccountingAddress var11_9, String var12_10, Continuation<? super QuickBooksInvoiceResponse> var13_11) {
        if (!(var13_11 instanceof createPartialPaymentInvoice.1)) ** GOTO lbl-1000
        var20_12 = var13_11;
        if ((var20_12.label & -2147483648) != 0) {
            var20_12.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var13_11){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                Object L$9;
                double D$0;
                double D$1;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksAccountingService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksAccountingService.createPartialPaymentInvoice$suspendImpl(this.this$0, null, null, null, 0.0, 0.0, null, null, null, null, null, (Continuation<? super QuickBooksInvoiceResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var21_14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Creating partial payment invoice for payment: " + paymentId + " (Amount: " + amount + ", Total: " + totalAmount + ")");
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = customerEmail;
                $continuation.L$3 = paymentId;
                $continuation.L$4 = description;
                $continuation.L$5 = bookingDate;
                $continuation.L$6 = billAddr;
                $continuation.L$7 = billEmail;
                $continuation.D$0 = amount;
                $continuation.D$1 = totalAmount;
                $continuation.label = 1;
                v0 = $this.findOrCreateCustomerRef(realmId, var2_2, customerEmail, (Continuation<? super QuickBooksReference>)$continuation);
                ** if (v0 != var21_14) goto lbl29
lbl28:
                // 1 sources

                return var21_14;
lbl29:
                // 1 sources

                ** GOTO lbl45
            }
            case 1: {
                totalAmount = $continuation.D$1;
                amount = $continuation.D$0;
                billEmail = (String)$continuation.L$7;
                billAddr = (QuickBooksAccountingAddress)$continuation.L$6;
                bookingDate = (String)$continuation.L$5;
                description = (String)$continuation.L$4;
                paymentId = (String)$continuation.L$3;
                customerEmail = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl45:
                // 2 sources

                customerRef = (QuickBooksReference)v0;
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = customerEmail;
                $continuation.L$3 = paymentId;
                $continuation.L$4 = description;
                $continuation.L$5 = bookingDate;
                $continuation.L$6 = billAddr;
                $continuation.L$7 = billEmail;
                $continuation.L$8 = customerRef;
                $continuation.D$0 = amount;
                $continuation.D$1 = totalAmount;
                $continuation.label = 2;
                v1 = $this.getOrCreateFishingTripItem(realmId, (Continuation<? super QuickBooksItemResponse>)$continuation);
                ** if (v1 != var21_14) goto lbl61
lbl60:
                // 1 sources

                return var21_14;
lbl61:
                // 1 sources

                ** GOTO lbl78
            }
            case 2: {
                totalAmount = $continuation.D$1;
                amount = $continuation.D$0;
                customerRef = (QuickBooksReference)$continuation.L$8;
                billEmail = (String)$continuation.L$7;
                billAddr = (QuickBooksAccountingAddress)$continuation.L$6;
                bookingDate = (String)$continuation.L$5;
                description = (String)$continuation.L$4;
                paymentId = (String)$continuation.L$3;
                customerEmail = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl78:
                // 2 sources

                itemResponse = (QuickBooksItemResponse)v1;
                itemRef = new QuickBooksReference(itemResponse.getId(), itemResponse.getName());
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = customerEmail;
                $continuation.L$3 = paymentId;
                $continuation.L$4 = description;
                $continuation.L$5 = bookingDate;
                $continuation.L$6 = billAddr;
                $continuation.L$7 = billEmail;
                $continuation.L$8 = customerRef;
                $continuation.L$9 = itemRef;
                $continuation.D$0 = amount;
                $continuation.D$1 = totalAmount;
                $continuation.label = 3;
                v2 = $this.getOrCreateDepositItem(realmId, (Continuation<? super QuickBooksItemResponse>)$continuation);
                ** if (v2 != var21_14) goto lbl96
lbl95:
                // 1 sources

                return var21_14;
lbl96:
                // 1 sources

                ** GOTO lbl114
            }
            case 3: {
                totalAmount = $continuation.D$1;
                amount = $continuation.D$0;
                itemRef = (QuickBooksReference)$continuation.L$9;
                customerRef = (QuickBooksReference)$continuation.L$8;
                billEmail = (String)$continuation.L$7;
                billAddr = (QuickBooksAccountingAddress)$continuation.L$6;
                bookingDate = (String)$continuation.L$5;
                description = (String)$continuation.L$4;
                paymentId = (String)$continuation.L$3;
                customerEmail = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl114:
                // 2 sources

                depositItemResponse = (QuickBooksItemResponse)v2;
                depositItemRef = new QuickBooksReference(depositItemResponse.getId(), depositItemResponse.getName());
                v3 = billEmail;
                if (v3 == null) {
                    v3 = var3_3;
                }
                $continuation.L$0 = $this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.label = 4;
                v4 = $this.createInvoiceWithDepositLines(var1_1, customerRef, itemRef, depositItemRef, amount, totalAmount, paymentId, description, bookingDate, billAddr, v3, (Continuation<? super QuickBooksInvoiceResponse>)$continuation);
                ** if (v4 != var21_14) goto lbl133
lbl132:
                // 1 sources

                return var21_14;
lbl133:
                // 1 sources

                ** GOTO lbl140
            }
            case 4: {
                $this = (QuickBooksAccountingService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl140:
                    // 2 sources

                    return v4;
                }
                catch (Exception e) {
                    $this.logger.error("Failed to create partial payment invoice: " + e.getMessage(), (Throwable)e);
                    throw new RuntimeException("Failed to create invoice: " + e.getMessage());
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object createPartialPaymentInvoice$default(QuickBooksAccountingService quickBooksAccountingService, String string, String string2, String string3, double d, double d2, String string4, String string5, String string6, QuickBooksAccountingAddress quickBooksAccountingAddress, String string7, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPartialPaymentInvoice");
        }
        if ((n & 0x80) != 0) {
            string6 = null;
        }
        if ((n & 0x100) != 0) {
            quickBooksAccountingAddress = null;
        }
        if ((n & 0x200) != 0) {
            string7 = null;
        }
        return quickBooksAccountingService.createPartialPaymentInvoice(string, string2, string3, d, d2, string4, string5, string6, quickBooksAccountingAddress, string7, (Continuation<? super QuickBooksInvoiceResponse>)continuation);
    }

    /*
     * Exception decompiling
     */
    private Object createInvoiceWithDepositLines(String var1_1, QuickBooksReference var2_2, QuickBooksReference var3_3, QuickBooksReference var4_4, double var5_5, double var7_6, String var9_7, String var10_8, String var11_9, QuickBooksAccountingAddress var12_10, String var13_11, Continuation<? super QuickBooksInvoiceResponse> var14_12) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [13[CASE], 8[SWITCH]], but top level block is 6[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    static /* synthetic */ Object createInvoiceWithDepositLines$default(QuickBooksAccountingService quickBooksAccountingService, String string, QuickBooksReference quickBooksReference, QuickBooksReference quickBooksReference2, QuickBooksReference quickBooksReference3, double d, double d2, String string2, String string3, String string4, QuickBooksAccountingAddress quickBooksAccountingAddress, String string5, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createInvoiceWithDepositLines");
        }
        if ((n & 0x100) != 0) {
            string4 = null;
        }
        if ((n & 0x200) != 0) {
            quickBooksAccountingAddress = null;
        }
        if ((n & 0x400) != 0) {
            string5 = null;
        }
        return quickBooksAccountingService.createInvoiceWithDepositLines(string, quickBooksReference, quickBooksReference2, quickBooksReference3, d, d2, string2, string3, string4, quickBooksAccountingAddress, string5, (Continuation<? super QuickBooksInvoiceResponse>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    private Object createPaymentForInvoice(String var1_1, QuickBooksReference var2_2, String var3_3, double var4_4, String var6_5, String var7_6, Continuation<? super QuickBooksPaymentResponse> var8_7) {
        if (!(var8_7 instanceof createPaymentForInvoice.1)) ** GOTO lbl-1000
        var15_8 = var8_7;
        if ((var15_8.label & -2147483648) != 0) {
            var15_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, var8_7){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                double D$0;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksAccountingService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksAccountingService.access$createPaymentForInvoice(this.this$0, null, null, null, 0.0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = customerRef;
                $continuation.L$3 = invoiceId;
                $continuation.L$4 = paymentRefNum;
                $continuation.L$5 = txnDate;
                $continuation.D$0 = amount;
                $continuation.label = 1;
                v0 = this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var16_10) {
                    return var16_10;
                }
                ** GOTO lbl34
            }
            case 1: {
                amount = $continuation.D$0;
                txnDate = (String)$continuation.L$5;
                paymentRefNum = (String)$continuation.L$4;
                invoiceId = (String)$continuation.L$3;
                customerRef = (QuickBooksReference)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl34:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId);
                }
                accessToken = v1;
                payment = new QuickBooksPayment(var2_2, amount, "Deposit applied to invoice " + invoiceId, paymentRefNum, txnDate, CollectionsKt.listOf((Object)new QuickBooksPaymentLine(amount, CollectionsKt.listOf((Object)new QuickBooksLinkedTxn(invoiceId, "Invoice")))));
                var13_13 = new String[]{"Bearer " + accessToken};
                v2 = (WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClient.post().uri(this.getAccountingBaseUrl() + "/v3/company/" + realmId + "/payment", new Object[0])).header("Authorization", var13_13);
                var13_13 = new String[]{"application/json"};
                v3 = ((WebClient.RequestBodySpec)v2.header("Accept", var13_13)).contentType(MediaType.APPLICATION_JSON).bodyValue((Object)payment).retrieve().bodyToMono(QuickBooksPaymentWrapper.class).map((Function<Object, QuickBooksPaymentResponse>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, createPaymentForInvoice$lambda$8(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Lorg/jurassic/server/dto/QuickBooksPaymentResponse;)((Function1)createPaymentForInvoice.2.INSTANCE));
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"map(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = invoiceId;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var16_10) goto lbl56
lbl55:
                // 1 sources

                return var16_10;
lbl56:
                // 1 sources

                ** GOTO lbl64
            }
            case 2: {
                invoiceId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl64:
                    // 2 sources

                    var11_14 = v4;
                    Intrinsics.checkNotNull((Object)var11_14);
                    var11_14 = (QuickBooksPaymentResponse)var11_14;
                }
                catch (WebClientResponseException e) {
                    this.logger.error("Failed to create payment for invoice " + invoiceId + ": " + e.getResponseBodyAsString());
                    throw new RuntimeException("Payment creation failed: " + e.getMessage());
                }
                return var11_14;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private Object addDiscountOffsetEqualToTax(String var1_1, String var2_2, String var3_3, double var4_4, Continuation<? super Unit> var6_5) {
        if (!(var6_5 instanceof addDiscountOffsetEqualToTax.1)) ** GOTO lbl-1000
        var18_6 = var6_5;
        if ((var18_6.label & -2147483648) != 0) {
            var18_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, var6_5){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                double D$0;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksAccountingService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksAccountingService.access$addDiscountOffsetEqualToTax(this.this$0, null, null, null, 0.0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var19_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = invoiceId;
                $continuation.L$3 = syncToken;
                $continuation.D$0 = discountAmount;
                $continuation.label = 1;
                v0 = this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var19_8) {
                    return var19_8;
                }
                ** GOTO lbl30
            }
            case 1: {
                discountAmount = $continuation.D$0;
                syncToken = (String)$continuation.L$3;
                invoiceId = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId);
                }
                accessToken = v1;
                var10_10 = new String[]{"Bearer " + accessToken};
                v2 = this.webClient.get().uri(this.getAccountingBaseUrl() + "/v3/company/" + realmId + "/invoice/" + invoiceId, new Object[0]).header("Authorization", var10_10);
                var10_10 = new String[]{"application/json"};
                v3 = v2.header("Accept", var10_10).retrieve().bodyToMono(Map.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"bodyToMono(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = invoiceId;
                $continuation.L$3 = syncToken;
                $continuation.L$4 = accessToken;
                $continuation.D$0 = discountAmount;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var19_8) goto lbl51
lbl50:
                // 1 sources

                return var19_8;
lbl51:
                // 1 sources

                ** GOTO lbl63
            }
            case 2: {
                discountAmount = $continuation.D$0;
                accessToken = (String)$continuation.L$4;
                syncToken = (String)$continuation.L$3;
                invoiceId = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                this = (QuickBooksAccountingService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl63:
                    // 2 sources

                    var9_12 = (Map)v4;
                }
                catch (WebClientResponseException e) {
                    this.logger.error("Failed to fetch invoice " + invoiceId + " before update: " + e.getResponseBodyAsString());
                    throw new RuntimeException("Invoice fetch failed: " + e.getMessage());
                }
                existingInvoice = var9_12;
                Intrinsics.checkNotNull((Object)existingInvoice);
                var11_14 = existingInvoice.get("Invoice");
                v5 = var11_14 instanceof Map != false ? (Map)var11_14 : null;
                if (v5 == null) {
                    v5 = MapsKt.emptyMap();
                }
                if ((v6 = (var12_15 = (invoiceBody = v5).get("SyncToken")) instanceof String != false ? (String)var12_15 : null) == null) {
                    v6 = currentSync = var3_3;
                }
                if ((v7 = (var13_16 /* !! */  = invoiceBody.get("Line")) instanceof List != false ? (List)var13_16 /* !! */  : null) == null) {
                    v7 = CollectionsKt.emptyList();
                }
                currentLines = v7;
                var13_16 /* !! */  = new Pair[3];
                var13_16 /* !! */ [0] = TuplesKt.to((Object)"Amount", (Object)Boxing.boxDouble((double)discountAmount));
                var13_16 /* !! */ [1] = TuplesKt.to((Object)"DetailType", (Object)"DiscountLineDetail");
                var14_17 = new Pair[]{TuplesKt.to((Object)"PercentBased", (Object)Boxing.boxBoolean((boolean)false)), TuplesKt.to((Object)"DiscountAmt", (Object)Boxing.boxDouble((double)discountAmount))};
                var13_16 /* !! */ [2] = TuplesKt.to((Object)"DiscountLineDetail", (Object)MapsKt.mapOf((Pair[])var14_17));
                discountLine = MapsKt.mapOf(var13_16 /* !! */ );
                updatedLines = CollectionsKt.plus((Collection)currentLines, (Object)discountLine);
                var15_18 = new Pair[]{TuplesKt.to((Object)"Id", (Object)invoiceId), TuplesKt.to((Object)"SyncToken", (Object)currentSync), TuplesKt.to((Object)"sparse", (Object)Boxing.boxBoolean((boolean)true)), TuplesKt.to((Object)"Line", (Object)updatedLines)};
                updateMap = MapsKt.mapOf((Pair[])var15_18);
                var16_20 = new String[]{"Bearer " + accessToken};
                v8 = (WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClient.post().uri(this.getAccountingBaseUrl() + "/v3/company/" + realmId + "/invoice?operation=update", new Object[0])).header("Authorization", var16_20);
                var16_20 = new String[]{"application/json"};
                v9 = ((WebClient.RequestBodySpec)v8.header("Accept", var16_20)).contentType(MediaType.APPLICATION_JSON).bodyValue((Object)updateMap).retrieve().bodyToMono(Map.class);
                Intrinsics.checkNotNullExpressionValue((Object)v9, (String)"bodyToMono(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v10 = AwaitKt.awaitSingle((Publisher)((Publisher)v9), (Continuation)$continuation);
                ** if (v10 != var19_8) goto lbl104
lbl103:
                // 1 sources

                return var19_8;
lbl104:
                // 1 sources

                ** GOTO lbl115
            }
            case 3: {
                this = (QuickBooksAccountingService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v10 = $result;
                }
                catch (WebClientResponseException e) {
                    this.logger.error("Failed to update invoice with discount: " + e.getResponseBodyAsString());
                    throw new RuntimeException("Invoice discount update failed: " + e.getMessage());
                }
lbl115:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object sendInvoice(@NotNull String realmId, @NotNull String invoiceId, @NotNull Continuation<? super Map<?, ?>> $completion) {
        return QuickBooksAccountingService.sendInvoice$suspendImpl(this, realmId, invoiceId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object sendInvoice$suspendImpl(QuickBooksAccountingService var0, String var1_1, String var2_2, Continuation<? super Map<?, ?>> var3_3) {
        if (!(var3_3 instanceof sendInvoice.1)) ** GOTO lbl-1000
        var8_4 = var3_3;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, var3_3){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ QuickBooksAccountingService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksAccountingService.sendInvoice$suspendImpl(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Sending invoice with ID: " + invoiceId + " for realm: " + realmId);
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = invoiceId;
                $continuation.label = 1;
                v0 = $this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl27
            }
            case 1: {
                invoiceId = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId);
                }
                accessToken = v1;
                var6_8 = new String[]{"Bearer " + accessToken};
                v2 = (WebClient.RequestBodySpec)((WebClient.RequestBodySpec)$this.webClient.post().uri($this.getAccountingBaseUrl() + "/v3/company/" + realmId + "/invoice/" + invoiceId + "/send", new Object[0])).header("Authorization", var6_8);
                var6_8 = new String[]{"application/json"};
                v3 = ((WebClient.RequestBodySpec)v2.header("Accept", var6_8)).retrieve().bodyToMono(Map.class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"bodyToMono(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var9_6) goto lbl45
lbl44:
                // 1 sources

                return var9_6;
lbl45:
                // 1 sources

                ** GOTO lbl52
            }
            case 2: {
                $this = (QuickBooksAccountingService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl52:
                    // 2 sources

                    var5_10 = (Map)v4;
                }
                catch (WebClientResponseException e) {
                    $this.logger.error("Failed to send invoice: " + e.getResponseBodyAsString());
                    throw new RuntimeException("Invoice sending failed: " + e.getMessage());
                }
                return var5_10;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object downloadInvoicePdf(@NotNull String realmId, @NotNull String invoiceId, @NotNull Continuation<? super byte[]> $completion) {
        return QuickBooksAccountingService.downloadInvoicePdf$suspendImpl(this, realmId, invoiceId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object downloadInvoicePdf$suspendImpl(QuickBooksAccountingService var0, String var1_1, String var2_2, Continuation<? super byte[]> var3_3) {
        if (!(var3_3 instanceof downloadInvoicePdf.1)) ** GOTO lbl-1000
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
                final /* synthetic */ QuickBooksAccountingService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return QuickBooksAccountingService.downloadInvoicePdf$suspendImpl(this.this$0, null, null, (Continuation<? super byte[]>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this.logger.info("Downloading invoice PDF with ID: " + invoiceId + " for realm: " + realmId);
                $continuation.L$0 = $this;
                $continuation.L$1 = realmId;
                $continuation.L$2 = invoiceId;
                $continuation.label = 1;
                v0 = $this.quickBooksOAuthService.getValidAccessToken(realmId, (Continuation<? super String>)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl27
            }
            case 1: {
                invoiceId = (String)$continuation.L$2;
                realmId = (String)$continuation.L$1;
                $this = (QuickBooksAccountingService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    throw new RuntimeException("No valid access token found for realm: " + realmId);
                }
                accessToken = v1;
                var7_8 = new String[]{"Bearer " + accessToken};
                v2 = $this.webClient.get().uri($this.getAccountingBaseUrl() + "/v3/company/" + realmId + "/invoice/" + invoiceId + "/pdf", new Object[0]).header("Authorization", var7_8);
                var7_8 = new String[]{"application/pdf"};
                v3 = v2.header("Accept", var7_8).retrieve().bodyToMono(byte[].class);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"bodyToMono(...)");
                $continuation.L$0 = $this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = AwaitKt.awaitSingle((Publisher)((Publisher)v3), (Continuation)$continuation);
                ** if (v4 != var10_6) goto lbl45
lbl44:
                // 1 sources

                return var10_6;
lbl45:
                // 1 sources

                ** GOTO lbl52
            }
            case 2: {
                $this = (QuickBooksAccountingService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl52:
                    // 2 sources

                    var5_9 = v4;
                    Intrinsics.checkNotNull((Object)var5_9);
                    var5_9 = (byte[])var5_9;
                }
                catch (WebClientResponseException e) {
                    $this.logger.error("Failed to download invoice PDF: " + e.getResponseBodyAsString());
                    throw new RuntimeException("Invoice PDF download failed: " + e.getMessage());
                }
                return var5_9;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final URI findIncomeAccountRef$lambda$1(QuickBooksAccountingService this$0, String $realmId, String $incomeQuery, UriBuilder b) {
        Intrinsics.checkNotNullParameter((Object)this$0, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)$realmId, (String)"$realmId");
        Intrinsics.checkNotNullParameter((Object)$incomeQuery, (String)"$incomeQuery");
        Object[] objectArray = new Object[]{$incomeQuery};
        return b.scheme("https").host(this$0.getAccountingHost()).path("/v3/company/" + $realmId + "/query").queryParam("query", objectArray).build(new Object[0]);
    }

    private static final URI queryCustomerRefByDisplayName$lambda$3(QuickBooksAccountingService this$0, String $realmId, String $query, UriBuilder b) {
        Intrinsics.checkNotNullParameter((Object)this$0, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)$realmId, (String)"$realmId");
        Intrinsics.checkNotNullParameter((Object)$query, (String)"$query");
        Object[] objectArray = new Object[]{$query};
        return b.scheme("https").host(this$0.getAccountingHost()).path("/v3/company/" + $realmId + "/query").queryParam("query", objectArray).build(new Object[0]);
    }

    private static final URI getOrCreateFishingTripItem$lambda$5(QuickBooksAccountingService this$0, String $realmId, String $queryString, UriBuilder b) {
        Intrinsics.checkNotNullParameter((Object)this$0, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)$realmId, (String)"$realmId");
        Intrinsics.checkNotNullParameter((Object)$queryString, (String)"$queryString");
        Object[] objectArray = new Object[]{$queryString};
        return b.scheme("https").host(this$0.getAccountingHost()).path("/v3/company/" + $realmId + "/query").queryParam("query", objectArray).build(new Object[0]);
    }

    private static final URI getOrCreateDepositItem$lambda$6(QuickBooksAccountingService this$0, String $realmId, String $queryString, UriBuilder b) {
        Intrinsics.checkNotNullParameter((Object)this$0, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)$realmId, (String)"$realmId");
        Intrinsics.checkNotNullParameter((Object)$queryString, (String)"$queryString");
        Object[] objectArray = new Object[]{$queryString};
        return b.scheme("https").host(this$0.getAccountingHost()).path("/v3/company/" + $realmId + "/query").queryParam("query", objectArray).build(new Object[0]);
    }

    private static final QuickBooksPaymentResponse createPaymentForInvoice$lambda$8(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (QuickBooksPaymentResponse)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ Object access$verifyAccountExists(QuickBooksAccountingService $this, String realmId, String accountId, Continuation $completion) {
        return $this.verifyAccountExists(realmId, accountId, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$findIncomeAccountRef(QuickBooksAccountingService $this, String realmId, Continuation $completion) {
        return $this.findIncomeAccountRef(realmId, (Continuation<? super QuickBooksReference>)$completion);
    }

    public static final /* synthetic */ Object access$queryCustomerRefByDisplayName(QuickBooksAccountingService $this, String realmId, String displayName, Continuation $completion) {
        return $this.queryCustomerRefByDisplayName(realmId, displayName, (Continuation<? super QuickBooksReference>)$completion);
    }

    public static final /* synthetic */ Object access$findOrCreateCustomerRef(QuickBooksAccountingService $this, String realmId, String displayName, String email, Continuation $completion) {
        return $this.findOrCreateCustomerRef(realmId, displayName, email, (Continuation<? super QuickBooksReference>)$completion);
    }

    public static final /* synthetic */ Object access$createInvoiceWithDepositLines(QuickBooksAccountingService $this, String realmId, QuickBooksReference customerRef, QuickBooksReference tripItemRef, QuickBooksReference depositItemRef, double partialAmount, double totalAmount, String paymentRefNum, String description, String bookingDate, QuickBooksAccountingAddress billAddr, String billEmail, Continuation $completion) {
        return $this.createInvoiceWithDepositLines(realmId, customerRef, tripItemRef, depositItemRef, partialAmount, totalAmount, paymentRefNum, description, bookingDate, billAddr, billEmail, (Continuation<? super QuickBooksInvoiceResponse>)$completion);
    }

    public static final /* synthetic */ Object access$createPaymentForInvoice(QuickBooksAccountingService $this, String realmId, QuickBooksReference customerRef, String invoiceId, double amount, String paymentRefNum, String txnDate, Continuation $completion) {
        return $this.createPaymentForInvoice(realmId, customerRef, invoiceId, amount, paymentRefNum, txnDate, (Continuation<? super QuickBooksPaymentResponse>)$completion);
    }

    public static final /* synthetic */ Object access$addDiscountOffsetEqualToTax(QuickBooksAccountingService $this, String realmId, String invoiceId, String syncToken, double discountAmount, Continuation $completion) {
        return $this.addDiscountOffsetEqualToTax(realmId, invoiceId, syncToken, discountAmount, (Continuation<? super Unit>)$completion);
    }
}

