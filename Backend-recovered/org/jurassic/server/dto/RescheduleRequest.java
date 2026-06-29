/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.Max
 *  jakarta.validation.constraints.Min
 *  jakarta.validation.constraints.NotNull
 *  kotlin.Metadata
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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lorg/jurassic/server/dto/RescheduleRequest;", "", "newSelectedDate", "Ljava/time/LocalDate;", "numberOfGuests", "", "(Ljava/time/LocalDate;I)V", "getNewSelectedDate", "()Ljava/time/LocalDate;", "getNumberOfGuests", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "server"})
public final class RescheduleRequest {
    @org.jetbrains.annotations.NotNull
    private final LocalDate newSelectedDate;
    private final int numberOfGuests;

    public RescheduleRequest(@NotNull(message="New selected date is required") @org.jetbrains.annotations.NotNull LocalDate newSelectedDate, @NotNull(message="Number of guests is required") @Min(value=1L, message="Number of guests must be at least 1") @Max(value=4L, message="Number of guests cannot exceed 4") int numberOfGuests) {
        Intrinsics.checkNotNullParameter((Object)newSelectedDate, (String)"newSelectedDate");
        this.newSelectedDate = newSelectedDate;
        this.numberOfGuests = numberOfGuests;
    }

    @org.jetbrains.annotations.NotNull
    public final LocalDate getNewSelectedDate() {
        return this.newSelectedDate;
    }

    public final int getNumberOfGuests() {
        return this.numberOfGuests;
    }

    @org.jetbrains.annotations.NotNull
    public final LocalDate component1() {
        return this.newSelectedDate;
    }

    public final int component2() {
        return this.numberOfGuests;
    }

    @org.jetbrains.annotations.NotNull
    public final RescheduleRequest copy(@NotNull(message="New selected date is required") @org.jetbrains.annotations.NotNull LocalDate newSelectedDate, @NotNull(message="Number of guests is required") @Min(value=1L, message="Number of guests must be at least 1") @Max(value=4L, message="Number of guests cannot exceed 4") int numberOfGuests) {
        Intrinsics.checkNotNullParameter((Object)newSelectedDate, (String)"newSelectedDate");
        return new RescheduleRequest(newSelectedDate, numberOfGuests);
    }

    public static /* synthetic */ RescheduleRequest copy$default(RescheduleRequest rescheduleRequest, LocalDate localDate, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            localDate = rescheduleRequest.newSelectedDate;
        }
        if ((n2 & 2) != 0) {
            n = rescheduleRequest.numberOfGuests;
        }
        return rescheduleRequest.copy(localDate, n);
    }

    @org.jetbrains.annotations.NotNull
    public String toString() {
        return "RescheduleRequest(newSelectedDate=" + this.newSelectedDate + ", numberOfGuests=" + this.numberOfGuests + ")";
    }

    public int hashCode() {
        int result2 = this.newSelectedDate.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.numberOfGuests);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RescheduleRequest)) {
            return false;
        }
        RescheduleRequest rescheduleRequest = (RescheduleRequest)other;
        if (!Intrinsics.areEqual((Object)this.newSelectedDate, (Object)rescheduleRequest.newSelectedDate)) {
            return false;
        }
        return this.numberOfGuests == rescheduleRequest.numberOfGuests;
    }
}

