/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\b\b\u0001\u0010\u0003\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00028\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0003\u0010\u0003\u001a\u00028\u0000H\u00c6\u0001\u00a2\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0013\u0010\u0003\u001a\u00028\u0000\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0012"}, d2={"Lorg/jurassic/server/dto/QuickBooksCreateRequest;", "T", "", "obj", "(Ljava/lang/Object;)V", "getObj", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lorg/jurassic/server/dto/QuickBooksCreateRequest;", "equals", "", "other", "hashCode", "", "toString", "", "server"})
public final class QuickBooksCreateRequest<T> {
    private final T obj;

    public QuickBooksCreateRequest(@JsonProperty(value="object") T obj) {
        this.obj = obj;
    }

    public final T getObj() {
        return this.obj;
    }

    public final T component1() {
        return this.obj;
    }

    @NotNull
    public final QuickBooksCreateRequest<T> copy(@JsonProperty(value="object") T obj) {
        return new QuickBooksCreateRequest<T>(obj);
    }

    public static /* synthetic */ QuickBooksCreateRequest copy$default(QuickBooksCreateRequest quickBooksCreateRequest, Object object, int n, Object object2) {
        if ((n & 1) != 0) {
            object = quickBooksCreateRequest.obj;
        }
        return quickBooksCreateRequest.copy(object);
    }

    @NotNull
    public String toString() {
        return "QuickBooksCreateRequest(obj=" + this.obj + ")";
    }

    public int hashCode() {
        return this.obj == null ? 0 : this.obj.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksCreateRequest)) {
            return false;
        }
        QuickBooksCreateRequest quickBooksCreateRequest = (QuickBooksCreateRequest)other;
        return Intrinsics.areEqual(this.obj, quickBooksCreateRequest.obj);
    }
}

