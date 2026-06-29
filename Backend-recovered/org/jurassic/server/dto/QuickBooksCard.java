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
import org.jurassic.server.dto.QuickBooksAddress;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u00c6\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e\u00a8\u0006 "}, d2={"Lorg/jurassic/server/dto/QuickBooksCard;", "", "name", "", "number", "expMonth", "expYear", "cvc", "address", "Lorg/jurassic/server/dto/QuickBooksAddress;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksAddress;)V", "getAddress", "()Lorg/jurassic/server/dto/QuickBooksAddress;", "getCvc", "()Ljava/lang/String;", "getExpMonth", "getExpYear", "getName", "getNumber", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksCard {
    @NotNull
    private final String name;
    @NotNull
    private final String number;
    @NotNull
    private final String expMonth;
    @NotNull
    private final String expYear;
    @NotNull
    private final String cvc;
    @Nullable
    private final QuickBooksAddress address;

    public QuickBooksCard(@NotNull String name, @NotNull String number, @NotNull String expMonth, @NotNull String expYear, @NotNull String cvc, @Nullable QuickBooksAddress address) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)number, (String)"number");
        Intrinsics.checkNotNullParameter((Object)expMonth, (String)"expMonth");
        Intrinsics.checkNotNullParameter((Object)expYear, (String)"expYear");
        Intrinsics.checkNotNullParameter((Object)cvc, (String)"cvc");
        this.name = name;
        this.number = number;
        this.expMonth = expMonth;
        this.expYear = expYear;
        this.cvc = cvc;
        this.address = address;
    }

    public /* synthetic */ QuickBooksCard(String string, String string2, String string3, String string4, String string5, QuickBooksAddress quickBooksAddress, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x20) != 0) {
            quickBooksAddress = null;
        }
        this(string, string2, string3, string4, string5, quickBooksAddress);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getNumber() {
        return this.number;
    }

    @NotNull
    public final String getExpMonth() {
        return this.expMonth;
    }

    @NotNull
    public final String getExpYear() {
        return this.expYear;
    }

    @NotNull
    public final String getCvc() {
        return this.cvc;
    }

    @Nullable
    public final QuickBooksAddress getAddress() {
        return this.address;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.number;
    }

    @NotNull
    public final String component3() {
        return this.expMonth;
    }

    @NotNull
    public final String component4() {
        return this.expYear;
    }

    @NotNull
    public final String component5() {
        return this.cvc;
    }

    @Nullable
    public final QuickBooksAddress component6() {
        return this.address;
    }

    @NotNull
    public final QuickBooksCard copy(@NotNull String name, @NotNull String number, @NotNull String expMonth, @NotNull String expYear, @NotNull String cvc, @Nullable QuickBooksAddress address) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)number, (String)"number");
        Intrinsics.checkNotNullParameter((Object)expMonth, (String)"expMonth");
        Intrinsics.checkNotNullParameter((Object)expYear, (String)"expYear");
        Intrinsics.checkNotNullParameter((Object)cvc, (String)"cvc");
        return new QuickBooksCard(name, number, expMonth, expYear, cvc, address);
    }

    public static /* synthetic */ QuickBooksCard copy$default(QuickBooksCard quickBooksCard, String string, String string2, String string3, String string4, String string5, QuickBooksAddress quickBooksAddress, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksCard.name;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksCard.number;
        }
        if ((n & 4) != 0) {
            string3 = quickBooksCard.expMonth;
        }
        if ((n & 8) != 0) {
            string4 = quickBooksCard.expYear;
        }
        if ((n & 0x10) != 0) {
            string5 = quickBooksCard.cvc;
        }
        if ((n & 0x20) != 0) {
            quickBooksAddress = quickBooksCard.address;
        }
        return quickBooksCard.copy(string, string2, string3, string4, string5, quickBooksAddress);
    }

    @NotNull
    public String toString() {
        return "QuickBooksCard(name=" + this.name + ", number=" + this.number + ", expMonth=" + this.expMonth + ", expYear=" + this.expYear + ", cvc=" + this.cvc + ", address=" + this.address + ")";
    }

    public int hashCode() {
        int result2 = this.name.hashCode();
        result2 = result2 * 31 + this.number.hashCode();
        result2 = result2 * 31 + this.expMonth.hashCode();
        result2 = result2 * 31 + this.expYear.hashCode();
        result2 = result2 * 31 + this.cvc.hashCode();
        result2 = result2 * 31 + (this.address == null ? 0 : this.address.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksCard)) {
            return false;
        }
        QuickBooksCard quickBooksCard = (QuickBooksCard)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)quickBooksCard.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.number, (Object)quickBooksCard.number)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.expMonth, (Object)quickBooksCard.expMonth)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.expYear, (Object)quickBooksCard.expYear)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cvc, (Object)quickBooksCard.cvc)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.address, (Object)quickBooksCard.address);
    }
}

