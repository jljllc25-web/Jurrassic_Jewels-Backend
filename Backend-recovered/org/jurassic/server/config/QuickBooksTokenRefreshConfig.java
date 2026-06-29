/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.springframework.boot.context.properties.ConfigurationProperties
 */
package org.jurassic.server.config;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix="quickbooks.token-refresh")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f\u00a8\u0006\u001f"}, d2={"Lorg/jurassic/server/config/QuickBooksTokenRefreshConfig;", "", "enabled", "", "checkIntervalMinutes", "", "proactiveCheckIntervalMinutes", "proactiveThresholdHours", "(ZIII)V", "getCheckIntervalMinutes", "()I", "setCheckIntervalMinutes", "(I)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getProactiveCheckIntervalMinutes", "setProactiveCheckIntervalMinutes", "getProactiveThresholdHours", "setProactiveThresholdHours", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "server"})
public final class QuickBooksTokenRefreshConfig {
    private boolean enabled;
    private int checkIntervalMinutes;
    private int proactiveCheckIntervalMinutes;
    private int proactiveThresholdHours;

    public QuickBooksTokenRefreshConfig(boolean enabled, int checkIntervalMinutes, int proactiveCheckIntervalMinutes, int proactiveThresholdHours) {
        this.enabled = enabled;
        this.checkIntervalMinutes = checkIntervalMinutes;
        this.proactiveCheckIntervalMinutes = proactiveCheckIntervalMinutes;
        this.proactiveThresholdHours = proactiveThresholdHours;
    }

    public /* synthetic */ QuickBooksTokenRefreshConfig(boolean bl, int n, int n2, int n3, int n4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n4 & 1) != 0) {
            bl = true;
        }
        if ((n4 & 2) != 0) {
            n = 30;
        }
        if ((n4 & 4) != 0) {
            n2 = 15;
        }
        if ((n4 & 8) != 0) {
            n3 = 1;
        }
        this(bl, n, n2, n3);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void setEnabled(boolean bl) {
        this.enabled = bl;
    }

    public final int getCheckIntervalMinutes() {
        return this.checkIntervalMinutes;
    }

    public final void setCheckIntervalMinutes(int n) {
        this.checkIntervalMinutes = n;
    }

    public final int getProactiveCheckIntervalMinutes() {
        return this.proactiveCheckIntervalMinutes;
    }

    public final void setProactiveCheckIntervalMinutes(int n) {
        this.proactiveCheckIntervalMinutes = n;
    }

    public final int getProactiveThresholdHours() {
        return this.proactiveThresholdHours;
    }

    public final void setProactiveThresholdHours(int n) {
        this.proactiveThresholdHours = n;
    }

    public final boolean component1() {
        return this.enabled;
    }

    public final int component2() {
        return this.checkIntervalMinutes;
    }

    public final int component3() {
        return this.proactiveCheckIntervalMinutes;
    }

    public final int component4() {
        return this.proactiveThresholdHours;
    }

    @NotNull
    public final QuickBooksTokenRefreshConfig copy(boolean enabled, int checkIntervalMinutes, int proactiveCheckIntervalMinutes, int proactiveThresholdHours) {
        return new QuickBooksTokenRefreshConfig(enabled, checkIntervalMinutes, proactiveCheckIntervalMinutes, proactiveThresholdHours);
    }

    public static /* synthetic */ QuickBooksTokenRefreshConfig copy$default(QuickBooksTokenRefreshConfig quickBooksTokenRefreshConfig, boolean bl, int n, int n2, int n3, int n4, Object object) {
        if ((n4 & 1) != 0) {
            bl = quickBooksTokenRefreshConfig.enabled;
        }
        if ((n4 & 2) != 0) {
            n = quickBooksTokenRefreshConfig.checkIntervalMinutes;
        }
        if ((n4 & 4) != 0) {
            n2 = quickBooksTokenRefreshConfig.proactiveCheckIntervalMinutes;
        }
        if ((n4 & 8) != 0) {
            n3 = quickBooksTokenRefreshConfig.proactiveThresholdHours;
        }
        return quickBooksTokenRefreshConfig.copy(bl, n, n2, n3);
    }

    @NotNull
    public String toString() {
        return "QuickBooksTokenRefreshConfig(enabled=" + this.enabled + ", checkIntervalMinutes=" + this.checkIntervalMinutes + ", proactiveCheckIntervalMinutes=" + this.proactiveCheckIntervalMinutes + ", proactiveThresholdHours=" + this.proactiveThresholdHours + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.enabled);
        result2 = result2 * 31 + Integer.hashCode(this.checkIntervalMinutes);
        result2 = result2 * 31 + Integer.hashCode(this.proactiveCheckIntervalMinutes);
        result2 = result2 * 31 + Integer.hashCode(this.proactiveThresholdHours);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksTokenRefreshConfig)) {
            return false;
        }
        QuickBooksTokenRefreshConfig quickBooksTokenRefreshConfig = (QuickBooksTokenRefreshConfig)other;
        if (this.enabled != quickBooksTokenRefreshConfig.enabled) {
            return false;
        }
        if (this.checkIntervalMinutes != quickBooksTokenRefreshConfig.checkIntervalMinutes) {
            return false;
        }
        if (this.proactiveCheckIntervalMinutes != quickBooksTokenRefreshConfig.proactiveCheckIntervalMinutes) {
            return false;
        }
        return this.proactiveThresholdHours == quickBooksTokenRefreshConfig.proactiveThresholdHours;
    }

    public QuickBooksTokenRefreshConfig() {
        this(false, 0, 0, 0, 15, null);
    }
}

