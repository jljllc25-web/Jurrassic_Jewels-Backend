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
import org.jurassic.server.dto.QuickBooksQueryResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\u0010\b\u0003\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0010\b\u0003\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lorg/jurassic/server/dto/QuickBooksCreateResponse;", "T", "", "queryResponse", "Lorg/jurassic/server/dto/QuickBooksQueryResponse;", "time", "", "(Lorg/jurassic/server/dto/QuickBooksQueryResponse;Ljava/lang/String;)V", "getQueryResponse", "()Lorg/jurassic/server/dto/QuickBooksQueryResponse;", "getTime", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksCreateResponse<T> {
    @Nullable
    private final QuickBooksQueryResponse<T> queryResponse;
    @Nullable
    private final String time;

    public QuickBooksCreateResponse(@JsonProperty(value="QueryResponse") @Nullable QuickBooksQueryResponse<T> queryResponse, @JsonProperty(value="time") @Nullable String time) {
        this.queryResponse = queryResponse;
        this.time = time;
    }

    public /* synthetic */ QuickBooksCreateResponse(QuickBooksQueryResponse quickBooksQueryResponse, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            quickBooksQueryResponse = null;
        }
        if ((n & 2) != 0) {
            string = null;
        }
        this(quickBooksQueryResponse, string);
    }

    @Nullable
    public final QuickBooksQueryResponse<T> getQueryResponse() {
        return this.queryResponse;
    }

    @Nullable
    public final String getTime() {
        return this.time;
    }

    @Nullable
    public final QuickBooksQueryResponse<T> component1() {
        return this.queryResponse;
    }

    @Nullable
    public final String component2() {
        return this.time;
    }

    @NotNull
    public final QuickBooksCreateResponse<T> copy(@JsonProperty(value="QueryResponse") @Nullable QuickBooksQueryResponse<T> queryResponse, @JsonProperty(value="time") @Nullable String time) {
        return new QuickBooksCreateResponse<T>(queryResponse, time);
    }

    public static /* synthetic */ QuickBooksCreateResponse copy$default(QuickBooksCreateResponse quickBooksCreateResponse, QuickBooksQueryResponse quickBooksQueryResponse, String string, int n, Object object) {
        if ((n & 1) != 0) {
            quickBooksQueryResponse = quickBooksCreateResponse.queryResponse;
        }
        if ((n & 2) != 0) {
            string = quickBooksCreateResponse.time;
        }
        return quickBooksCreateResponse.copy(quickBooksQueryResponse, string);
    }

    @NotNull
    public String toString() {
        return "QuickBooksCreateResponse(queryResponse=" + this.queryResponse + ", time=" + this.time + ")";
    }

    public int hashCode() {
        int result2 = this.queryResponse == null ? 0 : this.queryResponse.hashCode();
        result2 = result2 * 31 + (this.time == null ? 0 : this.time.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksCreateResponse)) {
            return false;
        }
        QuickBooksCreateResponse quickBooksCreateResponse = (QuickBooksCreateResponse)other;
        if (!Intrinsics.areEqual(this.queryResponse, quickBooksCreateResponse.queryResponse)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.time, (Object)quickBooksCreateResponse.time);
    }

    public QuickBooksCreateResponse() {
        this(null, null, 3, null);
    }
}

