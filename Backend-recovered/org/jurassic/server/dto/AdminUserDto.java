/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.entity.User;
import org.jurassic.server.entity.UserRole;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 32\u00020\u0001:\u00013Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0012J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0005H\u00c6\u0003J\t\u0010&\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010*\u001a\u00020\u000bH\u00c6\u0003J\t\u0010+\u001a\u00020\rH\u00c6\u0003J\t\u0010,\u001a\u00020\u000fH\u00c6\u0003J\u007f\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010.\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00100\u001a\u000201H\u00d6\u0001J\t\u00102\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0011\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018\u00a8\u00064"}, d2={"Lorg/jurassic/server/dto/AdminUserDto;", "", "id", "", "username", "", "email", "firstName", "lastName", "phoneNumber", "role", "Lorg/jurassic/server/entity/UserRole;", "isActive", "", "createdAt", "Ljava/time/LocalDateTime;", "updatedAt", "bookingCount", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/entity/UserRole;ZLjava/time/LocalDateTime;Ljava/time/LocalDateTime;J)V", "getBookingCount", "()J", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getEmail", "()Ljava/lang/String;", "getFirstName", "getId", "()Z", "getLastName", "getPhoneNumber", "getRole", "()Lorg/jurassic/server/entity/UserRole;", "getUpdatedAt", "getUsername", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "server"})
public final class AdminUserDto {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final long id;
    @NotNull
    private final String username;
    @NotNull
    private final String email;
    @Nullable
    private final String firstName;
    @Nullable
    private final String lastName;
    @Nullable
    private final String phoneNumber;
    @NotNull
    private final UserRole role;
    private final boolean isActive;
    @NotNull
    private final LocalDateTime createdAt;
    @Nullable
    private final LocalDateTime updatedAt;
    private final long bookingCount;

    public AdminUserDto(long id, @NotNull String username, @NotNull String email, @Nullable String firstName, @Nullable String lastName, @Nullable String phoneNumber, @NotNull UserRole role, boolean isActive, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, long bookingCount) {
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)((Object)role), (String)"role");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        this.id = id;
        this.username = username;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.bookingCount = bookingCount;
    }

    public /* synthetic */ AdminUserDto(long l, String string, String string2, String string3, String string4, String string5, UserRole userRole, boolean bl, LocalDateTime localDateTime, LocalDateTime localDateTime2, long l2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x400) != 0) {
            l2 = 0L;
        }
        this(l, string, string2, string3, string4, string5, userRole, bl, localDateTime, localDateTime2, l2);
    }

    public final long getId() {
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

    public final long getBookingCount() {
        return this.bookingCount;
    }

    public final long component1() {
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

    @Nullable
    public final String component4() {
        return this.firstName;
    }

    @Nullable
    public final String component5() {
        return this.lastName;
    }

    @Nullable
    public final String component6() {
        return this.phoneNumber;
    }

    @NotNull
    public final UserRole component7() {
        return this.role;
    }

    public final boolean component8() {
        return this.isActive;
    }

    @NotNull
    public final LocalDateTime component9() {
        return this.createdAt;
    }

    @Nullable
    public final LocalDateTime component10() {
        return this.updatedAt;
    }

    public final long component11() {
        return this.bookingCount;
    }

    @NotNull
    public final AdminUserDto copy(long id, @NotNull String username, @NotNull String email, @Nullable String firstName, @Nullable String lastName, @Nullable String phoneNumber, @NotNull UserRole role, boolean isActive, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt, long bookingCount) {
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)((Object)role), (String)"role");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        return new AdminUserDto(id, username, email, firstName, lastName, phoneNumber, role, isActive, createdAt, updatedAt, bookingCount);
    }

    public static /* synthetic */ AdminUserDto copy$default(AdminUserDto adminUserDto, long l, String string, String string2, String string3, String string4, String string5, UserRole userRole, boolean bl, LocalDateTime localDateTime, LocalDateTime localDateTime2, long l2, int n, Object object) {
        if ((n & 1) != 0) {
            l = adminUserDto.id;
        }
        if ((n & 2) != 0) {
            string = adminUserDto.username;
        }
        if ((n & 4) != 0) {
            string2 = adminUserDto.email;
        }
        if ((n & 8) != 0) {
            string3 = adminUserDto.firstName;
        }
        if ((n & 0x10) != 0) {
            string4 = adminUserDto.lastName;
        }
        if ((n & 0x20) != 0) {
            string5 = adminUserDto.phoneNumber;
        }
        if ((n & 0x40) != 0) {
            userRole = adminUserDto.role;
        }
        if ((n & 0x80) != 0) {
            bl = adminUserDto.isActive;
        }
        if ((n & 0x100) != 0) {
            localDateTime = adminUserDto.createdAt;
        }
        if ((n & 0x200) != 0) {
            localDateTime2 = adminUserDto.updatedAt;
        }
        if ((n & 0x400) != 0) {
            l2 = adminUserDto.bookingCount;
        }
        return adminUserDto.copy(l, string, string2, string3, string4, string5, userRole, bl, localDateTime, localDateTime2, l2);
    }

    @NotNull
    public String toString() {
        return "AdminUserDto(id=" + this.id + ", username=" + this.username + ", email=" + this.email + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", phoneNumber=" + this.phoneNumber + ", role=" + this.role + ", isActive=" + this.isActive + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", bookingCount=" + this.bookingCount + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.id);
        result2 = result2 * 31 + this.username.hashCode();
        result2 = result2 * 31 + this.email.hashCode();
        result2 = result2 * 31 + (this.firstName == null ? 0 : this.firstName.hashCode());
        result2 = result2 * 31 + (this.lastName == null ? 0 : this.lastName.hashCode());
        result2 = result2 * 31 + (this.phoneNumber == null ? 0 : this.phoneNumber.hashCode());
        result2 = result2 * 31 + this.role.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.isActive);
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + (this.updatedAt == null ? 0 : this.updatedAt.hashCode());
        result2 = result2 * 31 + Long.hashCode(this.bookingCount);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdminUserDto)) {
            return false;
        }
        AdminUserDto adminUserDto = (AdminUserDto)other;
        if (this.id != adminUserDto.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.username, (Object)adminUserDto.username)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)adminUserDto.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)adminUserDto.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)adminUserDto.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phoneNumber, (Object)adminUserDto.phoneNumber)) {
            return false;
        }
        if (this.role != adminUserDto.role) {
            return false;
        }
        if (this.isActive != adminUserDto.isActive) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)adminUserDto.createdAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updatedAt, (Object)adminUserDto.updatedAt)) {
            return false;
        }
        return this.bookingCount == adminUserDto.bookingCount;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a8\u0006\t"}, d2={"Lorg/jurassic/server/dto/AdminUserDto$Companion;", "", "()V", "fromUser", "Lorg/jurassic/server/dto/AdminUserDto;", "user", "Lorg/jurassic/server/entity/User;", "bookingCount", "", "server"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AdminUserDto fromUser(@NotNull User user, long bookingCount) {
            Intrinsics.checkNotNullParameter((Object)user, (String)"user");
            Long l = user.getId();
            Intrinsics.checkNotNull((Object)l);
            return new AdminUserDto(l, user.getUsername(), user.getEmail(), user.getFirstName(), user.getLastName(), user.getPhoneNumber(), user.getRole(), user.isActive(), user.getCreatedAt(), user.getUpdatedAt(), bookingCount);
        }

        public static /* synthetic */ AdminUserDto fromUser$default(Companion companion, User user, long l, int n, Object object) {
            if ((n & 2) != 0) {
                l = 0L;
            }
            return companion.fromUser(user, l);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

