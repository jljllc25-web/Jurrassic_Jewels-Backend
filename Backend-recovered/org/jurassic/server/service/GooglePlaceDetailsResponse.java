/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.service;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.service.GooglePlaceReview;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00c6\u0003J8\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001d"}, d2={"Lorg/jurassic/server/service/GooglePlaceDetailsResponse;", "", "rating", "", "userRatingCount", "", "reviews", "", "Lorg/jurassic/server/service/GooglePlaceReview;", "(Ljava/lang/Double;Ljava/lang/Integer;Ljava/util/List;)V", "getRating", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getReviews", "()Ljava/util/List;", "getUserRatingCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/Integer;Ljava/util/List;)Lorg/jurassic/server/service/GooglePlaceDetailsResponse;", "equals", "", "other", "hashCode", "toString", "", "server"})
public final class GooglePlaceDetailsResponse {
    @Nullable
    private final Double rating;
    @Nullable
    private final Integer userRatingCount;
    @Nullable
    private final List<GooglePlaceReview> reviews;

    public GooglePlaceDetailsResponse(@Nullable Double rating, @Nullable Integer userRatingCount, @Nullable List<GooglePlaceReview> reviews) {
        this.rating = rating;
        this.userRatingCount = userRatingCount;
        this.reviews = reviews;
    }

    public /* synthetic */ GooglePlaceDetailsResponse(Double d, Integer n, List list, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            d = null;
        }
        if ((n2 & 2) != 0) {
            n = null;
        }
        if ((n2 & 4) != 0) {
            list = null;
        }
        this(d, n, list);
    }

    @Nullable
    public final Double getRating() {
        return this.rating;
    }

    @Nullable
    public final Integer getUserRatingCount() {
        return this.userRatingCount;
    }

    @Nullable
    public final List<GooglePlaceReview> getReviews() {
        return this.reviews;
    }

    @Nullable
    public final Double component1() {
        return this.rating;
    }

    @Nullable
    public final Integer component2() {
        return this.userRatingCount;
    }

    @Nullable
    public final List<GooglePlaceReview> component3() {
        return this.reviews;
    }

    @NotNull
    public final GooglePlaceDetailsResponse copy(@Nullable Double rating, @Nullable Integer userRatingCount, @Nullable List<GooglePlaceReview> reviews) {
        return new GooglePlaceDetailsResponse(rating, userRatingCount, reviews);
    }

    public static /* synthetic */ GooglePlaceDetailsResponse copy$default(GooglePlaceDetailsResponse googlePlaceDetailsResponse, Double d, Integer n, List list, int n2, Object object) {
        if ((n2 & 1) != 0) {
            d = googlePlaceDetailsResponse.rating;
        }
        if ((n2 & 2) != 0) {
            n = googlePlaceDetailsResponse.userRatingCount;
        }
        if ((n2 & 4) != 0) {
            list = googlePlaceDetailsResponse.reviews;
        }
        return googlePlaceDetailsResponse.copy(d, n, list);
    }

    @NotNull
    public String toString() {
        return "GooglePlaceDetailsResponse(rating=" + this.rating + ", userRatingCount=" + this.userRatingCount + ", reviews=" + this.reviews + ")";
    }

    public int hashCode() {
        int result2 = this.rating == null ? 0 : ((Object)this.rating).hashCode();
        result2 = result2 * 31 + (this.userRatingCount == null ? 0 : ((Object)this.userRatingCount).hashCode());
        result2 = result2 * 31 + (this.reviews == null ? 0 : ((Object)this.reviews).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePlaceDetailsResponse)) {
            return false;
        }
        GooglePlaceDetailsResponse googlePlaceDetailsResponse = (GooglePlaceDetailsResponse)other;
        if (!Intrinsics.areEqual((Object)this.rating, (Object)googlePlaceDetailsResponse.rating)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userRatingCount, (Object)googlePlaceDetailsResponse.userRatingCount)) {
            return false;
        }
        return Intrinsics.areEqual(this.reviews, googlePlaceDetailsResponse.reviews);
    }

    public GooglePlaceDetailsResponse() {
        this(null, null, null, 7, null);
    }
}

