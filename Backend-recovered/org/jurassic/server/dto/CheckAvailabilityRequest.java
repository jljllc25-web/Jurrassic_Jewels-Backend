/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.Max
 *  jakarta.validation.constraints.Min
 *  jakarta.validation.constraints.NotNull
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001b"}, d2={"Lorg/jurassic/server/dto/CheckAvailabilityRequest;", "", "selectedDate", "Ljava/time/LocalDate;", "numberOfGuests", "", "holdId", "", "(Ljava/time/LocalDate;ILjava/lang/Long;)V", "getHoldId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNumberOfGuests", "()I", "getSelectedDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "copy", "(Ljava/time/LocalDate;ILjava/lang/Long;)Lorg/jurassic/server/dto/CheckAvailabilityRequest;", "equals", "", "other", "hashCode", "toString", "", "server"})
public final class CheckAvailabilityRequest {
    @org.jetbrains.annotations.NotNull
    private final LocalDate selectedDate;
    private final int numberOfGuests;
    @Nullable
    private final Long holdId;

    public CheckAvailabilityRequest(@NotNull(message="Selected date is required") @org.jetbrains.annotations.NotNull LocalDate selectedDate, @NotNull(message="Number of guests is required") @Min(value=1L, message="Number of guests must be at least 1") @Max(value=4L, message="Number of guests cannot exceed 4") int numberOfGuests, @Nullable Long holdId) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        this.selectedDate = selectedDate;
        this.numberOfGuests = numberOfGuests;
        this.holdId = holdId;
    }

    public /* synthetic */ CheckAvailabilityRequest(LocalDate localDate, int n, Long l, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            l = null;
        }
        this(localDate, n, l);
    }

    @org.jetbrains.annotations.NotNull
    public final LocalDate getSelectedDate() {
        return this.selectedDate;
    }

    public final int getNumberOfGuests() {
        return this.numberOfGuests;
    }

    @Nullable
    public final Long getHoldId() {
        return this.holdId;
    }

    @org.jetbrains.annotations.NotNull
    public final LocalDate component1() {
        return this.selectedDate;
    }

    public final int component2() {
        return this.numberOfGuests;
    }

    @Nullable
    public final Long component3() {
        return this.holdId;
    }

    @org.jetbrains.annotations.NotNull
    public final CheckAvailabilityRequest copy(@NotNull(message="Selected date is required") @org.jetbrains.annotations.NotNull LocalDate selectedDate, @NotNull(message="Number of guests is required") @Min(value=1L, message="Number of guests must be at least 1") @Max(value=4L, message="Number of guests cannot exceed 4") int numberOfGuests, @Nullable Long holdId) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        return new CheckAvailabilityRequest(selectedDate, numberOfGuests, holdId);
    }

    public static /* synthetic */ CheckAvailabilityRequest copy$default(CheckAvailabilityRequest checkAvailabilityRequest, LocalDate localDate, int n, Long l, int n2, Object object) {
        if ((n2 & 1) != 0) {
            localDate = checkAvailabilityRequest.selectedDate;
        }
        if ((n2 & 2) != 0) {
            n = checkAvailabilityRequest.numberOfGuests;
        }
        if ((n2 & 4) != 0) {
            l = checkAvailabilityRequest.holdId;
        }
        return checkAvailabilityRequest.copy(localDate, n, l);
    }

    @org.jetbrains.annotations.NotNull
    public String toString() {
        return "CheckAvailabilityRequest(selectedDate=" + this.selectedDate + ", numberOfGuests=" + this.numberOfGuests + ", holdId=" + this.holdId + ")";
    }

    public int hashCode() {
        int result2 = this.selectedDate.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.numberOfGuests);
        result2 = result2 * 31 + (this.holdId == null ? 0 : ((Object)this.holdId).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckAvailabilityRequest)) {
            return false;
        }
        CheckAvailabilityRequest checkAvailabilityRequest = (CheckAvailabilityRequest)other;
        if (!Intrinsics.areEqual((Object)this.selectedDate, (Object)checkAvailabilityRequest.selectedDate)) {
            return false;
        }
        if (this.numberOfGuests != checkAvailabilityRequest.numberOfGuests) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.holdId, (Object)checkAvailabilityRequest.holdId);
    }
}

