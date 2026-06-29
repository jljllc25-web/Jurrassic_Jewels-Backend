/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.Email
 *  jakarta.validation.constraints.NotBlank
 *  jakarta.validation.constraints.Size
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003JI\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001e"}, d2={"Lorg/jurassic/server/dto/RegisterRequest;", "", "username", "", "email", "password", "firstName", "lastName", "phoneNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getFirstName", "getLastName", "getPassword", "getPhoneNumber", "getUsername", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class RegisterRequest {
    @NotNull
    private final String username;
    @NotNull
    private final String email;
    @NotNull
    private final String password;
    @Nullable
    private final String firstName;
    @Nullable
    private final String lastName;
    @NotNull
    private final String phoneNumber;

    public RegisterRequest(@NotBlank(message="Username is required") @Size(message="Username must be between 3 and 50 characters", min=3, max=50) @NotNull String username, @NotBlank(message="Email is required") @Email(message="Email should be valid") @NotNull String email, @NotBlank(message="Password is required") @Size(message="Password must be at least 6 characters", min=6) @NotNull String password, @Nullable String firstName, @Nullable String lastName, @NotBlank(message="Phone number is required") @NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        Intrinsics.checkNotNullParameter((Object)phoneNumber, (String)"phoneNumber");
        this.username = username;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }

    public /* synthetic */ RegisterRequest(String string, String string2, String string3, String string4, String string5, String string6, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            string5 = null;
        }
        this(string, string2, string3, string4, string5, string6);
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

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @NotNull
    public final String component1() {
        return this.username;
    }

    @NotNull
    public final String component2() {
        return this.email;
    }

    @NotNull
    public final String component3() {
        return this.password;
    }

    @Nullable
    public final String component4() {
        return this.firstName;
    }

    @Nullable
    public final String component5() {
        return this.lastName;
    }

    @NotNull
    public final String component6() {
        return this.phoneNumber;
    }

    @NotNull
    public final RegisterRequest copy(@NotBlank(message="Username is required") @Size(message="Username must be between 3 and 50 characters", min=3, max=50) @NotNull String username, @NotBlank(message="Email is required") @Email(message="Email should be valid") @NotNull String email, @NotBlank(message="Password is required") @Size(message="Password must be at least 6 characters", min=6) @NotNull String password, @Nullable String firstName, @Nullable String lastName, @NotBlank(message="Phone number is required") @NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        Intrinsics.checkNotNullParameter((Object)phoneNumber, (String)"phoneNumber");
        return new RegisterRequest(username, email, password, firstName, lastName, phoneNumber);
    }

    public static /* synthetic */ RegisterRequest copy$default(RegisterRequest registerRequest, String string, String string2, String string3, String string4, String string5, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = registerRequest.username;
        }
        if ((n & 2) != 0) {
            string2 = registerRequest.email;
        }
        if ((n & 4) != 0) {
            string3 = registerRequest.password;
        }
        if ((n & 8) != 0) {
            string4 = registerRequest.firstName;
        }
        if ((n & 0x10) != 0) {
            string5 = registerRequest.lastName;
        }
        if ((n & 0x20) != 0) {
            string6 = registerRequest.phoneNumber;
        }
        return registerRequest.copy(string, string2, string3, string4, string5, string6);
    }

    @NotNull
    public String toString() {
        return "RegisterRequest(username=" + this.username + ", email=" + this.email + ", password=" + this.password + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", phoneNumber=" + this.phoneNumber + ")";
    }

    public int hashCode() {
        int result2 = this.username.hashCode();
        result2 = result2 * 31 + this.email.hashCode();
        result2 = result2 * 31 + this.password.hashCode();
        result2 = result2 * 31 + (this.firstName == null ? 0 : this.firstName.hashCode());
        result2 = result2 * 31 + (this.lastName == null ? 0 : this.lastName.hashCode());
        result2 = result2 * 31 + this.phoneNumber.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterRequest)) {
            return false;
        }
        RegisterRequest registerRequest = (RegisterRequest)other;
        if (!Intrinsics.areEqual((Object)this.username, (Object)registerRequest.username)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)registerRequest.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.password, (Object)registerRequest.password)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)registerRequest.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)registerRequest.lastName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.phoneNumber, (Object)registerRequest.phoneNumber);
    }
}

