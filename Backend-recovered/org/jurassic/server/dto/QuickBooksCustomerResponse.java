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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\bH\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001c"}, d2={"Lorg/jurassic/server/dto/QuickBooksCustomerResponse;", "", "id", "", "displayName", "syncToken", "domain", "sparse", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDisplayName", "()Ljava/lang/String;", "getDomain", "getId", "getSparse", "()Z", "getSyncToken", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksCustomerResponse {
    @NotNull
    private final String id;
    @NotNull
    private final String displayName;
    @NotNull
    private final String syncToken;
    @NotNull
    private final String domain;
    private final boolean sparse;

    public QuickBooksCustomerResponse(@JsonProperty(value="Id") @NotNull String id, @JsonProperty(value="DisplayName") @NotNull String displayName, @JsonProperty(value="SyncToken") @NotNull String syncToken, @JsonProperty(value="domain") @NotNull String domain, @JsonProperty(value="sparse") boolean sparse) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)displayName, (String)"displayName");
        Intrinsics.checkNotNullParameter((Object)syncToken, (String)"syncToken");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        this.id = id;
        this.displayName = displayName;
        this.syncToken = syncToken;
        this.domain = domain;
        this.sparse = sparse;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final String getSyncToken() {
        return this.syncToken;
    }

    @NotNull
    public final String getDomain() {
        return this.domain;
    }

    public final boolean getSparse() {
        return this.sparse;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.displayName;
    }

    @NotNull
    public final String component3() {
        return this.syncToken;
    }

    @NotNull
    public final String component4() {
        return this.domain;
    }

    public final boolean component5() {
        return this.sparse;
    }

    @NotNull
    public final QuickBooksCustomerResponse copy(@JsonProperty(value="Id") @NotNull String id, @JsonProperty(value="DisplayName") @NotNull String displayName, @JsonProperty(value="SyncToken") @NotNull String syncToken, @JsonProperty(value="domain") @NotNull String domain, @JsonProperty(value="sparse") boolean sparse) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)displayName, (String)"displayName");
        Intrinsics.checkNotNullParameter((Object)syncToken, (String)"syncToken");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        return new QuickBooksCustomerResponse(id, displayName, syncToken, domain, sparse);
    }

    public static /* synthetic */ QuickBooksCustomerResponse copy$default(QuickBooksCustomerResponse quickBooksCustomerResponse, String string, String string2, String string3, String string4, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksCustomerResponse.id;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksCustomerResponse.displayName;
        }
        if ((n & 4) != 0) {
            string3 = quickBooksCustomerResponse.syncToken;
        }
        if ((n & 8) != 0) {
            string4 = quickBooksCustomerResponse.domain;
        }
        if ((n & 0x10) != 0) {
            bl = quickBooksCustomerResponse.sparse;
        }
        return quickBooksCustomerResponse.copy(string, string2, string3, string4, bl);
    }

    @NotNull
    public String toString() {
        return "QuickBooksCustomerResponse(id=" + this.id + ", displayName=" + this.displayName + ", syncToken=" + this.syncToken + ", domain=" + this.domain + ", sparse=" + this.sparse + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.displayName.hashCode();
        result2 = result2 * 31 + this.syncToken.hashCode();
        result2 = result2 * 31 + this.domain.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.sparse);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksCustomerResponse)) {
            return false;
        }
        QuickBooksCustomerResponse quickBooksCustomerResponse = (QuickBooksCustomerResponse)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)quickBooksCustomerResponse.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.displayName, (Object)quickBooksCustomerResponse.displayName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.syncToken, (Object)quickBooksCustomerResponse.syncToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domain, (Object)quickBooksCustomerResponse.domain)) {
            return false;
        }
        return this.sparse == quickBooksCustomerResponse.sparse;
    }
}

