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

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u0004H\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0010"}, d2={"Lorg/jurassic/server/dto/UpdateImageOrderRequest;", "", "imageIds", "", "", "(Ljava/util/List;)V", "getImageIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "server"})
public final class UpdateImageOrderRequest {
    @NotNull
    private final List<Integer> imageIds;

    public UpdateImageOrderRequest(@NotNull List<Integer> imageIds) {
        Intrinsics.checkNotNullParameter(imageIds, (String)"imageIds");
        this.imageIds = imageIds;
    }

    @NotNull
    public final List<Integer> getImageIds() {
        return this.imageIds;
    }

    @NotNull
    public final List<Integer> component1() {
        return this.imageIds;
    }

    @NotNull
    public final UpdateImageOrderRequest copy(@NotNull List<Integer> imageIds) {
        Intrinsics.checkNotNullParameter(imageIds, (String)"imageIds");
        return new UpdateImageOrderRequest(imageIds);
    }

    public static /* synthetic */ UpdateImageOrderRequest copy$default(UpdateImageOrderRequest updateImageOrderRequest, List list, int n, Object object) {
        if ((n & 1) != 0) {
            list = updateImageOrderRequest.imageIds;
        }
        return updateImageOrderRequest.copy(list);
    }

    @NotNull
    public String toString() {
        return "UpdateImageOrderRequest(imageIds=" + this.imageIds + ")";
    }

    public int hashCode() {
        return ((Object)this.imageIds).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateImageOrderRequest)) {
            return false;
        }
        UpdateImageOrderRequest updateImageOrderRequest = (UpdateImageOrderRequest)other;
        return Intrinsics.areEqual(this.imageIds, updateImageOrderRequest.imageIds);
    }
}

