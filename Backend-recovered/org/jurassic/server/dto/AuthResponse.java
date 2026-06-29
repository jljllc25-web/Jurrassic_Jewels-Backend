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

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.UserDto;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a"}, d2={"Lorg/jurassic/server/dto/AuthResponse;", "", "token", "", "type", "user", "Lorg/jurassic/server/dto/UserDto;", "refreshToken", "(Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/dto/UserDto;Ljava/lang/String;)V", "getRefreshToken", "()Ljava/lang/String;", "getToken", "getType", "getUser", "()Lorg/jurassic/server/dto/UserDto;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class AuthResponse {
    @NotNull
    private final String token;
    @NotNull
    private final String type;
    @NotNull
    private final UserDto user;
    @Nullable
    private final String refreshToken;

    public AuthResponse(@NotNull String token, @NotNull String type, @NotNull UserDto user, @Nullable String refreshToken) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        this.token = token;
        this.type = type;
        this.user = user;
        this.refreshToken = refreshToken;
    }

    public /* synthetic */ AuthResponse(String string, String string2, UserDto userDto, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = "Bearer";
        }
        if ((n & 8) != 0) {
            string3 = null;
        }
        this(string, string2, userDto, string3);
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final UserDto getUser() {
        return this.user;
    }

    @Nullable
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @NotNull
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @NotNull
    public final UserDto component3() {
        return this.user;
    }

    @Nullable
    public final String component4() {
        return this.refreshToken;
    }

    @NotNull
    public final AuthResponse copy(@NotNull String token, @NotNull String type, @NotNull UserDto user, @Nullable String refreshToken) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        return new AuthResponse(token, type, user, refreshToken);
    }

    public static /* synthetic */ AuthResponse copy$default(AuthResponse authResponse, String string, String string2, UserDto userDto, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = authResponse.token;
        }
        if ((n & 2) != 0) {
            string2 = authResponse.type;
        }
        if ((n & 4) != 0) {
            userDto = authResponse.user;
        }
        if ((n & 8) != 0) {
            string3 = authResponse.refreshToken;
        }
        return authResponse.copy(string, string2, userDto, string3);
    }

    @NotNull
    public String toString() {
        return "AuthResponse(token=" + this.token + ", type=" + this.type + ", user=" + this.user + ", refreshToken=" + this.refreshToken + ")";
    }

    public int hashCode() {
        int result2 = this.token.hashCode();
        result2 = result2 * 31 + this.type.hashCode();
        result2 = result2 * 31 + this.user.hashCode();
        result2 = result2 * 31 + (this.refreshToken == null ? 0 : this.refreshToken.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthResponse)) {
            return false;
        }
        AuthResponse authResponse = (AuthResponse)other;
        if (!Intrinsics.areEqual((Object)this.token, (Object)authResponse.token)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.type, (Object)authResponse.type)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.user, (Object)authResponse.user)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.refreshToken, (Object)authResponse.refreshToken);
    }
}

