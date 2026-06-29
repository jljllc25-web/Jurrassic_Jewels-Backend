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

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.service.GoogleAuthorAttribution;
import org.jurassic.server.service.LocalizedText;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u00c6\u0003JJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006#"}, d2={"Lorg/jurassic/server/service/GooglePlaceReview;", "", "rating", "", "text", "Lorg/jurassic/server/service/LocalizedText;", "relativePublishTimeDescription", "", "publishTime", "authorAttribution", "Lorg/jurassic/server/service/GoogleAuthorAttribution;", "(Ljava/lang/Double;Lorg/jurassic/server/service/LocalizedText;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/service/GoogleAuthorAttribution;)V", "getAuthorAttribution", "()Lorg/jurassic/server/service/GoogleAuthorAttribution;", "getPublishTime", "()Ljava/lang/String;", "getRating", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getRelativePublishTimeDescription", "getText", "()Lorg/jurassic/server/service/LocalizedText;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Lorg/jurassic/server/service/LocalizedText;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/service/GoogleAuthorAttribution;)Lorg/jurassic/server/service/GooglePlaceReview;", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class GooglePlaceReview {
    @Nullable
    private final Double rating;
    @Nullable
    private final LocalizedText text;
    @Nullable
    private final String relativePublishTimeDescription;
    @Nullable
    private final String publishTime;
    @Nullable
    private final GoogleAuthorAttribution authorAttribution;

    public GooglePlaceReview(@Nullable Double rating, @Nullable LocalizedText text, @Nullable String relativePublishTimeDescription, @Nullable String publishTime, @Nullable GoogleAuthorAttribution authorAttribution) {
        this.rating = rating;
        this.text = text;
        this.relativePublishTimeDescription = relativePublishTimeDescription;
        this.publishTime = publishTime;
        this.authorAttribution = authorAttribution;
    }

    public /* synthetic */ GooglePlaceReview(Double d, LocalizedText localizedText, String string, String string2, GoogleAuthorAttribution googleAuthorAttribution, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d = null;
        }
        if ((n & 2) != 0) {
            localizedText = null;
        }
        if ((n & 4) != 0) {
            string = null;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        if ((n & 0x10) != 0) {
            googleAuthorAttribution = null;
        }
        this(d, localizedText, string, string2, googleAuthorAttribution);
    }

    @Nullable
    public final Double getRating() {
        return this.rating;
    }

    @Nullable
    public final LocalizedText getText() {
        return this.text;
    }

    @Nullable
    public final String getRelativePublishTimeDescription() {
        return this.relativePublishTimeDescription;
    }

    @Nullable
    public final String getPublishTime() {
        return this.publishTime;
    }

    @Nullable
    public final GoogleAuthorAttribution getAuthorAttribution() {
        return this.authorAttribution;
    }

    @Nullable
    public final Double component1() {
        return this.rating;
    }

    @Nullable
    public final LocalizedText component2() {
        return this.text;
    }

    @Nullable
    public final String component3() {
        return this.relativePublishTimeDescription;
    }

    @Nullable
    public final String component4() {
        return this.publishTime;
    }

    @Nullable
    public final GoogleAuthorAttribution component5() {
        return this.authorAttribution;
    }

    @NotNull
    public final GooglePlaceReview copy(@Nullable Double rating, @Nullable LocalizedText text, @Nullable String relativePublishTimeDescription, @Nullable String publishTime, @Nullable GoogleAuthorAttribution authorAttribution) {
        return new GooglePlaceReview(rating, text, relativePublishTimeDescription, publishTime, authorAttribution);
    }

    public static /* synthetic */ GooglePlaceReview copy$default(GooglePlaceReview googlePlaceReview, Double d, LocalizedText localizedText, String string, String string2, GoogleAuthorAttribution googleAuthorAttribution, int n, Object object) {
        if ((n & 1) != 0) {
            d = googlePlaceReview.rating;
        }
        if ((n & 2) != 0) {
            localizedText = googlePlaceReview.text;
        }
        if ((n & 4) != 0) {
            string = googlePlaceReview.relativePublishTimeDescription;
        }
        if ((n & 8) != 0) {
            string2 = googlePlaceReview.publishTime;
        }
        if ((n & 0x10) != 0) {
            googleAuthorAttribution = googlePlaceReview.authorAttribution;
        }
        return googlePlaceReview.copy(d, localizedText, string, string2, googleAuthorAttribution);
    }

    @NotNull
    public String toString() {
        return "GooglePlaceReview(rating=" + this.rating + ", text=" + this.text + ", relativePublishTimeDescription=" + this.relativePublishTimeDescription + ", publishTime=" + this.publishTime + ", authorAttribution=" + this.authorAttribution + ")";
    }

    public int hashCode() {
        int result2 = this.rating == null ? 0 : ((Object)this.rating).hashCode();
        result2 = result2 * 31 + (this.text == null ? 0 : this.text.hashCode());
        result2 = result2 * 31 + (this.relativePublishTimeDescription == null ? 0 : this.relativePublishTimeDescription.hashCode());
        result2 = result2 * 31 + (this.publishTime == null ? 0 : this.publishTime.hashCode());
        result2 = result2 * 31 + (this.authorAttribution == null ? 0 : this.authorAttribution.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePlaceReview)) {
            return false;
        }
        GooglePlaceReview googlePlaceReview = (GooglePlaceReview)other;
        if (!Intrinsics.areEqual((Object)this.rating, (Object)googlePlaceReview.rating)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.text, (Object)googlePlaceReview.text)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.relativePublishTimeDescription, (Object)googlePlaceReview.relativePublishTimeDescription)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.publishTime, (Object)googlePlaceReview.publishTime)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.authorAttribution, (Object)googlePlaceReview.authorAttribution);
    }

    public GooglePlaceReview() {
        this(null, null, null, null, null, 31, null);
    }
}

