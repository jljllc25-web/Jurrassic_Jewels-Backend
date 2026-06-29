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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003JM\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r\u00a8\u0006\u001e"}, d2={"Lorg/jurassic/server/dto/QuickBooksOAuthStatus;", "", "isConnected", "", "realmId", "", "lastConnected", "tokenExpiresAt", "needsRefresh", "message", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "()Z", "getLastConnected", "()Ljava/lang/String;", "getMessage", "getNeedsRefresh", "getRealmId", "getTokenExpiresAt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksOAuthStatus {
    private final boolean isConnected;
    @Nullable
    private final String realmId;
    @Nullable
    private final String lastConnected;
    @Nullable
    private final String tokenExpiresAt;
    private final boolean needsRefresh;
    @Nullable
    private final String message;

    public QuickBooksOAuthStatus(boolean isConnected, @Nullable String realmId, @Nullable String lastConnected, @Nullable String tokenExpiresAt, boolean needsRefresh, @Nullable String message) {
        this.isConnected = isConnected;
        this.realmId = realmId;
        this.lastConnected = lastConnected;
        this.tokenExpiresAt = tokenExpiresAt;
        this.needsRefresh = needsRefresh;
        this.message = message;
    }

    public /* synthetic */ QuickBooksOAuthStatus(boolean bl, String string, String string2, String string3, boolean bl2, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = null;
        }
        if ((n & 4) != 0) {
            string2 = null;
        }
        if ((n & 8) != 0) {
            string3 = null;
        }
        if ((n & 0x10) != 0) {
            bl2 = false;
        }
        if ((n & 0x20) != 0) {
            string4 = null;
        }
        this(bl, string, string2, string3, bl2, string4);
    }

    public final boolean isConnected() {
        return this.isConnected;
    }

    @Nullable
    public final String getRealmId() {
        return this.realmId;
    }

    @Nullable
    public final String getLastConnected() {
        return this.lastConnected;
    }

    @Nullable
    public final String getTokenExpiresAt() {
        return this.tokenExpiresAt;
    }

    public final boolean getNeedsRefresh() {
        return this.needsRefresh;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public final boolean component1() {
        return this.isConnected;
    }

    @Nullable
    public final String component2() {
        return this.realmId;
    }

    @Nullable
    public final String component3() {
        return this.lastConnected;
    }

    @Nullable
    public final String component4() {
        return this.tokenExpiresAt;
    }

    public final boolean component5() {
        return this.needsRefresh;
    }

    @Nullable
    public final String component6() {
        return this.message;
    }

    @NotNull
    public final QuickBooksOAuthStatus copy(boolean isConnected, @Nullable String realmId, @Nullable String lastConnected, @Nullable String tokenExpiresAt, boolean needsRefresh, @Nullable String message) {
        return new QuickBooksOAuthStatus(isConnected, realmId, lastConnected, tokenExpiresAt, needsRefresh, message);
    }

    public static /* synthetic */ QuickBooksOAuthStatus copy$default(QuickBooksOAuthStatus quickBooksOAuthStatus, boolean bl, String string, String string2, String string3, boolean bl2, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            bl = quickBooksOAuthStatus.isConnected;
        }
        if ((n & 2) != 0) {
            string = quickBooksOAuthStatus.realmId;
        }
        if ((n & 4) != 0) {
            string2 = quickBooksOAuthStatus.lastConnected;
        }
        if ((n & 8) != 0) {
            string3 = quickBooksOAuthStatus.tokenExpiresAt;
        }
        if ((n & 0x10) != 0) {
            bl2 = quickBooksOAuthStatus.needsRefresh;
        }
        if ((n & 0x20) != 0) {
            string4 = quickBooksOAuthStatus.message;
        }
        return quickBooksOAuthStatus.copy(bl, string, string2, string3, bl2, string4);
    }

    @NotNull
    public String toString() {
        return "QuickBooksOAuthStatus(isConnected=" + this.isConnected + ", realmId=" + this.realmId + ", lastConnected=" + this.lastConnected + ", tokenExpiresAt=" + this.tokenExpiresAt + ", needsRefresh=" + this.needsRefresh + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.isConnected);
        result2 = result2 * 31 + (this.realmId == null ? 0 : this.realmId.hashCode());
        result2 = result2 * 31 + (this.lastConnected == null ? 0 : this.lastConnected.hashCode());
        result2 = result2 * 31 + (this.tokenExpiresAt == null ? 0 : this.tokenExpiresAt.hashCode());
        result2 = result2 * 31 + Boolean.hashCode(this.needsRefresh);
        result2 = result2 * 31 + (this.message == null ? 0 : this.message.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksOAuthStatus)) {
            return false;
        }
        QuickBooksOAuthStatus quickBooksOAuthStatus = (QuickBooksOAuthStatus)other;
        if (this.isConnected != quickBooksOAuthStatus.isConnected) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.realmId, (Object)quickBooksOAuthStatus.realmId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastConnected, (Object)quickBooksOAuthStatus.lastConnected)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tokenExpiresAt, (Object)quickBooksOAuthStatus.tokenExpiresAt)) {
            return false;
        }
        if (this.needsRefresh != quickBooksOAuthStatus.needsRefresh) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)quickBooksOAuthStatus.message);
    }
}

