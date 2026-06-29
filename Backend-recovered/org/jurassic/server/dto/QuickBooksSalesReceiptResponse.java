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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\nH\u00c6\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006!"}, d2={"Lorg/jurassic/server/dto/QuickBooksSalesReceiptResponse;", "", "id", "", "docNumber", "totalAmt", "", "syncToken", "domain", "sparse", "", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Z)V", "getDocNumber", "()Ljava/lang/String;", "getDomain", "getId", "getSparse", "()Z", "getSyncToken", "getTotalAmt", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksSalesReceiptResponse {
    @NotNull
    private final String id;
    @Nullable
    private final String docNumber;
    private final double totalAmt;
    @NotNull
    private final String syncToken;
    @NotNull
    private final String domain;
    private final boolean sparse;

    public QuickBooksSalesReceiptResponse(@JsonProperty(value="Id") @NotNull String id, @JsonProperty(value="DocNumber") @Nullable String docNumber, @JsonProperty(value="TotalAmt") double totalAmt, @JsonProperty(value="SyncToken") @NotNull String syncToken, @JsonProperty(value="domain") @NotNull String domain, @JsonProperty(value="sparse") boolean sparse) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)syncToken, (String)"syncToken");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        this.id = id;
        this.docNumber = docNumber;
        this.totalAmt = totalAmt;
        this.syncToken = syncToken;
        this.domain = domain;
        this.sparse = sparse;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getDocNumber() {
        return this.docNumber;
    }

    public final double getTotalAmt() {
        return this.totalAmt;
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

    @Nullable
    public final String component2() {
        return this.docNumber;
    }

    public final double component3() {
        return this.totalAmt;
    }

    @NotNull
    public final String component4() {
        return this.syncToken;
    }

    @NotNull
    public final String component5() {
        return this.domain;
    }

    public final boolean component6() {
        return this.sparse;
    }

    @NotNull
    public final QuickBooksSalesReceiptResponse copy(@JsonProperty(value="Id") @NotNull String id, @JsonProperty(value="DocNumber") @Nullable String docNumber, @JsonProperty(value="TotalAmt") double totalAmt, @JsonProperty(value="SyncToken") @NotNull String syncToken, @JsonProperty(value="domain") @NotNull String domain, @JsonProperty(value="sparse") boolean sparse) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)syncToken, (String)"syncToken");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        return new QuickBooksSalesReceiptResponse(id, docNumber, totalAmt, syncToken, domain, sparse);
    }

    public static /* synthetic */ QuickBooksSalesReceiptResponse copy$default(QuickBooksSalesReceiptResponse quickBooksSalesReceiptResponse, String string, String string2, double d, String string3, String string4, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksSalesReceiptResponse.id;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksSalesReceiptResponse.docNumber;
        }
        if ((n & 4) != 0) {
            d = quickBooksSalesReceiptResponse.totalAmt;
        }
        if ((n & 8) != 0) {
            string3 = quickBooksSalesReceiptResponse.syncToken;
        }
        if ((n & 0x10) != 0) {
            string4 = quickBooksSalesReceiptResponse.domain;
        }
        if ((n & 0x20) != 0) {
            bl = quickBooksSalesReceiptResponse.sparse;
        }
        return quickBooksSalesReceiptResponse.copy(string, string2, d, string3, string4, bl);
    }

    @NotNull
    public String toString() {
        return "QuickBooksSalesReceiptResponse(id=" + this.id + ", docNumber=" + this.docNumber + ", totalAmt=" + this.totalAmt + ", syncToken=" + this.syncToken + ", domain=" + this.domain + ", sparse=" + this.sparse + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + (this.docNumber == null ? 0 : this.docNumber.hashCode());
        result2 = result2 * 31 + Double.hashCode(this.totalAmt);
        result2 = result2 * 31 + this.syncToken.hashCode();
        result2 = result2 * 31 + this.domain.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.sparse);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksSalesReceiptResponse)) {
            return false;
        }
        QuickBooksSalesReceiptResponse quickBooksSalesReceiptResponse = (QuickBooksSalesReceiptResponse)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)quickBooksSalesReceiptResponse.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.docNumber, (Object)quickBooksSalesReceiptResponse.docNumber)) {
            return false;
        }
        if (Double.compare(this.totalAmt, quickBooksSalesReceiptResponse.totalAmt) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.syncToken, (Object)quickBooksSalesReceiptResponse.syncToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domain, (Object)quickBooksSalesReceiptResponse.domain)) {
            return false;
        }
        return this.sparse == quickBooksSalesReceiptResponse.sparse;
    }
}

