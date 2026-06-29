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
import org.jurassic.server.dto.QuickBooksReference;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001c"}, d2={"Lorg/jurassic/server/dto/QuickBooksSalesItemLineDetail;", "", "itemRef", "Lorg/jurassic/server/dto/QuickBooksReference;", "unitPrice", "", "qty", "", "taxCodeRef", "(Lorg/jurassic/server/dto/QuickBooksReference;DILorg/jurassic/server/dto/QuickBooksReference;)V", "getItemRef", "()Lorg/jurassic/server/dto/QuickBooksReference;", "getQty", "()I", "getTaxCodeRef", "getUnitPrice", "()D", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "server"})
public final class QuickBooksSalesItemLineDetail {
    @NotNull
    private final QuickBooksReference itemRef;
    private final double unitPrice;
    private final int qty;
    @Nullable
    private final QuickBooksReference taxCodeRef;

    public QuickBooksSalesItemLineDetail(@JsonProperty(value="ItemRef") @NotNull QuickBooksReference itemRef, @JsonProperty(value="UnitPrice") double unitPrice, @JsonProperty(value="Qty") int qty, @JsonProperty(value="TaxCodeRef") @Nullable QuickBooksReference taxCodeRef) {
        Intrinsics.checkNotNullParameter((Object)itemRef, (String)"itemRef");
        this.itemRef = itemRef;
        this.unitPrice = unitPrice;
        this.qty = qty;
        this.taxCodeRef = taxCodeRef;
    }

    public /* synthetic */ QuickBooksSalesItemLineDetail(QuickBooksReference quickBooksReference, double d, int n, QuickBooksReference quickBooksReference2, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            n = 1;
        }
        if ((n2 & 8) != 0) {
            quickBooksReference2 = null;
        }
        this(quickBooksReference, d, n, quickBooksReference2);
    }

    @NotNull
    public final QuickBooksReference getItemRef() {
        return this.itemRef;
    }

    public final double getUnitPrice() {
        return this.unitPrice;
    }

    public final int getQty() {
        return this.qty;
    }

    @Nullable
    public final QuickBooksReference getTaxCodeRef() {
        return this.taxCodeRef;
    }

    @NotNull
    public final QuickBooksReference component1() {
        return this.itemRef;
    }

    public final double component2() {
        return this.unitPrice;
    }

    public final int component3() {
        return this.qty;
    }

    @Nullable
    public final QuickBooksReference component4() {
        return this.taxCodeRef;
    }

    @NotNull
    public final QuickBooksSalesItemLineDetail copy(@JsonProperty(value="ItemRef") @NotNull QuickBooksReference itemRef, @JsonProperty(value="UnitPrice") double unitPrice, @JsonProperty(value="Qty") int qty, @JsonProperty(value="TaxCodeRef") @Nullable QuickBooksReference taxCodeRef) {
        Intrinsics.checkNotNullParameter((Object)itemRef, (String)"itemRef");
        return new QuickBooksSalesItemLineDetail(itemRef, unitPrice, qty, taxCodeRef);
    }

    public static /* synthetic */ QuickBooksSalesItemLineDetail copy$default(QuickBooksSalesItemLineDetail quickBooksSalesItemLineDetail, QuickBooksReference quickBooksReference, double d, int n, QuickBooksReference quickBooksReference2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            quickBooksReference = quickBooksSalesItemLineDetail.itemRef;
        }
        if ((n2 & 2) != 0) {
            d = quickBooksSalesItemLineDetail.unitPrice;
        }
        if ((n2 & 4) != 0) {
            n = quickBooksSalesItemLineDetail.qty;
        }
        if ((n2 & 8) != 0) {
            quickBooksReference2 = quickBooksSalesItemLineDetail.taxCodeRef;
        }
        return quickBooksSalesItemLineDetail.copy(quickBooksReference, d, n, quickBooksReference2);
    }

    @NotNull
    public String toString() {
        return "QuickBooksSalesItemLineDetail(itemRef=" + this.itemRef + ", unitPrice=" + this.unitPrice + ", qty=" + this.qty + ", taxCodeRef=" + this.taxCodeRef + ")";
    }

    public int hashCode() {
        int result2 = this.itemRef.hashCode();
        result2 = result2 * 31 + Double.hashCode(this.unitPrice);
        result2 = result2 * 31 + Integer.hashCode(this.qty);
        result2 = result2 * 31 + (this.taxCodeRef == null ? 0 : this.taxCodeRef.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksSalesItemLineDetail)) {
            return false;
        }
        QuickBooksSalesItemLineDetail quickBooksSalesItemLineDetail = (QuickBooksSalesItemLineDetail)other;
        if (!Intrinsics.areEqual((Object)this.itemRef, (Object)quickBooksSalesItemLineDetail.itemRef)) {
            return false;
        }
        if (Double.compare(this.unitPrice, quickBooksSalesItemLineDetail.unitPrice) != 0) {
            return false;
        }
        if (this.qty != quickBooksSalesItemLineDetail.qty) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.taxCodeRef, (Object)quickBooksSalesItemLineDetail.taxCodeRef);
    }
}

