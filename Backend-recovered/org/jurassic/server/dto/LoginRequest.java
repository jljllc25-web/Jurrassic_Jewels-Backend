/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotBlank
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import jakarta.validation.constraints.NotBlank;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lorg/jurassic/server/dto/LoginRequest;", "", "usernameOrEmail", "", "password", "(Ljava/lang/String;Ljava/lang/String;)V", "getPassword", "()Ljava/lang/String;", "getUsernameOrEmail", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class LoginRequest {
    @NotNull
    private final String usernameOrEmail;
    @NotNull
    private final String password;

    public LoginRequest(@NotBlank(message="Username or email is required") @NotNull String usernameOrEmail, @NotBlank(message="Password is required") @NotNull String password) {
        Intrinsics.checkNotNullParameter((Object)usernameOrEmail, (String)"usernameOrEmail");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        this.usernameOrEmail = usernameOrEmail;
        this.password = password;
    }

    @NotNull
    public final String getUsernameOrEmail() {
        return this.usernameOrEmail;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final String component1() {
        return this.usernameOrEmail;
    }

    @NotNull
    public final String component2() {
        return this.password;
    }

    @NotNull
    public final LoginRequest copy(@NotBlank(message="Username or email is required") @NotNull String usernameOrEmail, @NotBlank(message="Password is required") @NotNull String password) {
        Intrinsics.checkNotNullParameter((Object)usernameOrEmail, (String)"usernameOrEmail");
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        return new LoginRequest(usernameOrEmail, password);
    }

    public static /* synthetic */ LoginRequest copy$default(LoginRequest loginRequest, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = loginRequest.usernameOrEmail;
        }
        if ((n & 2) != 0) {
            string2 = loginRequest.password;
        }
        return loginRequest.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "LoginRequest(usernameOrEmail=" + this.usernameOrEmail + ", password=" + this.password + ")";
    }

    public int hashCode() {
        int result2 = this.usernameOrEmail.hashCode();
        result2 = result2 * 31 + this.password.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginRequest)) {
            return false;
        }
        LoginRequest loginRequest = (LoginRequest)other;
        if (!Intrinsics.areEqual((Object)this.usernameOrEmail, (Object)loginRequest.usernameOrEmail)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.password, (Object)loginRequest.password);
    }
}

