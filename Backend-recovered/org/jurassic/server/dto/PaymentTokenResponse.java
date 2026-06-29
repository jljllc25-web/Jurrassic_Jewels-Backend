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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JO\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001e"}, d2={"Lorg/jurassic/server/dto/PaymentTokenResponse;", "", "value", "", "nameOnAcct", "acctNum", "cardType", "expMonth", "expYear", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAcctNum", "()Ljava/lang/String;", "getCardType", "getExpMonth", "getExpYear", "getNameOnAcct", "getValue", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class PaymentTokenResponse {
    @NotNull
    private final String value;
    @Nullable
    private final String nameOnAcct;
    @Nullable
    private final String acctNum;
    @Nullable
    private final String cardType;
    @Nullable
    private final String expMonth;
    @Nullable
    private final String expYear;

    public PaymentTokenResponse(@NotNull String value, @Nullable String nameOnAcct, @Nullable String acctNum, @Nullable String cardType, @Nullable String expMonth, @Nullable String expYear) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        this.value = value;
        this.nameOnAcct = nameOnAcct;
        this.acctNum = acctNum;
        this.cardType = cardType;
        this.expMonth = expMonth;
        this.expYear = expYear;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @Nullable
    public final String getNameOnAcct() {
        return this.nameOnAcct;
    }

    @Nullable
    public final String getAcctNum() {
        return this.acctNum;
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

    @NotNull
    public final String component1() {
        return this.value;
    }

    @Nullable
    public final String component2() {
        return this.nameOnAcct;
    }

    @Nullable
    public final String component3() {
        return this.acctNum;
    }

    @Nullable
    public final String component4() {
        return this.cardType;
    }

    @Nullable
    public final String component5() {
        return this.expMonth;
    }

    @Nullable
    public final String component6() {
        return this.expYear;
    }

    @NotNull
    public final PaymentTokenResponse copy(@NotNull String value, @Nullable String nameOnAcct, @Nullable String acctNum, @Nullable String cardType, @Nullable String expMonth, @Nullable String expYear) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        return new PaymentTokenResponse(value, nameOnAcct, acctNum, cardType, expMonth, expYear);
    }

    public static /* synthetic */ PaymentTokenResponse copy$default(PaymentTokenResponse paymentTokenResponse, String string, String string2, String string3, String string4, String string5, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = paymentTokenResponse.value;
        }
        if ((n & 2) != 0) {
            string2 = paymentTokenResponse.nameOnAcct;
        }
        if ((n & 4) != 0) {
            string3 = paymentTokenResponse.acctNum;
        }
        if ((n & 8) != 0) {
            string4 = paymentTokenResponse.cardType;
        }
        if ((n & 0x10) != 0) {
            string5 = paymentTokenResponse.expMonth;
        }
        if ((n & 0x20) != 0) {
            string6 = paymentTokenResponse.expYear;
        }
        return paymentTokenResponse.copy(string, string2, string3, string4, string5, string6);
    }

    @NotNull
    public String toString() {
        return "PaymentTokenResponse(value=" + this.value + ", nameOnAcct=" + this.nameOnAcct + ", acctNum=" + this.acctNum + ", cardType=" + this.cardType + ", expMonth=" + this.expMonth + ", expYear=" + this.expYear + ")";
    }

    public int hashCode() {
        int result2 = this.value.hashCode();
        result2 = result2 * 31 + (this.nameOnAcct == null ? 0 : this.nameOnAcct.hashCode());
        result2 = result2 * 31 + (this.acctNum == null ? 0 : this.acctNum.hashCode());
        result2 = result2 * 31 + (this.cardType == null ? 0 : this.cardType.hashCode());
        result2 = result2 * 31 + (this.expMonth == null ? 0 : this.expMonth.hashCode());
        result2 = result2 * 31 + (this.expYear == null ? 0 : this.expYear.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentTokenResponse)) {
            return false;
        }
        PaymentTokenResponse paymentTokenResponse = (PaymentTokenResponse)other;
        if (!Intrinsics.areEqual((Object)this.value, (Object)paymentTokenResponse.value)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nameOnAcct, (Object)paymentTokenResponse.nameOnAcct)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.acctNum, (Object)paymentTokenResponse.acctNum)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cardType, (Object)paymentTokenResponse.cardType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.expMonth, (Object)paymentTokenResponse.expMonth)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.expYear, (Object)paymentTokenResponse.expYear);
    }
}

