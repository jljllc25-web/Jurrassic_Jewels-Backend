/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.Email
 *  jakarta.validation.constraints.Max
 *  jakarta.validation.constraints.Min
 *  jakarta.validation.constraints.NotBlank
 *  jakarta.validation.constraints.NotNull
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010&\u001a\u00020\u0007H\u00c6\u0003J\t\u0010'\u001a\u00020\u0007H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\u0007H\u00c6\u0003J\t\u0010*\u001a\u00020\u0007H\u00c6\u0003J\t\u0010+\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0097\u0001\u00100\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\u0010\u001a\u00020\u00072\b\b\u0003\u0010\u0011\u001a\u00020\u0007H\u00c6\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00104\u001a\u00020\u0005H\u00d6\u0001J\t\u00105\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u0011\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014\u00a8\u00066"}, d2={"Lorg/jurassic/server/dto/BookingRequest;", "", "selectedDate", "Ljava/time/LocalDate;", "numberOfGuests", "", "packageType", "", "firstName", "lastName", "addressLine1", "addressLine2", "city", "state", "country", "zipCode", "email", "phone", "(Ljava/time/LocalDate;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddressLine1", "()Ljava/lang/String;", "getAddressLine2", "getCity", "getCountry", "getEmail", "getFirstName", "getLastName", "getNumberOfGuests", "()I", "getPackageType", "getPhone", "getSelectedDate", "()Ljava/time/LocalDate;", "getState", "getZipCode", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "server"})
public final class BookingRequest {
    @org.jetbrains.annotations.NotNull
    private final LocalDate selectedDate;
    private final int numberOfGuests;
    @org.jetbrains.annotations.NotNull
    private final String packageType;
    @org.jetbrains.annotations.NotNull
    private final String firstName;
    @org.jetbrains.annotations.NotNull
    private final String lastName;
    @Nullable
    private final String addressLine1;
    @Nullable
    private final String addressLine2;
    @Nullable
    private final String city;
    @Nullable
    private final String state;
    @Nullable
    private final String country;
    @Nullable
    private final String zipCode;
    @org.jetbrains.annotations.NotNull
    private final String email;
    @org.jetbrains.annotations.NotNull
    private final String phone;

