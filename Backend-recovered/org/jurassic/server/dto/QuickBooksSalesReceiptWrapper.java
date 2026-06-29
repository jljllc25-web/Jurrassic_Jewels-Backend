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
import org.jurassic.server.dto.QuickBooksSalesReceiptResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lorg/jurassic/server/dto/QuickBooksSalesReceiptWrapper;", "", "salesReceipt", "Lorg/jurassic/server/dto/QuickBooksSalesReceiptResponse;", "time", "", "(Lorg/jurassic/server/dto/QuickBooksSalesReceiptResponse;Ljava/lang/String;)V", "getSalesReceipt", "()Lorg/jurassic/server/dto/QuickBooksSalesReceiptResponse;", "getTime", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksSalesReceiptWrapper {
    @NotNull
    private final QuickBooksSalesReceiptResponse salesReceipt;
    @Nullable
    private final String time;

    public QuickBooksSalesReceiptWrapper(@JsonProperty(value="SalesReceipt") @NotNull QuickBooksSalesReceiptResponse salesReceipt, @JsonProperty(value="time") @Nullable String time) {
        Intrinsics.checkNotNullParameter((Object)salesReceipt, (String)"salesReceipt");
        this.salesReceipt = salesReceipt;
        this.time = time;
    }

    public /* synthetic */ QuickBooksSalesReceiptWrapper(QuickBooksSalesReceiptResponse quickBooksSalesReceiptResponse, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = null;
        }
        this(quickBooksSalesReceiptResponse, string);
    }

    @NotNull
    public final QuickBooksSalesReceiptResponse getSalesReceipt() {
        return this.salesReceipt;
    }

    @Nullable
    public final String getTime() {
        return this.time;
    }

    @NotNull
    public final QuickBooksSalesReceiptResponse component1() {
        return this.salesReceipt;
    }

    @Nullable
    public final String component2() {
        return this.time;
    }

    @NotNull
    public final QuickBooksSalesReceiptWrapper copy(@JsonProperty(value="SalesReceipt") @NotNull QuickBooksSalesReceiptResponse salesReceipt, @JsonProperty(value="time") @Nullable String time) {
        Intrinsics.checkNotNullParameter((Object)salesReceipt, (String)"salesReceipt");
        return new QuickBooksSalesReceiptWrapper(salesReceipt, time);
    }

    public static /* synthetic */ QuickBooksSalesReceiptWrapper copy$default(QuickBooksSalesReceiptWrapper quickBooksSalesReceiptWrapper, QuickBooksSalesReceiptResponse quickBooksSalesReceiptResponse, String string, int n, Object object) {
        if ((n & 1) != 0) {
            quickBooksSalesReceiptResponse = quickBooksSalesReceiptWrapper.salesReceipt;
        }
        if ((n & 2) != 0) {
            string = quickBooksSalesReceiptWrapper.time;
        }
        return quickBooksSalesReceiptWrapper.copy(quickBooksSalesReceiptResponse, string);
    }

    @NotNull
    public String toString() {
        return "QuickBooksSalesReceiptWrapper(salesReceipt=" + this.salesReceipt + ", time=" + this.time + ")";
    }

    public int hashCode() {
        int result2 = this.salesReceipt.hashCode();
        result2 = result2 * 31 + (this.time == null ? 0 : this.time.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksSalesReceiptWrapper)) {
            return false;
        }
        QuickBooksSalesReceiptWrapper quickBooksSalesReceiptWrapper = (QuickBooksSalesReceiptWrapper)other;
        if (!Intrinsics.areEqual((Object)this.salesReceipt, (Object)quickBooksSalesReceiptWrapper.salesReceipt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.time, (Object)quickBooksSalesReceiptWrapper.time);
    }
}

