/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.stereotype.Service
 *  org.springframework.web.reactive.function.client.WebClient
 *  org.springframework.web.reactive.function.client.WebClient$Builder
 *  org.springframework.web.reactive.function.client.WebClient$RequestHeadersSpec
 */
package org.jurassic.server.service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.config.GooglePlacesConfig;
import org.jurassic.server.service.GoogleAuthorAttribution;
import org.jurassic.server.service.GooglePlaceDetailsResponse;
import org.jurassic.server.service.GooglePlaceReview;
import org.jurassic.server.service.LocalizedText;
import org.jurassic.server.service.ReviewDto;
import org.jurassic.server.service.ReviewsResponseDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\bH\u0012J\b\u0010\u000f\u001a\u00020\bH\u0012J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0012R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0092\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lorg/jurassic/server/service/ReviewsService;", "", "placesConfig", "Lorg/jurassic/server/config/GooglePlacesConfig;", "webClientBuilder", "Lorg/springframework/web/reactive/function/client/WebClient$Builder;", "(Lorg/jurassic/server/config/GooglePlacesConfig;Lorg/springframework/web/reactive/function/client/WebClient$Builder;)V", "cached", "Lorg/jurassic/server/service/ReviewsResponseDto;", "lastFetchedAtMs", "Ljava/util/concurrent/atomic/AtomicLong;", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "emptyResponse", "fetchFromPlaces", "getReviews", "isEnabled", "", "normalize", "resp", "Lorg/jurassic/server/service/GooglePlaceDetailsResponse;", "server"})
@SourceDebugExtension(value={"SMAP\nReviewsService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewsService.kt\norg/jurassic/server/service/ReviewsService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1603#2,9:176\n1855#2:185\n1856#2:187\n1612#2:188\n1#3:186\n*S KotlinDebug\n*F\n+ 1 ReviewsService.kt\norg/jurassic/server/service/ReviewsService\n*L\n141#1:176,9\n141#1:185\n141#1:187\n141#1:188\n141#1:186\n*E\n"})
public class ReviewsService {
    @NotNull
    private final GooglePlacesConfig placesConfig;
    @NotNull
    private final WebClient.Builder webClientBuilder;
    private final Logger logger;
    @Nullable
    private volatile ReviewsResponseDto cached;
    @NotNull
    private final AtomicLong lastFetchedAtMs;

    public ReviewsService(@NotNull GooglePlacesConfig placesConfig, @NotNull WebClient.Builder webClientBuilder) {
        Intrinsics.checkNotNullParameter((Object)placesConfig, (String)"placesConfig");
        Intrinsics.checkNotNullParameter((Object)webClientBuilder, (String)"webClientBuilder");
        this.placesConfig = placesConfig;
        this.webClientBuilder = webClientBuilder;
        this.logger = LoggerFactory.getLogger(ReviewsService.class);
        this.lastFetchedAtMs = new AtomicLong(0L);
    }

    public boolean isEnabled() {
        return this.placesConfig.getEnabled() && !StringsKt.isBlank((CharSequence)this.placesConfig.getApiKey()) && !StringsKt.isBlank((CharSequence)this.placesConfig.getPlaceId());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public ReviewsResponseDto getReviews() {
        if (!this.isEnabled()) {
            this.logger.warn("Google Places not enabled or misconfigured; returning empty reviews");
            return this.emptyResponse();
        }
        long now = System.currentTimeMillis();
        long ttlMs = Duration.ofMinutes(this.placesConfig.getCacheTtlMinutes()).toMillis();
        long last = this.lastFetchedAtMs.get();
        ReviewsResponseDto snapshot = this.cached;
        if (snapshot != null && now - last < ttlMs) {
            return snapshot;
        }
        ReviewsService reviewsService = this;
        synchronized (reviewsService) {
            ReviewsResponseDto fresh;
            block6: {
                boolean bl = false;
                long recheckLast = this.lastFetchedAtMs.get();
                ReviewsResponseDto recheckSnapshot = this.cached;
                if (recheckSnapshot == null || now - recheckLast >= ttlMs) break block6;
                ReviewsResponseDto reviewsResponseDto = recheckSnapshot;
                return reviewsResponseDto;
            }
            this.cached = fresh = this.fetchFromPlaces();
            this.lastFetchedAtMs.set(System.currentTimeMillis());
            ReviewsResponseDto reviewsResponseDto = fresh;
            return reviewsResponseDto;
        }
    }

    private ReviewsResponseDto fetchFromPlaces() {
        ReviewsResponseDto reviewsResponseDto;
        try {
            WebClient webClient = this.webClientBuilder.build();
            Intrinsics.checkNotNullExpressionValue((Object)webClient, (String)"build(...)");
            WebClient client = webClient;
            Object[] objectArray = new String[]{"rating", "userRatingCount", "reviews.rating", "reviews.text", "reviews.publishTime", "reviews.relativePublishTimeDescription", "reviews.authorAttribution.displayName", "reviews.authorAttribution.uri", "reviews.authorAttribution.photoUri"};
            String fieldMask = CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOf((Object[])objectArray), (CharSequence)",", null, null, (int)0, null, null, (int)62, null);
            String url = this.placesConfig.getBaseUrl() + "/places/" + this.placesConfig.getPlaceId();
            String[] stringArray = new String[]{"application/json"};
            WebClient.RequestHeadersSpec requestHeadersSpec = client.get().uri(url, new Object[0]).header("Accept", stringArray);
            stringArray = new String[]{this.placesConfig.getApiKey()};
            WebClient.RequestHeadersSpec requestHeadersSpec2 = requestHeadersSpec.header("X-Goog-Api-Key", stringArray);
            stringArray = new String[]{fieldMask};
            GooglePlaceDetailsResponse resp = (GooglePlaceDetailsResponse)requestHeadersSpec2.header("X-Goog-FieldMask", stringArray).retrieve().bodyToMono(GooglePlaceDetailsResponse.class).block(Duration.ofSeconds(20L));
            ReviewsResponseDto normalized = this.normalize(resp);
            this.logger.info("Fetched " + normalized.getReviews().size() + " Google reviews; rating=" + normalized.getRating() + " count=" + normalized.getUserRatingCount());
            reviewsResponseDto = normalized;
        }
        catch (Exception e) {
            this.logger.error("Failed to fetch Google reviews: " + e.getMessage(), (Throwable)e);
            reviewsResponseDto = this.emptyResponse();
        }
        return reviewsResponseDto;
    }

