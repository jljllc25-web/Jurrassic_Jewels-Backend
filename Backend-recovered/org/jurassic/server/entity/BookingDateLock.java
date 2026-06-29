/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.Index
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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity
@Table(name="booking_date_locks", indexes={@Index(name="idx_booking_date_lock_date", columnList="lock_date", unique=true)})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0002B-\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u0014\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0016\u001a\u00020\bH\u00c6\u0003J8\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006 "}, d2={"Lorg/jurassic/server/entity/BookingDateLock;", "", "()V", "id", "", "lockDate", "Ljava/time/LocalDate;", "createdAt", "Ljava/time/LocalDateTime;", "updatedAt", "(Ljava/lang/Long;Ljava/time/LocalDate;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLockDate", "()Ljava/time/LocalDate;", "getUpdatedAt", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/time/LocalDate;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Lorg/jurassic/server/entity/BookingDateLock;", "equals", "", "other", "hashCode", "", "toString", "", "server"})
public final class BookingDateLock {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Nullable
    private final Long id;
    @Column(name="lock_date", unique=true, nullable=false)
    @NotNull
    private final LocalDate lockDate;
    @Column(name="created_at", nullable=false)
    @NotNull
    private final LocalDateTime createdAt;
    @Column(name="updated_at", nullable=false)
    @NotNull
    private final LocalDateTime updatedAt;

    public BookingDateLock(@Nullable Long id, @NotNull LocalDate lockDate, @NotNull LocalDateTime createdAt, @NotNull LocalDateTime updatedAt) {
        Intrinsics.checkNotNullParameter((Object)lockDate, (String)"lockDate");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.id = id;
        this.lockDate = lockDate;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public /* synthetic */ BookingDateLock(Long l, LocalDate localDate, LocalDateTime localDateTime, LocalDateTime localDateTime2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            l = null;
        }
        if ((n & 4) != 0) {
            LocalDateTime localDateTime3 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime3, (String)"now(...)");
            localDateTime = localDateTime3;
        }
        if ((n & 8) != 0) {
            LocalDateTime localDateTime4 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime4, (String)"now(...)");
            localDateTime2 = localDateTime4;
        }
        this(l, localDate, localDateTime, localDateTime2);
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @NotNull
    public final LocalDate getLockDate() {
        return this.lockDate;
    }

    @NotNull
    public final LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public BookingDateLock() {
        LocalDate localDate = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDate, (String)"now(...)");
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        LocalDateTime localDateTime2 = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime2, (String)"now(...)");
        this(null, localDate, localDateTime, localDateTime2);
    }

    @Nullable
    public final Long component1() {
        return this.id;
    }

    @NotNull
    public final LocalDate component2() {
        return this.lockDate;
    }

    @NotNull
    public final LocalDateTime component3() {
        return this.createdAt;
    }

    @NotNull
    public final LocalDateTime component4() {
        return this.updatedAt;
    }

    @NotNull
    public final BookingDateLock copy(@Nullable Long id, @NotNull LocalDate lockDate, @NotNull LocalDateTime createdAt, @NotNull LocalDateTime updatedAt) {
        Intrinsics.checkNotNullParameter((Object)lockDate, (String)"lockDate");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new BookingDateLock(id, lockDate, createdAt, updatedAt);
    }

    public static /* synthetic */ BookingDateLock copy$default(BookingDateLock bookingDateLock, Long l, LocalDate localDate, LocalDateTime localDateTime, LocalDateTime localDateTime2, int n, Object object) {
        if ((n & 1) != 0) {
            l = bookingDateLock.id;
        }
        if ((n & 2) != 0) {
            localDate = bookingDateLock.lockDate;
        }
        if ((n & 4) != 0) {
            localDateTime = bookingDateLock.createdAt;
        }
        if ((n & 8) != 0) {
            localDateTime2 = bookingDateLock.updatedAt;
        }
        return bookingDateLock.copy(l, localDate, localDateTime, localDateTime2);
    }

    @NotNull
    public String toString() {
        return "BookingDateLock(id=" + this.id + ", lockDate=" + this.lockDate + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public int hashCode() {
        int result2 = this.id == null ? 0 : ((Object)this.id).hashCode();
        result2 = result2 * 31 + this.lockDate.hashCode();
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + this.updatedAt.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingDateLock)) {
            return false;
        }
        BookingDateLock bookingDateLock = (BookingDateLock)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)bookingDateLock.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lockDate, (Object)bookingDateLock.lockDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)bookingDateLock.createdAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)bookingDateLock.updatedAt);
    }
}

