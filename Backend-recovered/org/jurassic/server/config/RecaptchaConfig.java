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
 *  org.springframework.context.annotation.Configuration
 */
package org.jurassic.server.config;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix="recaptcha")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0005H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\b\u001a\u00020\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006\""}, d2={"Lorg/jurassic/server/config/RecaptchaConfig;", "", "enabled", "", "secretKey", "", "minimumScore", "", "enforceAction", "(ZLjava/lang/String;DZ)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getEnforceAction", "setEnforceAction", "getMinimumScore", "()D", "setMinimumScore", "(D)V", "getSecretKey", "()Ljava/lang/String;", "setSecretKey", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "server"})
public class RecaptchaConfig {
    private boolean enabled;
    @NotNull
    private String secretKey;
    private double minimumScore;
    private boolean enforceAction;

    public RecaptchaConfig(boolean enabled, @NotNull String secretKey, double minimumScore, boolean enforceAction) {
        Intrinsics.checkNotNullParameter((Object)secretKey, (String)"secretKey");
        this.enabled = enabled;
        this.secretKey = secretKey;
        this.minimumScore = minimumScore;
        this.enforceAction = enforceAction;
    }

    public /* synthetic */ RecaptchaConfig(boolean bl, String string, double d, boolean bl2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        if ((n & 4) != 0) {
            d = 0.5;
        }
        if ((n & 8) != 0) {
            bl2 = false;
        }
        this(bl, string, d, bl2);
    }

    public boolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean bl) {
        this.enabled = bl;
    }

    @NotNull
    public String getSecretKey() {
        return this.secretKey;
    }

    public void setSecretKey(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.secretKey = string;
    }

    public double getMinimumScore() {
        return this.minimumScore;
    }

    public void setMinimumScore(double d) {
        this.minimumScore = d;
    }

    public boolean getEnforceAction() {
        return this.enforceAction;
    }

    public void setEnforceAction(boolean bl) {
        this.enforceAction = bl;
    }

    public final boolean component1() {
        return this.getEnabled();
    }

    @NotNull
    public final String component2() {
        return this.getSecretKey();
    }

    public final double component3() {
        return this.getMinimumScore();
    }

    public final boolean component4() {
        return this.getEnforceAction();
    }

    @NotNull
    public final RecaptchaConfig copy(boolean enabled, @NotNull String secretKey, double minimumScore, boolean enforceAction) {
        Intrinsics.checkNotNullParameter((Object)secretKey, (String)"secretKey");
        return new RecaptchaConfig(enabled, secretKey, minimumScore, enforceAction);
    }

    public static /* synthetic */ RecaptchaConfig copy$default(RecaptchaConfig recaptchaConfig, boolean bl, String string, double d, boolean bl2, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((n & 1) != 0) {
            bl = recaptchaConfig.getEnabled();
        }
        if ((n & 2) != 0) {
            string = recaptchaConfig.getSecretKey();
        }
        if ((n & 4) != 0) {
            d = recaptchaConfig.getMinimumScore();
        }
        if ((n & 8) != 0) {
            bl2 = recaptchaConfig.getEnforceAction();
        }
        return recaptchaConfig.copy(bl, string, d, bl2);
    }

    @NotNull
    public String toString() {
        return "RecaptchaConfig(enabled=" + this.getEnabled() + ", secretKey=" + this.getSecretKey() + ", minimumScore=" + this.getMinimumScore() + ", enforceAction=" + this.getEnforceAction() + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.getEnabled());
        result2 = result2 * 31 + this.getSecretKey().hashCode();
        result2 = result2 * 31 + Double.hashCode(this.getMinimumScore());
        result2 = result2 * 31 + Boolean.hashCode(this.getEnforceAction());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecaptchaConfig)) {
            return false;
        }
        RecaptchaConfig recaptchaConfig = (RecaptchaConfig)other;
        if (this.getEnabled() != recaptchaConfig.getEnabled()) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.getSecretKey(), (Object)recaptchaConfig.getSecretKey())) {
            return false;
        }
        if (Double.compare(this.getMinimumScore(), recaptchaConfig.getMinimumScore()) != 0) {
            return false;
        }
        return this.getEnforceAction() == recaptchaConfig.getEnforceAction();
    }

    public RecaptchaConfig() {
        this(false, null, 0.0, false, 15, null);
    }
}

