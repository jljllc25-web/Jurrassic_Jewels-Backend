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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lorg/jurassic/server/dto/QuickBooksLinkedTxn;", "", "txnId", "", "txnType", "(Ljava/lang/String;Ljava/lang/String;)V", "getTxnId", "()Ljava/lang/String;", "getTxnType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksLinkedTxn {
    @NotNull
    private final String txnId;
    @NotNull
    private final String txnType;

    public QuickBooksLinkedTxn(@JsonProperty(value="TxnId") @NotNull String txnId, @JsonProperty(value="TxnType") @NotNull String txnType) {
        Intrinsics.checkNotNullParameter((Object)txnId, (String)"txnId");
        Intrinsics.checkNotNullParameter((Object)txnType, (String)"txnType");
        this.txnId = txnId;
        this.txnType = txnType;
    }

    public /* synthetic */ QuickBooksLinkedTxn(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = "Invoice";
        }
        this(string, string2);
    }

    @NotNull
    public final String getTxnId() {
        return this.txnId;
    }

    @NotNull
    public final String getTxnType() {
        return this.txnType;
    }

    @NotNull
    public final String component1() {
        return this.txnId;
    }

    @NotNull
    public final String component2() {
        return this.txnType;
    }

    @NotNull
    public final QuickBooksLinkedTxn copy(@JsonProperty(value="TxnId") @NotNull String txnId, @JsonProperty(value="TxnType") @NotNull String txnType) {
        Intrinsics.checkNotNullParameter((Object)txnId, (String)"txnId");
        Intrinsics.checkNotNullParameter((Object)txnType, (String)"txnType");
        return new QuickBooksLinkedTxn(txnId, txnType);
    }

    public static /* synthetic */ QuickBooksLinkedTxn copy$default(QuickBooksLinkedTxn quickBooksLinkedTxn, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksLinkedTxn.txnId;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksLinkedTxn.txnType;
        }
        return quickBooksLinkedTxn.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "QuickBooksLinkedTxn(txnId=" + this.txnId + ", txnType=" + this.txnType + ")";
    }

    public int hashCode() {
        int result2 = this.txnId.hashCode();
        result2 = result2 * 31 + this.txnType.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksLinkedTxn)) {
            return false;
        }
        QuickBooksLinkedTxn quickBooksLinkedTxn = (QuickBooksLinkedTxn)other;
        if (!Intrinsics.areEqual((Object)this.txnId, (Object)quickBooksLinkedTxn.txnId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.txnType, (Object)quickBooksLinkedTxn.txnType);
    }
}

