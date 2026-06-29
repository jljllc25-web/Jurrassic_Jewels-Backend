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
import org.jurassic.server.dto.QuickBooksContext;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J?\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001d"}, d2={"Lorg/jurassic/server/dto/QuickBooksChargeRequest;", "", "amount", "", "currency", "token", "context", "Lorg/jurassic/server/dto/QuickBooksContext;", "description", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksContext;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "getContext", "()Lorg/jurassic/server/dto/QuickBooksContext;", "getCurrency", "getDescription", "getToken", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksChargeRequest {
    @NotNull
    private final String amount;
    @NotNull
    private final String currency;
    @NotNull
    private final String token;
    @Nullable
    private final QuickBooksContext context;
    @Nullable
    private final String description;

    public QuickBooksChargeRequest(@NotNull String amount, @NotNull String currency, @NotNull String token, @Nullable QuickBooksContext context, @Nullable String description) {
        Intrinsics.checkNotNullParameter((Object)amount, (String)"amount");
        Intrinsics.checkNotNullParameter((Object)currency, (String)"currency");
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        this.amount = amount;
        this.currency = currency;
        this.token = token;
        this.context = context;
        this.description = description;
    }

    public /* synthetic */ QuickBooksChargeRequest(String string, String string2, String string3, QuickBooksContext quickBooksContext, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = "USD";
        }
        if ((n & 8) != 0) {
            quickBooksContext = null;
        }
        if ((n & 0x10) != 0) {
            string4 = null;
        }
        this(string, string2, string3, quickBooksContext, string4);
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @Nullable
    public final QuickBooksContext getContext() {
        return this.context;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String component1() {
        return this.amount;
    }

    @NotNull
    public final String component2() {
        return this.currency;
    }

    @NotNull
    public final String component3() {
        return this.token;
    }

    @Nullable
    public final QuickBooksContext component4() {
        return this.context;
    }

    @Nullable
    public final String component5() {
        return this.description;
    }

    @NotNull
    public final QuickBooksChargeRequest copy(@NotNull String amount, @NotNull String currency, @NotNull String token, @Nullable QuickBooksContext context, @Nullable String description) {
        Intrinsics.checkNotNullParameter((Object)amount, (String)"amount");
        Intrinsics.checkNotNullParameter((Object)currency, (String)"currency");
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        return new QuickBooksChargeRequest(amount, currency, token, context, description);
    }

    public static /* synthetic */ QuickBooksChargeRequest copy$default(QuickBooksChargeRequest quickBooksChargeRequest, String string, String string2, String string3, QuickBooksContext quickBooksContext, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksChargeRequest.amount;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksChargeRequest.currency;
        }
        if ((n & 4) != 0) {
            string3 = quickBooksChargeRequest.token;
        }
        if ((n & 8) != 0) {
            quickBooksContext = quickBooksChargeRequest.context;
        }
        if ((n & 0x10) != 0) {
            string4 = quickBooksChargeRequest.description;
        }
        return quickBooksChargeRequest.copy(string, string2, string3, quickBooksContext, string4);
    }

    @NotNull
    public String toString() {
        return "QuickBooksChargeRequest(amount=" + this.amount + ", currency=" + this.currency + ", token=" + this.token + ", context=" + this.context + ", description=" + this.description + ")";
    }

    public int hashCode() {
        int result2 = this.amount.hashCode();
        result2 = result2 * 31 + this.currency.hashCode();
        result2 = result2 * 31 + this.token.hashCode();
        result2 = result2 * 31 + (this.context == null ? 0 : this.context.hashCode());
        result2 = result2 * 31 + (this.description == null ? 0 : this.description.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksChargeRequest)) {
            return false;
        }
        QuickBooksChargeRequest quickBooksChargeRequest = (QuickBooksChargeRequest)other;
        if (!Intrinsics.areEqual((Object)this.amount, (Object)quickBooksChargeRequest.amount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.currency, (Object)quickBooksChargeRequest.currency)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.token, (Object)quickBooksChargeRequest.token)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.context, (Object)quickBooksChargeRequest.context)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.description, (Object)quickBooksChargeRequest.description);
    }
}

