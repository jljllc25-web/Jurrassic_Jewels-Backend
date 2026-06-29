/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f"}, d2={"Lorg/jurassic/server/dto/QuickBooksPhoneNumber;", "", "freeFormNumber", "", "(Ljava/lang/String;)V", "getFreeFormNumber", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksPhoneNumber {
    @NotNull
    private final String freeFormNumber;

    public QuickBooksPhoneNumber(@JsonProperty(value="FreeFormNumber") @NotNull String freeFormNumber) {
        Intrinsics.checkNotNullParameter((Object)freeFormNumber, (String)"freeFormNumber");
        this.freeFormNumber = freeFormNumber;
    }

    @NotNull
    public final String getFreeFormNumber() {
        return this.freeFormNumber;
    }

    @NotNull
    public final String component1() {
        return this.freeFormNumber;
    }

    @NotNull
    public final QuickBooksPhoneNumber copy(@JsonProperty(value="FreeFormNumber") @NotNull String freeFormNumber) {
        Intrinsics.checkNotNullParameter((Object)freeFormNumber, (String)"freeFormNumber");
        return new QuickBooksPhoneNumber(freeFormNumber);
    }

    public static /* synthetic */ QuickBooksPhoneNumber copy$default(QuickBooksPhoneNumber quickBooksPhoneNumber, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksPhoneNumber.freeFormNumber;
        }
        return quickBooksPhoneNumber.copy(string);
    }

    @NotNull
    public String toString() {
        return "QuickBooksPhoneNumber(freeFormNumber=" + this.freeFormNumber + ")";
    }

    public int hashCode() {
        return this.freeFormNumber.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksPhoneNumber)) {
            return false;
        }
        QuickBooksPhoneNumber quickBooksPhoneNumber = (QuickBooksPhoneNumber)other;
        return Intrinsics.areEqual((Object)this.freeFormNumber, (Object)quickBooksPhoneNumber.freeFormNumber);
    }
}

