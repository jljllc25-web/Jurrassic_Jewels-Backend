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

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JW\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u00a8\u0006#"}, d2={"Lorg/jurassic/server/service/ReviewDto;", "", "authorName", "", "authorPhotoUrl", "authorProfileUrl", "rating", "", "text", "publishTime", "relativeTimeDescription", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthorName", "()Ljava/lang/String;", "getAuthorPhotoUrl", "getAuthorProfileUrl", "getPublishTime", "getRating", "()D", "getRelativeTimeDescription", "getText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class ReviewDto {
    @NotNull
    private final String authorName;
    @Nullable
    private final String authorPhotoUrl;
    @Nullable
    private final String authorProfileUrl;
    private final double rating;
    @NotNull
    private final String text;
    @Nullable
    private final String publishTime;
    @Nullable
    private final String relativeTimeDescription;

    public ReviewDto(@NotNull String authorName, @Nullable String authorPhotoUrl, @Nullable String authorProfileUrl, double rating, @NotNull String text, @Nullable String publishTime, @Nullable String relativeTimeDescription) {
        Intrinsics.checkNotNullParameter((Object)authorName, (String)"authorName");
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        this.authorName = authorName;
        this.authorPhotoUrl = authorPhotoUrl;
        this.authorProfileUrl = authorProfileUrl;
        this.rating = rating;
        this.text = text;
        this.publishTime = publishTime;
        this.relativeTimeDescription = relativeTimeDescription;
    }

    @NotNull
    public final String getAuthorName() {
        return this.authorName;
    }

    @Nullable
    public final String getAuthorPhotoUrl() {
        return this.authorPhotoUrl;
    }

    @Nullable
    public final String getAuthorProfileUrl() {
        return this.authorProfileUrl;
    }

    public final double getRating() {
        return this.rating;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getPublishTime() {
        return this.publishTime;
    }

    @Nullable
    public final String getRelativeTimeDescription() {
        return this.relativeTimeDescription;
    }

    @NotNull
    public final String component1() {
        return this.authorName;
    }

    @Nullable
    public final String component2() {
        return this.authorPhotoUrl;
    }

    @Nullable
    public final String component3() {
        return this.authorProfileUrl;
    }

    public final double component4() {
        return this.rating;
    }

    @NotNull
    public final String component5() {
        return this.text;
    }

    @Nullable
    public final String component6() {
        return this.publishTime;
    }

    @Nullable
    public final String component7() {
        return this.relativeTimeDescription;
    }

    @NotNull
    public final ReviewDto copy(@NotNull String authorName, @Nullable String authorPhotoUrl, @Nullable String authorProfileUrl, double rating, @NotNull String text, @Nullable String publishTime, @Nullable String relativeTimeDescription) {
        Intrinsics.checkNotNullParameter((Object)authorName, (String)"authorName");
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        return new ReviewDto(authorName, authorPhotoUrl, authorProfileUrl, rating, text, publishTime, relativeTimeDescription);
    }

    public static /* synthetic */ ReviewDto copy$default(ReviewDto reviewDto, String string, String string2, String string3, double d, String string4, String string5, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = reviewDto.authorName;
        }
        if ((n & 2) != 0) {
            string2 = reviewDto.authorPhotoUrl;
        }
        if ((n & 4) != 0) {
            string3 = reviewDto.authorProfileUrl;
        }
        if ((n & 8) != 0) {
            d = reviewDto.rating;
        }
        if ((n & 0x10) != 0) {
            string4 = reviewDto.text;
        }
        if ((n & 0x20) != 0) {
            string5 = reviewDto.publishTime;
        }
        if ((n & 0x40) != 0) {
            string6 = reviewDto.relativeTimeDescription;
        }
        return reviewDto.copy(string, string2, string3, d, string4, string5, string6);
    }

    @NotNull
    public String toString() {
        return "ReviewDto(authorName=" + this.authorName + ", authorPhotoUrl=" + this.authorPhotoUrl + ", authorProfileUrl=" + this.authorProfileUrl + ", rating=" + this.rating + ", text=" + this.text + ", publishTime=" + this.publishTime + ", relativeTimeDescription=" + this.relativeTimeDescription + ")";
    }

    public int hashCode() {
        int result2 = this.authorName.hashCode();
        result2 = result2 * 31 + (this.authorPhotoUrl == null ? 0 : this.authorPhotoUrl.hashCode());
        result2 = result2 * 31 + (this.authorProfileUrl == null ? 0 : this.authorProfileUrl.hashCode());
        result2 = result2 * 31 + Double.hashCode(this.rating);
        result2 = result2 * 31 + this.text.hashCode();
        result2 = result2 * 31 + (this.publishTime == null ? 0 : this.publishTime.hashCode());
        result2 = result2 * 31 + (this.relativeTimeDescription == null ? 0 : this.relativeTimeDescription.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewDto)) {
            return false;
        }
        ReviewDto reviewDto = (ReviewDto)other;
        if (!Intrinsics.areEqual((Object)this.authorName, (Object)reviewDto.authorName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.authorPhotoUrl, (Object)reviewDto.authorPhotoUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.authorProfileUrl, (Object)reviewDto.authorProfileUrl)) {
            return false;
        }
        if (Double.compare(this.rating, reviewDto.rating) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.text, (Object)reviewDto.text)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.publishTime, (Object)reviewDto.publishTime)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.relativeTimeDescription, (Object)reviewDto.relativeTimeDescription);
    }
}

