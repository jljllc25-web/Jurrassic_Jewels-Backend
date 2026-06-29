/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.EnumType
 *  jakarta.persistence.Enumerated
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.Index
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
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
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.entity.BookingHoldStatus;
import org.jurassic.server.entity.User;

@Entity
@Table(name="booking_holds", indexes={@Index(name="idx_booking_hold_date", columnList="selected_date"), @Index(name="idx_booking_hold_status", columnList="status"), @Index(name="idx_booking_hold_expires", columnList="expires_at")})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0002BS\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0016J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010#\u001a\u00020\bH\u00c6\u0003J\t\u0010$\u001a\u00020\nH\u00c6\u0003J\t\u0010%\u001a\u00020\fH\u00c6\u0003J\t\u0010&\u001a\u00020\u000eH\u00c6\u0003J\t\u0010'\u001a\u00020\u000eH\u00c6\u0003J\t\u0010(\u001a\u00020\u000eH\u00c6\u0003Jb\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u00c6\u0001\u00a2\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010.\u001a\u00020\nH\u00d6\u0001J\t\u0010/\u001a\u000200H\u00d6\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0010\u001a\u00020\u000e8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 \u00a8\u00061"}, d2={"Lorg/jurassic/server/entity/BookingHold;", "", "()V", "id", "", "user", "Lorg/jurassic/server/entity/User;", "selectedDate", "Ljava/time/LocalDate;", "numberOfGuests", "", "status", "Lorg/jurassic/server/entity/BookingHoldStatus;", "expiresAt", "Ljava/time/LocalDateTime;", "createdAt", "updatedAt", "(Ljava/lang/Long;Lorg/jurassic/server/entity/User;Ljava/time/LocalDate;ILorg/jurassic/server/entity/BookingHoldStatus;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getExpiresAt", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNumberOfGuests", "()I", "getSelectedDate", "()Ljava/time/LocalDate;", "getStatus", "()Lorg/jurassic/server/entity/BookingHoldStatus;", "getUpdatedAt", "getUser", "()Lorg/jurassic/server/entity/User;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Long;Lorg/jurassic/server/entity/User;Ljava/time/LocalDate;ILorg/jurassic/server/entity/BookingHoldStatus;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Lorg/jurassic/server/entity/BookingHold;", "equals", "", "other", "hashCode", "toString", "", "server"})
public final class BookingHold {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Nullable
    private final Long id;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id")
    @Nullable
    private final User user;
    @Column(name="selected_date", nullable=false)
    @NotNull
    private final LocalDate selectedDate;
    @Column(name="number_of_guests", nullable=false)
    private final int numberOfGuests;
    @Enumerated(value=EnumType.STRING)
    @Column(name="status", nullable=false)
    @NotNull
    private final BookingHoldStatus status;
    @Column(name="expires_at", nullable=false)
    @NotNull
    private final LocalDateTime expiresAt;
    @Column(name="created_at", nullable=false)
    @NotNull
    private final LocalDateTime createdAt;
    @Column(name="updated_at", nullable=false)
    @NotNull
    private final LocalDateTime updatedAt;

