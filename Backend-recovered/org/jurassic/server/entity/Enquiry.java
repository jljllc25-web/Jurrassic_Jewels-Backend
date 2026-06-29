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
 *  jakarta.validation.constraints.Email
 *  jakarta.validation.constraints.NotBlank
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
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.entity.EnquiryStatus;

@Entity
@Table(name="enquiries")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0002B\u0087\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006\u0012\b\b\u0003\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010%\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJ\t\u0010&\u001a\u00020\u0010H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\t\u0010)\u001a\u00020\u0006H\u00c6\u0003J\t\u0010*\u001a\u00020\u0006H\u00c6\u0003J\t\u0010+\u001a\u00020\u0006H\u00c6\u0003J\t\u0010,\u001a\u00020\u0006H\u00c6\u0003J\t\u0010-\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010/\u001a\u00020\rH\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u0090\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u00c6\u0001\u00a2\u0006\u0002\u00102J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00106\u001a\u000207H\u00d6\u0001J\t\u00108\u001a\u00020\u0006H\u00d6\u0001R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0016\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018\u00a8\u00069"}, d2={"Lorg/jurassic/server/entity/Enquiry;", "", "()V", "id", "", "firstName", "", "lastName", "email", "phone", "country", "message", "status", "Lorg/jurassic/server/entity/EnquiryStatus;", "adminNotes", "createdAt", "Ljava/time/LocalDateTime;", "updatedAt", "respondedAt", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/entity/EnquiryStatus;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getAdminNotes", "()Ljava/lang/String;", "getCountry", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getEmail", "getFirstName", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastName", "getMessage", "getPhone", "getRespondedAt", "getStatus", "()Lorg/jurassic/server/entity/EnquiryStatus;", "getUpdatedAt", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/entity/EnquiryStatus;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Lorg/jurassic/server/entity/Enquiry;", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class Enquiry {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Nullable
    private final Long id;
    @Column(name="first_name", nullable=false)
    @NotNull
    private final String firstName;
    @Column(name="last_name", nullable=false)
    @NotNull
    private final String lastName;
    @Column(nullable=false)
    @NotNull
    private final String email;
    @Column(nullable=false)
    @NotNull
    private final String phone;
    @Column(nullable=false)
    @NotNull
    private final String country;
    @Column(name="message", columnDefinition="TEXT")
    @Nullable
    private final String message;
    @Enumerated(value=EnumType.STRING)
    @Column(nullable=false)
    @NotNull
    private final EnquiryStatus status;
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

    public Enquiry(@Nullable Long id, @NotBlank(message="First name is required") @NotNull String firstName, @NotBlank(message="Last name is required") @NotNull String lastName, @NotBlank(message="Email is required") @Email(message="Email should be valid") @NotNull String email, @NotBlank(message="Phone number is required") @NotNull String phone, @NotNull String country, @Nullable String message, @NotNull EnquiryStatus status, @Nullable String adminNotes, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable LocalDateTime respondedAt) {
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)country, (String)"country");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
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

    public /* synthetic */ Enquiry(Long l, String string, String string2, String string3, String string4, String string5, String string6, EnquiryStatus enquiryStatus, String string7, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            l = null;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        if ((n & 4) != 0) {
            string2 = "";
        }
        if ((n & 8) != 0) {
            string3 = "";
        }
        if ((n & 0x10) != 0) {
            string4 = "";
        }
        if ((n & 0x20) != 0) {
            string5 = "";
        }
        if ((n & 0x40) != 0) {
            string6 = null;
        }
        if ((n & 0x80) != 0) {
            enquiryStatus = EnquiryStatus.NEW;
        }
        if ((n & 0x100) != 0) {
            string7 = null;
        }
        if ((n & 0x200) != 0) {
            LocalDateTime localDateTime4 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime4, (String)"now(...)");
            localDateTime = localDateTime4;
        }
        if ((n & 0x400) != 0) {
            localDateTime2 = null;
        }
        if ((n & 0x800) != 0) {
            localDateTime3 = null;
        }
        this(l, string, string2, string3, string4, string5, string6, enquiryStatus, string7, localDateTime, localDateTime2, localDateTime3);
    }

    @Nullable
    public final Long getId() {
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
    public final EnquiryStatus getStatus() {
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

    public Enquiry() {
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        this(null, "", "", "", "", "", null, EnquiryStatus.NEW, null, localDateTime, null, null);
    }

    @Nullable
    public final Long component1() {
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
    public final EnquiryStatus component8() {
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
    public final Enquiry copy(@Nullable Long id, @NotBlank(message="First name is required") @NotNull String firstName, @NotBlank(message="Last name is required") @NotNull String lastName, @NotBlank(message="Email is required") @Email(message="Email should be valid") @NotNull String email, @NotBlank(message="Phone number is required") @NotNull String phone, @NotNull String country, @Nullable String message, @NotNull EnquiryStatus status, @Nullable String adminNotes, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable LocalDateTime respondedAt) {
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)country, (String)"country");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        return new Enquiry(id, firstName, lastName, email, phone, country, message, status, adminNotes, createdAt, updatedAt, respondedAt);
    }

    public static /* synthetic */ Enquiry copy$default(Enquiry enquiry, Long l, String string, String string2, String string3, String string4, String string5, String string6, EnquiryStatus enquiryStatus, String string7, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, int n, Object object) {
        if ((n & 1) != 0) {
            l = enquiry.id;
        }
        if ((n & 2) != 0) {
            string = enquiry.firstName;
        }
        if ((n & 4) != 0) {
            string2 = enquiry.lastName;
        }
        if ((n & 8) != 0) {
            string3 = enquiry.email;
        }
        if ((n & 0x10) != 0) {
            string4 = enquiry.phone;
        }
        if ((n & 0x20) != 0) {
            string5 = enquiry.country;
        }
        if ((n & 0x40) != 0) {
            string6 = enquiry.message;
        }
        if ((n & 0x80) != 0) {
            enquiryStatus = enquiry.status;
        }
        if ((n & 0x100) != 0) {
            string7 = enquiry.adminNotes;
        }
        if ((n & 0x200) != 0) {
            localDateTime = enquiry.createdAt;
        }
        if ((n & 0x400) != 0) {
            localDateTime2 = enquiry.updatedAt;
        }
        if ((n & 0x800) != 0) {
            localDateTime3 = enquiry.respondedAt;
        }
        return enquiry.copy(l, string, string2, string3, string4, string5, string6, enquiryStatus, string7, localDateTime, localDateTime2, localDateTime3);
    }

    @NotNull
    public String toString() {
        return "Enquiry(id=" + this.id + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", email=" + this.email + ", phone=" + this.phone + ", country=" + this.country + ", message=" + this.message + ", status=" + this.status + ", adminNotes=" + this.adminNotes + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", respondedAt=" + this.respondedAt + ")";
    }

    public int hashCode() {
        int result2 = this.id == null ? 0 : ((Object)this.id).hashCode();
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
        if (!(other instanceof Enquiry)) {
            return false;
        }
        Enquiry enquiry = (Enquiry)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)enquiry.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)enquiry.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)enquiry.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)enquiry.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)enquiry.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)enquiry.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)enquiry.message)) {
            return false;
        }
        if (this.status != enquiry.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.adminNotes, (Object)enquiry.adminNotes)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)enquiry.createdAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updatedAt, (Object)enquiry.updatedAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.respondedAt, (Object)enquiry.respondedAt);
    }
}

