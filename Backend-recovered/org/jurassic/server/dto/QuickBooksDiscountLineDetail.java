/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.QuickBooksReference;

@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lorg/jurassic/server/dto/QuickBooksDiscountLineDetail;", "", "percentBased", "", "discountAmt", "", "discountAccountRef", "Lorg/jurassic/server/dto/QuickBooksReference;", "(ZDLorg/jurassic/server/dto/QuickBooksReference;)V", "getDiscountAccountRef", "()Lorg/jurassic/server/dto/QuickBooksReference;", "getDiscountAmt", "()D", "getPercentBased", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "server"})
public final class QuickBooksDiscountLineDetail {
    private final boolean percentBased;
    private final double discountAmt;
    @Nullable
    private final QuickBooksReference discountAccountRef;

    public QuickBooksDiscountLineDetail(@JsonProperty(value="PercentBased") boolean percentBased, @JsonProperty(value="DiscountAmt") double discountAmt, @JsonProperty(value="DiscountAccountRef") @Nullable QuickBooksReference discountAccountRef) {
        this.percentBased = percentBased;
        this.discountAmt = discountAmt;
        this.discountAccountRef = discountAccountRef;
    }

    public /* synthetic */ QuickBooksDiscountLineDetail(boolean bl, double d, QuickBooksReference quickBooksReference, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            quickBooksReference = null;
        }
        this(bl, d, quickBooksReference);
    }

    public final boolean getPercentBased() {
        return this.percentBased;
    }

    public final double getDiscountAmt() {
        return this.discountAmt;
    }

    @Nullable
    public final QuickBooksReference getDiscountAccountRef() {
        return this.discountAccountRef;
    }

    public final boolean component1() {
        return this.percentBased;
    }

    public final double component2() {
        return this.discountAmt;
    }

    @Nullable
    public final QuickBooksReference component3() {
        return this.discountAccountRef;
    }

    @NotNull
    public final QuickBooksDiscountLineDetail copy(@JsonProperty(value="PercentBased") boolean percentBased, @JsonProperty(value="DiscountAmt") double discountAmt, @JsonProperty(value="DiscountAccountRef") @Nullable QuickBooksReference discountAccountRef) {
        return new QuickBooksDiscountLineDetail(percentBased, discountAmt, discountAccountRef);
    }

    public static /* synthetic */ QuickBooksDiscountLineDetail copy$default(QuickBooksDiscountLineDetail quickBooksDiscountLineDetail, boolean bl, double d, QuickBooksReference quickBooksReference, int n, Object object) {
        if ((n & 1) != 0) {
            bl = quickBooksDiscountLineDetail.percentBased;
        }
        if ((n & 2) != 0) {
            d = quickBooksDiscountLineDetail.discountAmt;
        }
        if ((n & 4) != 0) {
            quickBooksReference = quickBooksDiscountLineDetail.discountAccountRef;
        }
        return quickBooksDiscountLineDetail.copy(bl, d, quickBooksReference);
    }

    @NotNull
    public String toString() {
        return "QuickBooksDiscountLineDetail(percentBased=" + this.percentBased + ", discountAmt=" + this.discountAmt + ", discountAccountRef=" + this.discountAccountRef + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.percentBased);
        result2 = result2 * 31 + Double.hashCode(this.discountAmt);
        result2 = result2 * 31 + (this.discountAccountRef == null ? 0 : this.discountAccountRef.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksDiscountLineDetail)) {
            return false;
        }
        QuickBooksDiscountLineDetail quickBooksDiscountLineDetail = (QuickBooksDiscountLineDetail)other;
        if (this.percentBased != quickBooksDiscountLineDetail.percentBased) {
            return false;
        }
        if (Double.compare(this.discountAmt, quickBooksDiscountLineDetail.discountAmt) != 0) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.discountAccountRef, (Object)quickBooksDiscountLineDetail.discountAccountRef);
    }
}

