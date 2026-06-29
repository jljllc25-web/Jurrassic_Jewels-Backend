/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.QuickBooksLinkedTxn;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lorg/jurassic/server/dto/QuickBooksPaymentLine;", "", "amount", "", "linkedTxn", "", "Lorg/jurassic/server/dto/QuickBooksLinkedTxn;", "(DLjava/util/List;)V", "getAmount", "()D", "getLinkedTxn", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "server"})
public final class QuickBooksPaymentLine {
    private final double amount;
    @NotNull
    private final List<QuickBooksLinkedTxn> linkedTxn;

    public QuickBooksPaymentLine(@JsonProperty(value="Amount") double amount, @JsonProperty(value="LinkedTxn") @NotNull List<QuickBooksLinkedTxn> linkedTxn) {
        Intrinsics.checkNotNullParameter(linkedTxn, (String)"linkedTxn");
        this.amount = amount;
        this.linkedTxn = linkedTxn;
    }

    public final double getAmount() {
        return this.amount;
    }

    @NotNull
    public final List<QuickBooksLinkedTxn> getLinkedTxn() {
        return this.linkedTxn;
    }

    public final double component1() {
        return this.amount;
    }

    @NotNull
    public final List<QuickBooksLinkedTxn> component2() {
        return this.linkedTxn;
    }

    @NotNull
    public final QuickBooksPaymentLine copy(@JsonProperty(value="Amount") double amount, @JsonProperty(value="LinkedTxn") @NotNull List<QuickBooksLinkedTxn> linkedTxn) {
        Intrinsics.checkNotNullParameter(linkedTxn, (String)"linkedTxn");
        return new QuickBooksPaymentLine(amount, linkedTxn);
    }

    public static /* synthetic */ QuickBooksPaymentLine copy$default(QuickBooksPaymentLine quickBooksPaymentLine, double d, List list, int n, Object object) {
        if ((n & 1) != 0) {
            d = quickBooksPaymentLine.amount;
        }
        if ((n & 2) != 0) {
            list = quickBooksPaymentLine.linkedTxn;
        }
        return quickBooksPaymentLine.copy(d, list);
    }

    @NotNull
    public String toString() {
        return "QuickBooksPaymentLine(amount=" + this.amount + ", linkedTxn=" + this.linkedTxn + ")";
    }

    public int hashCode() {
        int result2 = Double.hashCode(this.amount);
        result2 = result2 * 31 + ((Object)this.linkedTxn).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksPaymentLine)) {
            return false;
        }
        QuickBooksPaymentLine quickBooksPaymentLine = (QuickBooksPaymentLine)other;
        if (Double.compare(this.amount, quickBooksPaymentLine.amount) != 0) {
            return false;
        }
        return Intrinsics.areEqual(this.linkedTxn, quickBooksPaymentLine.linkedTxn);
    }
}

