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

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.QuickBooksChargeResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lorg/jurassic/server/dto/QuickBooksChargeResult;", "", "charge", "Lorg/jurassic/server/dto/QuickBooksChargeResponse;", "intuitTid", "", "(Lorg/jurassic/server/dto/QuickBooksChargeResponse;Ljava/lang/String;)V", "getCharge", "()Lorg/jurassic/server/dto/QuickBooksChargeResponse;", "getIntuitTid", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksChargeResult {
    @NotNull
    private final QuickBooksChargeResponse charge;
    @Nullable
    private final String intuitTid;

    public QuickBooksChargeResult(@NotNull QuickBooksChargeResponse charge, @Nullable String intuitTid) {
        Intrinsics.checkNotNullParameter((Object)charge, (String)"charge");
        this.charge = charge;
        this.intuitTid = intuitTid;
    }

    @NotNull
    public final QuickBooksChargeResponse getCharge() {
        return this.charge;
    }

    @Nullable
    public final String getIntuitTid() {
        return this.intuitTid;
    }

    @NotNull
    public final QuickBooksChargeResponse component1() {
        return this.charge;
    }

    @Nullable
    public final String component2() {
        return this.intuitTid;
    }

    @NotNull
    public final QuickBooksChargeResult copy(@NotNull QuickBooksChargeResponse charge, @Nullable String intuitTid) {
        Intrinsics.checkNotNullParameter((Object)charge, (String)"charge");
        return new QuickBooksChargeResult(charge, intuitTid);
    }

    public static /* synthetic */ QuickBooksChargeResult copy$default(QuickBooksChargeResult quickBooksChargeResult, QuickBooksChargeResponse quickBooksChargeResponse, String string, int n, Object object) {
        if ((n & 1) != 0) {
            quickBooksChargeResponse = quickBooksChargeResult.charge;
        }
        if ((n & 2) != 0) {
            string = quickBooksChargeResult.intuitTid;
        }
        return quickBooksChargeResult.copy(quickBooksChargeResponse, string);
    }

    @NotNull
    public String toString() {
        return "QuickBooksChargeResult(charge=" + this.charge + ", intuitTid=" + this.intuitTid + ")";
    }

    public int hashCode() {
        int result2 = this.charge.hashCode();
        result2 = result2 * 31 + (this.intuitTid == null ? 0 : this.intuitTid.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksChargeResult)) {
            return false;
        }
        QuickBooksChargeResult quickBooksChargeResult = (QuickBooksChargeResult)other;
        if (!Intrinsics.areEqual((Object)this.charge, (Object)quickBooksChargeResult.charge)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.intuitTid, (Object)quickBooksChargeResult.intuitTid);
    }
}

