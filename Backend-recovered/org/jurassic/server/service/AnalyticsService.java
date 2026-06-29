/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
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
 *  org.springframework.web.reactive.function.BodyInserters
 *  org.springframework.web.reactive.function.client.WebClient
 *  org.springframework.web.reactive.function.client.WebClient$Builder
 *  org.springframework.web.reactive.function.client.WebClient$RequestBodySpec
 *  reactor.core.publisher.Mono
 */
package org.jurassic.server.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.config.AnalyticsProperties;
import org.jurassic.server.service.AnalyticsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0016J<\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\b2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014H\u0016Jj\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\b2\u001c\b\u0002\u0010\u001a\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00140\u001b2\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092D\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lorg/jurassic/server/service/AnalyticsService;", "", "webClientBuilder", "Lorg/springframework/web/reactive/function/client/WebClient$Builder;", "analyticsProperties", "Lorg/jurassic/server/config/AnalyticsProperties;", "(Lorg/springframework/web/reactive/function/client/WebClient$Builder;Lorg/jurassic/server/config/AnalyticsProperties;)V", "endpointBase", "", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "isEnabled", "", "sendEvent", "", "clientId", "userId", "name", "params", "", "sendPurchase", "transactionId", "value", "", "currency", "items", "", "additionalParams", "server"})
@SourceDebugExtension(value={"SMAP\nAnalyticsService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsService.kt\norg/jurassic/server/service/AnalyticsService\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,89:1\n494#2,7:90\n*S KotlinDebug\n*F\n+ 1 AnalyticsService.kt\norg/jurassic/server/service/AnalyticsService\n*L\n34#1:90,7\n*E\n"})
public class AnalyticsService {
    @NotNull
    private final WebClient.Builder webClientBuilder;
    @NotNull
    private final AnalyticsProperties analyticsProperties;
    private final Logger logger;
    @NotNull
    private final String endpointBase;

    public AnalyticsService(@NotNull WebClient.Builder webClientBuilder, @NotNull AnalyticsProperties analyticsProperties) {
        Intrinsics.checkNotNullParameter((Object)webClientBuilder, (String)"webClientBuilder");
        Intrinsics.checkNotNullParameter((Object)analyticsProperties, (String)"analyticsProperties");
        this.webClientBuilder = webClientBuilder;
        this.analyticsProperties = analyticsProperties;
        this.logger = LoggerFactory.getLogger(AnalyticsService.class);
        this.endpointBase = "https://www.google-analytics.com/mp/collect";
    }

    public boolean isEnabled() {
        CharSequence charSequence;
        return this.analyticsProperties.getEnabled() && !((charSequence = (CharSequence)this.analyticsProperties.getApiSecret()) == null || StringsKt.isBlank((CharSequence)charSequence)) && !((charSequence = (CharSequence)this.analyticsProperties.getMeasurementId()) == null || StringsKt.isBlank((CharSequence)charSequence));
    }

