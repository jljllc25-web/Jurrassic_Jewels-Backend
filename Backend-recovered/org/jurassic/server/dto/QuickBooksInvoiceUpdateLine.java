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
import org.jurassic.server.dto.QuickBooksDiscountLineDetail;

@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lorg/jurassic/server/dto/QuickBooksInvoiceUpdateLine;", "", "amount", "", "detailType", "", "discountLineDetail", "Lorg/jurassic/server/dto/QuickBooksDiscountLineDetail;", "(DLjava/lang/String;Lorg/jurassic/server/dto/QuickBooksDiscountLineDetail;)V", "getAmount", "()D", "getDetailType", "()Ljava/lang/String;", "getDiscountLineDetail", "()Lorg/jurassic/server/dto/QuickBooksDiscountLineDetail;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksInvoiceUpdateLine {
    private final double amount;
    @NotNull
    private final String detailType;
    @NotNull
    private final QuickBooksDiscountLineDetail discountLineDetail;

    public QuickBooksInvoiceUpdateLine(@JsonProperty(value="Amount") double amount, @JsonProperty(value="DetailType") @NotNull String detailType, @JsonProperty(value="DiscountLineDetail") @NotNull QuickBooksDiscountLineDetail discountLineDetail) {
        Intrinsics.checkNotNullParameter((Object)detailType, (String)"detailType");
        Intrinsics.checkNotNullParameter((Object)discountLineDetail, (String)"discountLineDetail");
        this.amount = amount;
        this.detailType = detailType;
        this.discountLineDetail = discountLineDetail;
    }

    public /* synthetic */ QuickBooksInvoiceUpdateLine(double d, String string, QuickBooksDiscountLineDetail quickBooksDiscountLineDetail, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = "DiscountLineDetail";
        }
        this(d, string, quickBooksDiscountLineDetail);
    }

    public final double getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getDetailType() {
        return this.detailType;
    }

    @NotNull
    public final QuickBooksDiscountLineDetail getDiscountLineDetail() {
        return this.discountLineDetail;
    }

    public final double component1() {
        return this.amount;
    }

    @NotNull
    public final String component2() {
        return this.detailType;
    }

    @NotNull
    public final QuickBooksDiscountLineDetail component3() {
        return this.discountLineDetail;
    }

    @NotNull
    public final QuickBooksInvoiceUpdateLine copy(@JsonProperty(value="Amount") double amount, @JsonProperty(value="DetailType") @NotNull String detailType, @JsonProperty(value="DiscountLineDetail") @NotNull QuickBooksDiscountLineDetail discountLineDetail) {
        Intrinsics.checkNotNullParameter((Object)detailType, (String)"detailType");
        Intrinsics.checkNotNullParameter((Object)discountLineDetail, (String)"discountLineDetail");
        return new QuickBooksInvoiceUpdateLine(amount, detailType, discountLineDetail);
    }

    public static /* synthetic */ QuickBooksInvoiceUpdateLine copy$default(QuickBooksInvoiceUpdateLine quickBooksInvoiceUpdateLine, double d, String string, QuickBooksDiscountLineDetail quickBooksDiscountLineDetail, int n, Object object) {
        if ((n & 1) != 0) {
            d = quickBooksInvoiceUpdateLine.amount;
        }
        if ((n & 2) != 0) {
            string = quickBooksInvoiceUpdateLine.detailType;
        }
        if ((n & 4) != 0) {
            quickBooksDiscountLineDetail = quickBooksInvoiceUpdateLine.discountLineDetail;
        }
        return quickBooksInvoiceUpdateLine.copy(d, string, quickBooksDiscountLineDetail);
    }

    @NotNull
    public String toString() {
        return "QuickBooksInvoiceUpdateLine(amount=" + this.amount + ", detailType=" + this.detailType + ", discountLineDetail=" + this.discountLineDetail + ")";
    }

    public int hashCode() {
        int result2 = Double.hashCode(this.amount);
        result2 = result2 * 31 + this.detailType.hashCode();
        result2 = result2 * 31 + this.discountLineDetail.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksInvoiceUpdateLine)) {
            return false;
        }
        QuickBooksInvoiceUpdateLine quickBooksInvoiceUpdateLine = (QuickBooksInvoiceUpdateLine)other;
        if (Double.compare(this.amount, quickBooksInvoiceUpdateLine.amount) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.detailType, (Object)quickBooksInvoiceUpdateLine.detailType)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.discountLineDetail, (Object)quickBooksInvoiceUpdateLine.discountLineDetail);
    }
}

