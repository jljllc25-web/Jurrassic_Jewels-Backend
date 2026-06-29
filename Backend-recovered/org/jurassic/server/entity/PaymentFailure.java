/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.EnumType
 *  jakarta.persistence.Enumerated
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.Table
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.entity.FailureReason;

@Entity
@Table(name="payment_failures")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u000b\u0010*\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010,\u001a\u00020\u0013H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u000b\u00100\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001bJ\u000b\u00102\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u00103\u001a\u00020\rH\u00c6\u0003J\t\u00104\u001a\u00020\u000fH\u00c6\u0003J\u0098\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u00c6\u0001\u00a2\u0006\u0002\u00106J\u0013\u00107\u001a\u00020\u000f2\b\u00108\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00109\u001a\u00020\nH\u00d6\u0001J\t\u0010:\u001a\u00020\u0005H\u00d6\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b(\u0010\u001e\u00a8\u0006;"}, d2={"Lorg/jurassic/server/entity/PaymentFailure;", "", "id", "", "paymentId", "", "realmId", "userId", "bookingDate", "guests", "", "amount", "reason", "Lorg/jurassic/server/entity/FailureReason;", "needsRefund", "", "message", "intuitTid", "createdAt", "Ljava/time/LocalDateTime;", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lorg/jurassic/server/entity/FailureReason;ZLjava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getAmount", "()Ljava/lang/String;", "getBookingDate", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getGuests", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getIntuitTid", "getMessage", "getNeedsRefund", "()Z", "getPaymentId", "getRealmId", "getReason", "()Lorg/jurassic/server/entity/FailureReason;", "getUserId", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lorg/jurassic/server/entity/FailureReason;ZLjava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;)Lorg/jurassic/server/entity/PaymentFailure;", "equals", "other", "hashCode", "toString", "server"})
public final class PaymentFailure {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Nullable
    private final Long id;
    @Column(name="payment_id")
    @Nullable
    private final String paymentId;
    @Column(name="realm_id")
    @Nullable
    private final String realmId;
    @Column(name="user_id")
    @Nullable
    private final Long userId;
    @Column(name="booking_date")
    @Nullable
    private final String bookingDate;
    @Column(name="guests")
    @Nullable
    private final Integer guests;
    @Column(name="amount")
    @Nullable
    private final String amount;
    @Enumerated(value=EnumType.STRING)
    @Column(name="reason", nullable=false)
    @NotNull
    private final FailureReason reason;
    @Column(name="needs_refund", nullable=false)
    private final boolean needsRefund;
    @Column(name="message")
    @Nullable
    private final String message;
    @Column(name="intuit_tid")
    @Nullable
    private final String intuitTid;
    @Column(name="created_at", nullable=false)
    @NotNull
    private final LocalDateTime createdAt;

    public PaymentFailure(@Nullable Long id, @Nullable String paymentId, @Nullable String realmId, @Nullable Long userId, @Nullable String bookingDate, @Nullable Integer guests, @Nullable String amount, @NotNull FailureReason reason, boolean needsRefund, @Nullable String message, @Nullable String intuitTid, @NotNull LocalDateTime createdAt) {
        Intrinsics.checkNotNullParameter((Object)((Object)reason), (String)"reason");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        this.id = id;
        this.paymentId = paymentId;
        this.realmId = realmId;
        this.userId = userId;
        this.bookingDate = bookingDate;
        this.guests = guests;
        this.amount = amount;
        this.reason = reason;
        this.needsRefund = needsRefund;
        this.message = message;
        this.intuitTid = intuitTid;
        this.createdAt = createdAt;
    }

