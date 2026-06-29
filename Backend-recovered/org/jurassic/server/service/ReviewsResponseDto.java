/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.service;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.service.ReviewDto;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001c\u001a\u00020\nH\u00c6\u0003JJ\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00d6\u0001J\t\u0010#\u001a\u00020\nH\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016\u00a8\u0006$"}, d2={"Lorg/jurassic/server/service/ReviewsResponseDto;", "", "rating", "", "userRatingCount", "", "reviews", "", "Lorg/jurassic/server/service/ReviewDto;", "viewOnGoogleUrl", "", "writeReviewUrl", "(Ljava/lang/Double;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getRating", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getReviews", "()Ljava/util/List;", "getUserRatingCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getViewOnGoogleUrl", "()Ljava/lang/String;", "getWriteReviewUrl", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lorg/jurassic/server/service/ReviewsResponseDto;", "equals", "", "other", "hashCode", "toString", "server"})
public final class ReviewsResponseDto {
    @Nullable
    private final Double rating;
    @Nullable
    private final Integer userRatingCount;
    @NotNull
    private final List<ReviewDto> reviews;
    @NotNull
    private final String viewOnGoogleUrl;
    @NotNull
    private final String writeReviewUrl;

    public ReviewsResponseDto(@Nullable Double rating, @Nullable Integer userRatingCount, @NotNull List<ReviewDto> reviews, @NotNull String viewOnGoogleUrl, @NotNull String writeReviewUrl) {
        Intrinsics.checkNotNullParameter(reviews, (String)"reviews");
        Intrinsics.checkNotNullParameter((Object)viewOnGoogleUrl, (String)"viewOnGoogleUrl");
        Intrinsics.checkNotNullParameter((Object)writeReviewUrl, (String)"writeReviewUrl");
        this.rating = rating;
        this.userRatingCount = userRatingCount;
        this.reviews = reviews;
        this.viewOnGoogleUrl = viewOnGoogleUrl;
        this.writeReviewUrl = writeReviewUrl;
    }

    @Nullable
    public final Double getRating() {
        return this.rating;
    }

    @Nullable
    public final Integer getUserRatingCount() {
        return this.userRatingCount;
    }

    @NotNull
    public final List<ReviewDto> getReviews() {
        return this.reviews;
    }

    @NotNull
    public final String getViewOnGoogleUrl() {
        return this.viewOnGoogleUrl;
    }

    @NotNull
    public final String getWriteReviewUrl() {
        return this.writeReviewUrl;
    }

    @Nullable
    public final Double component1() {
        return this.rating;
    }

    @Nullable
    public final Integer component2() {
        return this.userRatingCount;
    }

    @NotNull
    public final List<ReviewDto> component3() {
        return this.reviews;
    }

    @NotNull
    public final String component4() {
        return this.viewOnGoogleUrl;
    }

    @NotNull
    public final String component5() {
        return this.writeReviewUrl;
    }

    @NotNull
    public final ReviewsResponseDto copy(@Nullable Double rating, @Nullable Integer userRatingCount, @NotNull List<ReviewDto> reviews, @NotNull String viewOnGoogleUrl, @NotNull String writeReviewUrl) {
        Intrinsics.checkNotNullParameter(reviews, (String)"reviews");
        Intrinsics.checkNotNullParameter((Object)viewOnGoogleUrl, (String)"viewOnGoogleUrl");
        Intrinsics.checkNotNullParameter((Object)writeReviewUrl, (String)"writeReviewUrl");
        return new ReviewsResponseDto(rating, userRatingCount, reviews, viewOnGoogleUrl, writeReviewUrl);
    }

    public static /* synthetic */ ReviewsResponseDto copy$default(ReviewsResponseDto reviewsResponseDto, Double d, Integer n, List list, String string, String string2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            d = reviewsResponseDto.rating;
        }
        if ((n2 & 2) != 0) {
            n = reviewsResponseDto.userRatingCount;
        }
        if ((n2 & 4) != 0) {
            list = reviewsResponseDto.reviews;
        }
        if ((n2 & 8) != 0) {
            string = reviewsResponseDto.viewOnGoogleUrl;
        }
        if ((n2 & 0x10) != 0) {
            string2 = reviewsResponseDto.writeReviewUrl;
        }
        return reviewsResponseDto.copy(d, n, list, string, string2);
    }

    @NotNull
    public String toString() {
        return "ReviewsResponseDto(rating=" + this.rating + ", userRatingCount=" + this.userRatingCount + ", reviews=" + this.reviews + ", viewOnGoogleUrl=" + this.viewOnGoogleUrl + ", writeReviewUrl=" + this.writeReviewUrl + ")";
    }

    public int hashCode() {
        int result2 = this.rating == null ? 0 : ((Object)this.rating).hashCode();
        result2 = result2 * 31 + (this.userRatingCount == null ? 0 : ((Object)this.userRatingCount).hashCode());
        result2 = result2 * 31 + ((Object)this.reviews).hashCode();
        result2 = result2 * 31 + this.viewOnGoogleUrl.hashCode();
        result2 = result2 * 31 + this.writeReviewUrl.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewsResponseDto)) {
            return false;
        }
        ReviewsResponseDto reviewsResponseDto = (ReviewsResponseDto)other;
        if (!Intrinsics.areEqual((Object)this.rating, (Object)reviewsResponseDto.rating)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userRatingCount, (Object)reviewsResponseDto.userRatingCount)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.reviews, reviewsResponseDto.reviews)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.viewOnGoogleUrl, (Object)reviewsResponseDto.viewOnGoogleUrl)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.writeReviewUrl, (Object)reviewsResponseDto.writeReviewUrl);
    }
}

