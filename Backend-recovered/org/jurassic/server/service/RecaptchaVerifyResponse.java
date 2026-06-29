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
package org.jurassic.server.service;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u00c6\u0003JZ\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006%"}, d2={"Lorg/jurassic/server/service/RecaptchaVerifyResponse;", "", "success", "", "score", "", "action", "", "challenge_ts", "hostname", "errorCodes", "", "(ZLjava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAction", "()Ljava/lang/String;", "getChallenge_ts", "getErrorCodes", "()Ljava/util/List;", "getHostname", "getScore", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ZLjava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lorg/jurassic/server/service/RecaptchaVerifyResponse;", "equals", "other", "hashCode", "", "toString", "server"})
public final class RecaptchaVerifyResponse {
    private final boolean success;
    @Nullable
    private final Double score;
    @Nullable
    private final String action;
    @Nullable
    private final String challenge_ts;
    @Nullable
    private final String hostname;
    @Nullable
    private final List<String> errorCodes;

    public RecaptchaVerifyResponse(boolean success, @Nullable Double score, @Nullable String action, @Nullable String challenge_ts, @Nullable String hostname, @JsonProperty(value="error-codes") @Nullable List<String> errorCodes) {
        this.success = success;
        this.score = score;
        this.action = action;
        this.challenge_ts = challenge_ts;
        this.hostname = hostname;
        this.errorCodes = errorCodes;
    }

    public /* synthetic */ RecaptchaVerifyResponse(boolean bl, Double d, String string, String string2, String string3, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            d = null;
        }
        if ((n & 4) != 0) {
            string = null;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        if ((n & 0x10) != 0) {
            string3 = null;
        }
        if ((n & 0x20) != 0) {
            list = null;
        }
        this(bl, d, string, string2, string3, list);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    @Nullable
    public final Double getScore() {
        return this.score;
    }

    @Nullable
    public final String getAction() {
        return this.action;
    }

    @Nullable
    public final String getChallenge_ts() {
        return this.challenge_ts;
    }

    @Nullable
    public final String getHostname() {
        return this.hostname;
    }

    @Nullable
    public final List<String> getErrorCodes() {
        return this.errorCodes;
    }

    public final boolean component1() {
        return this.success;
    }

    @Nullable
    public final Double component2() {
        return this.score;
    }

    @Nullable
    public final String component3() {
        return this.action;
    }

    @Nullable
    public final String component4() {
        return this.challenge_ts;
    }

    @Nullable
    public final String component5() {
        return this.hostname;
    }

    @Nullable
    public final List<String> component6() {
        return this.errorCodes;
    }

    @NotNull
    public final RecaptchaVerifyResponse copy(boolean success, @Nullable Double score, @Nullable String action, @Nullable String challenge_ts, @Nullable String hostname, @JsonProperty(value="error-codes") @Nullable List<String> errorCodes) {
        return new RecaptchaVerifyResponse(success, score, action, challenge_ts, hostname, errorCodes);
    }

    public static /* synthetic */ RecaptchaVerifyResponse copy$default(RecaptchaVerifyResponse recaptchaVerifyResponse, boolean bl, Double d, String string, String string2, String string3, List list, int n, Object object) {
        if ((n & 1) != 0) {
            bl = recaptchaVerifyResponse.success;
        }
        if ((n & 2) != 0) {
            d = recaptchaVerifyResponse.score;
        }
        if ((n & 4) != 0) {
            string = recaptchaVerifyResponse.action;
        }
        if ((n & 8) != 0) {
            string2 = recaptchaVerifyResponse.challenge_ts;
        }
        if ((n & 0x10) != 0) {
            string3 = recaptchaVerifyResponse.hostname;
        }
        if ((n & 0x20) != 0) {
            list = recaptchaVerifyResponse.errorCodes;
        }
        return recaptchaVerifyResponse.copy(bl, d, string, string2, string3, list);
    }

    @NotNull
    public String toString() {
        return "RecaptchaVerifyResponse(success=" + this.success + ", score=" + this.score + ", action=" + this.action + ", challenge_ts=" + this.challenge_ts + ", hostname=" + this.hostname + ", errorCodes=" + this.errorCodes + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.success);
        result2 = result2 * 31 + (this.score == null ? 0 : ((Object)this.score).hashCode());
        result2 = result2 * 31 + (this.action == null ? 0 : this.action.hashCode());
        result2 = result2 * 31 + (this.challenge_ts == null ? 0 : this.challenge_ts.hashCode());
        result2 = result2 * 31 + (this.hostname == null ? 0 : this.hostname.hashCode());
        result2 = result2 * 31 + (this.errorCodes == null ? 0 : ((Object)this.errorCodes).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecaptchaVerifyResponse)) {
            return false;
        }
        RecaptchaVerifyResponse recaptchaVerifyResponse = (RecaptchaVerifyResponse)other;
        if (this.success != recaptchaVerifyResponse.success) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.score, (Object)recaptchaVerifyResponse.score)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.action, (Object)recaptchaVerifyResponse.action)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.challenge_ts, (Object)recaptchaVerifyResponse.challenge_ts)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hostname, (Object)recaptchaVerifyResponse.hostname)) {
            return false;
        }
        return Intrinsics.areEqual(this.errorCodes, recaptchaVerifyResponse.errorCodes);
    }

    public RecaptchaVerifyResponse() {
        this(false, null, null, null, null, null, 63, null);
    }
}

