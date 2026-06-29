/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.springframework.boot.context.properties.ConfigurationProperties
 */
package org.jurassic.server.config;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix="google.places")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\tH\u00c6\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020\u0005H\u00d6\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e\u00a8\u0006&"}, d2={"Lorg/jurassic/server/config/GooglePlacesConfig;", "", "enabled", "", "apiKey", "", "placeId", "baseUrl", "cacheTtlMinutes", "", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getApiKey", "()Ljava/lang/String;", "setApiKey", "(Ljava/lang/String;)V", "getBaseUrl", "setBaseUrl", "getCacheTtlMinutes", "()J", "setCacheTtlMinutes", "(J)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getPlaceId", "setPlaceId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "server"})
public final class GooglePlacesConfig {
    private boolean enabled;
    @NotNull
    private String apiKey;
    @NotNull
    private String placeId;
    @NotNull
    private String baseUrl;
    private long cacheTtlMinutes;

    public GooglePlacesConfig(boolean enabled, @NotNull String apiKey, @NotNull String placeId, @NotNull String baseUrl, long cacheTtlMinutes) {
        Intrinsics.checkNotNullParameter((Object)apiKey, (String)"apiKey");
        Intrinsics.checkNotNullParameter((Object)placeId, (String)"placeId");
        Intrinsics.checkNotNullParameter((Object)baseUrl, (String)"baseUrl");
        this.enabled = enabled;
        this.apiKey = apiKey;
        this.placeId = placeId;
        this.baseUrl = baseUrl;
        this.cacheTtlMinutes = cacheTtlMinutes;
    }

    public /* synthetic */ GooglePlacesConfig(boolean bl, String string, String string2, String string3, long l, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = true;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        if ((n & 4) != 0) {
            string2 = "";
        }
        if ((n & 8) != 0) {
            string3 = "https://places.googleapis.com/v1";
        }
        if ((n & 0x10) != 0) {
            l = 720L;
        }
        this(bl, string, string2, string3, l);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void setEnabled(boolean bl) {
        this.enabled = bl;
    }

    @NotNull
    public final String getApiKey() {
        return this.apiKey;
    }

    public final void setApiKey(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.apiKey = string;
    }

    @NotNull
    public final String getPlaceId() {
        return this.placeId;
    }

    public final void setPlaceId(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.placeId = string;
    }

    @NotNull
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final void setBaseUrl(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.baseUrl = string;
    }

    public final long getCacheTtlMinutes() {
        return this.cacheTtlMinutes;
    }

    public final void setCacheTtlMinutes(long l) {
        this.cacheTtlMinutes = l;
    }

    public final boolean component1() {
        return this.enabled;
    }

    @NotNull
    public final String component2() {
        return this.apiKey;
    }

    @NotNull
    public final String component3() {
        return this.placeId;
    }

    @NotNull
    public final String component4() {
        return this.baseUrl;
    }

    public final long component5() {
        return this.cacheTtlMinutes;
    }

    @NotNull
    public final GooglePlacesConfig copy(boolean enabled, @NotNull String apiKey, @NotNull String placeId, @NotNull String baseUrl, long cacheTtlMinutes) {
        Intrinsics.checkNotNullParameter((Object)apiKey, (String)"apiKey");
        Intrinsics.checkNotNullParameter((Object)placeId, (String)"placeId");
        Intrinsics.checkNotNullParameter((Object)baseUrl, (String)"baseUrl");
        return new GooglePlacesConfig(enabled, apiKey, placeId, baseUrl, cacheTtlMinutes);
    }

    public static /* synthetic */ GooglePlacesConfig copy$default(GooglePlacesConfig googlePlacesConfig, boolean bl, String string, String string2, String string3, long l, int n, Object object) {
        if ((n & 1) != 0) {
            bl = googlePlacesConfig.enabled;
        }
        if ((n & 2) != 0) {
            string = googlePlacesConfig.apiKey;
        }
        if ((n & 4) != 0) {
            string2 = googlePlacesConfig.placeId;
        }
        if ((n & 8) != 0) {
            string3 = googlePlacesConfig.baseUrl;
        }
        if ((n & 0x10) != 0) {
            l = googlePlacesConfig.cacheTtlMinutes;
        }
        return googlePlacesConfig.copy(bl, string, string2, string3, l);
    }

    @NotNull
    public String toString() {
        return "GooglePlacesConfig(enabled=" + this.enabled + ", apiKey=" + this.apiKey + ", placeId=" + this.placeId + ", baseUrl=" + this.baseUrl + ", cacheTtlMinutes=" + this.cacheTtlMinutes + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.enabled);
        result2 = result2 * 31 + this.apiKey.hashCode();
        result2 = result2 * 31 + this.placeId.hashCode();
        result2 = result2 * 31 + this.baseUrl.hashCode();
        result2 = result2 * 31 + Long.hashCode(this.cacheTtlMinutes);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePlacesConfig)) {
            return false;
        }
        GooglePlacesConfig googlePlacesConfig = (GooglePlacesConfig)other;
        if (this.enabled != googlePlacesConfig.enabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.apiKey, (Object)googlePlacesConfig.apiKey)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.placeId, (Object)googlePlacesConfig.placeId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.baseUrl, (Object)googlePlacesConfig.baseUrl)) {
            return false;
        }
        return this.cacheTtlMinutes == googlePlacesConfig.cacheTtlMinutes;
    }

    public GooglePlacesConfig() {
        this(false, null, null, null, 0L, 31, null);
    }
}

