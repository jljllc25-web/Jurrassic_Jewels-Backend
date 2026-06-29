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

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010%\u001a\u00020\fH\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fH\u00c6\u0003Ju\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fH\u00c6\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010+\u001a\u00020,H\u00d6\u0001J\t\u0010-\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014\u00a8\u0006."}, d2={"Lorg/jurassic/server/dto/BookingQueryResponse;", "", "id", "", "bookingId", "userId", "queryMessage", "", "status", "adminResponse", "adminNotes", "createdAt", "Ljava/time/LocalDateTime;", "updatedAt", "respondedAt", "(JJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getAdminNotes", "()Ljava/lang/String;", "getAdminResponse", "getBookingId", "()J", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getId", "getQueryMessage", "getRespondedAt", "getStatus", "getUpdatedAt", "getUserId", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class BookingQueryResponse {
    private final long id;
    private final long bookingId;
    private final long userId;
    @NotNull
    private final String queryMessage;
    @NotNull
    private final String status;
    @Nullable
    private final String adminResponse;
    @Nullable
    private final String adminNotes;
    @NotNull
    private final LocalDateTime createdAt;
    @Nullable
    private final LocalDateTime updatedAt;
    @Nullable
    private final LocalDateTime respondedAt;

    public BookingQueryResponse(long id, long bookingId, long userId, @NotNull String queryMessage, @NotNull String status, @Nullable String adminResponse, @Nullable String adminNotes, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable LocalDateTime respondedAt) {
        Intrinsics.checkNotNullParameter((Object)queryMessage, (String)"queryMessage");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        this.id = id;
        this.bookingId = bookingId;
        this.userId = userId;
        this.queryMessage = queryMessage;
        this.status = status;
        this.adminResponse = adminResponse;
        this.adminNotes = adminNotes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.respondedAt = respondedAt;
    }

    public final long getId() {
        return this.id;
    }

    public final long getBookingId() {
        return this.bookingId;
    }

    public final long getUserId() {
        return this.userId;
    }

    @NotNull
    public final String getQueryMessage() {
        return this.queryMessage;
    }

    @NotNull
    public final String getStatus() {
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

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.bookingId;
    }

    public final long component3() {
        return this.userId;
    }

    @NotNull
    public final String component4() {
        return this.queryMessage;
    }

    @NotNull
    public final String component5() {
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
    public final BookingQueryResponse copy(long id, long bookingId, long userId, @NotNull String queryMessage, @NotNull String status, @Nullable String adminResponse, @Nullable String adminNotes, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable LocalDateTime respondedAt) {
        Intrinsics.checkNotNullParameter((Object)queryMessage, (String)"queryMessage");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        return new BookingQueryResponse(id, bookingId, userId, queryMessage, status, adminResponse, adminNotes, createdAt, updatedAt, respondedAt);
    }

    public static /* synthetic */ BookingQueryResponse copy$default(BookingQueryResponse bookingQueryResponse, long l, long l2, long l3, String string, String string2, String string3, String string4, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, int n, Object object) {
        if ((n & 1) != 0) {
            l = bookingQueryResponse.id;
        }
        if ((n & 2) != 0) {
            l2 = bookingQueryResponse.bookingId;
        }
        if ((n & 4) != 0) {
            l3 = bookingQueryResponse.userId;
        }
        if ((n & 8) != 0) {
            string = bookingQueryResponse.queryMessage;
        }
        if ((n & 0x10) != 0) {
            string2 = bookingQueryResponse.status;
        }
        if ((n & 0x20) != 0) {
            string3 = bookingQueryResponse.adminResponse;
        }
        if ((n & 0x40) != 0) {
            string4 = bookingQueryResponse.adminNotes;
        }
        if ((n & 0x80) != 0) {
            localDateTime = bookingQueryResponse.createdAt;
        }
        if ((n & 0x100) != 0) {
            localDateTime2 = bookingQueryResponse.updatedAt;
        }
        if ((n & 0x200) != 0) {
            localDateTime3 = bookingQueryResponse.respondedAt;
        }
        return bookingQueryResponse.copy(l, l2, l3, string, string2, string3, string4, localDateTime, localDateTime2, localDateTime3);
    }

    @NotNull
    public String toString() {
        return "BookingQueryResponse(id=" + this.id + ", bookingId=" + this.bookingId + ", userId=" + this.userId + ", queryMessage=" + this.queryMessage + ", status=" + this.status + ", adminResponse=" + this.adminResponse + ", adminNotes=" + this.adminNotes + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", respondedAt=" + this.respondedAt + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.id);
        result2 = result2 * 31 + Long.hashCode(this.bookingId);
        result2 = result2 * 31 + Long.hashCode(this.userId);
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
        if (!(other instanceof BookingQueryResponse)) {
            return false;
        }
        BookingQueryResponse bookingQueryResponse = (BookingQueryResponse)other;
        if (this.id != bookingQueryResponse.id) {
            return false;
        }
        if (this.bookingId != bookingQueryResponse.bookingId) {
            return false;
        }
        if (this.userId != bookingQueryResponse.userId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.queryMessage, (Object)bookingQueryResponse.queryMessage)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)bookingQueryResponse.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.adminResponse, (Object)bookingQueryResponse.adminResponse)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.adminNotes, (Object)bookingQueryResponse.adminNotes)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)bookingQueryResponse.createdAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updatedAt, (Object)bookingQueryResponse.updatedAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.respondedAt, (Object)bookingQueryResponse.respondedAt);
    }
}