    public BookingRequest(@NotNull(message="Selected date is required") @org.jetbrains.annotations.NotNull LocalDate selectedDate, @NotNull(message="Number of guests is required") @Min(value=1L, message="Number of guests must be at least 1") @Max(value=4L, message="Number of guests cannot exceed 4") int numberOfGuests, @NotBlank(message="Package type is required") @org.jetbrains.annotations.NotNull String packageType, @NotBlank(message="First name is required") @org.jetbrains.annotations.NotNull String firstName, @NotBlank(message="Last name is required") @org.jetbrains.annotations.NotNull String lastName, @Nullable String addressLine1, @Nullable String addressLine2, @Nullable String city, @Nullable String state, @Nullable String country, @Nullable String zipCode, @NotBlank(message="Email is required") @Email(message="Email should be valid") @org.jetbrains.annotations.NotNull String email, @NotBlank(message="Phone is required") @org.jetbrains.annotations.NotNull String phone) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        Intrinsics.checkNotNullParameter((Object)packageType, (String)"packageType");
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        this.selectedDate = selectedDate;
        this.numberOfGuests = numberOfGuests;
        this.packageType = packageType;
        this.firstName = firstName;
        this.lastName = lastName;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.city = city;
        this.state = state;
        this.country = country;
        this.zipCode = zipCode;
        this.email = email;
        this.phone = phone;
    }

    public /* synthetic */ BookingRequest(LocalDate localDate, int n, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 0x20) != 0) {
            string4 = null;
        }
        if ((n2 & 0x40) != 0) {
            string5 = null;
        }
        if ((n2 & 0x80) != 0) {
            string6 = null;
        }
        if ((n2 & 0x100) != 0) {
            string7 = null;
        }
        if ((n2 & 0x200) != 0) {
            string8 = null;
        }
        if ((n2 & 0x400) != 0) {
            string9 = null;
        }
        this(localDate, n, string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11);
    }

    @org.jetbrains.annotations.NotNull
    public final LocalDate getSelectedDate() {
        return this.selectedDate;
    }

    public final int getNumberOfGuests() {
        return this.numberOfGuests;
    }

    @org.jetbrains.annotations.NotNull
    public final String getPackageType() {
        return this.packageType;
    }

    @org.jetbrains.annotations.NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @org.jetbrains.annotations.NotNull
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getAddressLine1() {
        return this.addressLine1;
    }

    @Nullable
    public final String getAddressLine2() {
        return this.addressLine2;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getZipCode() {
        return this.zipCode;
    }

    @org.jetbrains.annotations.NotNull
    public final String getEmail() {
        return this.email;
    }

    @org.jetbrains.annotations.NotNull
    public final String getPhone() {
        return this.phone;
    }

    @org.jetbrains.annotations.NotNull
    public final LocalDate component1() {
        return this.selectedDate;
    }

    public final int component2() {
        return this.numberOfGuests;
    }

    @org.jetbrains.annotations.NotNull
    public final String component3() {
        return this.packageType;
    }

    @org.jetbrains.annotations.NotNull
    public final String component4() {
        return this.firstName;
    }

    @org.jetbrains.annotations.NotNull
    public final String component5() {
        return this.lastName;
    }

    @Nullable
    public final String component6() {
        return this.addressLine1;
    }

    @Nullable
    public final String component7() {
        return this.addressLine2;
    }

    @Nullable
    public final String component8() {
        return this.city;
    }

    @Nullable
    public final String component9() {
        return this.state;
    }

    @Nullable
    public final String component10() {
        return this.country;
    }

    @Nullable
    public final String component11() {
        return this.zipCode;
    }

    @org.jetbrains.annotations.NotNull
    public final String component12() {
        return this.email;
    }

    @org.jetbrains.annotations.NotNull
    public final String component13() {
        return this.phone;
    }

    @org.jetbrains.annotations.NotNull
    public final BookingRequest copy(@NotNull(message="Selected date is required") @org.jetbrains.annotations.NotNull LocalDate selectedDate, @NotNull(message="Number of guests is required") @Min(value=1L, message="Number of guests must be at least 1") @Max(value=4L, message="Number of guests cannot exceed 4") int numberOfGuests, @NotBlank(message="Package type is required") @org.jetbrains.annotations.NotNull String packageType, @NotBlank(message="First name is required") @org.jetbrains.annotations.NotNull String firstName, @NotBlank(message="Last name is required") @org.jetbrains.annotations.NotNull String lastName, @Nullable String addressLine1, @Nullable String addressLine2, @Nullable String city, @Nullable String state, @Nullable String country, @Nullable String zipCode, @NotBlank(message="Email is required") @Email(message="Email should be valid") @org.jetbrains.annotations.NotNull String email, @NotBlank(message="Phone is required") @org.jetbrains.annotations.NotNull String phone) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        Intrinsics.checkNotNullParameter((Object)packageType, (String)"packageType");
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        return new BookingRequest(selectedDate, numberOfGuests, packageType, firstName, lastName, addressLine1, addressLine2, city, state, country, zipCode, email, phone);
    }

    public static /* synthetic */ BookingRequest copy$default(BookingRequest bookingRequest, LocalDate localDate, int n, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, int n2, Object object) {
        if ((n2 & 1) != 0) {
            localDate = bookingRequest.selectedDate;
        }
        if ((n2 & 2) != 0) {
            n = bookingRequest.numberOfGuests;
        }
        if ((n2 & 4) != 0) {
            string = bookingRequest.packageType;
        }
        if ((n2 & 8) != 0) {
            string2 = bookingRequest.firstName;
        }
        if ((n2 & 0x10) != 0) {
            string3 = bookingRequest.lastName;
        }
        if ((n2 & 0x20) != 0) {
            string4 = bookingRequest.addressLine1;
        }
        if ((n2 & 0x40) != 0) {
            string5 = bookingRequest.addressLine2;
        }
        if ((n2 & 0x80) != 0) {
            string6 = bookingRequest.city;
        }
        if ((n2 & 0x100) != 0) {
            string7 = bookingRequest.state;
        }
        if ((n2 & 0x200) != 0) {
            string8 = bookingRequest.country;
        }
        if ((n2 & 0x400) != 0) {
            string9 = bookingRequest.zipCode;
        }
        if ((n2 & 0x800) != 0) {
            string10 = bookingRequest.email;
        }
        if ((n2 & 0x1000) != 0) {
            string11 = bookingRequest.phone;
        }
        return bookingRequest.copy(localDate, n, string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11);
    }

    @org.jetbrains.annotations.NotNull
    public String toString() {
        return "BookingRequest(selectedDate=" + this.selectedDate + ", numberOfGuests=" + this.numberOfGuests + ", packageType=" + this.packageType + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", addressLine1=" + this.addressLine1 + ", addressLine2=" + this.addressLine2 + ", city=" + this.city + ", state=" + this.state + ", country=" + this.country + ", zipCode=" + this.zipCode + ", email=" + this.email + ", phone=" + this.phone + ")";
    }

    public int hashCode() {
        int result2 = this.selectedDate.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.numberOfGuests);
        result2 = result2 * 31 + this.packageType.hashCode();
        result2 = result2 * 31 + this.firstName.hashCode();
        result2 = result2 * 31 + this.lastName.hashCode();
        result2 = result2 * 31 + (this.addressLine1 == null ? 0 : this.addressLine1.hashCode());
        result2 = result2 * 31 + (this.addressLine2 == null ? 0 : this.addressLine2.hashCode());
        result2 = result2 * 31 + (this.city == null ? 0 : this.city.hashCode());
        result2 = result2 * 31 + (this.state == null ? 0 : this.state.hashCode());
        result2 = result2 * 31 + (this.country == null ? 0 : this.country.hashCode());
        result2 = result2 * 31 + (this.zipCode == null ? 0 : this.zipCode.hashCode());
        result2 = result2 * 31 + this.email.hashCode();
        result2 = result2 * 31 + this.phone.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingRequest)) {
            return false;
        }
        BookingRequest bookingRequest = (BookingRequest)other;
        if (!Intrinsics.areEqual((Object)this.selectedDate, (Object)bookingRequest.selectedDate)) {
            return false;
        }
        if (this.numberOfGuests != bookingRequest.numberOfGuests) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.packageType, (Object)bookingRequest.packageType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)bookingRequest.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)bookingRequest.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addressLine1, (Object)bookingRequest.addressLine1)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addressLine2, (Object)bookingRequest.addressLine2)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.city, (Object)bookingRequest.city)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.state, (Object)bookingRequest.state)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)bookingRequest.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.zipCode, (Object)bookingRequest.zipCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)bookingRequest.email)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.phone, (Object)bookingRequest.phone);
    }
}

