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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0012"}, d2={"Lorg/jurassic/server/dto/QuickBooksTxnTaxDetailOut;", "", "totalTax", "", "(Ljava/lang/Double;)V", "getTotalTax", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "copy", "(Ljava/lang/Double;)Lorg/jurassic/server/dto/QuickBooksTxnTaxDetailOut;", "equals", "", "other", "hashCode", "", "toString", "", "server"})
public final class QuickBooksTxnTaxDetailOut {
    @Nullable
    private final Double totalTax;

    public QuickBooksTxnTaxDetailOut(@JsonProperty(value="TotalTax") @Nullable Double totalTax) {
        this.totalTax = totalTax;
    }

    public /* synthetic */ QuickBooksTxnTaxDetailOut(Double d, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d = null;
        }
        this(d);
    }

    @Nullable
    public final Double getTotalTax() {
        return this.totalTax;
    }

    @Nullable
    public final Double component1() {
        return this.totalTax;
    }

    @NotNull
    public final QuickBooksTxnTaxDetailOut copy(@JsonProperty(value="TotalTax") @Nullable Double totalTax) {
        return new QuickBooksTxnTaxDetailOut(totalTax);
    }

    public static /* synthetic */ QuickBooksTxnTaxDetailOut copy$default(QuickBooksTxnTaxDetailOut quickBooksTxnTaxDetailOut, Double d, int n, Object object) {
        if ((n & 1) != 0) {
            d = quickBooksTxnTaxDetailOut.totalTax;
        }
        return quickBooksTxnTaxDetailOut.copy(d);
    }

    @NotNull
    public String toString() {
        return "QuickBooksTxnTaxDetailOut(totalTax=" + this.totalTax + ")";
    }

    public int hashCode() {
        return this.totalTax == null ? 0 : ((Object)this.totalTax).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksTxnTaxDetailOut)) {
            return false;
        }
        QuickBooksTxnTaxDetailOut quickBooksTxnTaxDetailOut = (QuickBooksTxnTaxDetailOut)other;
        return Intrinsics.areEqual((Object)this.totalTax, (Object)quickBooksTxnTaxDetailOut.totalTax);
    }

    public QuickBooksTxnTaxDetailOut() {
        this(null, 1, null);
    }
}

