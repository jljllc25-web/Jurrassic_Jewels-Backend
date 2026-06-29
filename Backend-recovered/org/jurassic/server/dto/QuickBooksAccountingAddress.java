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
package org.jurassic.server.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001b"}, d2={"Lorg/jurassic/server/dto/QuickBooksAccountingAddress;", "", "line1", "", "city", "countrySubDivisionCode", "postalCode", "country", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCity", "()Ljava/lang/String;", "getCountry", "getCountrySubDivisionCode", "getLine1", "getPostalCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksAccountingAddress {
    @Nullable
    private final String line1;
    @Nullable
    private final String city;
    @Nullable
    private final String countrySubDivisionCode;
    @Nullable
    private final String postalCode;
    @Nullable
    private final String country;

    public QuickBooksAccountingAddress(@JsonProperty(value="Line1") @Nullable String line1, @JsonProperty(value="City") @Nullable String city, @JsonProperty(value="CountrySubDivisionCode") @Nullable String countrySubDivisionCode, @JsonProperty(value="PostalCode") @Nullable String postalCode, @JsonProperty(value="Country") @Nullable String country) {
        this.line1 = line1;
        this.city = city;
        this.countrySubDivisionCode = countrySubDivisionCode;
        this.postalCode = postalCode;
        this.country = country;
    }

    public /* synthetic */ QuickBooksAccountingAddress(String string, String string2, String string3, String string4, String string5, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            string5 = null;
        }
        this(string, string2, string3, string4, string5);
    }

    @Nullable
    public final String getLine1() {
        return this.line1;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getCountrySubDivisionCode() {
        return this.countrySubDivisionCode;
    }

    @Nullable
    public final String getPostalCode() {
        return this.postalCode;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String component1() {
        return this.line1;
    }

    @Nullable
    public final String component2() {
        return this.city;
    }

    @Nullable
    public final String component3() {
        return this.countrySubDivisionCode;
    }

    @Nullable
    public final String component4() {
        return this.postalCode;
    }

    @Nullable
    public final String component5() {
        return this.country;
    }

    @NotNull
    public final QuickBooksAccountingAddress copy(@JsonProperty(value="Line1") @Nullable String line1, @JsonProperty(value="City") @Nullable String city, @JsonProperty(value="CountrySubDivisionCode") @Nullable String countrySubDivisionCode, @JsonProperty(value="PostalCode") @Nullable String postalCode, @JsonProperty(value="Country") @Nullable String country) {
        return new QuickBooksAccountingAddress(line1, city, countrySubDivisionCode, postalCode, country);
    }

    public static /* synthetic */ QuickBooksAccountingAddress copy$default(QuickBooksAccountingAddress quickBooksAccountingAddress, String string, String string2, String string3, String string4, String string5, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksAccountingAddress.line1;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksAccountingAddress.city;
        }
        if ((n & 4) != 0) {
            string3 = quickBooksAccountingAddress.countrySubDivisionCode;
        }
        if ((n & 8) != 0) {
            string4 = quickBooksAccountingAddress.postalCode;
        }
        if ((n & 0x10) != 0) {
            string5 = quickBooksAccountingAddress.country;
        }
        return quickBooksAccountingAddress.copy(string, string2, string3, string4, string5);
    }

    @NotNull
    public String toString() {
        return "QuickBooksAccountingAddress(line1=" + this.line1 + ", city=" + this.city + ", countrySubDivisionCode=" + this.countrySubDivisionCode + ", postalCode=" + this.postalCode + ", country=" + this.country + ")";
    }

    public int hashCode() {
        int result2 = this.line1 == null ? 0 : this.line1.hashCode();
        result2 = result2 * 31 + (this.city == null ? 0 : this.city.hashCode());
        result2 = result2 * 31 + (this.countrySubDivisionCode == null ? 0 : this.countrySubDivisionCode.hashCode());
        result2 = result2 * 31 + (this.postalCode == null ? 0 : this.postalCode.hashCode());
        result2 = result2 * 31 + (this.country == null ? 0 : this.country.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksAccountingAddress)) {
            return false;
        }
        QuickBooksAccountingAddress quickBooksAccountingAddress = (QuickBooksAccountingAddress)other;
        if (!Intrinsics.areEqual((Object)this.line1, (Object)quickBooksAccountingAddress.line1)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.city, (Object)quickBooksAccountingAddress.city)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.countrySubDivisionCode, (Object)quickBooksAccountingAddress.countrySubDivisionCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.postalCode, (Object)quickBooksAccountingAddress.postalCode)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.country, (Object)quickBooksAccountingAddress.country);
    }

    public QuickBooksAccountingAddress() {
        this(null, null, null, null, null, 31, null);
    }
}

