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

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0019\u001a\u00020\nH\u00c6\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\nH\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006 "}, d2={"Lorg/jurassic/server/dto/RescheduleEligibilityResponse;", "", "canReschedule", "", "currentDate", "Ljava/time/LocalDate;", "bookingDate", "daysUntilBooking", "", "message", "", "(ZLjava/time/LocalDate;Ljava/time/LocalDate;JLjava/lang/String;)V", "getBookingDate", "()Ljava/time/LocalDate;", "getCanReschedule", "()Z", "getCurrentDate", "getDaysUntilBooking", "()J", "getMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "server"})
public final class RescheduleEligibilityResponse {
    private final boolean canReschedule;
    @NotNull
    private final LocalDate currentDate;
    @NotNull
    private final LocalDate bookingDate;
    private final long daysUntilBooking;
    @NotNull
    private final String message;

    public RescheduleEligibilityResponse(boolean canReschedule, @NotNull LocalDate currentDate, @NotNull LocalDate bookingDate, long daysUntilBooking, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)currentDate, (String)"currentDate");
        Intrinsics.checkNotNullParameter((Object)bookingDate, (String)"bookingDate");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.canReschedule = canReschedule;
        this.currentDate = currentDate;
        this.bookingDate = bookingDate;
        this.daysUntilBooking = daysUntilBooking;
        this.message = message;
    }

    public final boolean getCanReschedule() {
        return this.canReschedule;
    }

    @NotNull
    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    @NotNull
    public final LocalDate getBookingDate() {
        return this.bookingDate;
    }

    public final long getDaysUntilBooking() {
        return this.daysUntilBooking;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final boolean component1() {
        return this.canReschedule;
    }

    @NotNull
    public final LocalDate component2() {
        return this.currentDate;
    }

    @NotNull
    public final LocalDate component3() {
        return this.bookingDate;
    }

    public final long component4() {
        return this.daysUntilBooking;
    }

    @NotNull
    public final String component5() {
        return this.message;
    }

    @NotNull
    public final RescheduleEligibilityResponse copy(boolean canReschedule, @NotNull LocalDate currentDate, @NotNull LocalDate bookingDate, long daysUntilBooking, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)currentDate, (String)"currentDate");
        Intrinsics.checkNotNullParameter((Object)bookingDate, (String)"bookingDate");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new RescheduleEligibilityResponse(canReschedule, currentDate, bookingDate, daysUntilBooking, message);
    }

    public static /* synthetic */ RescheduleEligibilityResponse copy$default(RescheduleEligibilityResponse rescheduleEligibilityResponse, boolean bl, LocalDate localDate, LocalDate localDate2, long l, String string, int n, Object object) {
        if ((n & 1) != 0) {
            bl = rescheduleEligibilityResponse.canReschedule;
        }
        if ((n & 2) != 0) {
            localDate = rescheduleEligibilityResponse.currentDate;
        }
        if ((n & 4) != 0) {
            localDate2 = rescheduleEligibilityResponse.bookingDate;
        }
        if ((n & 8) != 0) {
            l = rescheduleEligibilityResponse.daysUntilBooking;
        }
        if ((n & 0x10) != 0) {
            string = rescheduleEligibilityResponse.message;
        }
        return rescheduleEligibilityResponse.copy(bl, localDate, localDate2, l, string);
    }

    @NotNull
    public String toString() {
        return "RescheduleEligibilityResponse(canReschedule=" + this.canReschedule + ", currentDate=" + this.currentDate + ", bookingDate=" + this.bookingDate + ", daysUntilBooking=" + this.daysUntilBooking + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.canReschedule);
        result2 = result2 * 31 + this.currentDate.hashCode();
        result2 = result2 * 31 + this.bookingDate.hashCode();
        result2 = result2 * 31 + Long.hashCode(this.daysUntilBooking);
        result2 = result2 * 31 + this.message.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RescheduleEligibilityResponse)) {
            return false;
        }
        RescheduleEligibilityResponse rescheduleEligibilityResponse = (RescheduleEligibilityResponse)other;
        if (this.canReschedule != rescheduleEligibilityResponse.canReschedule) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.currentDate, (Object)rescheduleEligibilityResponse.currentDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.bookingDate, (Object)rescheduleEligibilityResponse.bookingDate)) {
            return false;
        }
        if (this.daysUntilBooking != rescheduleEligibilityResponse.daysUntilBooking) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)rescheduleEligibilityResponse.message);
    }
}

