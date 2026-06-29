/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotNull
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import jakarta.validation.constraints.NotNull;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.Address;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u00c6\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e\u00a8\u0006 "}, d2={"Lorg/jurassic/server/dto/PaymentTokenRequest;", "", "cardNumber", "", "expirationMonth", "expirationYear", "cvv", "name", "address", "Lorg/jurassic/server/dto/Address;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/dto/Address;)V", "getAddress", "()Lorg/jurassic/server/dto/Address;", "getCardNumber", "()Ljava/lang/String;", "getCvv", "getExpirationMonth", "getExpirationYear", "getName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class PaymentTokenRequest {
    @org.jetbrains.annotations.NotNull
    private final String cardNumber;
    @org.jetbrains.annotations.NotNull
    private final String expirationMonth;
    @org.jetbrains.annotations.NotNull
    private final String expirationYear;
    @org.jetbrains.annotations.NotNull
    private final String cvv;
    @Nullable
    private final String name;
    @Nullable
    private final Address address;

    public PaymentTokenRequest(@NotNull(message="Card number is required") @org.jetbrains.annotations.NotNull String cardNumber, @NotNull(message="Expiration month is required") @org.jetbrains.annotations.NotNull String expirationMonth, @NotNull(message="Expiration year is required") @org.jetbrains.annotations.NotNull String expirationYear, @NotNull(message="CVV is required") @org.jetbrains.annotations.NotNull String cvv, @Nullable String name, @Nullable Address address) {
        Intrinsics.checkNotNullParameter((Object)cardNumber, (String)"cardNumber");
        Intrinsics.checkNotNullParameter((Object)expirationMonth, (String)"expirationMonth");
        Intrinsics.checkNotNullParameter((Object)expirationYear, (String)"expirationYear");
        Intrinsics.checkNotNullParameter((Object)cvv, (String)"cvv");
        this.cardNumber = cardNumber;
        this.expirationMonth = expirationMonth;
        this.expirationYear = expirationYear;
        this.cvv = cvv;
        this.name = name;
        this.address = address;
    }

    public /* synthetic */ PaymentTokenRequest(String string, String string2, String string3, String string4, String string5, Address address, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x10) != 0) {
            string5 = null;
        }
        if ((n & 0x20) != 0) {
            address = null;
        }
        this(string, string2, string3, string4, string5, address);
    }

    @org.jetbrains.annotations.NotNull
    public final String getCardNumber() {
        return this.cardNumber;
    }

    @org.jetbrains.annotations.NotNull
    public final String getExpirationMonth() {
        return this.expirationMonth;
    }

    @org.jetbrains.annotations.NotNull
    public final String getExpirationYear() {
        return this.expirationYear;
    }

    @org.jetbrains.annotations.NotNull
    public final String getCvv() {
        return this.cvv;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Address getAddress() {
        return this.address;
    }

    @org.jetbrains.annotations.NotNull
    public final String component1() {
        return this.cardNumber;
    }

    @org.jetbrains.annotations.NotNull
    public final String component2() {
        return this.expirationMonth;
    }

    @org.jetbrains.annotations.NotNull
    public final String component3() {
        return this.expirationYear;
    }

    @org.jetbrains.annotations.NotNull
    public final String component4() {
        return this.cvv;
    }

    @Nullable
    public final String component5() {
        return this.name;
    }

    @Nullable
    public final Address component6() {
        return this.address;
    }

    @org.jetbrains.annotations.NotNull
    public final PaymentTokenRequest copy(@NotNull(message="Card number is required") @org.jetbrains.annotations.NotNull String cardNumber, @NotNull(message="Expiration month is required") @org.jetbrains.annotations.NotNull String expirationMonth, @NotNull(message="Expiration year is required") @org.jetbrains.annotations.NotNull String expirationYear, @NotNull(message="CVV is required") @org.jetbrains.annotations.NotNull String cvv, @Nullable String name, @Nullable Address address) {
        Intrinsics.checkNotNullParameter((Object)cardNumber, (String)"cardNumber");
        Intrinsics.checkNotNullParameter((Object)expirationMonth, (String)"expirationMonth");
        Intrinsics.checkNotNullParameter((Object)expirationYear, (String)"expirationYear");
        Intrinsics.checkNotNullParameter((Object)cvv, (String)"cvv");
        return new PaymentTokenRequest(cardNumber, expirationMonth, expirationYear, cvv, name, address);
    }

    public static /* synthetic */ PaymentTokenRequest copy$default(PaymentTokenRequest paymentTokenRequest, String string, String string2, String string3, String string4, String string5, Address address, int n, Object object) {
        if ((n & 1) != 0) {
            string = paymentTokenRequest.cardNumber;
        }
        if ((n & 2) != 0) {
            string2 = paymentTokenRequest.expirationMonth;
        }
        if ((n & 4) != 0) {
            string3 = paymentTokenRequest.expirationYear;
        }
        if ((n & 8) != 0) {
            string4 = paymentTokenRequest.cvv;
        }
        if ((n & 0x10) != 0) {
            string5 = paymentTokenRequest.name;
        }
        if ((n & 0x20) != 0) {
            address = paymentTokenRequest.address;
        }
        return paymentTokenRequest.copy(string, string2, string3, string4, string5, address);
    }

    @org.jetbrains.annotations.NotNull
    public String toString() {
        return "PaymentTokenRequest(cardNumber=" + this.cardNumber + ", expirationMonth=" + this.expirationMonth + ", expirationYear=" + this.expirationYear + ", cvv=" + this.cvv + ", name=" + this.name + ", address=" + this.address + ")";
    }

    public int hashCode() {
        int result2 = this.cardNumber.hashCode();
        result2 = result2 * 31 + this.expirationMonth.hashCode();
        result2 = result2 * 31 + this.expirationYear.hashCode();
        result2 = result2 * 31 + this.cvv.hashCode();
        result2 = result2 * 31 + (this.name == null ? 0 : this.name.hashCode());
        result2 = result2 * 31 + (this.address == null ? 0 : this.address.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentTokenRequest)) {
            return false;
        }
        PaymentTokenRequest paymentTokenRequest = (PaymentTokenRequest)other;
        if (!Intrinsics.areEqual((Object)this.cardNumber, (Object)paymentTokenRequest.cardNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.expirationMonth, (Object)paymentTokenRequest.expirationMonth)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.expirationYear, (Object)paymentTokenRequest.expirationYear)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cvv, (Object)paymentTokenRequest.cvv)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)paymentTokenRequest.name)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.address, (Object)paymentTokenRequest.address);
    }
}

