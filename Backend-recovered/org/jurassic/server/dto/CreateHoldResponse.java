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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lorg/jurassic/server/dto/CreateHoldResponse;", "", "holdId", "", "expiresAt", "", "holdDurationMinutes", "", "(JLjava/lang/String;I)V", "getExpiresAt", "()Ljava/lang/String;", "getHoldDurationMinutes", "()I", "getHoldId", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "server"})
public final class CreateHoldResponse {
    private final long holdId;
    @NotNull
    private final String expiresAt;
    private final int holdDurationMinutes;

    public CreateHoldResponse(long holdId, @NotNull String expiresAt, int holdDurationMinutes) {
        Intrinsics.checkNotNullParameter((Object)expiresAt, (String)"expiresAt");
        this.holdId = holdId;
        this.expiresAt = expiresAt;
        this.holdDurationMinutes = holdDurationMinutes;
    }

    public final long getHoldId() {
        return this.holdId;
    }

    @NotNull
    public final String getExpiresAt() {
        return this.expiresAt;
    }

    public final int getHoldDurationMinutes() {
        return this.holdDurationMinutes;
    }

    public final long component1() {
        return this.holdId;
    }

    @NotNull
    public final String component2() {
        return this.expiresAt;
    }

    public final int component3() {
        return this.holdDurationMinutes;
    }

    @NotNull
    public final CreateHoldResponse copy(long holdId, @NotNull String expiresAt, int holdDurationMinutes) {
        Intrinsics.checkNotNullParameter((Object)expiresAt, (String)"expiresAt");
        return new CreateHoldResponse(holdId, expiresAt, holdDurationMinutes);
    }

    public static /* synthetic */ CreateHoldResponse copy$default(CreateHoldResponse createHoldResponse, long l, String string, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            l = createHoldResponse.holdId;
        }
        if ((n2 & 2) != 0) {
            string = createHoldResponse.expiresAt;
        }
        if ((n2 & 4) != 0) {
            n = createHoldResponse.holdDurationMinutes;
        }
        return createHoldResponse.copy(l, string, n);
    }

    @NotNull
    public String toString() {
        return "CreateHoldResponse(holdId=" + this.holdId + ", expiresAt=" + this.expiresAt + ", holdDurationMinutes=" + this.holdDurationMinutes + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.holdId);
        result2 = result2 * 31 + this.expiresAt.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.holdDurationMinutes);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateHoldResponse)) {
            return false;
        }
        CreateHoldResponse createHoldResponse = (CreateHoldResponse)other;
        if (this.holdId != createHoldResponse.holdId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.expiresAt, (Object)createHoldResponse.expiresAt)) {
            return false;
        }
        return this.holdDurationMinutes == createHoldResponse.holdDurationMinutes;
    }
}

