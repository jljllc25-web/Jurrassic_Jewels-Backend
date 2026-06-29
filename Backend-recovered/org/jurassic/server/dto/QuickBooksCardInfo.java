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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001b"}, d2={"Lorg/jurassic/server/dto/QuickBooksCardInfo;", "", "name", "", "maskedNumber", "cardType", "expMonth", "expYear", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCardType", "()Ljava/lang/String;", "getExpMonth", "getExpYear", "getMaskedNumber", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksCardInfo {
    @Nullable
    private final String name;
    @Nullable
    private final String maskedNumber;
    @Nullable
    private final String cardType;
    @Nullable
    private final String expMonth;
    @Nullable
    private final String expYear;

    public QuickBooksCardInfo(@Nullable String name, @Nullable String maskedNumber, @Nullable String cardType, @Nullable String expMonth, @Nullable String expYear) {
        this.name = name;
        this.maskedNumber = maskedNumber;
        this.cardType = cardType;
        this.expMonth = expMonth;
        this.expYear = expYear;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getMaskedNumber() {
        return this.maskedNumber;
    }

    @Nullable
    public final String getCardType() {
        return this.cardType;
    }

    @Nullable
    public final String getExpMonth() {
        return this.expMonth;
    }

    @Nullable
    public final String getExpYear() {
        return this.expYear;
    }

    @Nullable
    public final String component1() {
        return this.name;
    }

    @Nullable
    public final String component2() {
        return this.maskedNumber;
    }

    @Nullable
    public final String component3() {
        return this.cardType;
    }

    @Nullable
    public final String component4() {
        return this.expMonth;
    }

    @Nullable
    public final String component5() {
        return this.expYear;
    }

    @NotNull
    public final QuickBooksCardInfo copy(@Nullable String name, @Nullable String maskedNumber, @Nullable String cardType, @Nullable String expMonth, @Nullable String expYear) {
        return new QuickBooksCardInfo(name, maskedNumber, cardType, expMonth, expYear);
    }

    public static /* synthetic */ QuickBooksCardInfo copy$default(QuickBooksCardInfo quickBooksCardInfo, String string, String string2, String string3, String string4, String string5, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksCardInfo.name;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksCardInfo.maskedNumber;
        }
        if ((n & 4) != 0) {
            string3 = quickBooksCardInfo.cardType;
        }
        if ((n & 8) != 0) {
            string4 = quickBooksCardInfo.expMonth;
        }
        if ((n & 0x10) != 0) {
            string5 = quickBooksCardInfo.expYear;
        }
        return quickBooksCardInfo.copy(string, string2, string3, string4, string5);
    }

    @NotNull
    public String toString() {
        return "QuickBooksCardInfo(name=" + this.name + ", maskedNumber=" + this.maskedNumber + ", cardType=" + this.cardType + ", expMonth=" + this.expMonth + ", expYear=" + this.expYear + ")";
    }

    public int hashCode() {
        int result2 = this.name == null ? 0 : this.name.hashCode();
        result2 = result2 * 31 + (this.maskedNumber == null ? 0 : this.maskedNumber.hashCode());
        result2 = result2 * 31 + (this.cardType == null ? 0 : this.cardType.hashCode());
        result2 = result2 * 31 + (this.expMonth == null ? 0 : this.expMonth.hashCode());
        result2 = result2 * 31 + (this.expYear == null ? 0 : this.expYear.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksCardInfo)) {
            return false;
        }
        QuickBooksCardInfo quickBooksCardInfo = (QuickBooksCardInfo)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)quickBooksCardInfo.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.maskedNumber, (Object)quickBooksCardInfo.maskedNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cardType, (Object)quickBooksCardInfo.cardType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.expMonth, (Object)quickBooksCardInfo.expMonth)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.expYear, (Object)quickBooksCardInfo.expYear);
    }
}

