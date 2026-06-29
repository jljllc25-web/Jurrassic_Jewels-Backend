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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001b"}, d2={"Lorg/jurassic/server/dto/QuickBooksAddress;", "", "postalCode", "", "country", "region", "streetAddress", "city", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCity", "()Ljava/lang/String;", "getCountry", "getPostalCode", "getRegion", "getStreetAddress", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksAddress {
    @Nullable
    private final String postalCode;
    @Nullable
    private final String country;
    @Nullable
    private final String region;
    @Nullable
    private final String streetAddress;
    @Nullable
    private final String city;

    public QuickBooksAddress(@Nullable String postalCode, @Nullable String country, @Nullable String region, @Nullable String streetAddress, @Nullable String city) {
        this.postalCode = postalCode;
        this.country = country;
        this.region = region;
        this.streetAddress = streetAddress;
        this.city = city;
    }

    public /* synthetic */ QuickBooksAddress(String string, String string2, String string3, String string4, String string5, int n, DefaultConstructorMarker defaultConstructorMarker) {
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
    public final String getPostalCode() {
        return this.postalCode;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    public final String getStreetAddress() {
        return this.streetAddress;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String component1() {
        return this.postalCode;
    }

    @Nullable
    public final String component2() {
        return this.country;
    }

    @Nullable
    public final String component3() {
        return this.region;
    }

    @Nullable
    public final String component4() {
        return this.streetAddress;
    }

    @Nullable
    public final String component5() {
        return this.city;
    }

    @NotNull
    public final QuickBooksAddress copy(@Nullable String postalCode, @Nullable String country, @Nullable String region, @Nullable String streetAddress, @Nullable String city) {
        return new QuickBooksAddress(postalCode, country, region, streetAddress, city);
    }

    public static /* synthetic */ QuickBooksAddress copy$default(QuickBooksAddress quickBooksAddress, String string, String string2, String string3, String string4, String string5, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksAddress.postalCode;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksAddress.country;
        }
        if ((n & 4) != 0) {
            string3 = quickBooksAddress.region;
        }
        if ((n & 8) != 0) {
            string4 = quickBooksAddress.streetAddress;
        }
        if ((n & 0x10) != 0) {
            string5 = quickBooksAddress.city;
        }
        return quickBooksAddress.copy(string, string2, string3, string4, string5);
    }

    @NotNull
    public String toString() {
        return "QuickBooksAddress(postalCode=" + this.postalCode + ", country=" + this.country + ", region=" + this.region + ", streetAddress=" + this.streetAddress + ", city=" + this.city + ")";
    }

    public int hashCode() {
        int result2 = this.postalCode == null ? 0 : this.postalCode.hashCode();
        result2 = result2 * 31 + (this.country == null ? 0 : this.country.hashCode());
        result2 = result2 * 31 + (this.region == null ? 0 : this.region.hashCode());
        result2 = result2 * 31 + (this.streetAddress == null ? 0 : this.streetAddress.hashCode());
        result2 = result2 * 31 + (this.city == null ? 0 : this.city.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksAddress)) {
            return false;
        }
        QuickBooksAddress quickBooksAddress = (QuickBooksAddress)other;
        if (!Intrinsics.areEqual((Object)this.postalCode, (Object)quickBooksAddress.postalCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)quickBooksAddress.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.region, (Object)quickBooksAddress.region)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.streetAddress, (Object)quickBooksAddress.streetAddress)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.city, (Object)quickBooksAddress.city);
    }

    public QuickBooksAddress() {
        this(null, null, null, null, null, 31, null);
    }
}