    public /* synthetic */ PaymentFailure(Long l, String string, String string2, Long l2, String string3, Integer n, String string4, FailureReason failureReason, boolean bl, String string5, String string6, LocalDateTime localDateTime, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            l = null;
        }
        if ((n2 & 2) != 0) {
            string = null;
        }
        if ((n2 & 4) != 0) {
            string2 = null;
        }
        if ((n2 & 8) != 0) {
            l2 = null;
        }
        if ((n2 & 0x10) != 0) {
            string3 = null;
        }
        if ((n2 & 0x20) != 0) {
            n = null;
        }
        if ((n2 & 0x40) != 0) {
            string4 = null;
        }
        if ((n2 & 0x80) != 0) {
            failureReason = FailureReason.UNKNOWN;
        }
        if ((n2 & 0x100) != 0) {
            bl = false;
        }
        if ((n2 & 0x200) != 0) {
            string5 = null;
        }
        if ((n2 & 0x400) != 0) {
            string6 = null;
        }
        if ((n2 & 0x800) != 0) {
            LocalDateTime localDateTime2 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime2, (String)"now(...)");
            localDateTime = localDateTime2;
        }
        this(l, string, string2, l2, string3, n, string4, failureReason, bl, string5, string6, localDateTime);
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @Nullable
    public final String getPaymentId() {
        return this.paymentId;
    }

    @Nullable
    public final String getRealmId() {
        return this.realmId;
    }

    @Nullable
    public final Long getUserId() {
        return this.userId;
    }

    @Nullable
    public final String getBookingDate() {
        return this.bookingDate;
    }

    @Nullable
    public final Integer getGuests() {
        return this.guests;
    }

    @Nullable
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final FailureReason getReason() {
        return this.reason;
    }

    public final boolean getNeedsRefund() {
        return this.needsRefund;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getIntuitTid() {
        return this.intuitTid;
    }

    @NotNull
    public final LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    public final Long component1() {
        return this.id;
    }

    @Nullable
    public final String component2() {
        return this.paymentId;
    }

    @Nullable
    public final String component3() {
        return this.realmId;
    }

    @Nullable
    public final Long component4() {
        return this.userId;
    }

    @Nullable
    public final String component5() {
        return this.bookingDate;
    }

    @Nullable
    public final Integer component6() {
        return this.guests;
    }

    @Nullable
    public final String component7() {
        return this.amount;
    }

    @NotNull
    public final FailureReason component8() {
        return this.reason;
    }

    public final boolean component9() {
        return this.needsRefund;
    }

    @Nullable
    public final String component10() {
        return this.message;
    }

    @Nullable
    public final String component11() {
        return this.intuitTid;
    }

    @NotNull
    public final LocalDateTime component12() {
        return this.createdAt;
    }

    @NotNull
    public final PaymentFailure copy(@Nullable Long id, @Nullable String paymentId, @Nullable String realmId, @Nullable Long userId, @Nullable String bookingDate, @Nullable Integer guests, @Nullable String amount, @NotNull FailureReason reason, boolean needsRefund, @Nullable String message, @Nullable String intuitTid, @NotNull LocalDateTime createdAt) {
        Intrinsics.checkNotNullParameter((Object)((Object)reason), (String)"reason");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        return new PaymentFailure(id, paymentId, realmId, userId, bookingDate, guests, amount, reason, needsRefund, message, intuitTid, createdAt);
    }

    public static /* synthetic */ PaymentFailure copy$default(PaymentFailure paymentFailure, Long l, String string, String string2, Long l2, String string3, Integer n, String string4, FailureReason failureReason, boolean bl, String string5, String string6, LocalDateTime localDateTime, int n2, Object object) {
        if ((n2 & 1) != 0) {
            l = paymentFailure.id;
        }
        if ((n2 & 2) != 0) {
            string = paymentFailure.paymentId;
        }
        if ((n2 & 4) != 0) {
            string2 = paymentFailure.realmId;
        }
        if ((n2 & 8) != 0) {
            l2 = paymentFailure.userId;
        }
        if ((n2 & 0x10) != 0) {
            string3 = paymentFailure.bookingDate;
        }
        if ((n2 & 0x20) != 0) {
            n = paymentFailure.guests;
        }
        if ((n2 & 0x40) != 0) {
            string4 = paymentFailure.amount;
        }
        if ((n2 & 0x80) != 0) {
            failureReason = paymentFailure.reason;
        }
        if ((n2 & 0x100) != 0) {
            bl = paymentFailure.needsRefund;
        }
        if ((n2 & 0x200) != 0) {
            string5 = paymentFailure.message;
        }
        if ((n2 & 0x400) != 0) {
            string6 = paymentFailure.intuitTid;
        }
        if ((n2 & 0x800) != 0) {
            localDateTime = paymentFailure.createdAt;
        }
        return paymentFailure.copy(l, string, string2, l2, string3, n, string4, failureReason, bl, string5, string6, localDateTime);
    }

    @NotNull
    public String toString() {
        return "PaymentFailure(id=" + this.id + ", paymentId=" + this.paymentId + ", realmId=" + this.realmId + ", userId=" + this.userId + ", bookingDate=" + this.bookingDate + ", guests=" + this.guests + ", amount=" + this.amount + ", reason=" + this.reason + ", needsRefund=" + this.needsRefund + ", message=" + this.message + ", intuitTid=" + this.intuitTid + ", createdAt=" + this.createdAt + ")";
    }

    public int hashCode() {
        int result2 = this.id == null ? 0 : ((Object)this.id).hashCode();
        result2 = result2 * 31 + (this.paymentId == null ? 0 : this.paymentId.hashCode());
        result2 = result2 * 31 + (this.realmId == null ? 0 : this.realmId.hashCode());
        result2 = result2 * 31 + (this.userId == null ? 0 : ((Object)this.userId).hashCode());
        result2 = result2 * 31 + (this.bookingDate == null ? 0 : this.bookingDate.hashCode());
        result2 = result2 * 31 + (this.guests == null ? 0 : ((Object)this.guests).hashCode());
        result2 = result2 * 31 + (this.amount == null ? 0 : this.amount.hashCode());
        result2 = result2 * 31 + this.reason.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.needsRefund);
        result2 = result2 * 31 + (this.message == null ? 0 : this.message.hashCode());
        result2 = result2 * 31 + (this.intuitTid == null ? 0 : this.intuitTid.hashCode());
        result2 = result2 * 31 + this.createdAt.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentFailure)) {
            return false;
        }
        PaymentFailure paymentFailure = (PaymentFailure)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)paymentFailure.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentId, (Object)paymentFailure.paymentId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.realmId, (Object)paymentFailure.realmId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userId, (Object)paymentFailure.userId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.bookingDate, (Object)paymentFailure.bookingDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.guests, (Object)paymentFailure.guests)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.amount, (Object)paymentFailure.amount)) {
            return false;
        }
        if (this.reason != paymentFailure.reason) {
            return false;
        }
        if (this.needsRefund != paymentFailure.needsRefund) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)paymentFailure.message)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.intuitTid, (Object)paymentFailure.intuitTid)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.createdAt, (Object)paymentFailure.createdAt);
    }

    public PaymentFailure() {
        this(null, null, null, null, null, null, null, null, false, null, null, null, 4095, null);
    }
}

