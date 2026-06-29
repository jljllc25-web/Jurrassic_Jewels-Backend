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
import org.jurassic.server.dto.PaymentResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lorg/jurassic/server/dto/BookingPaymentResponse;", "", "bookingId", "", "payment", "Lorg/jurassic/server/dto/PaymentResponse;", "confirmationNumber", "", "(JLorg/jurassic/server/dto/PaymentResponse;Ljava/lang/String;)V", "getBookingId", "()J", "getConfirmationNumber", "()Ljava/lang/String;", "getPayment", "()Lorg/jurassic/server/dto/PaymentResponse;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class BookingPaymentResponse {
    private final long bookingId;
    @NotNull
    private final PaymentResponse payment;
    @NotNull
    private final String confirmationNumber;

    public BookingPaymentResponse(long bookingId, @NotNull PaymentResponse payment, @NotNull String confirmationNumber) {
        Intrinsics.checkNotNullParameter((Object)payment, (String)"payment");
        Intrinsics.checkNotNullParameter((Object)confirmationNumber, (String)"confirmationNumber");
        this.bookingId = bookingId;
        this.payment = payment;
        this.confirmationNumber = confirmationNumber;
    }

    public final long getBookingId() {
        return this.bookingId;
    }

    @NotNull
    public final PaymentResponse getPayment() {
        return this.payment;
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    public final long component1() {
        return this.bookingId;
    }

    @NotNull
    public final PaymentResponse component2() {
        return this.payment;
    }

    @NotNull
    public final String component3() {
        return this.confirmationNumber;
    }

    @NotNull
    public final BookingPaymentResponse copy(long bookingId, @NotNull PaymentResponse payment, @NotNull String confirmationNumber) {
        Intrinsics.checkNotNullParameter((Object)payment, (String)"payment");
        Intrinsics.checkNotNullParameter((Object)confirmationNumber, (String)"confirmationNumber");
        return new BookingPaymentResponse(bookingId, payment, confirmationNumber);
    }

    public static /* synthetic */ BookingPaymentResponse copy$default(BookingPaymentResponse bookingPaymentResponse, long l, PaymentResponse paymentResponse, String string, int n, Object object) {
        if ((n & 1) != 0) {
            l = bookingPaymentResponse.bookingId;
        }
        if ((n & 2) != 0) {
            paymentResponse = bookingPaymentResponse.payment;
        }
        if ((n & 4) != 0) {
            string = bookingPaymentResponse.confirmationNumber;
        }
        return bookingPaymentResponse.copy(l, paymentResponse, string);
    }

    @NotNull
    public String toString() {
        return "BookingPaymentResponse(bookingId=" + this.bookingId + ", payment=" + this.payment + ", confirmationNumber=" + this.confirmationNumber + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.bookingId);
        result2 = result2 * 31 + this.payment.hashCode();
        result2 = result2 * 31 + this.confirmationNumber.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingPaymentResponse)) {
            return false;
        }
        BookingPaymentResponse bookingPaymentResponse = (BookingPaymentResponse)other;
        if (this.bookingId != bookingPaymentResponse.bookingId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.payment, (Object)bookingPaymentResponse.payment)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.confirmationNumber, (Object)bookingPaymentResponse.confirmationNumber);
    }
}

