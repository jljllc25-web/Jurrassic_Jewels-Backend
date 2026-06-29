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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u000eH\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\t\u0010%\u001a\u00020\u0005H\u00c6\u0003J\t\u0010&\u001a\u00020\u0005H\u00c6\u0003J\t\u0010'\u001a\u00020\u0005H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010+\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0089\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u00c6\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00101\u001a\u000202H\u00d6\u0001J\t\u00103\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016\u00a8\u00064"}, d2={"Lorg/jurassic/server/dto/EnquiryResponse;", "", "id", "", "firstName", "", "lastName", "email", "phone", "country", "message", "status", "adminNotes", "createdAt", "Ljava/time/LocalDateTime;", "updatedAt", "respondedAt", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getAdminNotes", "()Ljava/lang/String;", "getCountry", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getEmail", "getFirstName", "getId", "()J", "getLastName", "getMessage", "getPhone", "getRespondedAt", "getStatus", "getUpdatedAt", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class EnquiryResponse {
    private final long id;
    @NotNull
    private final String firstName;
    @NotNull
    private final String lastName;
    @NotNull
    private final String email;
    @NotNull
    private final String phone;
    @NotNull
    private final String country;
    @Nullable
    private final String message;
    @NotNull
    private final String status;
    @Nullable
    private final String adminNotes;
    @NotNull
    private final LocalDateTime createdAt;
    @Nullable
    private final LocalDateTime updatedAt;
    @Nullable
    private final LocalDateTime respondedAt;

    public EnquiryResponse(long id, @NotNull String firstName, @NotNull String lastName, @NotNull String email, @NotNull String phone, @NotNull String country, @Nullable String message, @NotNull String status, @Nullable String adminNotes, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable LocalDateTime respondedAt) {
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)country, (String)"country");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.country = country;
        this.message = message;
        this.status = status;
        this.adminNotes = adminNotes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.respondedAt = respondedAt;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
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

    @NotNull
    public final String component2() {
        return this.firstName;
    }

    @NotNull
    public final String component3() {
        return this.lastName;
    }

    @NotNull
    public final String component4() {
        return this.email;
    }

    @NotNull
    public final String component5() {
        return this.phone;
    }

    @NotNull
    public final String component6() {
        return this.country;
    }

    @Nullable
    public final String component7() {
        return this.message;
    }

    @NotNull
    public final String component8() {
        return this.status;
    }

    @Nullable
    public final String component9() {
        return this.adminNotes;
    }

    @NotNull
    public final LocalDateTime component10() {
        return this.createdAt;
    }

    @Nullable
    public final LocalDateTime component11() {
        return this.updatedAt;
    }

    @Nullable
    public final LocalDateTime component12() {
        return this.respondedAt;
    }

    @NotNull
    public final EnquiryResponse copy(long id, @NotNull String firstName, @NotNull String lastName, @NotNull String email, @NotNull String phone, @NotNull String country, @Nullable String message, @NotNull String status, @Nullable String adminNotes, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable LocalDateTime respondedAt) {
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)country, (String)"country");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        return new EnquiryResponse(id, firstName, lastName, email, phone, country, message, status, adminNotes, createdAt, updatedAt, respondedAt);
    }

    public static /* synthetic */ EnquiryResponse copy$default(EnquiryResponse enquiryResponse, long l, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, int n, Object object) {
        if ((n & 1) != 0) {
            l = enquiryResponse.id;
        }
        if ((n & 2) != 0) {
            string = enquiryResponse.firstName;
        }
        if ((n & 4) != 0) {
            string2 = enquiryResponse.lastName;
        }
        if ((n & 8) != 0) {
            string3 = enquiryResponse.email;
        }
        if ((n & 0x10) != 0) {
            string4 = enquiryResponse.phone;
        }
        if ((n & 0x20) != 0) {
            string5 = enquiryResponse.country;
        }
        if ((n & 0x40) != 0) {
            string6 = enquiryResponse.message;
        }
        if ((n & 0x80) != 0) {
            string7 = enquiryResponse.status;
        }
        if ((n & 0x100) != 0) {
            string8 = enquiryResponse.adminNotes;
        }
        if ((n & 0x200) != 0) {
            localDateTime = enquiryResponse.createdAt;
        }
        if ((n & 0x400) != 0) {
            localDateTime2 = enquiryResponse.updatedAt;
        }
        if ((n & 0x800) != 0) {
            localDateTime3 = enquiryResponse.respondedAt;
        }
        return enquiryResponse.copy(l, string, string2, string3, string4, string5, string6, string7, string8, localDateTime, localDateTime2, localDateTime3);
    }

    @NotNull
    public String toString() {
        return "EnquiryResponse(id=" + this.id + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", email=" + this.email + ", phone=" + this.phone + ", country=" + this.country + ", message=" + this.message + ", status=" + this.status + ", adminNotes=" + this.adminNotes + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", respondedAt=" + this.respondedAt + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.id);
        result2 = result2 * 31 + this.firstName.hashCode();
        result2 = result2 * 31 + this.lastName.hashCode();
        result2 = result2 * 31 + this.email.hashCode();
        result2 = result2 * 31 + this.phone.hashCode();
        result2 = result2 * 31 + this.country.hashCode();
        result2 = result2 * 31 + (this.message == null ? 0 : this.message.hashCode());
        result2 = result2 * 31 + this.status.hashCode();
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
        if (!(other instanceof EnquiryResponse)) {
            return false;
        }
        EnquiryResponse enquiryResponse = (EnquiryResponse)other;
        if (this.id != enquiryResponse.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)enquiryResponse.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)enquiryResponse.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)enquiryResponse.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)enquiryResponse.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)enquiryResponse.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)enquiryResponse.message)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)enquiryResponse.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.adminNotes, (Object)enquiryResponse.adminNotes)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)enquiryResponse.createdAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updatedAt, (Object)enquiryResponse.updatedAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.respondedAt, (Object)enquiryResponse.respondedAt);
    }
}

