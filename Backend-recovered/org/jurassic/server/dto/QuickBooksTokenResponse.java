/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JA\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001c"}, d2={"Lorg/jurassic/server/dto/QuickBooksTokenResponse;", "", "accessToken", "", "refreshToken", "expiresIn", "", "tokenType", "error", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getError", "getExpiresIn", "()I", "getRefreshToken", "getTokenType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "server"})
public final class QuickBooksTokenResponse {
    @Nullable
    private final String accessToken;
    @Nullable
    private final String refreshToken;
    private final int expiresIn;
    @NotNull
    private final String tokenType;
    @Nullable
    private final String error;

    public QuickBooksTokenResponse(@JsonProperty(value="access_token") @Nullable String accessToken, @JsonProperty(value="refresh_token") @Nullable String refreshToken, @JsonProperty(value="expires_in") int expiresIn, @JsonProperty(value="token_type") @NotNull String tokenType, @Nullable String error) {
        Intrinsics.checkNotNullParameter((Object)tokenType, (String)"tokenType");
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.expiresIn = expiresIn;
        this.tokenType = tokenType;
        this.error = error;
    }

    public /* synthetic */ QuickBooksTokenResponse(String string, String string2, int n, String string3, String string4, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 8) != 0) {
            string3 = "bearer";
        }
        if ((n2 & 0x10) != 0) {
            string4 = null;
        }
        this(string, string2, n, string3, string4);
    }

    @Nullable
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final int getExpiresIn() {
        return this.expiresIn;
    }

    @NotNull
    public final String getTokenType() {
        return this.tokenType;
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @Nullable
    public final String component1() {
        return this.accessToken;
    }

    @Nullable
    public final String component2() {
        return this.refreshToken;
    }

    public final int component3() {
        return this.expiresIn;
    }

    @NotNull
    public final String component4() {
        return this.tokenType;
    }

    @Nullable
    public final String component5() {
        return this.error;
    }

    @NotNull
    public final QuickBooksTokenResponse copy(@JsonProperty(value="access_token") @Nullable String accessToken, @JsonProperty(value="refresh_token") @Nullable String refreshToken, @JsonProperty(value="expires_in") int expiresIn, @JsonProperty(value="token_type") @NotNull String tokenType, @Nullable String error) {
        Intrinsics.checkNotNullParameter((Object)tokenType, (String)"tokenType");
        return new QuickBooksTokenResponse(accessToken, refreshToken, expiresIn, tokenType, error);
    }

    public static /* synthetic */ QuickBooksTokenResponse copy$default(QuickBooksTokenResponse quickBooksTokenResponse, String string, String string2, int n, String string3, String string4, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = quickBooksTokenResponse.accessToken;
        }
        if ((n2 & 2) != 0) {
            string2 = quickBooksTokenResponse.refreshToken;
        }
        if ((n2 & 4) != 0) {
            n = quickBooksTokenResponse.expiresIn;
        }
        if ((n2 & 8) != 0) {
            string3 = quickBooksTokenResponse.tokenType;
        }
        if ((n2 & 0x10) != 0) {
            string4 = quickBooksTokenResponse.error;
        }
        return quickBooksTokenResponse.copy(string, string2, n, string3, string4);
    }

    @NotNull
    public String toString() {
        return "QuickBooksTokenResponse(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", expiresIn=" + this.expiresIn + ", tokenType=" + this.tokenType + ", error=" + this.error + ")";
    }

    public int hashCode() {
        int result2 = this.accessToken == null ? 0 : this.accessToken.hashCode();
        result2 = result2 * 31 + (this.refreshToken == null ? 0 : this.refreshToken.hashCode());
        result2 = result2 * 31 + Integer.hashCode(this.expiresIn);
        result2 = result2 * 31 + this.tokenType.hashCode();
        result2 = result2 * 31 + (this.error == null ? 0 : this.error.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksTokenResponse)) {
            return false;
        }
        QuickBooksTokenResponse quickBooksTokenResponse = (QuickBooksTokenResponse)other;
        if (!Intrinsics.areEqual((Object)this.accessToken, (Object)quickBooksTokenResponse.accessToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.refreshToken, (Object)quickBooksTokenResponse.refreshToken)) {
            return false;
        }
        if (this.expiresIn != quickBooksTokenResponse.expiresIn) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tokenType, (Object)quickBooksTokenResponse.tokenType)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.error, (Object)quickBooksTokenResponse.error);
    }
}

