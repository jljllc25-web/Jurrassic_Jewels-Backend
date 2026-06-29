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
import org.jurassic.server.dto.QuickBooksEmailAddress;
import org.jurassic.server.dto.QuickBooksPhoneNumber;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lorg/jurassic/server/dto/QuickBooksCustomerCreate;", "", "displayName", "", "primaryEmailAddr", "Lorg/jurassic/server/dto/QuickBooksEmailAddress;", "primaryPhone", "Lorg/jurassic/server/dto/QuickBooksPhoneNumber;", "(Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksEmailAddress;Lorg/jurassic/server/dto/QuickBooksPhoneNumber;)V", "getDisplayName", "()Ljava/lang/String;", "getPrimaryEmailAddr", "()Lorg/jurassic/server/dto/QuickBooksEmailAddress;", "getPrimaryPhone", "()Lorg/jurassic/server/dto/QuickBooksPhoneNumber;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksCustomerCreate {
    @NotNull
    private final String displayName;
    @Nullable
    private final QuickBooksEmailAddress primaryEmailAddr;
    @Nullable
    private final QuickBooksPhoneNumber primaryPhone;

    public QuickBooksCustomerCreate(@JsonProperty(value="DisplayName") @NotNull String displayName, @JsonProperty(value="PrimaryEmailAddr") @Nullable QuickBooksEmailAddress primaryEmailAddr, @JsonProperty(value="PrimaryPhone") @Nullable QuickBooksPhoneNumber primaryPhone) {
        Intrinsics.checkNotNullParameter((Object)displayName, (String)"displayName");
        this.displayName = displayName;
        this.primaryEmailAddr = primaryEmailAddr;
        this.primaryPhone = primaryPhone;
    }

    public /* synthetic */ QuickBooksCustomerCreate(String string, QuickBooksEmailAddress quickBooksEmailAddress, QuickBooksPhoneNumber quickBooksPhoneNumber, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            quickBooksEmailAddress = null;
        }
        if ((n & 4) != 0) {
            quickBooksPhoneNumber = null;
        }
        this(string, quickBooksEmailAddress, quickBooksPhoneNumber);
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final QuickBooksEmailAddress getPrimaryEmailAddr() {
        return this.primaryEmailAddr;
    }

    @Nullable
    public final QuickBooksPhoneNumber getPrimaryPhone() {
        return this.primaryPhone;
    }

    @NotNull
    public final String component1() {
        return this.displayName;
    }

    @Nullable
    public final QuickBooksEmailAddress component2() {
        return this.primaryEmailAddr;
    }

    @Nullable
    public final QuickBooksPhoneNumber component3() {
        return this.primaryPhone;
    }

    @NotNull
    public final QuickBooksCustomerCreate copy(@JsonProperty(value="DisplayName") @NotNull String displayName, @JsonProperty(value="PrimaryEmailAddr") @Nullable QuickBooksEmailAddress primaryEmailAddr, @JsonProperty(value="PrimaryPhone") @Nullable QuickBooksPhoneNumber primaryPhone) {
        Intrinsics.checkNotNullParameter((Object)displayName, (String)"displayName");
        return new QuickBooksCustomerCreate(displayName, primaryEmailAddr, primaryPhone);
    }

    public static /* synthetic */ QuickBooksCustomerCreate copy$default(QuickBooksCustomerCreate quickBooksCustomerCreate, String string, QuickBooksEmailAddress quickBooksEmailAddress, QuickBooksPhoneNumber quickBooksPhoneNumber, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksCustomerCreate.displayName;
        }
        if ((n & 2) != 0) {
            quickBooksEmailAddress = quickBooksCustomerCreate.primaryEmailAddr;
        }
        if ((n & 4) != 0) {
            quickBooksPhoneNumber = quickBooksCustomerCreate.primaryPhone;
        }
        return quickBooksCustomerCreate.copy(string, quickBooksEmailAddress, quickBooksPhoneNumber);
    }

    @NotNull
    public String toString() {
        return "QuickBooksCustomerCreate(displayName=" + this.displayName + ", primaryEmailAddr=" + this.primaryEmailAddr + ", primaryPhone=" + this.primaryPhone + ")";
    }

    public int hashCode() {
        int result2 = this.displayName.hashCode();
        result2 = result2 * 31 + (this.primaryEmailAddr == null ? 0 : this.primaryEmailAddr.hashCode());
        result2 = result2 * 31 + (this.primaryPhone == null ? 0 : this.primaryPhone.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksCustomerCreate)) {
            return false;
        }
        QuickBooksCustomerCreate quickBooksCustomerCreate = (QuickBooksCustomerCreate)other;
        if (!Intrinsics.areEqual((Object)this.displayName, (Object)quickBooksCustomerCreate.displayName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.primaryEmailAddr, (Object)quickBooksCustomerCreate.primaryEmailAddr)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.primaryPhone, (Object)quickBooksCustomerCreate.primaryPhone);
    }
}