    /*
     * WARNING - void declaration
     */
    private ReviewsResponseDto normalize(GooglePlaceDetailsResponse resp) {
        void $this$mapNotNullTo$iv$iv;
        GooglePlaceDetailsResponse googlePlaceDetailsResponse = resp;
        List list = googlePlaceDetailsResponse != null ? googlePlaceDetailsResponse.getReviews() : null;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = CollectionsKt.take((Iterable)list, (int)5);
        boolean $i$f$mapNotNull = false;
        Iterable iterable = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            ReviewDto reviewDto;
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            GooglePlaceReview r = (GooglePlaceReview)element$iv$iv;
            boolean bl2 = false;
            Double d = r.getRating();
            if (d == null) {
                reviewDto = null;
            } else {
                double rating = d;
                Object object = r.getText();
                if (object == null || (object = ((LocalizedText)object).getText()) == null) {
                    reviewDto = null;
                } else {
                    Object text = object;
                    Object object2 = r.getAuthorAttribution();
                    if (object2 == null || (object2 = ((GoogleAuthorAttribution)object2).getDisplayName()) == null) {
                        object2 = "Google user";
                    }
                    Object authorName = object2;
                    GoogleAuthorAttribution googleAuthorAttribution = r.getAuthorAttribution();
                    GoogleAuthorAttribution googleAuthorAttribution2 = r.getAuthorAttribution();
                    reviewDto = new ReviewDto((String)authorName, googleAuthorAttribution != null ? googleAuthorAttribution.getPhotoUri() : null, googleAuthorAttribution2 != null ? googleAuthorAttribution2.getUri() : null, rating, (String)text, r.getPublishTime(), r.getRelativePublishTimeDescription());
                }
            }
            if (reviewDto == null) continue;
            ReviewDto it$iv$iv = reviewDto;
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        List reviews = (List)destination$iv$iv;
        GooglePlaceDetailsResponse googlePlaceDetailsResponse2 = resp;
        GooglePlaceDetailsResponse googlePlaceDetailsResponse3 = resp;
        return new ReviewsResponseDto(googlePlaceDetailsResponse2 != null ? googlePlaceDetailsResponse2.getRating() : null, googlePlaceDetailsResponse3 != null ? googlePlaceDetailsResponse3.getUserRatingCount() : null, reviews, "https://www.google.com/maps/place/?q=place_id:" + this.placesConfig.getPlaceId(), "https://search.google.com/local/writereview?placeid=" + this.placesConfig.getPlaceId());
    }

    private ReviewsResponseDto emptyResponse() {
        return new ReviewsResponseDto(null, null, CollectionsKt.emptyList(), (String)(!StringsKt.isBlank((CharSequence)this.placesConfig.getPlaceId()) ? "https://www.google.com/maps/place/?q=place_id:" + this.placesConfig.getPlaceId() : "https://www.google.com/maps"), (String)(!StringsKt.isBlank((CharSequence)this.placesConfig.getPlaceId()) ? "https://search.google.com/local/writereview?placeid=" + this.placesConfig.getPlaceId() : "https://search.google.com/local/writereview"));
    }
}

