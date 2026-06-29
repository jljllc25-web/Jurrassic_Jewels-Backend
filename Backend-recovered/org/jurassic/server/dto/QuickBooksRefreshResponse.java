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
import org.jurassic.server.dto.QuickBooksOAuthStatus;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lorg/jurassic/server/dto/QuickBooksRefreshResponse;", "", "success", "", "message", "", "status", "Lorg/jurassic/server/dto/QuickBooksOAuthStatus;", "(ZLjava/lang/String;Lorg/jurassic/server/dto/QuickBooksOAuthStatus;)V", "getMessage", "()Ljava/lang/String;", "getStatus", "()Lorg/jurassic/server/dto/QuickBooksOAuthStatus;", "getSuccess", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksRefreshResponse {
    private final boolean success;
    @NotNull
    private final String message;
    @Nullable
    private final QuickBooksOAuthStatus status;

    public QuickBooksRefreshResponse(boolean success, @NotNull String message, @Nullable QuickBooksOAuthStatus status) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.success = success;
        this.message = message;
        this.status = status;
    }

    public /* synthetic */ QuickBooksRefreshResponse(boolean bl, String string, QuickBooksOAuthStatus quickBooksOAuthStatus, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            quickBooksOAuthStatus = null;
        }
        this(bl, string, quickBooksOAuthStatus);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final QuickBooksOAuthStatus getStatus() {
        return this.status;
    }

    public final boolean component1() {
        return this.success;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @Nullable
    public final QuickBooksOAuthStatus component3() {
        return this.status;
    }

    @NotNull
    public final QuickBooksRefreshResponse copy(boolean success, @NotNull String message, @Nullable QuickBooksOAuthStatus status) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new QuickBooksRefreshResponse(success, message, status);
    }

    public static /* synthetic */ QuickBooksRefreshResponse copy$default(QuickBooksRefreshResponse quickBooksRefreshResponse, boolean bl, String string, QuickBooksOAuthStatus quickBooksOAuthStatus, int n, Object object) {
        if ((n & 1) != 0) {
            bl = quickBooksRefreshResponse.success;
        }
        if ((n & 2) != 0) {
            string = quickBooksRefreshResponse.message;
        }
        if ((n & 4) != 0) {
            quickBooksOAuthStatus = quickBooksRefreshResponse.status;
        }
        return quickBooksRefreshResponse.copy(bl, string, quickBooksOAuthStatus);
    }

    @NotNull
    public String toString() {
        return "QuickBooksRefreshResponse(success=" + this.success + ", message=" + this.message + ", status=" + this.status + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.success);
        result2 = result2 * 31 + this.message.hashCode();
        result2 = result2 * 31 + (this.status == null ? 0 : this.status.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksRefreshResponse)) {
            return false;
        }
        QuickBooksRefreshResponse quickBooksRefreshResponse = (QuickBooksRefreshResponse)other;
        if (this.success != quickBooksRefreshResponse.success) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)quickBooksRefreshResponse.message)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.status, (Object)quickBooksRefreshResponse.status);
    }
}

