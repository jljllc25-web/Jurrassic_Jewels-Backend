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
import org.jurassic.server.dto.QuickBooksCard;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lorg/jurassic/server/dto/QuickBooksCardTokenRequest;", "", "card", "Lorg/jurassic/server/dto/QuickBooksCard;", "(Lorg/jurassic/server/dto/QuickBooksCard;)V", "getCard", "()Lorg/jurassic/server/dto/QuickBooksCard;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "server"})
public final class QuickBooksCardTokenRequest {
    @NotNull
    private final QuickBooksCard card;

    public QuickBooksCardTokenRequest(@NotNull QuickBooksCard card) {
        Intrinsics.checkNotNullParameter((Object)card, (String)"card");
        this.card = card;
    }

    @NotNull
    public final QuickBooksCard getCard() {
        return this.card;
    }

    @NotNull
    public final QuickBooksCard component1() {
        return this.card;
    }

    @NotNull
    public final QuickBooksCardTokenRequest copy(@NotNull QuickBooksCard card) {
        Intrinsics.checkNotNullParameter((Object)card, (String)"card");
        return new QuickBooksCardTokenRequest(card);
    }

    public static /* synthetic */ QuickBooksCardTokenRequest copy$default(QuickBooksCardTokenRequest quickBooksCardTokenRequest, QuickBooksCard quickBooksCard, int n, Object object) {
        if ((n & 1) != 0) {
            quickBooksCard = quickBooksCardTokenRequest.card;
        }
        return quickBooksCardTokenRequest.copy(quickBooksCard);
    }

    @NotNull
    public String toString() {
        return "QuickBooksCardTokenRequest(card=" + this.card + ")";
    }

    public int hashCode() {
        return this.card.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksCardTokenRequest)) {
            return false;
        }
        QuickBooksCardTokenRequest quickBooksCardTokenRequest = (QuickBooksCardTokenRequest)other;
        return Intrinsics.areEqual((Object)this.card, (Object)quickBooksCardTokenRequest.card);
    }
}

