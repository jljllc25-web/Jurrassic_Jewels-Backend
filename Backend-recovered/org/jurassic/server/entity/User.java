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
 *  jakarta.validation.constraints.Size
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
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.entity.UserRole;

@Entity
@Table(name="users")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0002B\u0093\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0002\u0010\u0015J\u0010\u0010-\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJ\t\u0010.\u001a\u00020\u0011H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\t\u00102\u001a\u00020\u0006H\u00c6\u0003J\t\u00103\u001a\u00020\u0006H\u00c6\u0003J\t\u00104\u001a\u00020\u0006H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u00108\u001a\u00020\rH\u00c6\u0003J\t\u00109\u001a\u00020\u000fH\u00c6\u0003J\u009e\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u00c6\u0001\u00a2\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\u000f2\b\u0010=\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010>\u001a\u00020?H\u00d6\u0001J\t\u0010@\u001a\u00020\u0006H\u00d6\u0001R\u0016\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u001e\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\"R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R \u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\"R \u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010(R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0017R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019\u00a8\u0006A"}, d2={"Lorg/jurassic/server/entity/User;", "", "()V", "id", "", "username", "", "email", "password", "firstName", "lastName", "phoneNumber", "role", "Lorg/jurassic/server/entity/UserRole;", "isActive", "", "createdAt", "Ljava/time/LocalDateTime;", "updatedAt", "refreshToken", "refreshTokenExpiry", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/entity/UserRole;ZLjava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getEmail", "()Ljava/lang/String;", "getFirstName", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Z", "getLastName", "getPassword", "setPassword", "(Ljava/lang/String;)V", "getPhoneNumber", "getRefreshToken", "setRefreshToken", "getRefreshTokenExpiry", "setRefreshTokenExpiry", "(Ljava/time/LocalDateTime;)V", "getRole", "()Lorg/jurassic/server/entity/UserRole;", "getUpdatedAt", "getUsername", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/entity/UserRole;ZLjava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/lang/String;Ljava/time/LocalDateTime;)Lorg/jurassic/server/entity/User;", "equals", "other", "hashCode", "", "toString", "server"})
public final class User {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Nullable
    private final Long id;
    @Column(unique=true, nullable=false)
    @NotNull
    private final String username;
    @Column(unique=true, nullable=false)
    @NotNull
    private final String email;
    @Column(nullable=false)
    @NotNull
    private String password;
    @Column(name="first_name")
    @Nullable
    private final String firstName;
    @Column(name="last_name")
    @Nullable
    private final String lastName;
    @Column(name="phone_number", nullable=true)
    @Nullable
    private final String phoneNumber;
    @Enumerated(value=EnumType.STRING)
    @Column(nullable=false)
    @NotNull
    private final UserRole role;
    @Column(name="is_active", nullable=false)
    private final boolean isActive;
    @Column(name="created_at", nullable=false)
    @NotNull
    private final LocalDateTime createdAt;
    @Column(name="updated_at")
    @Nullable
    private final LocalDateTime updatedAt;
    @Column(name="refresh_token")
    @Nullable
    private String refreshToken;
    @Column(name="refresh_token_expiry")
    @Nullable
    private LocalDateTime refreshTokenExpiry;

    public User(@Nullable Long id, @NotBlank(message="Username is required") @Size(message="Username must be between 3 and 50 characters", min=3, max=50) @NotNull String username, @NotBlank(message="Email is required") @Email(message="Email should be valid") @NotNull String email, @NotNull String password, @Nullable String firstName, @Nullable String lastName, @Nullable String phoneNumber, @NotNull UserRole role, boolean isActive, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable String refreshToken, @Nullable LocalDateTime refreshTokenExpiry) {
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        Intrinsics.checkNotNullParameter((Object)((Object)role), (String)"role");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.refreshToken = refreshToken;
        this.refreshTokenExpiry = refreshTokenExpiry;
    }

