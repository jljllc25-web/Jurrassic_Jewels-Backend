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
package org.jurassic.server.dto;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f\u00a8\u0006#"}, d2={"Lorg/jurassic/server/dto/PaymentResponse;", "", "id", "", "amount", "", "currency", "status", "description", "createdAt", "intuitTid", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()D", "getCreatedAt", "()Ljava/lang/String;", "getCurrency", "getDescription", "getId", "getIntuitTid", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class PaymentResponse {
    @NotNull
    private final String id;
    private final double amount;
    @NotNull
    private final String currency;
    @NotNull
    private final String status;
    @Nullable
    private final String description;
    @NotNull
    private final String createdAt;
    @Nullable
    private final String intuitTid;

    public PaymentResponse(@NotNull String id, double amount, @NotNull String currency, @NotNull String status, @Nullable String description, @NotNull String createdAt, @Nullable String intuitTid) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)currency, (String)"currency");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        this.id = id;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
        this.description = description;
        this.createdAt = createdAt;
        this.intuitTid = intuitTid;
    }

    public /* synthetic */ PaymentResponse(String string, double d, String string2, String string3, String string4, String string5, String string6, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x40) != 0) {
            string6 = null;
        }
        this(string, d, string2, string3, string4, string5, string6);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final double getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    public final String getIntuitTid() {
        return this.intuitTid;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public final double component2() {
        return this.amount;
    }

    @NotNull
    public final String component3() {
        return this.currency;
    }

    @NotNull
    public final String component4() {
        return this.status;
    }

    @Nullable
    public final String component5() {
        return this.description;
    }

    @NotNull
    public final String component6() {
        return this.createdAt;
    }

    @Nullable
    public final String component7() {
        return this.intuitTid;
    }

    @NotNull
    public final PaymentResponse copy(@NotNull String id, double amount, @NotNull String currency, @NotNull String status, @Nullable String description, @NotNull String createdAt, @Nullable String intuitTid) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)currency, (String)"currency");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        return new PaymentResponse(id, amount, currency, status, description, createdAt, intuitTid);
    }

    public static /* synthetic */ PaymentResponse copy$default(PaymentResponse paymentResponse, String string, double d, String string2, String string3, String string4, String string5, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = paymentResponse.id;
        }
        if ((n & 2) != 0) {
            d = paymentResponse.amount;
        }
        if ((n & 4) != 0) {
            string2 = paymentResponse.currency;
        }
        if ((n & 8) != 0) {
            string3 = paymentResponse.status;
        }
        if ((n & 0x10) != 0) {
            string4 = paymentResponse.description;
        }
        if ((n & 0x20) != 0) {
            string5 = paymentResponse.createdAt;
        }
        if ((n & 0x40) != 0) {
            string6 = paymentResponse.intuitTid;
        }
        return paymentResponse.copy(string, d, string2, string3, string4, string5, string6);
    }

    @NotNull
    public String toString() {
        return "PaymentResponse(id=" + this.id + ", amount=" + this.amount + ", currency=" + this.currency + ", status=" + this.status + ", description=" + this.description + ", createdAt=" + this.createdAt + ", intuitTid=" + this.intuitTid + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + Double.hashCode(this.amount);
        result2 = result2 * 31 + this.currency.hashCode();
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + (this.description == null ? 0 : this.description.hashCode());
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + (this.intuitTid == null ? 0 : this.intuitTid.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentResponse)) {
            return false;
        }
        PaymentResponse paymentResponse = (PaymentResponse)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)paymentResponse.id)) {
            return false;
        }
        if (Double.compare(this.amount, paymentResponse.amount) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.currency, (Object)paymentResponse.currency)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)paymentResponse.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)paymentResponse.description)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)paymentResponse.createdAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.intuitTid, (Object)paymentResponse.intuitTid);
    }
}

