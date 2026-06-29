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
import org.jurassic.server.dto.QuickBooksCardInfo;
import org.jurassic.server.dto.QuickBooksContext;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jk\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020)H\u00d6\u0001J\t\u0010*\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010\u00a8\u0006+"}, d2={"Lorg/jurassic/server/dto/QuickBooksChargeResponse;", "", "id", "", "status", "amount", "currency", "description", "context", "Lorg/jurassic/server/dto/QuickBooksContext;", "card", "Lorg/jurassic/server/dto/QuickBooksCardInfo;", "created", "updated", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksContext;Lorg/jurassic/server/dto/QuickBooksCardInfo;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "getCard", "()Lorg/jurassic/server/dto/QuickBooksCardInfo;", "getContext", "()Lorg/jurassic/server/dto/QuickBooksContext;", "getCreated", "getCurrency", "getDescription", "getId", "getStatus", "getUpdated", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksChargeResponse {
    @NotNull
    private final String id;
    @NotNull
    private final String status;
    @NotNull
    private final String amount;
    @NotNull
    private final String currency;
    @Nullable
    private final String description;
    @Nullable
    private final QuickBooksContext context;
    @Nullable
    private final QuickBooksCardInfo card;
    @NotNull
    private final String created;
    @Nullable
    private final String updated;

    public QuickBooksChargeResponse(@NotNull String id, @NotNull String status, @NotNull String amount, @NotNull String currency, @Nullable String description, @Nullable QuickBooksContext context, @Nullable QuickBooksCardInfo card, @NotNull String created, @Nullable String updated) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)amount, (String)"amount");
        Intrinsics.checkNotNullParameter((Object)currency, (String)"currency");
        Intrinsics.checkNotNullParameter((Object)created, (String)"created");
        this.id = id;
        this.status = status;
        this.amount = amount;
        this.currency = currency;
        this.description = description;
        this.context = context;
        this.card = card;
        this.created = created;
        this.updated = updated;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final QuickBooksContext getContext() {
        return this.context;
    }

    @Nullable
    public final QuickBooksCardInfo getCard() {
        return this.card;
    }

    @NotNull
    public final String getCreated() {
        return this.created;
    }

    @Nullable
    public final String getUpdated() {
        return this.updated;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.status;
    }

    @NotNull
    public final String component3() {
        return this.amount;
    }

    @NotNull
    public final String component4() {
        return this.currency;
    }

    @Nullable
    public final String component5() {
        return this.description;
    }

    @Nullable
    public final QuickBooksContext component6() {
        return this.context;
    }

    @Nullable
    public final QuickBooksCardInfo component7() {
        return this.card;
    }

    @NotNull
    public final String component8() {
        return this.created;
    }

    @Nullable
    public final String component9() {
        return this.updated;
    }

    @NotNull
    public final QuickBooksChargeResponse copy(@NotNull String id, @NotNull String status, @NotNull String amount, @NotNull String currency, @Nullable String description, @Nullable QuickBooksContext context, @Nullable QuickBooksCardInfo card, @NotNull String created, @Nullable String updated) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)amount, (String)"amount");
        Intrinsics.checkNotNullParameter((Object)currency, (String)"currency");
        Intrinsics.checkNotNullParameter((Object)created, (String)"created");
        return new QuickBooksChargeResponse(id, status, amount, currency, description, context, card, created, updated);
    }

    public static /* synthetic */ QuickBooksChargeResponse copy$default(QuickBooksChargeResponse quickBooksChargeResponse, String string, String string2, String string3, String string4, String string5, QuickBooksContext quickBooksContext, QuickBooksCardInfo quickBooksCardInfo, String string6, String string7, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksChargeResponse.id;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksChargeResponse.status;
        }
        if ((n & 4) != 0) {
            string3 = quickBooksChargeResponse.amount;
        }
        if ((n & 8) != 0) {
            string4 = quickBooksChargeResponse.currency;
        }
        if ((n & 0x10) != 0) {
            string5 = quickBooksChargeResponse.description;
        }
        if ((n & 0x20) != 0) {
            quickBooksContext = quickBooksChargeResponse.context;
        }
        if ((n & 0x40) != 0) {
            quickBooksCardInfo = quickBooksChargeResponse.card;
        }
        if ((n & 0x80) != 0) {
            string6 = quickBooksChargeResponse.created;
        }
        if ((n & 0x100) != 0) {
            string7 = quickBooksChargeResponse.updated;
        }
        return quickBooksChargeResponse.copy(string, string2, string3, string4, string5, quickBooksContext, quickBooksCardInfo, string6, string7);
    }

    @NotNull
    public String toString() {
        return "QuickBooksChargeResponse(id=" + this.id + ", status=" + this.status + ", amount=" + this.amount + ", currency=" + this.currency + ", description=" + this.description + ", context=" + this.context + ", card=" + this.card + ", created=" + this.created + ", updated=" + this.updated + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + this.amount.hashCode();
        result2 = result2 * 31 + this.currency.hashCode();
        result2 = result2 * 31 + (this.description == null ? 0 : this.description.hashCode());
        result2 = result2 * 31 + (this.context == null ? 0 : this.context.hashCode());
        result2 = result2 * 31 + (this.card == null ? 0 : this.card.hashCode());
        result2 = result2 * 31 + this.created.hashCode();
        result2 = result2 * 31 + (this.updated == null ? 0 : this.updated.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksChargeResponse)) {
            return false;
        }
        QuickBooksChargeResponse quickBooksChargeResponse = (QuickBooksChargeResponse)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)quickBooksChargeResponse.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)quickBooksChargeResponse.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.amount, (Object)quickBooksChargeResponse.amount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.currency, (Object)quickBooksChargeResponse.currency)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)quickBooksChargeResponse.description)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.context, (Object)quickBooksChargeResponse.context)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.card, (Object)quickBooksChargeResponse.card)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.created, (Object)quickBooksChargeResponse.created)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updated, (Object)quickBooksChargeResponse.updated);
    }
}