    public /* synthetic */ User(Long l, String string, String string2, String string3, String string4, String string5, String string6, UserRole userRole, boolean bl, LocalDateTime localDateTime, LocalDateTime localDateTime2, String string7, LocalDateTime localDateTime3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            l = null;
        }
        if ((n & 0x10) != 0) {
            string4 = null;
        }
        if ((n & 0x20) != 0) {
            string5 = null;
        }
        if ((n & 0x40) != 0) {
            string6 = null;
        }
        if ((n & 0x80) != 0) {
            userRole = UserRole.USER;
        }
        if ((n & 0x100) != 0) {
            bl = true;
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
            string7 = null;
        }
        if ((n & 0x1000) != 0) {
            localDateTime3 = null;
        }
        this(l, string, string2, string3, string4, string5, string6, userRole, bl, localDateTime, localDateTime2, string7, localDateTime3);
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    public final void setPassword(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.password = string;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @NotNull
    public final UserRole getRole() {
        return this.role;
    }

    public final boolean isActive() {
        return this.isActive;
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
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final void setRefreshToken(@Nullable String string) {
        this.refreshToken = string;
    }

    @Nullable
    public final LocalDateTime getRefreshTokenExpiry() {
        return this.refreshTokenExpiry;
    }

    public final void setRefreshTokenExpiry(@Nullable LocalDateTime localDateTime) {
        this.refreshTokenExpiry = localDateTime;
    }

    public User() {
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        this(null, "", "", "", null, null, null, UserRole.USER, true, localDateTime, null, null, null);
    }

    @Nullable
    public final Long component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.username;
    }

    @NotNull
    public final String component3() {
        return this.email;
    }

    @NotNull
    public final String component4() {
        return this.password;
    }

    @Nullable
    public final String component5() {
        return this.firstName;
    }

    @Nullable
    public final String component6() {
        return this.lastName;
    }

    @Nullable
    public final String component7() {
        return this.phoneNumber;
    }

    @NotNull
    public final UserRole component8() {
        return this.role;
    }

    public final boolean component9() {
        return this.isActive;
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
    public final String component12() {
        return this.refreshToken;
    }

    @Nullable
    public final LocalDateTime component13() {
        return this.refreshTokenExpiry;
    }

    @NotNull
    public final User copy(@Nullable Long id, @NotBlank(message="Username is required") @Size(message="Username must be between 3 and 50 characters", min=3, max=50) @NotNull String username, @NotBlank(message="Email is required") @Email(message="Email should be valid") @NotNull String email, @NotNull String password, @Nullable String firstName, @Nullable String lastName, @Nullable String phoneNumber, @NotNull UserRole role, boolean isActive, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, @Nullable String refreshToken, @Nullable LocalDateTime refreshTokenExpiry) {
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        Intrinsics.checkNotNullParameter((Object)((Object)role), (String)"role");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        return new User(id, username, email, password, firstName, lastName, phoneNumber, role, isActive, createdAt, updatedAt, refreshToken, refreshTokenExpiry);
    }

    public static /* synthetic */ User copy$default(User user, Long l, String string, String string2, String string3, String string4, String string5, String string6, UserRole userRole, boolean bl, LocalDateTime localDateTime, LocalDateTime localDateTime2, String string7, LocalDateTime localDateTime3, int n, Object object) {
        if ((n & 1) != 0) {
            l = user.id;
        }
        if ((n & 2) != 0) {
            string = user.username;
        }
        if ((n & 4) != 0) {
            string2 = user.email;
        }
        if ((n & 8) != 0) {
            string3 = user.password;
        }
        if ((n & 0x10) != 0) {
            string4 = user.firstName;
        }
        if ((n & 0x20) != 0) {
            string5 = user.lastName;
        }
        if ((n & 0x40) != 0) {
            string6 = user.phoneNumber;
        }
        if ((n & 0x80) != 0) {
            userRole = user.role;
        }
        if ((n & 0x100) != 0) {
            bl = user.isActive;
        }
        if ((n & 0x200) != 0) {
            localDateTime = user.createdAt;
        }
        if ((n & 0x400) != 0) {
            localDateTime2 = user.updatedAt;
        }
        if ((n & 0x800) != 0) {
            string7 = user.refreshToken;
        }
        if ((n & 0x1000) != 0) {
            localDateTime3 = user.refreshTokenExpiry;
        }
        return user.copy(l, string, string2, string3, string4, string5, string6, userRole, bl, localDateTime, localDateTime2, string7, localDateTime3);
    }

    @NotNull
    public String toString() {
        return "User(id=" + this.id + ", username=" + this.username + ", email=" + this.email + ", password=" + this.password + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", phoneNumber=" + this.phoneNumber + ", role=" + this.role + ", isActive=" + this.isActive + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", refreshToken=" + this.refreshToken + ", refreshTokenExpiry=" + this.refreshTokenExpiry + ")";
    }

    public int hashCode() {
        int result2 = this.id == null ? 0 : ((Object)this.id).hashCode();
        result2 = result2 * 31 + this.username.hashCode();
        result2 = result2 * 31 + this.email.hashCode();
        result2 = result2 * 31 + this.password.hashCode();
        result2 = result2 * 31 + (this.firstName == null ? 0 : this.firstName.hashCode());
        result2 = result2 * 31 + (this.lastName == null ? 0 : this.lastName.hashCode());
        result2 = result2 * 31 + (this.phoneNumber == null ? 0 : this.phoneNumber.hashCode());
        result2 = result2 * 31 + this.role.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.isActive);
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + (this.updatedAt == null ? 0 : this.updatedAt.hashCode());
        result2 = result2 * 31 + (this.refreshToken == null ? 0 : this.refreshToken.hashCode());
        result2 = result2 * 31 + (this.refreshTokenExpiry == null ? 0 : this.refreshTokenExpiry.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof User)) {
            return false;
        }
        User user = (User)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)user.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.username, (Object)user.username)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)user.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.password, (Object)user.password)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)user.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)user.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phoneNumber, (Object)user.phoneNumber)) {
            return false;
        }
        if (this.role != user.role) {
            return false;
        }
        if (this.isActive != user.isActive) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)user.createdAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updatedAt, (Object)user.updatedAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.refreshToken, (Object)user.refreshToken)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.refreshTokenExpiry, (Object)user.refreshTokenExpiry);
    }
}

