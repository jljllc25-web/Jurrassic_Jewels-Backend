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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\nH\u00c6\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001f\u001a\u00020\nH\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u00a8\u0006 "}, d2={"Lorg/jurassic/server/dto/CheckAvailabilityResponse;", "", "available", "", "remainingSlots", "", "maxCapacity", "existingBookings", "activeHolds", "message", "", "(ZIIIILjava/lang/String;)V", "getActiveHolds", "()I", "getAvailable", "()Z", "getExistingBookings", "getMaxCapacity", "getMessage", "()Ljava/lang/String;", "getRemainingSlots", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "server"})
public final class CheckAvailabilityResponse {
    private final boolean available;
    private final int remainingSlots;
    private final int maxCapacity;
    private final int existingBookings;
    private final int activeHolds;
    @NotNull
    private final String message;

    public CheckAvailabilityResponse(boolean available, int remainingSlots, int maxCapacity, int existingBookings, int activeHolds, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.available = available;
        this.remainingSlots = remainingSlots;
        this.maxCapacity = maxCapacity;
        this.existingBookings = existingBookings;
        this.activeHolds = activeHolds;
        this.message = message;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final int getRemainingSlots() {
        return this.remainingSlots;
    }

    public final int getMaxCapacity() {
        return this.maxCapacity;
    }

    public final int getExistingBookings() {
        return this.existingBookings;
    }

    public final int getActiveHolds() {
        return this.activeHolds;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final boolean component1() {
        return this.available;
    }

    public final int component2() {
        return this.remainingSlots;
    }

    public final int component3() {
        return this.maxCapacity;
    }

    public final int component4() {
        return this.existingBookings;
    }

    public final int component5() {
        return this.activeHolds;
    }

    @NotNull
    public final String component6() {
        return this.message;
    }

    @NotNull
    public final CheckAvailabilityResponse copy(boolean available, int remainingSlots, int maxCapacity, int existingBookings, int activeHolds, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new CheckAvailabilityResponse(available, remainingSlots, maxCapacity, existingBookings, activeHolds, message);
    }

    public static /* synthetic */ CheckAvailabilityResponse copy$default(CheckAvailabilityResponse checkAvailabilityResponse, boolean bl, int n, int n2, int n3, int n4, String string, int n5, Object object) {
        if ((n5 & 1) != 0) {
            bl = checkAvailabilityResponse.available;
        }
        if ((n5 & 2) != 0) {
            n = checkAvailabilityResponse.remainingSlots;
        }
        if ((n5 & 4) != 0) {
            n2 = checkAvailabilityResponse.maxCapacity;
        }
        if ((n5 & 8) != 0) {
            n3 = checkAvailabilityResponse.existingBookings;
        }
        if ((n5 & 0x10) != 0) {
            n4 = checkAvailabilityResponse.activeHolds;
        }
        if ((n5 & 0x20) != 0) {
            string = checkAvailabilityResponse.message;
        }
        return checkAvailabilityResponse.copy(bl, n, n2, n3, n4, string);
    }

    @NotNull
    public String toString() {
        return "CheckAvailabilityResponse(available=" + this.available + ", remainingSlots=" + this.remainingSlots + ", maxCapacity=" + this.maxCapacity + ", existingBookings=" + this.existingBookings + ", activeHolds=" + this.activeHolds + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.available);
        result2 = result2 * 31 + Integer.hashCode(this.remainingSlots);
        result2 = result2 * 31 + Integer.hashCode(this.maxCapacity);
        result2 = result2 * 31 + Integer.hashCode(this.existingBookings);
        result2 = result2 * 31 + Integer.hashCode(this.activeHolds);
        result2 = result2 * 31 + this.message.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckAvailabilityResponse)) {
            return false;
        }
        CheckAvailabilityResponse checkAvailabilityResponse = (CheckAvailabilityResponse)other;
        if (this.available != checkAvailabilityResponse.available) {
            return false;
        }
        if (this.remainingSlots != checkAvailabilityResponse.remainingSlots) {
            return false;
        }
        if (this.maxCapacity != checkAvailabilityResponse.maxCapacity) {
            return false;
        }
        if (this.existingBookings != checkAvailabilityResponse.existingBookings) {
            return false;
        }
        if (this.activeHolds != checkAvailabilityResponse.activeHolds) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)checkAvailabilityResponse.message);
    }
}

