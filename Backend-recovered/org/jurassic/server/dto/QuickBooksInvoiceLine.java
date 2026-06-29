/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.QuickBooksSalesItemLineDetail;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001c"}, d2={"Lorg/jurassic/server/dto/QuickBooksInvoiceLine;", "", "amount", "", "detailType", "", "salesItemLineDetail", "Lorg/jurassic/server/dto/QuickBooksSalesItemLineDetail;", "description", "(DLjava/lang/String;Lorg/jurassic/server/dto/QuickBooksSalesItemLineDetail;Ljava/lang/String;)V", "getAmount", "()D", "getDescription", "()Ljava/lang/String;", "getDetailType", "getSalesItemLineDetail", "()Lorg/jurassic/server/dto/QuickBooksSalesItemLineDetail;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksInvoiceLine {
    private final double amount;
    @NotNull
    private final String detailType;
    @NotNull
    private final QuickBooksSalesItemLineDetail salesItemLineDetail;
    @Nullable
    private final String description;

    public QuickBooksInvoiceLine(@JsonProperty(value="Amount") double amount, @JsonProperty(value="DetailType") @NotNull String detailType, @JsonProperty(value="SalesItemLineDetail") @NotNull QuickBooksSalesItemLineDetail salesItemLineDetail, @JsonProperty(value="Description") @Nullable String description) {
        Intrinsics.checkNotNullParameter((Object)detailType, (String)"detailType");
        Intrinsics.checkNotNullParameter((Object)salesItemLineDetail, (String)"salesItemLineDetail");
        this.amount = amount;
        this.detailType = detailType;
        this.salesItemLineDetail = salesItemLineDetail;
        this.description = description;
    }

    public /* synthetic */ QuickBooksInvoiceLine(double d, String string, QuickBooksSalesItemLineDetail quickBooksSalesItemLineDetail, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = "SalesItemLineDetail";
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        this(d, string, quickBooksSalesItemLineDetail, string2);
    }

    public final double getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getDetailType() {
        return this.detailType;
    }

    @NotNull
    public final QuickBooksSalesItemLineDetail getSalesItemLineDetail() {
        return this.salesItemLineDetail;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    public final double component1() {
        return this.amount;
    }

    @NotNull
    public final String component2() {
        return this.detailType;
    }

    @NotNull
    public final QuickBooksSalesItemLineDetail component3() {
        return this.salesItemLineDetail;
    }

    @Nullable
    public final String component4() {
        return this.description;
    }

    @NotNull
    public final QuickBooksInvoiceLine copy(@JsonProperty(value="Amount") double amount, @JsonProperty(value="DetailType") @NotNull String detailType, @JsonProperty(value="SalesItemLineDetail") @NotNull QuickBooksSalesItemLineDetail salesItemLineDetail, @JsonProperty(value="Description") @Nullable String description) {
        Intrinsics.checkNotNullParameter((Object)detailType, (String)"detailType");
        Intrinsics.checkNotNullParameter((Object)salesItemLineDetail, (String)"salesItemLineDetail");
        return new QuickBooksInvoiceLine(amount, detailType, salesItemLineDetail, description);
    }

    public static /* synthetic */ QuickBooksInvoiceLine copy$default(QuickBooksInvoiceLine quickBooksInvoiceLine, double d, String string, QuickBooksSalesItemLineDetail quickBooksSalesItemLineDetail, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            d = quickBooksInvoiceLine.amount;
        }
        if ((n & 2) != 0) {
            string = quickBooksInvoiceLine.detailType;
        }
        if ((n & 4) != 0) {
            quickBooksSalesItemLineDetail = quickBooksInvoiceLine.salesItemLineDetail;
        }
        if ((n & 8) != 0) {
            string2 = quickBooksInvoiceLine.description;
        }
        return quickBooksInvoiceLine.copy(d, string, quickBooksSalesItemLineDetail, string2);
    }

    @NotNull
    public String toString() {
        return "QuickBooksInvoiceLine(amount=" + this.amount + ", detailType=" + this.detailType + ", salesItemLineDetail=" + this.salesItemLineDetail + ", description=" + this.description + ")";
    }

    public int hashCode() {
        int result2 = Double.hashCode(this.amount);
        result2 = result2 * 31 + this.detailType.hashCode();
        result2 = result2 * 31 + this.salesItemLineDetail.hashCode();
        result2 = result2 * 31 + (this.description == null ? 0 : this.description.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksInvoiceLine)) {
            return false;
        }
        QuickBooksInvoiceLine quickBooksInvoiceLine = (QuickBooksInvoiceLine)other;
        if (Double.compare(this.amount, quickBooksInvoiceLine.amount) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.detailType, (Object)quickBooksInvoiceLine.detailType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.salesItemLineDetail, (Object)quickBooksInvoiceLine.salesItemLineDetail)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.description, (Object)quickBooksInvoiceLine.description);
    }
}

