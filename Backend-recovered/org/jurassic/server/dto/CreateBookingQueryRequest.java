/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotBlank
 *  jakarta.validation.constraints.NotNull
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lorg/jurassic/server/dto/CreateBookingQueryRequest;", "", "bookingId", "", "queryMessage", "", "(JLjava/lang/String;)V", "getBookingId", "()J", "getQueryMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class CreateBookingQueryRequest {
    private final long bookingId;
    @org.jetbrains.annotations.NotNull
    private final String queryMessage;

    public CreateBookingQueryRequest(@NotNull(message="Booking ID is required") long bookingId, @NotBlank(message="Query message is required") @org.jetbrains.annotations.NotNull String queryMessage) {
        Intrinsics.checkNotNullParameter((Object)queryMessage, (String)"queryMessage");
        this.bookingId = bookingId;
        this.queryMessage = queryMessage;
    }

    public final long getBookingId() {
        return this.bookingId;
    }

    @org.jetbrains.annotations.NotNull
    public final String getQueryMessage() {
        return this.queryMessage;
    }

    public final long component1() {
        return this.bookingId;
    }

    @org.jetbrains.annotations.NotNull
    public final String component2() {
        return this.queryMessage;
    }

    @org.jetbrains.annotations.NotNull
    public final CreateBookingQueryRequest copy(@NotNull(message="Booking ID is required") long bookingId, @NotBlank(message="Query message is required") @org.jetbrains.annotations.NotNull String queryMessage) {
        Intrinsics.checkNotNullParameter((Object)queryMessage, (String)"queryMessage");
        return new CreateBookingQueryRequest(bookingId, queryMessage);
    }

    public static /* synthetic */ CreateBookingQueryRequest copy$default(CreateBookingQueryRequest createBookingQueryRequest, long l, String string, int n, Object object) {
        if ((n & 1) != 0) {
            l = createBookingQueryRequest.bookingId;
        }
        if ((n & 2) != 0) {
            string = createBookingQueryRequest.queryMessage;
        }
        return createBookingQueryRequest.copy(l, string);
    }

    @org.jetbrains.annotations.NotNull
    public String toString() {
        return "CreateBookingQueryRequest(bookingId=" + this.bookingId + ", queryMessage=" + this.queryMessage + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.bookingId);
        result2 = result2 * 31 + this.queryMessage.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateBookingQueryRequest)) {
            return false;
        }
        CreateBookingQueryRequest createBookingQueryRequest = (CreateBookingQueryRequest)other;
        if (this.bookingId != createBookingQueryRequest.bookingId) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.queryMessage, (Object)createBookingQueryRequest.queryMessage);
    }
}

