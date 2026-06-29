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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lorg/jurassic/server/dto/QuickBooksTxnTaxDetail;", "", "txnTaxCodeRef", "Lorg/jurassic/server/dto/QuickBooksReference;", "(Lorg/jurassic/server/dto/QuickBooksReference;)V", "getTxnTaxCodeRef", "()Lorg/jurassic/server/dto/QuickBooksReference;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "server"})
public final class QuickBooksTxnTaxDetail {
    @Nullable
    private final QuickBooksReference txnTaxCodeRef;

    public QuickBooksTxnTaxDetail(@JsonProperty(value="TxnTaxCodeRef") @Nullable QuickBooksReference txnTaxCodeRef) {
        this.txnTaxCodeRef = txnTaxCodeRef;
    }

    public /* synthetic */ QuickBooksTxnTaxDetail(QuickBooksReference quickBooksReference, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            quickBooksReference = null;
        }
        this(quickBooksReference);
    }

    @Nullable
    public final QuickBooksReference getTxnTaxCodeRef() {
        return this.txnTaxCodeRef;
    }

    @Nullable
    public final QuickBooksReference component1() {
        return this.txnTaxCodeRef;
    }

    @NotNull
    public final QuickBooksTxnTaxDetail copy(@JsonProperty(value="TxnTaxCodeRef") @Nullable QuickBooksReference txnTaxCodeRef) {
        return new QuickBooksTxnTaxDetail(txnTaxCodeRef);
    }

    public static /* synthetic */ QuickBooksTxnTaxDetail copy$default(QuickBooksTxnTaxDetail quickBooksTxnTaxDetail, QuickBooksReference quickBooksReference, int n, Object object) {
        if ((n & 1) != 0) {
            quickBooksReference = quickBooksTxnTaxDetail.txnTaxCodeRef;
        }
        return quickBooksTxnTaxDetail.copy(quickBooksReference);
    }

    @NotNull
    public String toString() {
        return "QuickBooksTxnTaxDetail(txnTaxCodeRef=" + this.txnTaxCodeRef + ")";
    }

    public int hashCode() {
        return this.txnTaxCodeRef == null ? 0 : this.txnTaxCodeRef.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksTxnTaxDetail)) {
            return false;
        }
        QuickBooksTxnTaxDetail quickBooksTxnTaxDetail = (QuickBooksTxnTaxDetail)other;
        return Intrinsics.areEqual((Object)this.txnTaxCodeRef, (Object)quickBooksTxnTaxDetail.txnTaxCodeRef);
    }

    public QuickBooksTxnTaxDetail() {
        this(null, 1, null);
    }
}

