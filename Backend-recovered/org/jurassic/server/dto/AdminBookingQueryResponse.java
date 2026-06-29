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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0002\u0010\u0014J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010+\u001a\u00020\u0011H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0007H\u00c6\u0003J\t\u00101\u001a\u00020\u0007H\u00c6\u0003J\t\u00102\u001a\u00020\u0007H\u00c6\u0003J\t\u00103\u001a\u00020\u0007H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u00105\u001a\u00020\u0007H\u00c6\u0003J\u00a9\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u00c6\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010:\u001a\u00020;H\u00d6\u0001J\t\u0010<\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\r\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016\u00a8\u0006="}, d2={"Lorg/jurassic/server/dto/AdminBookingQueryResponse;", "", "id", "", "bookingId", "userId", "userFirstName", "", "userLastName", "userEmail", "bookingDate", "confirmationNumber", "queryMessage", "status", "adminResponse", "adminNotes", "createdAt", "Ljava/time/LocalDateTime;", "updatedAt", "respondedAt", "(JJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getAdminNotes", "()Ljava/lang/String;", "getAdminResponse", "getBookingDate", "getBookingId", "()J", "getConfirmationNumber", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getId", "getQueryMessage", "getRespondedAt", "getStatus", "getUpdatedAt", "getUserEmail", "getUserFirstName", "getUserId", "getUserLastName", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class AdminBookingQueryResponse {
    private final long id;
    private final long bookingId;
    private final long userId;
    @NotNull
    private final String userFirstName;
    @NotNull
    private final String userLastName;
    @NotNull
    private final String userEmail;
    @NotNull
    private final String bookingDate;
    @Nullable
    private final String confirmationNumber;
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

    public AdminBookingQueryResponse(long id, long bookingId, long userId, @NotNull String userFirstName, @NotNull String userLastName, @NotNull String userEmail, @NotNull String bookingDate, @Nullable String confirmationNumber, @NotNull String queryMessage, @NotNull String status, @Nullable String adminResponse, @Nullable String adminNotes, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable LocalDateTime respondedAt) {
        Intrinsics.checkNotNullParameter((Object)userFirstName, (String)"userFirstName");
        Intrinsics.checkNotNullParameter((Object)userLastName, (String)"userLastName");
        Intrinsics.checkNotNullParameter((Object)userEmail, (String)"userEmail");
        Intrinsics.checkNotNullParameter((Object)bookingDate, (String)"bookingDate");
        Intrinsics.checkNotNullParameter((Object)queryMessage, (String)"queryMessage");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        this.id = id;
        this.bookingId = bookingId;
        this.userId = userId;
        this.userFirstName = userFirstName;
        this.userLastName = userLastName;
        this.userEmail = userEmail;
        this.bookingDate = bookingDate;
        this.confirmationNumber = confirmationNumber;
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
    public final String getUserFirstName() {
        return this.userFirstName;
    }

    @NotNull
    public final String getUserLastName() {
        return this.userLastName;
    }

    @NotNull
    public final String getUserEmail() {
        return this.userEmail;
    }

    @NotNull
    public final String getBookingDate() {
        return this.bookingDate;
    }

    @Nullable
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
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
        return this.userFirstName;
    }

    @NotNull
    public final String component5() {
        return this.userLastName;
    }

    @NotNull
    public final String component6() {
        return this.userEmail;
    }

    @NotNull
    public final String component7() {
        return this.bookingDate;
    }

    @Nullable
    public final String component8() {
        return this.confirmationNumber;
    }

    @NotNull
    public final String component9() {
        return this.queryMessage;
    }

    @NotNull
    public final String component10() {
        return this.status;
    }

    @Nullable
    public final String component11() {
        return this.adminResponse;
    }

    @Nullable
    public final String component12() {
        return this.adminNotes;
    }

    @NotNull
    public final LocalDateTime component13() {
        return this.createdAt;
    }

    @Nullable
    public final LocalDateTime component14() {
        return this.updatedAt;
    }

    @Nullable
    public final LocalDateTime component15() {
        return this.respondedAt;
    }

    @NotNull
    public final AdminBookingQueryResponse copy(long id, long bookingId, long userId, @NotNull String userFirstName, @NotNull String userLastName, @NotNull String userEmail, @NotNull String bookingDate, @Nullable String confirmationNumber, @NotNull String queryMessage, @NotNull String status, @Nullable String adminResponse, @Nullable String adminNotes, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable LocalDateTime respondedAt) {
        Intrinsics.checkNotNullParameter((Object)userFirstName, (String)"userFirstName");
        Intrinsics.checkNotNullParameter((Object)userLastName, (String)"userLastName");
        Intrinsics.checkNotNullParameter((Object)userEmail, (String)"userEmail");
        Intrinsics.checkNotNullParameter((Object)bookingDate, (String)"bookingDate");
        Intrinsics.checkNotNullParameter((Object)queryMessage, (String)"queryMessage");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        return new AdminBookingQueryResponse(id, bookingId, userId, userFirstName, userLastName, userEmail, bookingDate, confirmationNumber, queryMessage, status, adminResponse, adminNotes, createdAt, updatedAt, respondedAt);
    }

    public static /* synthetic */ AdminBookingQueryResponse copy$default(AdminBookingQueryResponse adminBookingQueryResponse, long l, long l2, long l3, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, int n, Object object) {
        if ((n & 1) != 0) {
            l = adminBookingQueryResponse.id;
        }
        if ((n & 2) != 0) {
            l2 = adminBookingQueryResponse.bookingId;
        }
        if ((n & 4) != 0) {
            l3 = adminBookingQueryResponse.userId;
        }
        if ((n & 8) != 0) {
            string = adminBookingQueryResponse.userFirstName;
        }
        if ((n & 0x10) != 0) {
            string2 = adminBookingQueryResponse.userLastName;
        }
        if ((n & 0x20) != 0) {
            string3 = adminBookingQueryResponse.userEmail;
        }
        if ((n & 0x40) != 0) {
            string4 = adminBookingQueryResponse.bookingDate;
        }
        if ((n & 0x80) != 0) {
            string5 = adminBookingQueryResponse.confirmationNumber;
        }
        if ((n & 0x100) != 0) {
            string6 = adminBookingQueryResponse.queryMessage;
        }
        if ((n & 0x200) != 0) {
            string7 = adminBookingQueryResponse.status;
        }
        if ((n & 0x400) != 0) {
            string8 = adminBookingQueryResponse.adminResponse;
        }
        if ((n & 0x800) != 0) {
            string9 = adminBookingQueryResponse.adminNotes;
        }
        if ((n & 0x1000) != 0) {
            localDateTime = adminBookingQueryResponse.createdAt;
        }
        if ((n & 0x2000) != 0) {
            localDateTime2 = adminBookingQueryResponse.updatedAt;
        }
        if ((n & 0x4000) != 0) {
            localDateTime3 = adminBookingQueryResponse.respondedAt;
        }
        return adminBookingQueryResponse.copy(l, l2, l3, string, string2, string3, string4, string5, string6, string7, string8, string9, localDateTime, localDateTime2, localDateTime3);
    }

    @NotNull
    public String toString() {
        return "AdminBookingQueryResponse(id=" + this.id + ", bookingId=" + this.bookingId + ", userId=" + this.userId + ", userFirstName=" + this.userFirstName + ", userLastName=" + this.userLastName + ", userEmail=" + this.userEmail + ", bookingDate=" + this.bookingDate + ", confirmationNumber=" + this.confirmationNumber + ", queryMessage=" + this.queryMessage + ", status=" + this.status + ", adminResponse=" + this.adminResponse + ", adminNotes=" + this.adminNotes + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", respondedAt=" + this.respondedAt + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.id);
        result2 = result2 * 31 + Long.hashCode(this.bookingId);
        result2 = result2 * 31 + Long.hashCode(this.userId);
        result2 = result2 * 31 + this.userFirstName.hashCode();
        result2 = result2 * 31 + this.userLastName.hashCode();
        result2 = result2 * 31 + this.userEmail.hashCode();
        result2 = result2 * 31 + this.bookingDate.hashCode();
        result2 = result2 * 31 + (this.confirmationNumber == null ? 0 : this.confirmationNumber.hashCode());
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
        if (!(other instanceof AdminBookingQueryResponse)) {
            return false;
        }
        AdminBookingQueryResponse adminBookingQueryResponse = (AdminBookingQueryResponse)other;
        if (this.id != adminBookingQueryResponse.id) {
            return false;
        }
        if (this.bookingId != adminBookingQueryResponse.bookingId) {
            return false;
        }
        if (this.userId != adminBookingQueryResponse.userId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userFirstName, (Object)adminBookingQueryResponse.userFirstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userLastName, (Object)adminBookingQueryResponse.userLastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userEmail, (Object)adminBookingQueryResponse.userEmail)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.bookingDate, (Object)adminBookingQueryResponse.bookingDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.confirmationNumber, (Object)adminBookingQueryResponse.confirmationNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.queryMessage, (Object)adminBookingQueryResponse.queryMessage)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)adminBookingQueryResponse.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.adminResponse, (Object)adminBookingQueryResponse.adminResponse)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.adminNotes, (Object)adminBookingQueryResponse.adminNotes)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)adminBookingQueryResponse.createdAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updatedAt, (Object)adminBookingQueryResponse.updatedAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.respondedAt, (Object)adminBookingQueryResponse.respondedAt);
    }
}

