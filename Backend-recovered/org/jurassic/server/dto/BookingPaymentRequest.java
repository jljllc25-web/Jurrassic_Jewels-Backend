/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import jakarta.validation.Valid;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.BookingRequest;
import org.jurassic.server.dto.PaymentRequest;
import org.jurassic.server.dto.RecaptchaPayload;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u00c6\u0003J:\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006!"}, d2={"Lorg/jurassic/server/dto/BookingPaymentRequest;", "", "bookingData", "Lorg/jurassic/server/dto/BookingRequest;", "paymentData", "Lorg/jurassic/server/dto/PaymentRequest;", "holdId", "", "recaptcha", "Lorg/jurassic/server/dto/RecaptchaPayload;", "(Lorg/jurassic/server/dto/BookingRequest;Lorg/jurassic/server/dto/PaymentRequest;Ljava/lang/Long;Lorg/jurassic/server/dto/RecaptchaPayload;)V", "getBookingData", "()Lorg/jurassic/server/dto/BookingRequest;", "getHoldId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPaymentData", "()Lorg/jurassic/server/dto/PaymentRequest;", "getRecaptcha", "()Lorg/jurassic/server/dto/RecaptchaPayload;", "component1", "component2", "component3", "component4", "copy", "(Lorg/jurassic/server/dto/BookingRequest;Lorg/jurassic/server/dto/PaymentRequest;Ljava/lang/Long;Lorg/jurassic/server/dto/RecaptchaPayload;)Lorg/jurassic/server/dto/BookingPaymentRequest;", "equals", "", "other", "hashCode", "", "toString", "", "server"})
public final class BookingPaymentRequest {
    @NotNull
    private final BookingRequest bookingData;
    @NotNull
    private final PaymentRequest paymentData;
    @Nullable
    private final Long holdId;
    @Nullable
    private final RecaptchaPayload recaptcha;

    public BookingPaymentRequest(@Valid @NotNull BookingRequest bookingData, @Valid @NotNull PaymentRequest paymentData, @Nullable Long holdId, @Nullable RecaptchaPayload recaptcha) {
        Intrinsics.checkNotNullParameter((Object)bookingData, (String)"bookingData");
        Intrinsics.checkNotNullParameter((Object)paymentData, (String)"paymentData");
        this.bookingData = bookingData;
        this.paymentData = paymentData;
        this.holdId = holdId;
        this.recaptcha = recaptcha;
    }

    public /* synthetic */ BookingPaymentRequest(BookingRequest bookingRequest, PaymentRequest paymentRequest, Long l, RecaptchaPayload recaptchaPayload, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            l = null;
        }
        if ((n & 8) != 0) {
            recaptchaPayload = null;
        }
        this(bookingRequest, paymentRequest, l, recaptchaPayload);
    }

    @NotNull
    public final BookingRequest getBookingData() {
        return this.bookingData;
    }

    @NotNull
    public final PaymentRequest getPaymentData() {
        return this.paymentData;
    }

    @Nullable
    public final Long getHoldId() {
        return this.holdId;
    }

    @Nullable
    public final RecaptchaPayload getRecaptcha() {
        return this.recaptcha;
    }

    @NotNull
    public final BookingRequest component1() {
        return this.bookingData;
    }

    @NotNull
    public final PaymentRequest component2() {
        return this.paymentData;
    }

    @Nullable
    public final Long component3() {
        return this.holdId;
    }

    @Nullable
    public final RecaptchaPayload component4() {
        return this.recaptcha;
    }

    @NotNull
    public final BookingPaymentRequest copy(@Valid @NotNull BookingRequest bookingData, @Valid @NotNull PaymentRequest paymentData, @Nullable Long holdId, @Nullable RecaptchaPayload recaptcha) {
        Intrinsics.checkNotNullParameter((Object)bookingData, (String)"bookingData");
        Intrinsics.checkNotNullParameter((Object)paymentData, (String)"paymentData");
        return new BookingPaymentRequest(bookingData, paymentData, holdId, recaptcha);
    }

    public static /* synthetic */ BookingPaymentRequest copy$default(BookingPaymentRequest bookingPaymentRequest, BookingRequest bookingRequest, PaymentRequest paymentRequest, Long l, RecaptchaPayload recaptchaPayload, int n, Object object) {
        if ((n & 1) != 0) {
            bookingRequest = bookingPaymentRequest.bookingData;
        }
        if ((n & 2) != 0) {
            paymentRequest = bookingPaymentRequest.paymentData;
        }
        if ((n & 4) != 0) {
            l = bookingPaymentRequest.holdId;
        }
        if ((n & 8) != 0) {
            recaptchaPayload = bookingPaymentRequest.recaptcha;
        }
        return bookingPaymentRequest.copy(bookingRequest, paymentRequest, l, recaptchaPayload);
    }

    @NotNull
    public String toString() {
        return "BookingPaymentRequest(bookingData=" + this.bookingData + ", paymentData=" + this.paymentData + ", holdId=" + this.holdId + ", recaptcha=" + this.recaptcha + ")";
    }

    public int hashCode() {
        int result2 = this.bookingData.hashCode();
        result2 = result2 * 31 + this.paymentData.hashCode();
        result2 = result2 * 31 + (this.holdId == null ? 0 : ((Object)this.holdId).hashCode());
        result2 = result2 * 31 + (this.recaptcha == null ? 0 : this.recaptcha.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingPaymentRequest)) {
            return false;
        }
        BookingPaymentRequest bookingPaymentRequest = (BookingPaymentRequest)other;
        if (!Intrinsics.areEqual((Object)this.bookingData, (Object)bookingPaymentRequest.bookingData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentData, (Object)bookingPaymentRequest.paymentData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.holdId, (Object)bookingPaymentRequest.holdId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.recaptcha, (Object)bookingPaymentRequest.recaptcha);
    }
}

