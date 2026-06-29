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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lorg/jurassic/server/dto/QuickBooksPaymentResponse;", "", "id", "", "totalAmt", "", "syncToken", "(Ljava/lang/String;DLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSyncToken", "getTotalAmt", "()D", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksPaymentResponse {
    @NotNull
    private final String id;
    private final double totalAmt;
    @NotNull
    private final String syncToken;

    public QuickBooksPaymentResponse(@JsonProperty(value="Id") @NotNull String id, @JsonProperty(value="TotalAmt") double totalAmt, @JsonProperty(value="SyncToken") @NotNull String syncToken) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)syncToken, (String)"syncToken");
        this.id = id;
        this.totalAmt = totalAmt;
        this.syncToken = syncToken;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final double getTotalAmt() {
        return this.totalAmt;
    }

    @NotNull
    public final String getSyncToken() {
        return this.syncToken;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public final double component2() {
        return this.totalAmt;
    }

    @NotNull
    public final String component3() {
        return this.syncToken;
    }

    @NotNull
    public final QuickBooksPaymentResponse copy(@JsonProperty(value="Id") @NotNull String id, @JsonProperty(value="TotalAmt") double totalAmt, @JsonProperty(value="SyncToken") @NotNull String syncToken) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)syncToken, (String)"syncToken");
        return new QuickBooksPaymentResponse(id, totalAmt, syncToken);
    }

    public static /* synthetic */ QuickBooksPaymentResponse copy$default(QuickBooksPaymentResponse quickBooksPaymentResponse, String string, double d, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksPaymentResponse.id;
        }
        if ((n & 2) != 0) {
            d = quickBooksPaymentResponse.totalAmt;
        }
        if ((n & 4) != 0) {
            string2 = quickBooksPaymentResponse.syncToken;
        }
        return quickBooksPaymentResponse.copy(string, d, string2);
    }

    @NotNull
    public String toString() {
        return "QuickBooksPaymentResponse(id=" + this.id + ", totalAmt=" + this.totalAmt + ", syncToken=" + this.syncToken + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + Double.hashCode(this.totalAmt);
        result2 = result2 * 31 + this.syncToken.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksPaymentResponse)) {
            return false;
        }
        QuickBooksPaymentResponse quickBooksPaymentResponse = (QuickBooksPaymentResponse)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)quickBooksPaymentResponse.id)) {
            return false;
        }
        if (Double.compare(this.totalAmt, quickBooksPaymentResponse.totalAmt) != 0) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.syncToken, (Object)quickBooksPaymentResponse.syncToken);
    }
}

