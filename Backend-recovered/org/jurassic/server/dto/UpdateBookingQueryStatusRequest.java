/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotBlank
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import jakarta.validation.constraints.NotBlank;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J+\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lorg/jurassic/server/dto/UpdateBookingQueryStatusRequest;", "", "status", "", "adminResponse", "adminNotes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdminNotes", "()Ljava/lang/String;", "getAdminResponse", "getStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class UpdateBookingQueryStatusRequest {
    @NotNull
    private final String status;
    @Nullable
    private final String adminResponse;
    @Nullable
    private final String adminNotes;

    public UpdateBookingQueryStatusRequest(@NotBlank(message="Status is required") @NotNull String status, @Nullable String adminResponse, @Nullable String adminNotes) {
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        this.status = status;
        this.adminResponse = adminResponse;
        this.adminNotes = adminNotes;
    }

    public /* synthetic */ UpdateBookingQueryStatusRequest(String string, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        this(string, string2, string3);
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getAdminResponse() {
        return this.adminResponse;
    }

    @Nullable
    public final String getAdminNotes() {
        return this.adminNotes;
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @Nullable
    public final String component2() {
        return this.adminResponse;
    }

    @Nullable
    public final String component3() {
        return this.adminNotes;
    }

    @NotNull
    public final UpdateBookingQueryStatusRequest copy(@NotBlank(message="Status is required") @NotNull String status, @Nullable String adminResponse, @Nullable String adminNotes) {
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        return new UpdateBookingQueryStatusRequest(status, adminResponse, adminNotes);
    }

    public static /* synthetic */ UpdateBookingQueryStatusRequest copy$default(UpdateBookingQueryStatusRequest updateBookingQueryStatusRequest, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = updateBookingQueryStatusRequest.status;
        }
        if ((n & 2) != 0) {
            string2 = updateBookingQueryStatusRequest.adminResponse;
        }
        if ((n & 4) != 0) {
            string3 = updateBookingQueryStatusRequest.adminNotes;
        }
        return updateBookingQueryStatusRequest.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "UpdateBookingQueryStatusRequest(status=" + this.status + ", adminResponse=" + this.adminResponse + ", adminNotes=" + this.adminNotes + ")";
    }

    public int hashCode() {
        int result2 = this.status.hashCode();
        result2 = result2 * 31 + (this.adminResponse == null ? 0 : this.adminResponse.hashCode());
        result2 = result2 * 31 + (this.adminNotes == null ? 0 : this.adminNotes.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateBookingQueryStatusRequest)) {
            return false;
        }
        UpdateBookingQueryStatusRequest updateBookingQueryStatusRequest = (UpdateBookingQueryStatusRequest)other;
        if (!Intrinsics.areEqual((Object)this.status, (Object)updateBookingQueryStatusRequest.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.adminResponse, (Object)updateBookingQueryStatusRequest.adminResponse)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.adminNotes, (Object)updateBookingQueryStatusRequest.adminNotes);
    }
}

