/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.DecimalMin
 *  jakarta.validation.constraints.NotNull
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017"}, d2={"Lorg/jurassic/server/dto/RefundRequest;", "", "paymentId", "", "amount", "", "description", "(Ljava/lang/String;DLjava/lang/String;)V", "getAmount", "()D", "getDescription", "()Ljava/lang/String;", "getPaymentId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class RefundRequest {
    @org.jetbrains.annotations.NotNull
    private final String paymentId;
    private final double amount;
    @Nullable
    private final String description;

    public RefundRequest(@NotNull(message="Payment ID is required") @org.jetbrains.annotations.NotNull String paymentId, @NotNull(message="Amount is required") @DecimalMin(value="0.01", message="Amount must be greater than 0") double amount, @Nullable String description) {
        Intrinsics.checkNotNullParameter((Object)paymentId, (String)"paymentId");
        this.paymentId = paymentId;
        this.amount = amount;
        this.description = description;
    }

    public /* synthetic */ RefundRequest(String string, double d, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string2 = null;
        }
        this(string, d, string2);
    }

    @org.jetbrains.annotations.NotNull
    public final String getPaymentId() {
        return this.paymentId;
    }

    public final double getAmount() {
        return this.amount;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @org.jetbrains.annotations.NotNull
    public final String component1() {
        return this.paymentId;
    }

    public final double component2() {
        return this.amount;
    }

    @Nullable
    public final String component3() {
        return this.description;
    }

    @org.jetbrains.annotations.NotNull
    public final RefundRequest copy(@NotNull(message="Payment ID is required") @org.jetbrains.annotations.NotNull String paymentId, @NotNull(message="Amount is required") @DecimalMin(value="0.01", message="Amount must be greater than 0") double amount, @Nullable String description) {
        Intrinsics.checkNotNullParameter((Object)paymentId, (String)"paymentId");
        return new RefundRequest(paymentId, amount, description);
    }

    public static /* synthetic */ RefundRequest copy$default(RefundRequest refundRequest, String string, double d, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = refundRequest.paymentId;
        }
        if ((n & 2) != 0) {
            d = refundRequest.amount;
        }
        if ((n & 4) != 0) {
            string2 = refundRequest.description;
        }
        return refundRequest.copy(string, d, string2);
    }

    @org.jetbrains.annotations.NotNull
    public String toString() {
        return "RefundRequest(paymentId=" + this.paymentId + ", amount=" + this.amount + ", description=" + this.description + ")";
    }

    public int hashCode() {
        int result2 = this.paymentId.hashCode();
        result2 = result2 * 31 + Double.hashCode(this.amount);
        result2 = result2 * 31 + (this.description == null ? 0 : this.description.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefundRequest)) {
            return false;
        }
        RefundRequest refundRequest = (RefundRequest)other;
        if (!Intrinsics.areEqual((Object)this.paymentId, (Object)refundRequest.paymentId)) {
            return false;
        }
        if (Double.compare(this.amount, refundRequest.amount) != 0) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.description, (Object)refundRequest.description);
    }
}

