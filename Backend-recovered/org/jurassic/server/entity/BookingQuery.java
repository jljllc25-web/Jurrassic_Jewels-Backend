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
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
 *  jakarta.persistence.Table
 *  jakarta.validation.constraints.NotBlank
 *  jakarta.validation.constraints.NotNull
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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.entity.Booking;
import org.jurassic.server.entity.BookingQueryStatus;
import org.jurassic.server.entity.User;

@Entity
@Table(name="booking_queries")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0002Bw\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010%\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\t\u0010)\u001a\u00020\nH\u00c6\u0003J\t\u0010*\u001a\u00020\fH\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\t\u0010-\u001a\u00020\u0010H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u0080\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u00c6\u0001\u00a2\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00104\u001a\u000205H\u00d6\u0001J\t\u00106\u001a\u00020\nH\u00d6\u0001R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$\u00a8\u00067"}, d2={"Lorg/jurassic/server/entity/BookingQuery;", "", "()V", "id", "", "booking", "Lorg/jurassic/server/entity/Booking;", "user", "Lorg/jurassic/server/entity/User;", "queryMessage", "", "status", "Lorg/jurassic/server/entity/BookingQueryStatus;", "adminResponse", "adminNotes", "createdAt", "Ljava/time/LocalDateTime;", "updatedAt", "respondedAt", "(Ljava/lang/Long;Lorg/jurassic/server/entity/Booking;Lorg/jurassic/server/entity/User;Ljava/lang/String;Lorg/jurassic/server/entity/BookingQueryStatus;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getAdminNotes", "()Ljava/lang/String;", "getAdminResponse", "getBooking", "()Lorg/jurassic/server/entity/Booking;", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getQueryMessage", "getRespondedAt", "getStatus", "()Lorg/jurassic/server/entity/BookingQueryStatus;", "getUpdatedAt", "getUser", "()Lorg/jurassic/server/entity/User;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Lorg/jurassic/server/entity/Booking;Lorg/jurassic/server/entity/User;Ljava/lang/String;Lorg/jurassic/server/entity/BookingQueryStatus;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Lorg/jurassic/server/entity/BookingQuery;", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class BookingQuery {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Nullable
    private final Long id;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="booking_id", nullable=false)
    @Nullable
    private final Booking booking;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", nullable=false)
    @Nullable
    private final User user;
    @Column(name="query_message", nullable=false, columnDefinition="TEXT")
    @NotNull
    private final String queryMessage;
    @Enumerated(value=EnumType.STRING)
    @Column(nullable=false)
    @NotNull
    private final BookingQueryStatus status;
    @Column(name="admin_response", columnDefinition="TEXT")
    @Nullable
    private final String adminResponse;
    @Column(name="admin_notes", columnDefinition="TEXT")
    @Nullable
    private final String adminNotes;
    @Column(name="created_at", nullable=false)
    @NotNull
    private final LocalDateTime createdAt;
    @Column(name="updated_at")
    @Nullable
    private final LocalDateTime updatedAt;
    @Column(name="responded_at")
    @Nullable
    private final LocalDateTime respondedAt;

    public BookingQuery(@Nullable Long id, @jakarta.validation.constraints.NotNull(message="Booking is required") @Nullable Booking booking, @jakarta.validation.constraints.NotNull(message="User is required") @Nullable User user, @NotBlank(message="Query message is required") @NotNull String queryMessage, @NotNull BookingQueryStatus status, @Nullable String adminResponse, @Nullable String adminNotes, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable LocalDateTime respondedAt) {
        Intrinsics.checkNotNullParameter((Object)queryMessage, (String)"queryMessage");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        this.id = id;
        this.booking = booking;
        this.user = user;
        this.queryMessage = queryMessage;
        this.status = status;
        this.adminResponse = adminResponse;
        this.adminNotes = adminNotes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.respondedAt = respondedAt;
    }

    public /* synthetic */ BookingQuery(Long l, Booking booking, User user, String string, BookingQueryStatus bookingQueryStatus, String string2, String string3, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            l = null;
        }
        if ((n & 2) != 0) {
            booking = null;
        }
        if ((n & 4) != 0) {
            user = null;
        }
        if ((n & 8) != 0) {
            string = "";
        }
        if ((n & 0x10) != 0) {
            bookingQueryStatus = BookingQueryStatus.NEW;
        }
        if ((n & 0x20) != 0) {
            string2 = null;
        }
        if ((n & 0x40) != 0) {
            string3 = null;
        }
        if ((n & 0x80) != 0) {
            LocalDateTime localDateTime4 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime4, (String)"now(...)");
            localDateTime = localDateTime4;
        }
        if ((n & 0x100) != 0) {
            localDateTime2 = null;
        }
        if ((n & 0x200) != 0) {
            localDateTime3 = null;
        }
        this(l, booking, user, string, bookingQueryStatus, string2, string3, localDateTime, localDateTime2, localDateTime3);
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @Nullable
    public final Booking getBooking() {
        return this.booking;
    }

    @Nullable
    public final User getUser() {
        return this.user;
    }

    @NotNull
    public final String getQueryMessage() {
        return this.queryMessage;
    }

    @NotNull
    public final BookingQueryStatus getStatus() {
        return this.status;
    }

    @Nullable
    public final String getAdminResponse() {
        return this.adminResponse;
    }

    @Nullable
    public final String getAdminNotes() {
        return this.adminNotes;
    }

    @NotNull
    public final LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    public final LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    public final LocalDateTime getRespondedAt() {
        return this.respondedAt;
    }

    public BookingQuery() {
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        this(null, null, null, "", BookingQueryStatus.NEW, null, null, localDateTime, null, null);
    }

    @Nullable
    public final Long component1() {
        return this.id;
    }

    @Nullable
    public final Booking component2() {
        return this.booking;
    }

    @Nullable
    public final User component3() {
        return this.user;
    }

    @NotNull
    public final String component4() {
        return this.queryMessage;
    }

    @NotNull
    public final BookingQueryStatus component5() {
        return this.status;
    }

    @Nullable
    public final String component6() {
        return this.adminResponse;
    }

    @Nullable
    public final String component7() {
        return this.adminNotes;
    }

    @NotNull
    public final LocalDateTime component8() {
        return this.createdAt;
    }

    @Nullable
    public final LocalDateTime component9() {
        return this.updatedAt;
    }

    @Nullable
    public final LocalDateTime component10() {
        return this.respondedAt;
    }

    @NotNull
    public final BookingQuery copy(@Nullable Long id, @jakarta.validation.constraints.NotNull(message="Booking is required") @Nullable Booking booking, @jakarta.validation.constraints.NotNull(message="User is required") @Nullable User user, @NotBlank(message="Query message is required") @NotNull String queryMessage, @NotNull BookingQueryStatus status, @Nullable String adminResponse, @Nullable String adminNotes, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable LocalDateTime respondedAt) {
        Intrinsics.checkNotNullParameter((Object)queryMessage, (String)"queryMessage");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        return new BookingQuery(id, booking, user, queryMessage, status, adminResponse, adminNotes, createdAt, updatedAt, respondedAt);
    }

    public static /* synthetic */ BookingQuery copy$default(BookingQuery bookingQuery, Long l, Booking booking, User user, String string, BookingQueryStatus bookingQueryStatus, String string2, String string3, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, int n, Object object) {
        if ((n & 1) != 0) {
            l = bookingQuery.id;
        }
        if ((n & 2) != 0) {
            booking = bookingQuery.booking;
        }
        if ((n & 4) != 0) {
            user = bookingQuery.user;
        }
        if ((n & 8) != 0) {
            string = bookingQuery.queryMessage;
        }
        if ((n & 0x10) != 0) {
            bookingQueryStatus = bookingQuery.status;
        }
        if ((n & 0x20) != 0) {
            string2 = bookingQuery.adminResponse;
        }
        if ((n & 0x40) != 0) {
            string3 = bookingQuery.adminNotes;
        }
        if ((n & 0x80) != 0) {
            localDateTime = bookingQuery.createdAt;
        }
        if ((n & 0x100) != 0) {
            localDateTime2 = bookingQuery.updatedAt;
        }
        if ((n & 0x200) != 0) {
            localDateTime3 = bookingQuery.respondedAt;
        }
        return bookingQuery.copy(l, booking, user, string, bookingQueryStatus, string2, string3, localDateTime, localDateTime2, localDateTime3);
    }

    @NotNull
    public String toString() {
        return "BookingQuery(id=" + this.id + ", booking=" + this.booking + ", user=" + this.user + ", queryMessage=" + this.queryMessage + ", status=" + this.status + ", adminResponse=" + this.adminResponse + ", adminNotes=" + this.adminNotes + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", respondedAt=" + this.respondedAt + ")";
    }

    public int hashCode() {
        int result2 = this.id == null ? 0 : ((Object)this.id).hashCode();
        result2 = result2 * 31 + (this.booking == null ? 0 : this.booking.hashCode());
        result2 = result2 * 31 + (this.user == null ? 0 : this.user.hashCode());
        result2 = result2 * 31 + this.queryMessage.hashCode();
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + (this.adminResponse == null ? 0 : this.adminResponse.hashCode());
        result2 = result2 * 31 + (this.adminNotes == null ? 0 : this.adminNotes.hashCode());
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + (this.updatedAt == null ? 0 : this.updatedAt.hashCode());
        result2 = result2 * 31 + (this.respondedAt == null ? 0 : this.respondedAt.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingQuery)) {
            return false;
        }
        BookingQuery bookingQuery = (BookingQuery)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)bookingQuery.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.booking, (Object)bookingQuery.booking)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.user, (Object)bookingQuery.user)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.queryMessage, (Object)bookingQuery.queryMessage)) {
            return false;
        }
        if (this.status != bookingQuery.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.adminResponse, (Object)bookingQuery.adminResponse)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.adminNotes, (Object)bookingQuery.adminNotes)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)bookingQuery.createdAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updatedAt, (Object)bookingQuery.updatedAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.respondedAt, (Object)bookingQuery.respondedAt);
    }
}

