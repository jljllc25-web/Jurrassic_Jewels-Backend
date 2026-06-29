/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.Email
 *  jakarta.validation.constraints.NotBlank
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J7\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0018"}, d2={"Lorg/jurassic/server/dto/GuestRegisterRequest;", "", "email", "", "firstName", "lastName", "phone", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getFirstName", "getLastName", "getPhone", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class GuestRegisterRequest {
    @NotNull
    private final String email;
    @Nullable
    private final String firstName;
    @Nullable
    private final String lastName;
    @Nullable
    private final String phone;

    public GuestRegisterRequest(@NotBlank(message="Email is required") @Email(message="Email should be valid") @NotNull String email, @Nullable String firstName, @Nullable String lastName, @Nullable String phone) {
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }

    public /* synthetic */ GuestRegisterRequest(String string, String string2, String string3, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        this(string, string2, string3, string4);
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final String component1() {
        return this.email;
    }

    @Nullable
    public final String component2() {
        return this.firstName;
    }

    @Nullable
    public final String component3() {
        return this.lastName;
    }

    @Nullable
    public final String component4() {
        return this.phone;
    }

    @NotNull
    public final GuestRegisterRequest copy(@NotBlank(message="Email is required") @Email(message="Email should be valid") @NotNull String email, @Nullable String firstName, @Nullable String lastName, @Nullable String phone) {
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        return new GuestRegisterRequest(email, firstName, lastName, phone);
    }

    public static /* synthetic */ GuestRegisterRequest copy$default(GuestRegisterRequest guestRegisterRequest, String string, String string2, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = guestRegisterRequest.email;
        }
        if ((n & 2) != 0) {
            string2 = guestRegisterRequest.firstName;
        }
        if ((n & 4) != 0) {
            string3 = guestRegisterRequest.lastName;
        }
        if ((n & 8) != 0) {
            string4 = guestRegisterRequest.phone;
        }
        return guestRegisterRequest.copy(string, string2, string3, string4);
    }

    @NotNull
    public String toString() {
        return "GuestRegisterRequest(email=" + this.email + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", phone=" + this.phone + ")";
    }

    public int hashCode() {
        int result2 = this.email.hashCode();
        result2 = result2 * 31 + (this.firstName == null ? 0 : this.firstName.hashCode());
        result2 = result2 * 31 + (this.lastName == null ? 0 : this.lastName.hashCode());
        result2 = result2 * 31 + (this.phone == null ? 0 : this.phone.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestRegisterRequest)) {
            return false;
        }
        GuestRegisterRequest guestRegisterRequest = (GuestRegisterRequest)other;
        if (!Intrinsics.areEqual((Object)this.email, (Object)guestRegisterRequest.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)guestRegisterRequest.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)guestRegisterRequest.lastName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.phone, (Object)guestRegisterRequest.phone);
    }
}

