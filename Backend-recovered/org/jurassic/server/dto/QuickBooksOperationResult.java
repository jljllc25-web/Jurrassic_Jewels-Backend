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

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\u0006J\u0015\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J+\u0010\r\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lorg/jurassic/server/dto/QuickBooksOperationResult;", "", "body", "", "", "intuitTid", "(Ljava/util/Map;Ljava/lang/String;)V", "getBody", "()Ljava/util/Map;", "getIntuitTid", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksOperationResult {
    @NotNull
    private final Map<String, Object> body;
    @Nullable
    private final String intuitTid;

    public QuickBooksOperationResult(@NotNull Map<String, ? extends Object> body, @Nullable String intuitTid) {
        Intrinsics.checkNotNullParameter(body, (String)"body");
        this.body = body;
        this.intuitTid = intuitTid;
    }

    @NotNull
    public final Map<String, Object> getBody() {
        return this.body;
    }

    @Nullable
    public final String getIntuitTid() {
        return this.intuitTid;
    }

    @NotNull
    public final Map<String, Object> component1() {
        return this.body;
    }

    @Nullable
    public final String component2() {
        return this.intuitTid;
    }

    @NotNull
    public final QuickBooksOperationResult copy(@NotNull Map<String, ? extends Object> body, @Nullable String intuitTid) {
        Intrinsics.checkNotNullParameter(body, (String)"body");
        return new QuickBooksOperationResult(body, intuitTid);
    }

    public static /* synthetic */ QuickBooksOperationResult copy$default(QuickBooksOperationResult quickBooksOperationResult, Map map, String string, int n, Object object) {
        if ((n & 1) != 0) {
            map = quickBooksOperationResult.body;
        }
        if ((n & 2) != 0) {
            string = quickBooksOperationResult.intuitTid;
        }
        return quickBooksOperationResult.copy(map, string);
    }

    @NotNull
    public String toString() {
        return "QuickBooksOperationResult(body=" + this.body + ", intuitTid=" + this.intuitTid + ")";
    }

    public int hashCode() {
        int result2 = ((Object)this.body).hashCode();
        result2 = result2 * 31 + (this.intuitTid == null ? 0 : this.intuitTid.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksOperationResult)) {
            return false;
        }
        QuickBooksOperationResult quickBooksOperationResult = (QuickBooksOperationResult)other;
        if (!Intrinsics.areEqual(this.body, quickBooksOperationResult.body)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.intuitTid, (Object)quickBooksOperationResult.intuitTid);
    }
}

