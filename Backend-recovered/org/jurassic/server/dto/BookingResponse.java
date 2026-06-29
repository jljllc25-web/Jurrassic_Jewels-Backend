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

import java.math.BigDecimal;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u00bd\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0019\u001a\u00020\t\u0012\u0006\u0010\u001a\u001a\u00020\t\u0012\u0006\u0010\u001b\u001a\u00020\t\u00a2\u0006\u0002\u0010\u001cJ\t\u00107\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010:\u001a\u00020\tH\u00c6\u0003J\t\u0010;\u001a\u00020\tH\u00c6\u0003J\t\u0010<\u001a\u00020\u0014H\u00c6\u0003J\t\u0010=\u001a\u00020\u0014H\u00c6\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010A\u001a\u00020\tH\u00c6\u0003J\t\u0010B\u001a\u00020\u0005H\u00c6\u0003J\t\u0010C\u001a\u00020\tH\u00c6\u0003J\t\u0010D\u001a\u00020\tH\u00c6\u0003J\t\u0010E\u001a\u00020\u0007H\u00c6\u0003J\t\u0010F\u001a\u00020\tH\u00c6\u0003J\t\u0010G\u001a\u00020\tH\u00c6\u0003J\t\u0010H\u001a\u00020\tH\u00c6\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u00eb\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010P\u001a\u00020\u0007H\u00d6\u0001J\t\u0010Q\u001a\u00020\tH\u00d6\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\u001a\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0011\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0011\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u0011\u0010\u0012\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001eR\u0011\u0010\u0019\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001eR\u0011\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0011\u0010\u001b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001e\u00a8\u0006R"}, d2={"Lorg/jurassic/server/dto/BookingResponse;", "", "id", "", "selectedDate", "Ljava/time/LocalDate;", "numberOfGuests", "", "packageType", "", "firstName", "lastName", "addressLine1", "addressLine2", "city", "state", "country", "email", "phone", "depositAmount", "Ljava/math/BigDecimal;", "totalAmount", "paymentId", "confirmationNumber", "invoiceId", "status", "createdAt", "updatedAt", "(JLjava/time/LocalDate;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddressLine1", "()Ljava/lang/String;", "getAddressLine2", "getCity", "getConfirmationNumber", "getCountry", "getCreatedAt", "getDepositAmount", "()Ljava/math/BigDecimal;", "getEmail", "getFirstName", "getId", "()J", "getInvoiceId", "getLastName", "getNumberOfGuests", "()I", "getPackageType", "getPaymentId", "getPhone", "getSelectedDate", "()Ljava/time/LocalDate;", "getState", "getStatus", "getTotalAmount", "getUpdatedAt", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "server"})
public final class BookingResponse {
    private final long id;
    @NotNull
    private final LocalDate selectedDate;
    private final int numberOfGuests;
    @NotNull
    private final String packageType;
    @NotNull
    private final String firstName;
    @NotNull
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
    @NotNull
    private final String email;
    @NotNull
    private final String phone;
    @NotNull
    private final BigDecimal depositAmount;
    @NotNull
    private final BigDecimal totalAmount;
    @Nullable
    private final String paymentId;
    @Nullable
    private final String confirmationNumber;
    @Nullable
    private final String invoiceId;
    @NotNull
    private final String status;
    @NotNull
    private final String createdAt;
    @NotNull
    private final String updatedAt;

    public BookingResponse(long id, @NotNull LocalDate selectedDate, int numberOfGuests, @NotNull String packageType, @NotNull String firstName, @NotNull String lastName, @Nullable String addressLine1, @Nullable String addressLine2, @Nullable String city, @Nullable String state, @Nullable String country, @NotNull String email, @NotNull String phone, @NotNull BigDecimal depositAmount, @NotNull BigDecimal totalAmount, @Nullable String paymentId, @Nullable String confirmationNumber, @Nullable String invoiceId, @NotNull String status, @NotNull String createdAt, @NotNull String updatedAt) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        Intrinsics.checkNotNullParameter((Object)packageType, (String)"packageType");
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)depositAmount, (String)"depositAmount");
        Intrinsics.checkNotNullParameter((Object)totalAmount, (String)"totalAmount");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.id = id;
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
        this.email = email;
        this.phone = phone;
        this.depositAmount = depositAmount;
        this.totalAmount = totalAmount;
        this.paymentId = paymentId;
        this.confirmationNumber = confirmationNumber;
        this.invoiceId = invoiceId;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final LocalDate getSelectedDate() {
        return this.selectedDate;
    }

    public final int getNumberOfGuests() {
        return this.numberOfGuests;
    }

    @NotNull
    public final String getPackageType() {
        return this.packageType;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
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

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final BigDecimal getDepositAmount() {
        return this.depositAmount;
    }

    @NotNull
    public final BigDecimal getTotalAmount() {
        return this.totalAmount;
    }

    @Nullable
    public final String getPaymentId() {
        return this.paymentId;
    }

    @Nullable
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String getInvoiceId() {
        return this.invoiceId;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final long component1() {
        return this.id;
    }

    @NotNull
    public final LocalDate component2() {
        return this.selectedDate;
    }

    public final int component3() {
        return this.numberOfGuests;
    }

    @NotNull
    public final String component4() {
        return this.packageType;
    }

    @NotNull
    public final String component5() {
        return this.firstName;
    }

    @NotNull
    public final String component6() {
        return this.lastName;
    }

    @Nullable
    public final String component7() {
        return this.addressLine1;
    }

    @Nullable
    public final String component8() {
        return this.addressLine2;
    }

    @Nullable
    public final String component9() {
        return this.city;
    }

    @Nullable
    public final String component10() {
        return this.state;
    }

    @Nullable
    public final String component11() {
        return this.country;
    }

    @NotNull
    public final String component12() {
        return this.email;
    }

    @NotNull
    public final String component13() {
        return this.phone;
    }

    @NotNull
    public final BigDecimal component14() {
        return this.depositAmount;
    }

    @NotNull
    public final BigDecimal component15() {
        return this.totalAmount;
    }

    @Nullable
    public final String component16() {
        return this.paymentId;
    }

    @Nullable
    public final String component17() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String component18() {
        return this.invoiceId;
    }

    @NotNull
    public final String component19() {
        return this.status;
    }

    @NotNull
    public final String component20() {
        return this.createdAt;
    }

    @NotNull
    public final String component21() {
        return this.updatedAt;
    }

    @NotNull
    public final BookingResponse copy(long id, @NotNull LocalDate selectedDate, int numberOfGuests, @NotNull String packageType, @NotNull String firstName, @NotNull String lastName, @Nullable String addressLine1, @Nullable String addressLine2, @Nullable String city, @Nullable String state, @Nullable String country, @NotNull String email, @NotNull String phone, @NotNull BigDecimal depositAmount, @NotNull BigDecimal totalAmount, @Nullable String paymentId, @Nullable String confirmationNumber, @Nullable String invoiceId, @NotNull String status, @NotNull String createdAt, @NotNull String updatedAt) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        Intrinsics.checkNotNullParameter((Object)packageType, (String)"packageType");
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)depositAmount, (String)"depositAmount");
        Intrinsics.checkNotNullParameter((Object)totalAmount, (String)"totalAmount");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new BookingResponse(id, selectedDate, numberOfGuests, packageType, firstName, lastName, addressLine1, addressLine2, city, state, country, email, phone, depositAmount, totalAmount, paymentId, confirmationNumber, invoiceId, status, createdAt, updatedAt);
    }

    public static /* synthetic */ BookingResponse copy$default(BookingResponse bookingResponse, long l, LocalDate localDate, int n, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, BigDecimal bigDecimal, BigDecimal bigDecimal2, String string11, String string12, String string13, String string14, String string15, String string16, int n2, Object object) {
        if ((n2 & 1) != 0) {
            l = bookingResponse.id;
        }
        if ((n2 & 2) != 0) {
            localDate = bookingResponse.selectedDate;
        }
        if ((n2 & 4) != 0) {
            n = bookingResponse.numberOfGuests;
        }
        if ((n2 & 8) != 0) {
            string = bookingResponse.packageType;
        }
        if ((n2 & 0x10) != 0) {
            string2 = bookingResponse.firstName;
        }
        if ((n2 & 0x20) != 0) {
            string3 = bookingResponse.lastName;
        }
        if ((n2 & 0x40) != 0) {
            string4 = bookingResponse.addressLine1;
        }
        if ((n2 & 0x80) != 0) {
            string5 = bookingResponse.addressLine2;
        }
        if ((n2 & 0x100) != 0) {
            string6 = bookingResponse.city;
        }
        if ((n2 & 0x200) != 0) {
            string7 = bookingResponse.state;
        }
        if ((n2 & 0x400) != 0) {
            string8 = bookingResponse.country;
        }
        if ((n2 & 0x800) != 0) {
            string9 = bookingResponse.email;
        }
        if ((n2 & 0x1000) != 0) {
            string10 = bookingResponse.phone;
        }
        if ((n2 & 0x2000) != 0) {
            bigDecimal = bookingResponse.depositAmount;
        }
        if ((n2 & 0x4000) != 0) {
            bigDecimal2 = bookingResponse.totalAmount;
        }
        if ((n2 & 0x8000) != 0) {
            string11 = bookingResponse.paymentId;
        }
        if ((n2 & 0x10000) != 0) {
            string12 = bookingResponse.confirmationNumber;
        }
        if ((n2 & 0x20000) != 0) {
            string13 = bookingResponse.invoiceId;
        }
        if ((n2 & 0x40000) != 0) {
            string14 = bookingResponse.status;
        }
        if ((n2 & 0x80000) != 0) {
            string15 = bookingResponse.createdAt;
        }
        if ((n2 & 0x100000) != 0) {
            string16 = bookingResponse.updatedAt;
        }
        return bookingResponse.copy(l, localDate, n, string, string2, string3, string4, string5, string6, string7, string8, string9, string10, bigDecimal, bigDecimal2, string11, string12, string13, string14, string15, string16);
    }

    @NotNull
    public String toString() {
        return "BookingResponse(id=" + this.id + ", selectedDate=" + this.selectedDate + ", numberOfGuests=" + this.numberOfGuests + ", packageType=" + this.packageType + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", addressLine1=" + this.addressLine1 + ", addressLine2=" + this.addressLine2 + ", city=" + this.city + ", state=" + this.state + ", country=" + this.country + ", email=" + this.email + ", phone=" + this.phone + ", depositAmount=" + this.depositAmount + ", totalAmount=" + this.totalAmount + ", paymentId=" + this.paymentId + ", confirmationNumber=" + this.confirmationNumber + ", invoiceId=" + this.invoiceId + ", status=" + this.status + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.id);
        result2 = result2 * 31 + this.selectedDate.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.numberOfGuests);
        result2 = result2 * 31 + this.packageType.hashCode();
        result2 = result2 * 31 + this.firstName.hashCode();
        result2 = result2 * 31 + this.lastName.hashCode();
        result2 = result2 * 31 + (this.addressLine1 == null ? 0 : this.addressLine1.hashCode());
        result2 = result2 * 31 + (this.addressLine2 == null ? 0 : this.addressLine2.hashCode());
        result2 = result2 * 31 + (this.city == null ? 0 : this.city.hashCode());
        result2 = result2 * 31 + (this.state == null ? 0 : this.state.hashCode());
        result2 = result2 * 31 + (this.country == null ? 0 : this.country.hashCode());
        result2 = result2 * 31 + this.email.hashCode();
        result2 = result2 * 31 + this.phone.hashCode();
        result2 = result2 * 31 + this.depositAmount.hashCode();
        result2 = result2 * 31 + this.totalAmount.hashCode();
        result2 = result2 * 31 + (this.paymentId == null ? 0 : this.paymentId.hashCode());
        result2 = result2 * 31 + (this.confirmationNumber == null ? 0 : this.confirmationNumber.hashCode());
        result2 = result2 * 31 + (this.invoiceId == null ? 0 : this.invoiceId.hashCode());
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + this.updatedAt.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingResponse)) {
            return false;
        }
        BookingResponse bookingResponse = (BookingResponse)other;
        if (this.id != bookingResponse.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.selectedDate, (Object)bookingResponse.selectedDate)) {
            return false;
        }
        if (this.numberOfGuests != bookingResponse.numberOfGuests) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.packageType, (Object)bookingResponse.packageType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)bookingResponse.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)bookingResponse.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addressLine1, (Object)bookingResponse.addressLine1)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addressLine2, (Object)bookingResponse.addressLine2)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.city, (Object)bookingResponse.city)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.state, (Object)bookingResponse.state)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)bookingResponse.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)bookingResponse.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)bookingResponse.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.depositAmount, (Object)bookingResponse.depositAmount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.totalAmount, (Object)bookingResponse.totalAmount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentId, (Object)bookingResponse.paymentId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.confirmationNumber, (Object)bookingResponse.confirmationNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.invoiceId, (Object)bookingResponse.invoiceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)bookingResponse.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)bookingResponse.createdAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)bookingResponse.updatedAt);
    }
}

