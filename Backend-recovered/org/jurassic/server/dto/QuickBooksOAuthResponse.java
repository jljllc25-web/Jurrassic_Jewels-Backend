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

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lorg/jurassic/server/dto/QuickBooksOAuthResponse;", "", "success", "", "message", "", "realmId", "accessToken", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getMessage", "getRealmId", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksOAuthResponse {
    private final boolean success;
    @NotNull
    private final String message;
    @Nullable
    private final String realmId;
    @Nullable
    private final String accessToken;

    public QuickBooksOAuthResponse(boolean success, @NotNull String message, @Nullable String realmId, @Nullable String accessToken) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.success = success;
        this.message = message;
        this.realmId = realmId;
        this.accessToken = accessToken;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getRealmId() {
        return this.realmId;
    }

    @Nullable
    public final String getAccessToken() {
        return this.accessToken;
    }

    public final boolean component1() {
        return this.success;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @Nullable
    public final String component3() {
        return this.realmId;
    }

    @Nullable
    public final String component4() {
        return this.accessToken;
    }

    @NotNull
    public final QuickBooksOAuthResponse copy(boolean success, @NotNull String message, @Nullable String realmId, @Nullable String accessToken) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new QuickBooksOAuthResponse(success, message, realmId, accessToken);
    }

    public static /* synthetic */ QuickBooksOAuthResponse copy$default(QuickBooksOAuthResponse quickBooksOAuthResponse, boolean bl, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            bl = quickBooksOAuthResponse.success;
        }
        if ((n & 2) != 0) {
            string = quickBooksOAuthResponse.message;
        }
        if ((n & 4) != 0) {
            string2 = quickBooksOAuthResponse.realmId;
        }
        if ((n & 8) != 0) {
            string3 = quickBooksOAuthResponse.accessToken;
        }
        return quickBooksOAuthResponse.copy(bl, string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "QuickBooksOAuthResponse(success=" + this.success + ", message=" + this.message + ", realmId=" + this.realmId + ", accessToken=" + this.accessToken + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.success);
        result2 = result2 * 31 + this.message.hashCode();
        result2 = result2 * 31 + (this.realmId == null ? 0 : this.realmId.hashCode());
        result2 = result2 * 31 + (this.accessToken == null ? 0 : this.accessToken.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksOAuthResponse)) {
            return false;
        }
        QuickBooksOAuthResponse quickBooksOAuthResponse = (QuickBooksOAuthResponse)other;
        if (this.success != quickBooksOAuthResponse.success) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)quickBooksOAuthResponse.message)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.realmId, (Object)quickBooksOAuthResponse.realmId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.accessToken, (Object)quickBooksOAuthResponse.accessToken);
    }
}