    /*
     * WARNING - void declaration
     */
    public void sendEvent(@NotNull String clientId, @Nullable String userId, @NotNull String name, @NotNull Map<String, ? extends Object> params) {
        void $this$filterValues$iv;
        Intrinsics.checkNotNullParameter((Object)clientId, (String)"clientId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(params, (String)"params");
        if (!this.isEnabled()) {
            return;
        }
        Object object = new Pair[2];
        object[0] = TuplesKt.to((Object)"client_id", (Object)clientId);
        Pair[] pairArray = new Pair[2];
        pairArray[0] = TuplesKt.to((Object)"name", (Object)name);
        Map<String, ? extends Object> map = params;
        String string = "params";
        int n = 1;
        Pair[] pairArray2 = pairArray;
        String string2 = "events";
        int n2 = 1;
        Pair[] pairArray3 = object;
        boolean $i$f$filterValues = false;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : $this$filterValues$iv.entrySet()) {
            Object it = entry$iv.getValue();
            boolean bl = false;
            if (!(it != null)) continue;
            result$iv.put(entry$iv.getKey(), entry$iv.getValue());
        }
        Map map2 = result$iv;
        pairArray2[n] = TuplesKt.to((Object)string, (Object)map2);
        pairArray3[n2] = TuplesKt.to((Object)string2, (Object)CollectionsKt.listOf((Object)MapsKt.mapOf((Pair[])pairArray)));
        Map payload = MapsKt.mutableMapOf((Pair[])object);
        object = userId;
        if (!(object == null || StringsKt.isBlank((CharSequence)object))) {
            payload.put("user_id", userId);
        }
        String url = this.endpointBase + "?measurement_id=" + this.analyticsProperties.getMeasurementId() + "&api_secret=" + this.analyticsProperties.getApiSecret();
        WebClient webClient = this.webClientBuilder.build();
        Intrinsics.checkNotNullExpressionValue((Object)webClient, (String)"build(...)");
        WebClient client = webClient;
        ((WebClient.RequestBodySpec)client.post().uri(url, new Object[0])).contentType(MediaType.APPLICATION_JSON).body(BodyInserters.fromValue((Object)payload)).retrieve().bodyToMono(String.class).onErrorResume(arg_0 -> AnalyticsService.sendEvent$lambda$1((Function1)new Function1<Throwable, Mono<? extends String>>(this){
            final /* synthetic */ AnalyticsService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final Mono<? extends String> invoke(Throwable e) {
                AnalyticsService.access$getLogger$p(this.this$0).warn("GA4 event send failed: ${e.message}");
                return Mono.empty();
            }
        }, arg_0)).subscribe(arg_0 -> AnalyticsService.sendEvent$lambda$2(sendEvent.2.INSTANCE, arg_0), arg_0 -> AnalyticsService.sendEvent$lambda$3((Function1)new Function1<Throwable, Unit>(this){
            final /* synthetic */ AnalyticsService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final void invoke(Throwable e) {
                AnalyticsService.access$getLogger$p(this.this$0).warn("GA4 event subscribe error: ${e.message}");
            }
        }, arg_0));
    }

    public static /* synthetic */ void sendEvent$default(AnalyticsService analyticsService, String string, String string2, String string3, Map map, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendEvent");
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 8) != 0) {
            map = MapsKt.emptyMap();
        }
        analyticsService.sendEvent(string, string2, string3, map);
    }

    public void sendPurchase(@NotNull String clientId, @Nullable String userId, @NotNull String transactionId, double value, @NotNull String currency, @NotNull List<? extends Map<String, ? extends Object>> items, @NotNull Map<String, ? extends Object> additionalParams) {
        Intrinsics.checkNotNullParameter((Object)clientId, (String)"clientId");
        Intrinsics.checkNotNullParameter((Object)transactionId, (String)"transactionId");
        Intrinsics.checkNotNullParameter((Object)currency, (String)"currency");
        Intrinsics.checkNotNullParameter(items, (String)"items");
        Intrinsics.checkNotNullParameter(additionalParams, (String)"additionalParams");
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"transaction_id", (Object)transactionId), TuplesKt.to((Object)"value", (Object)value), TuplesKt.to((Object)"currency", (Object)currency), TuplesKt.to((Object)"items", items)};
        Map params = MapsKt.mutableMapOf((Pair[])pairArray);
        params.putAll(additionalParams);
        this.sendEvent(clientId, userId, "purchase", params);
    }

    public static /* synthetic */ void sendPurchase$default(AnalyticsService analyticsService, String string, String string2, String string3, double d, String string4, List list, Map map, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendPurchase");
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 0x20) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x40) != 0) {
            map = MapsKt.emptyMap();
        }
        analyticsService.sendPurchase(string, string2, string3, d, string4, list, map);
    }

    private static final Mono sendEvent$lambda$1(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (Mono)$tmp0.invoke(p0);
    }

    private static final void sendEvent$lambda$2(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        $tmp0.invoke(p0);
    }

    private static final void sendEvent$lambda$3(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        $tmp0.invoke(p0);
    }

    public static final /* synthetic */ Logger access$getLogger$p(AnalyticsService $this) {
        return $this.logger;
    }
}

