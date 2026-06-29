/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.QuickBooksInvoiceUpdateLine;

@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0006H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00a8\u0006\u001c"}, d2={"Lorg/jurassic/server/dto/QuickBooksInvoiceUpdate;", "", "id", "", "syncToken", "sparse", "", "line", "", "Lorg/jurassic/server/dto/QuickBooksInvoiceUpdateLine;", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getId", "()Ljava/lang/String;", "getLine", "()Ljava/util/List;", "getSparse", "()Z", "getSyncToken", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksInvoiceUpdate {
    @NotNull
    private final String id;
    @NotNull
    private final String syncToken;
    private final boolean sparse;
    @NotNull
    private final List<QuickBooksInvoiceUpdateLine> line;

    public QuickBooksInvoiceUpdate(@JsonProperty(value="Id") @NotNull String id, @JsonProperty(value="SyncToken") @NotNull String syncToken, @JsonProperty(value="sparse") boolean sparse, @JsonProperty(value="Line") @NotNull List<QuickBooksInvoiceUpdateLine> line) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)syncToken, (String)"syncToken");
        Intrinsics.checkNotNullParameter(line, (String)"line");
        this.id = id;
        this.syncToken = syncToken;
        this.sparse = sparse;
        this.line = line;
    }

    public /* synthetic */ QuickBooksInvoiceUpdate(String string, String string2, boolean bl, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            bl = true;
        }
        this(string, string2, bl, list);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getSyncToken() {
        return this.syncToken;
    }

    public final boolean getSparse() {
        return this.sparse;
    }

    @NotNull
    public final List<QuickBooksInvoiceUpdateLine> getLine() {
        return this.line;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.syncToken;
    }

    public final boolean component3() {
        return this.sparse;
    }

    @NotNull
    public final List<QuickBooksInvoiceUpdateLine> component4() {
        return this.line;
    }

    @NotNull
    public final QuickBooksInvoiceUpdate copy(@JsonProperty(value="Id") @NotNull String id, @JsonProperty(value="SyncToken") @NotNull String syncToken, @JsonProperty(value="sparse") boolean sparse, @JsonProperty(value="Line") @NotNull List<QuickBooksInvoiceUpdateLine> line) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)syncToken, (String)"syncToken");
        Intrinsics.checkNotNullParameter(line, (String)"line");
        return new QuickBooksInvoiceUpdate(id, syncToken, sparse, line);
    }

    public static /* synthetic */ QuickBooksInvoiceUpdate copy$default(QuickBooksInvoiceUpdate quickBooksInvoiceUpdate, String string, String string2, boolean bl, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksInvoiceUpdate.id;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksInvoiceUpdate.syncToken;
        }
        if ((n & 4) != 0) {
            bl = quickBooksInvoiceUpdate.sparse;
        }
        if ((n & 8) != 0) {
            list = quickBooksInvoiceUpdate.line;
        }
        return quickBooksInvoiceUpdate.copy(string, string2, bl, list);
    }

    @NotNull
    public String toString() {
        return "QuickBooksInvoiceUpdate(id=" + this.id + ", syncToken=" + this.syncToken + ", sparse=" + this.sparse + ", line=" + this.line + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.syncToken.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.sparse);
        result2 = result2 * 31 + ((Object)this.line).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksInvoiceUpdate)) {
            return false;
        }
        QuickBooksInvoiceUpdate quickBooksInvoiceUpdate = (QuickBooksInvoiceUpdate)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)quickBooksInvoiceUpdate.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.syncToken, (Object)quickBooksInvoiceUpdate.syncToken)) {
            return false;
        }
        if (this.sparse != quickBooksInvoiceUpdate.sparse) {
            return false;
        }
        return Intrinsics.areEqual(this.line, quickBooksInvoiceUpdate.line);
    }
}

