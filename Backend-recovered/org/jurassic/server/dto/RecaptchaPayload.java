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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lorg/jurassic/server/dto/RecaptchaPayload;", "", "recaptchaToken", "", "recaptchaAction", "(Ljava/lang/String;Ljava/lang/String;)V", "getRecaptchaAction", "()Ljava/lang/String;", "getRecaptchaToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class RecaptchaPayload {
    @Nullable
    private final String recaptchaToken;
    @Nullable
    private final String recaptchaAction;

    public RecaptchaPayload(@Nullable String recaptchaToken, @Nullable String recaptchaAction) {
        this.recaptchaToken = recaptchaToken;
        this.recaptchaAction = recaptchaAction;
    }

    public /* synthetic */ RecaptchaPayload(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        this(string, string2);
    }

    @Nullable
    public final String getRecaptchaToken() {
        return this.recaptchaToken;
    }

    @Nullable
    public final String getRecaptchaAction() {
        return this.recaptchaAction;
    }

    @Nullable
    public final String component1() {
        return this.recaptchaToken;
    }

    @Nullable
    public final String component2() {
        return this.recaptchaAction;
    }

    @NotNull
    public final RecaptchaPayload copy(@Nullable String recaptchaToken, @Nullable String recaptchaAction) {
        return new RecaptchaPayload(recaptchaToken, recaptchaAction);
    }

    public static /* synthetic */ RecaptchaPayload copy$default(RecaptchaPayload recaptchaPayload, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = recaptchaPayload.recaptchaToken;
        }
        if ((n & 2) != 0) {
            string2 = recaptchaPayload.recaptchaAction;
        }
        return recaptchaPayload.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "RecaptchaPayload(recaptchaToken=" + this.recaptchaToken + ", recaptchaAction=" + this.recaptchaAction + ")";
    }

    public int hashCode() {
        int result2 = this.recaptchaToken == null ? 0 : this.recaptchaToken.hashCode();
        result2 = result2 * 31 + (this.recaptchaAction == null ? 0 : this.recaptchaAction.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecaptchaPayload)) {
            return false;
        }
        RecaptchaPayload recaptchaPayload = (RecaptchaPayload)other;
        if (!Intrinsics.areEqual((Object)this.recaptchaToken, (Object)recaptchaPayload.recaptchaToken)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.recaptchaAction, (Object)recaptchaPayload.recaptchaAction);
    }

    public RecaptchaPayload() {
        this(null, null, 3, null);
    }
}

