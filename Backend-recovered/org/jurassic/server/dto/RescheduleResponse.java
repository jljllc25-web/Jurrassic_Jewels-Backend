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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001c\u001a\u00020\nH\u00c6\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\bH\u00d6\u0001J\t\u0010\"\u001a\u00020\nH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013\u00a8\u0006#"}, d2={"Lorg/jurassic/server/dto/RescheduleResponse;", "", "bookingId", "", "oldDate", "Ljava/time/LocalDate;", "newDate", "numberOfGuests", "", "confirmationNumber", "", "message", "(JLjava/time/LocalDate;Ljava/time/LocalDate;ILjava/lang/String;Ljava/lang/String;)V", "getBookingId", "()J", "getConfirmationNumber", "()Ljava/lang/String;", "getMessage", "getNewDate", "()Ljava/time/LocalDate;", "getNumberOfGuests", "()I", "getOldDate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "server"})
public final class RescheduleResponse {
    private final long bookingId;
    @NotNull
    private final LocalDate oldDate;
    @NotNull
    private final LocalDate newDate;
    private final int numberOfGuests;
    @NotNull
    private final String confirmationNumber;
    @NotNull
    private final String message;

    public RescheduleResponse(long bookingId, @NotNull LocalDate oldDate, @NotNull LocalDate newDate, int numberOfGuests, @NotNull String confirmationNumber, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)oldDate, (String)"oldDate");
        Intrinsics.checkNotNullParameter((Object)newDate, (String)"newDate");
        Intrinsics.checkNotNullParameter((Object)confirmationNumber, (String)"confirmationNumber");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.bookingId = bookingId;
        this.oldDate = oldDate;
        this.newDate = newDate;
        this.numberOfGuests = numberOfGuests;
        this.confirmationNumber = confirmationNumber;
        this.message = message;
    }

    public final long getBookingId() {
        return this.bookingId;
    }

    @NotNull
    public final LocalDate getOldDate() {
        return this.oldDate;
    }

    @NotNull
    public final LocalDate getNewDate() {
        return this.newDate;
    }

    public final int getNumberOfGuests() {
        return this.numberOfGuests;
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final long component1() {
        return this.bookingId;
    }

    @NotNull
    public final LocalDate component2() {
        return this.oldDate;
    }

    @NotNull
    public final LocalDate component3() {
        return this.newDate;
    }

    public final int component4() {
        return this.numberOfGuests;
    }

    @NotNull
    public final String component5() {
        return this.confirmationNumber;
    }

    @NotNull
    public final String component6() {
        return this.message;
    }

    @NotNull
    public final RescheduleResponse copy(long bookingId, @NotNull LocalDate oldDate, @NotNull LocalDate newDate, int numberOfGuests, @NotNull String confirmationNumber, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)oldDate, (String)"oldDate");
        Intrinsics.checkNotNullParameter((Object)newDate, (String)"newDate");
        Intrinsics.checkNotNullParameter((Object)confirmationNumber, (String)"confirmationNumber");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new RescheduleResponse(bookingId, oldDate, newDate, numberOfGuests, confirmationNumber, message);
    }

    public static /* synthetic */ RescheduleResponse copy$default(RescheduleResponse rescheduleResponse, long l, LocalDate localDate, LocalDate localDate2, int n, String string, String string2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            l = rescheduleResponse.bookingId;
        }
        if ((n2 & 2) != 0) {
            localDate = rescheduleResponse.oldDate;
        }
        if ((n2 & 4) != 0) {
            localDate2 = rescheduleResponse.newDate;
        }
        if ((n2 & 8) != 0) {
            n = rescheduleResponse.numberOfGuests;
        }
        if ((n2 & 0x10) != 0) {
            string = rescheduleResponse.confirmationNumber;
        }
        if ((n2 & 0x20) != 0) {
            string2 = rescheduleResponse.message;
        }
        return rescheduleResponse.copy(l, localDate, localDate2, n, string, string2);
    }

    @NotNull
    public String toString() {
        return "RescheduleResponse(bookingId=" + this.bookingId + ", oldDate=" + this.oldDate + ", newDate=" + this.newDate + ", numberOfGuests=" + this.numberOfGuests + ", confirmationNumber=" + this.confirmationNumber + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.bookingId);
        result2 = result2 * 31 + this.oldDate.hashCode();
        result2 = result2 * 31 + this.newDate.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.numberOfGuests);
        result2 = result2 * 31 + this.confirmationNumber.hashCode();
        result2 = result2 * 31 + this.message.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RescheduleResponse)) {
            return false;
        }
        RescheduleResponse rescheduleResponse = (RescheduleResponse)other;
        if (this.bookingId != rescheduleResponse.bookingId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.oldDate, (Object)rescheduleResponse.oldDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.newDate, (Object)rescheduleResponse.newDate)) {
            return false;
        }
        if (this.numberOfGuests != rescheduleResponse.numberOfGuests) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.confirmationNumber, (Object)rescheduleResponse.confirmationNumber)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)rescheduleResponse.message);
    }
}

