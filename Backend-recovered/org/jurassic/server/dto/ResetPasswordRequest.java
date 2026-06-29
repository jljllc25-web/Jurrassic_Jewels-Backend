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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lorg/jurassic/server/dto/ResetPasswordRequest;", "", "token", "", "newPassword", "(Ljava/lang/String;Ljava/lang/String;)V", "getNewPassword", "()Ljava/lang/String;", "getToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class ResetPasswordRequest {
    @NotBlank(message="Token is required")
    @NotNull
    private final String token;
    @NotBlank(message="New password is required")
    @NotNull
    private final String newPassword;

    public ResetPasswordRequest(@NotNull String token, @NotNull String newPassword) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)newPassword, (String)"newPassword");
        this.token = token;
        this.newPassword = newPassword;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getNewPassword() {
        return this.newPassword;
    }

    @NotNull
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final String component2() {
        return this.newPassword;
    }

    @NotNull
    public final ResetPasswordRequest copy(@NotNull String token, @NotNull String newPassword) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)newPassword, (String)"newPassword");
        return new ResetPasswordRequest(token, newPassword);
    }

    public static /* synthetic */ ResetPasswordRequest copy$default(ResetPasswordRequest resetPasswordRequest, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = resetPasswordRequest.token;
        }
        if ((n & 2) != 0) {
            string2 = resetPasswordRequest.newPassword;
        }
        return resetPasswordRequest.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "ResetPasswordRequest(token=" + this.token + ", newPassword=" + this.newPassword + ")";
    }

    public int hashCode() {
        int result2 = this.token.hashCode();
        result2 = result2 * 31 + this.newPassword.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResetPasswordRequest)) {
            return false;
        }
        ResetPasswordRequest resetPasswordRequest = (ResetPasswordRequest)other;
        if (!Intrinsics.areEqual((Object)this.token, (Object)resetPasswordRequest.token)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.newPassword, (Object)resetPasswordRequest.newPassword);
    }
}

