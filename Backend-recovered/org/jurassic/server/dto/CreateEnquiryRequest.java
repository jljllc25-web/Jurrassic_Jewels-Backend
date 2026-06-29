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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JG\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001e"}, d2={"Lorg/jurassic/server/dto/CreateEnquiryRequest;", "", "firstName", "", "lastName", "email", "phone", "country", "message", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountry", "()Ljava/lang/String;", "getEmail", "getFirstName", "getLastName", "getMessage", "getPhone", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class CreateEnquiryRequest {
    @NotNull
    private final String firstName;
    @NotNull
    private final String lastName;
    @NotNull
    private final String email;
    @NotNull
    private final String phone;
    @NotNull
    private final String country;
    @Nullable
    private final String message;

    public CreateEnquiryRequest(@NotNull String firstName, @NotNull String lastName, @NotNull String email, @NotNull String phone, @NotNull String country, @Nullable String message) {
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)country, (String)"country");
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.country = country;
        this.message = message;
    }

    public /* synthetic */ CreateEnquiryRequest(String string, String string2, String string3, String string4, String string5, String string6, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x20) != 0) {
            string6 = null;
        }
        this(string, string2, string3, string4, string5, string6);
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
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
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String component1() {
        return this.firstName;
    }

    @NotNull
    public final String component2() {
        return this.lastName;
    }

    @NotNull
    public final String component3() {
        return this.email;
    }

    @NotNull
    public final String component4() {
        return this.phone;
    }

    @NotNull
    public final String component5() {
        return this.country;
    }

    @Nullable
    public final String component6() {
        return this.message;
    }

    @NotNull
    public final CreateEnquiryRequest copy(@NotNull String firstName, @NotNull String lastName, @NotNull String email, @NotNull String phone, @NotNull String country, @Nullable String message) {
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)country, (String)"country");
        return new CreateEnquiryRequest(firstName, lastName, email, phone, country, message);
    }

    public static /* synthetic */ CreateEnquiryRequest copy$default(CreateEnquiryRequest createEnquiryRequest, String string, String string2, String string3, String string4, String string5, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = createEnquiryRequest.firstName;
        }
        if ((n & 2) != 0) {
            string2 = createEnquiryRequest.lastName;
        }
        if ((n & 4) != 0) {
            string3 = createEnquiryRequest.email;
        }
        if ((n & 8) != 0) {
            string4 = createEnquiryRequest.phone;
        }
        if ((n & 0x10) != 0) {
            string5 = createEnquiryRequest.country;
        }
        if ((n & 0x20) != 0) {
            string6 = createEnquiryRequest.message;
        }
        return createEnquiryRequest.copy(string, string2, string3, string4, string5, string6);
    }

    @NotNull
    public String toString() {
        return "CreateEnquiryRequest(firstName=" + this.firstName + ", lastName=" + this.lastName + ", email=" + this.email + ", phone=" + this.phone + ", country=" + this.country + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result2 = this.firstName.hashCode();
        result2 = result2 * 31 + this.lastName.hashCode();
        result2 = result2 * 31 + this.email.hashCode();
        result2 = result2 * 31 + this.phone.hashCode();
        result2 = result2 * 31 + this.country.hashCode();
        result2 = result2 * 31 + (this.message == null ? 0 : this.message.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateEnquiryRequest)) {
            return false;
        }
        CreateEnquiryRequest createEnquiryRequest = (CreateEnquiryRequest)other;
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)createEnquiryRequest.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)createEnquiryRequest.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)createEnquiryRequest.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)createEnquiryRequest.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)createEnquiryRequest.country)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)createEnquiryRequest.message);
    }
}

