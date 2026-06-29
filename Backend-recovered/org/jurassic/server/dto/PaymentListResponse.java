/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.PaymentResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J7\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001b"}, d2={"Lorg/jurassic/server/dto/PaymentListResponse;", "", "payments", "", "Lorg/jurassic/server/dto/PaymentResponse;", "total", "", "limit", "offset", "(Ljava/util/List;III)V", "getLimit", "()I", "getOffset", "getPayments", "()Ljava/util/List;", "getTotal", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "server"})
public final class PaymentListResponse {
    @NotNull
    private final List<PaymentResponse> payments;
    private final int total;
    private final int limit;
    private final int offset;

    public PaymentListResponse(@NotNull List<PaymentResponse> payments, int total, int limit, int offset) {
        Intrinsics.checkNotNullParameter(payments, (String)"payments");
        this.payments = payments;
        this.total = total;
        this.limit = limit;
        this.offset = offset;
    }

    @NotNull
    public final List<PaymentResponse> getPayments() {
        return this.payments;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final int getOffset() {
        return this.offset;
    }

    @NotNull
    public final List<PaymentResponse> component1() {
        return this.payments;
    }

    public final int component2() {
        return this.total;
    }

    public final int component3() {
        return this.limit;
    }

    public final int component4() {
        return this.offset;
    }

    @NotNull
    public final PaymentListResponse copy(@NotNull List<PaymentResponse> payments, int total, int limit, int offset) {
        Intrinsics.checkNotNullParameter(payments, (String)"payments");
        return new PaymentListResponse(payments, total, limit, offset);
    }

    public static /* synthetic */ PaymentListResponse copy$default(PaymentListResponse paymentListResponse, List list, int n, int n2, int n3, int n4, Object object) {
        if ((n4 & 1) != 0) {
            list = paymentListResponse.payments;
        }
        if ((n4 & 2) != 0) {
            n = paymentListResponse.total;
        }
        if ((n4 & 4) != 0) {
            n2 = paymentListResponse.limit;
        }
        if ((n4 & 8) != 0) {
            n3 = paymentListResponse.offset;
        }
        return paymentListResponse.copy(list, n, n2, n3);
    }

    @NotNull
    public String toString() {
        return "PaymentListResponse(payments=" + this.payments + ", total=" + this.total + ", limit=" + this.limit + ", offset=" + this.offset + ")";
    }

    public int hashCode() {
        int result2 = ((Object)this.payments).hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.total);
        result2 = result2 * 31 + Integer.hashCode(this.limit);
        result2 = result2 * 31 + Integer.hashCode(this.offset);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentListResponse)) {
            return false;
        }
        PaymentListResponse paymentListResponse = (PaymentListResponse)other;
        if (!Intrinsics.areEqual(this.payments, paymentListResponse.payments)) {
            return false;
        }
        if (this.total != paymentListResponse.total) {
            return false;
        }
        if (this.limit != paymentListResponse.limit) {
            return false;
        }
        return this.offset == paymentListResponse.offset;
    }
}

