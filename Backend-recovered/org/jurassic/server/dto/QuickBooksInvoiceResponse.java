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
import org.jurassic.server.dto.QuickBooksTxnTaxDetailOut;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\rH\u00c6\u0003J]\u0010#\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\rH\u00c6\u0001J\u0013\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020'H\u00d6\u0001J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006)"}, d2={"Lorg/jurassic/server/dto/QuickBooksInvoiceResponse;", "", "id", "", "docNumber", "totalAmt", "", "balance", "txnTaxDetailOut", "Lorg/jurassic/server/dto/QuickBooksTxnTaxDetailOut;", "syncToken", "domain", "sparse", "", "(Ljava/lang/String;Ljava/lang/String;DDLorg/jurassic/server/dto/QuickBooksTxnTaxDetailOut;Ljava/lang/String;Ljava/lang/String;Z)V", "getBalance", "()D", "getDocNumber", "()Ljava/lang/String;", "getDomain", "getId", "getSparse", "()Z", "getSyncToken", "getTotalAmt", "getTxnTaxDetailOut", "()Lorg/jurassic/server/dto/QuickBooksTxnTaxDetailOut;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksInvoiceResponse {
    @NotNull
    private final String id;
    @Nullable
    private final String docNumber;
    private final double totalAmt;
    private final double balance;
    @Nullable
    private final QuickBooksTxnTaxDetailOut txnTaxDetailOut;
    @NotNull
    private final String syncToken;
    @NotNull
    private final String domain;
    private final boolean sparse;

    public QuickBooksInvoiceResponse(@JsonProperty(value="Id") @NotNull String id, @JsonProperty(value="DocNumber") @Nullable String docNumber, @JsonProperty(value="TotalAmt") double totalAmt, @JsonProperty(value="Balance") double balance, @JsonProperty(value="TxnTaxDetail") @Nullable QuickBooksTxnTaxDetailOut txnTaxDetailOut, @JsonProperty(value="SyncToken") @NotNull String syncToken, @JsonProperty(value="domain") @NotNull String domain, @JsonProperty(value="sparse") boolean sparse) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)syncToken, (String)"syncToken");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        this.id = id;
        this.docNumber = docNumber;
        this.totalAmt = totalAmt;
        this.balance = balance;
        this.txnTaxDetailOut = txnTaxDetailOut;
        this.syncToken = syncToken;
        this.domain = domain;
        this.sparse = sparse;
    }

    public /* synthetic */ QuickBooksInvoiceResponse(String string, String string2, double d, double d2, QuickBooksTxnTaxDetailOut quickBooksTxnTaxDetailOut, String string3, String string4, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x10) != 0) {
            quickBooksTxnTaxDetailOut = null;
        }
        this(string, string2, d, d2, quickBooksTxnTaxDetailOut, string3, string4, bl);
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

    public final double getBalance() {
        return this.balance;
    }

    @Nullable
    public final QuickBooksTxnTaxDetailOut getTxnTaxDetailOut() {
        return this.txnTaxDetailOut;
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

    public final double component4() {
        return this.balance;
    }

    @Nullable
    public final QuickBooksTxnTaxDetailOut component5() {
        return this.txnTaxDetailOut;
    }

    @NotNull
    public final String component6() {
        return this.syncToken;
    }

    @NotNull
    public final String component7() {
        return this.domain;
    }

    public final boolean component8() {
        return this.sparse;
    }

    @NotNull
    public final QuickBooksInvoiceResponse copy(@JsonProperty(value="Id") @NotNull String id, @JsonProperty(value="DocNumber") @Nullable String docNumber, @JsonProperty(value="TotalAmt") double totalAmt, @JsonProperty(value="Balance") double balance, @JsonProperty(value="TxnTaxDetail") @Nullable QuickBooksTxnTaxDetailOut txnTaxDetailOut, @JsonProperty(value="SyncToken") @NotNull String syncToken, @JsonProperty(value="domain") @NotNull String domain, @JsonProperty(value="sparse") boolean sparse) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)syncToken, (String)"syncToken");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        return new QuickBooksInvoiceResponse(id, docNumber, totalAmt, balance, txnTaxDetailOut, syncToken, domain, sparse);
    }

    public static /* synthetic */ QuickBooksInvoiceResponse copy$default(QuickBooksInvoiceResponse quickBooksInvoiceResponse, String string, String string2, double d, double d2, QuickBooksTxnTaxDetailOut quickBooksTxnTaxDetailOut, String string3, String string4, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksInvoiceResponse.id;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksInvoiceResponse.docNumber;
        }
        if ((n & 4) != 0) {
            d = quickBooksInvoiceResponse.totalAmt;
        }
        if ((n & 8) != 0) {
            d2 = quickBooksInvoiceResponse.balance;
        }
        if ((n & 0x10) != 0) {
            quickBooksTxnTaxDetailOut = quickBooksInvoiceResponse.txnTaxDetailOut;
        }
        if ((n & 0x20) != 0) {
            string3 = quickBooksInvoiceResponse.syncToken;
        }
        if ((n & 0x40) != 0) {
            string4 = quickBooksInvoiceResponse.domain;
        }
        if ((n & 0x80) != 0) {
            bl = quickBooksInvoiceResponse.sparse;
        }
        return quickBooksInvoiceResponse.copy(string, string2, d, d2, quickBooksTxnTaxDetailOut, string3, string4, bl);
    }

    @NotNull
    public String toString() {
        return "QuickBooksInvoiceResponse(id=" + this.id + ", docNumber=" + this.docNumber + ", totalAmt=" + this.totalAmt + ", balance=" + this.balance + ", txnTaxDetailOut=" + this.txnTaxDetailOut + ", syncToken=" + this.syncToken + ", domain=" + this.domain + ", sparse=" + this.sparse + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + (this.docNumber == null ? 0 : this.docNumber.hashCode());
        result2 = result2 * 31 + Double.hashCode(this.totalAmt);
        result2 = result2 * 31 + Double.hashCode(this.balance);
        result2 = result2 * 31 + (this.txnTaxDetailOut == null ? 0 : this.txnTaxDetailOut.hashCode());
        result2 = result2 * 31 + this.syncToken.hashCode();
        result2 = result2 * 31 + this.domain.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.sparse);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksInvoiceResponse)) {
            return false;
        }
        QuickBooksInvoiceResponse quickBooksInvoiceResponse = (QuickBooksInvoiceResponse)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)quickBooksInvoiceResponse.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.docNumber, (Object)quickBooksInvoiceResponse.docNumber)) {
            return false;
        }
        if (Double.compare(this.totalAmt, quickBooksInvoiceResponse.totalAmt) != 0) {
            return false;
        }
        if (Double.compare(this.balance, quickBooksInvoiceResponse.balance) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.txnTaxDetailOut, (Object)quickBooksInvoiceResponse.txnTaxDetailOut)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.syncToken, (Object)quickBooksInvoiceResponse.syncToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domain, (Object)quickBooksInvoiceResponse.domain)) {
            return false;
        }
        return this.sparse == quickBooksInvoiceResponse.sparse;
    }
}

