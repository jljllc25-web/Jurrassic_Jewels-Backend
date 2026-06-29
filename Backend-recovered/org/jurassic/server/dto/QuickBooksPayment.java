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
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.QuickBooksPaymentLine;
import org.jurassic.server.dto.QuickBooksReference;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u00c6\u0003JQ\u0010\u001e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013\u00a8\u0006%"}, d2={"Lorg/jurassic/server/dto/QuickBooksPayment;", "", "customerRef", "Lorg/jurassic/server/dto/QuickBooksReference;", "totalAmt", "", "privateNote", "", "paymentRefNum", "txnDate", "line", "", "Lorg/jurassic/server/dto/QuickBooksPaymentLine;", "(Lorg/jurassic/server/dto/QuickBooksReference;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCustomerRef", "()Lorg/jurassic/server/dto/QuickBooksReference;", "getLine", "()Ljava/util/List;", "getPaymentRefNum", "()Ljava/lang/String;", "getPrivateNote", "getTotalAmt", "()D", "getTxnDate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksPayment {
    @NotNull
    private final QuickBooksReference customerRef;
    private final double totalAmt;
    @Nullable
    private final String privateNote;
    @Nullable
    private final String paymentRefNum;
    @Nullable
    private final String txnDate;
    @NotNull
    private final List<QuickBooksPaymentLine> line;

    public QuickBooksPayment(@JsonProperty(value="CustomerRef") @NotNull QuickBooksReference customerRef, @JsonProperty(value="TotalAmt") double totalAmt, @JsonProperty(value="PrivateNote") @Nullable String privateNote, @JsonProperty(value="PaymentRefNum") @Nullable String paymentRefNum, @JsonProperty(value="TxnDate") @Nullable String txnDate, @JsonProperty(value="Line") @NotNull List<QuickBooksPaymentLine> line) {
        Intrinsics.checkNotNullParameter((Object)customerRef, (String)"customerRef");
        Intrinsics.checkNotNullParameter(line, (String)"line");
        this.customerRef = customerRef;
        this.totalAmt = totalAmt;
        this.privateNote = privateNote;
        this.paymentRefNum = paymentRefNum;
        this.txnDate = txnDate;
        this.line = line;
    }

    public /* synthetic */ QuickBooksPayment(QuickBooksReference quickBooksReference, double d, String string, String string2, String string3, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string = null;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        if ((n & 0x10) != 0) {
            string3 = null;
        }
        this(quickBooksReference, d, string, string2, string3, list);
    }

    @NotNull
    public final QuickBooksReference getCustomerRef() {
        return this.customerRef;
    }

    public final double getTotalAmt() {
        return this.totalAmt;
    }

    @Nullable
    public final String getPrivateNote() {
        return this.privateNote;
    }

    @Nullable
    public final String getPaymentRefNum() {
        return this.paymentRefNum;
    }

    @Nullable
    public final String getTxnDate() {
        return this.txnDate;
    }

    @NotNull
    public final List<QuickBooksPaymentLine> getLine() {
        return this.line;
    }

    @NotNull
    public final QuickBooksReference component1() {
        return this.customerRef;
    }

    public final double component2() {
        return this.totalAmt;
    }

    @Nullable
    public final String component3() {
        return this.privateNote;
    }

    @Nullable
    public final String component4() {
        return this.paymentRefNum;
    }

    @Nullable
    public final String component5() {
        return this.txnDate;
    }

    @NotNull
    public final List<QuickBooksPaymentLine> component6() {
        return this.line;
    }

    @NotNull
    public final QuickBooksPayment copy(@JsonProperty(value="CustomerRef") @NotNull QuickBooksReference customerRef, @JsonProperty(value="TotalAmt") double totalAmt, @JsonProperty(value="PrivateNote") @Nullable String privateNote, @JsonProperty(value="PaymentRefNum") @Nullable String paymentRefNum, @JsonProperty(value="TxnDate") @Nullable String txnDate, @JsonProperty(value="Line") @NotNull List<QuickBooksPaymentLine> line) {
        Intrinsics.checkNotNullParameter((Object)customerRef, (String)"customerRef");
        Intrinsics.checkNotNullParameter(line, (String)"line");
        return new QuickBooksPayment(customerRef, totalAmt, privateNote, paymentRefNum, txnDate, line);
    }

    public static /* synthetic */ QuickBooksPayment copy$default(QuickBooksPayment quickBooksPayment, QuickBooksReference quickBooksReference, double d, String string, String string2, String string3, List list, int n, Object object) {
        if ((n & 1) != 0) {
            quickBooksReference = quickBooksPayment.customerRef;
        }
        if ((n & 2) != 0) {
            d = quickBooksPayment.totalAmt;
        }
        if ((n & 4) != 0) {
            string = quickBooksPayment.privateNote;
        }
        if ((n & 8) != 0) {
            string2 = quickBooksPayment.paymentRefNum;
        }
        if ((n & 0x10) != 0) {
            string3 = quickBooksPayment.txnDate;
        }
        if ((n & 0x20) != 0) {
            list = quickBooksPayment.line;
        }
        return quickBooksPayment.copy(quickBooksReference, d, string, string2, string3, list);
    }

    @NotNull
    public String toString() {
        return "QuickBooksPayment(customerRef=" + this.customerRef + ", totalAmt=" + this.totalAmt + ", privateNote=" + this.privateNote + ", paymentRefNum=" + this.paymentRefNum + ", txnDate=" + this.txnDate + ", line=" + this.line + ")";
    }

    public int hashCode() {
        int result2 = this.customerRef.hashCode();
        result2 = result2 * 31 + Double.hashCode(this.totalAmt);
        result2 = result2 * 31 + (this.privateNote == null ? 0 : this.privateNote.hashCode());
        result2 = result2 * 31 + (this.paymentRefNum == null ? 0 : this.paymentRefNum.hashCode());
        result2 = result2 * 31 + (this.txnDate == null ? 0 : this.txnDate.hashCode());
        result2 = result2 * 31 + ((Object)this.line).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksPayment)) {
            return false;
        }
        QuickBooksPayment quickBooksPayment = (QuickBooksPayment)other;
        if (!Intrinsics.areEqual((Object)this.customerRef, (Object)quickBooksPayment.customerRef)) {
            return false;
        }
        if (Double.compare(this.totalAmt, quickBooksPayment.totalAmt) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.privateNote, (Object)quickBooksPayment.privateNote)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentRefNum, (Object)quickBooksPayment.paymentRefNum)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.txnDate, (Object)quickBooksPayment.txnDate)) {
            return false;
        }
        return Intrinsics.areEqual(this.line, quickBooksPayment.line);
    }
}