    public BookingHold(@Nullable Long id, @Nullable User user, @NotNull LocalDate selectedDate, int numberOfGuests, @NotNull BookingHoldStatus status, @NotNull LocalDateTime expiresAt, @NotNull LocalDateTime createdAt, @NotNull LocalDateTime updatedAt) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)expiresAt, (String)"expiresAt");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.id = id;
        this.user = user;
        this.selectedDate = selectedDate;
        this.numberOfGuests = numberOfGuests;
        this.status = status;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public /* synthetic */ BookingHold(Long l, User user, LocalDate localDate, int n, BookingHoldStatus bookingHoldStatus, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            l = null;
        }
        if ((n2 & 2) != 0) {
            user = null;
        }
        if ((n2 & 0x10) != 0) {
            bookingHoldStatus = BookingHoldStatus.ACTIVE;
        }
        if ((n2 & 0x40) != 0) {
            LocalDateTime localDateTime4 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime4, (String)"now(...)");
            localDateTime2 = localDateTime4;
        }
        if ((n2 & 0x80) != 0) {
            LocalDateTime localDateTime5 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime5, (String)"now(...)");
            localDateTime3 = localDateTime5;
        }
        this(l, user, localDate, n, bookingHoldStatus, localDateTime, localDateTime2, localDateTime3);
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @Nullable
    public final User getUser() {
        return this.user;
    }

    @NotNull
    public final LocalDate getSelectedDate() {
        return this.selectedDate;
    }

    public final int getNumberOfGuests() {
        return this.numberOfGuests;
    }

    @NotNull
    public final BookingHoldStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final LocalDateTime getExpiresAt() {
        return this.expiresAt;
    }

    @NotNull
    public final LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public BookingHold() {
        LocalDate localDate = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDate, (String)"now(...)");
        LocalDateTime localDateTime = LocalDateTime.now().plusMinutes(5L);
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"plusMinutes(...)");
        LocalDateTime localDateTime2 = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime2, (String)"now(...)");
        LocalDateTime localDateTime3 = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime3, (String)"now(...)");
        this(null, null, localDate, 1, BookingHoldStatus.ACTIVE, localDateTime, localDateTime2, localDateTime3);
    }

    @Nullable
    public final Long component1() {
        return this.id;
    }

    @Nullable
    public final User component2() {
        return this.user;
    }

    @NotNull
    public final LocalDate component3() {
        return this.selectedDate;
    }

    public final int component4() {
        return this.numberOfGuests;
    }

    @NotNull
    public final BookingHoldStatus component5() {
        return this.status;
    }

    @NotNull
    public final LocalDateTime component6() {
        return this.expiresAt;
    }

    @NotNull
    public final LocalDateTime component7() {
        return this.createdAt;
    }

    @NotNull
    public final LocalDateTime component8() {
        return this.updatedAt;
    }

    @NotNull
    public final BookingHold copy(@Nullable Long id, @Nullable User user, @NotNull LocalDate selectedDate, int numberOfGuests, @NotNull BookingHoldStatus status, @NotNull LocalDateTime expiresAt, @NotNull LocalDateTime createdAt, @NotNull LocalDateTime updatedAt) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)expiresAt, (String)"expiresAt");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new BookingHold(id, user, selectedDate, numberOfGuests, status, expiresAt, createdAt, updatedAt);
    }

    public static /* synthetic */ BookingHold copy$default(BookingHold bookingHold, Long l, User user, LocalDate localDate, int n, BookingHoldStatus bookingHoldStatus, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, int n2, Object object) {
        if ((n2 & 1) != 0) {
            l = bookingHold.id;
        }
        if ((n2 & 2) != 0) {
            user = bookingHold.user;
        }
        if ((n2 & 4) != 0) {
            localDate = bookingHold.selectedDate;
        }
        if ((n2 & 8) != 0) {
            n = bookingHold.numberOfGuests;
        }
        if ((n2 & 0x10) != 0) {
            bookingHoldStatus = bookingHold.status;
        }
        if ((n2 & 0x20) != 0) {
            localDateTime = bookingHold.expiresAt;
        }
        if ((n2 & 0x40) != 0) {
            localDateTime2 = bookingHold.createdAt;
        }
        if ((n2 & 0x80) != 0) {
            localDateTime3 = bookingHold.updatedAt;
        }
        return bookingHold.copy(l, user, localDate, n, bookingHoldStatus, localDateTime, localDateTime2, localDateTime3);
    }

    @NotNull
    public String toString() {
        return "BookingHold(id=" + this.id + ", user=" + this.user + ", selectedDate=" + this.selectedDate + ", numberOfGuests=" + this.numberOfGuests + ", status=" + this.status + ", expiresAt=" + this.expiresAt + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public int hashCode() {
        int result2 = this.id == null ? 0 : ((Object)this.id).hashCode();
        result2 = result2 * 31 + (this.user == null ? 0 : this.user.hashCode());
        result2 = result2 * 31 + this.selectedDate.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.numberOfGuests);
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + this.expiresAt.hashCode();
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + this.updatedAt.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingHold)) {
            return false;
        }
        BookingHold bookingHold = (BookingHold)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)bookingHold.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.user, (Object)bookingHold.user)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.selectedDate, (Object)bookingHold.selectedDate)) {
            return false;
        }
        if (this.numberOfGuests != bookingHold.numberOfGuests) {
            return false;
        }
        if (this.status != bookingHold.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.expiresAt, (Object)bookingHold.expiresAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)bookingHold.createdAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)bookingHold.updatedAt);
    }
}

