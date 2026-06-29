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
import org.jurassic.server.dto.QuickBooksReference;
import org.jurassic.server.dto.QuickBooksSalesReceiptLine;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\bH\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u00c6\u0003JQ\u0010\u001e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\nH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\nH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006%"}, d2={"Lorg/jurassic/server/dto/QuickBooksSalesReceipt;", "", "customerRef", "Lorg/jurassic/server/dto/QuickBooksReference;", "line", "", "Lorg/jurassic/server/dto/QuickBooksSalesReceiptLine;", "totalAmt", "", "paymentRefNum", "", "paymentMethodRef", "privateNote", "(Lorg/jurassic/server/dto/QuickBooksReference;Ljava/util/List;DLjava/lang/String;Lorg/jurassic/server/dto/QuickBooksReference;Ljava/lang/String;)V", "getCustomerRef", "()Lorg/jurassic/server/dto/QuickBooksReference;", "getLine", "()Ljava/util/List;", "getPaymentMethodRef", "getPaymentRefNum", "()Ljava/lang/String;", "getPrivateNote", "getTotalAmt", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksSalesReceipt {
    @NotNull
    private final QuickBooksReference customerRef;
    @NotNull
    private final List<QuickBooksSalesReceiptLine> line;
    private final double totalAmt;
    @Nullable
    private final String paymentRefNum;
    @Nullable
    private final QuickBooksReference paymentMethodRef;
    @Nullable
    private final String privateNote;

    public QuickBooksSalesReceipt(@JsonProperty(value="CustomerRef") @NotNull QuickBooksReference customerRef, @JsonProperty(value="Line") @NotNull List<QuickBooksSalesReceiptLine> line, @JsonProperty(value="TotalAmt") double totalAmt, @JsonProperty(value="PaymentRefNum") @Nullable String paymentRefNum, @JsonProperty(value="PaymentMethodRef") @Nullable QuickBooksReference paymentMethodRef, @JsonProperty(value="PrivateNote") @Nullable String privateNote) {
        Intrinsics.checkNotNullParameter((Object)customerRef, (String)"customerRef");
        Intrinsics.checkNotNullParameter(line, (String)"line");
        this.customerRef = customerRef;
        this.line = line;
        this.totalAmt = totalAmt;
        this.paymentRefNum = paymentRefNum;
        this.paymentMethodRef = paymentMethodRef;
        this.privateNote = privateNote;
    }

    public /* synthetic */ QuickBooksSalesReceipt(QuickBooksReference quickBooksReference, List list, double d, String string, QuickBooksReference quickBooksReference2, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            string = null;
        }
        if ((n & 0x10) != 0) {
            quickBooksReference2 = null;
        }
        if ((n & 0x20) != 0) {
            string2 = null;
        }
        this(quickBooksReference, list, d, string, quickBooksReference2, string2);
    }

    @NotNull
    public final QuickBooksReference getCustomerRef() {
        return this.customerRef;
    }

    @NotNull
    public final List<QuickBooksSalesReceiptLine> getLine() {
        return this.line;
    }

    public final double getTotalAmt() {
        return this.totalAmt;
    }

    @Nullable
    public final String getPaymentRefNum() {
        return this.paymentRefNum;
    }

    @Nullable
    public final QuickBooksReference getPaymentMethodRef() {
        return this.paymentMethodRef;
    }

    @Nullable
    public final String getPrivateNote() {
        return this.privateNote;
    }

    @NotNull
    public final QuickBooksReference component1() {
        return this.customerRef;
    }

    @NotNull
    public final List<QuickBooksSalesReceiptLine> component2() {
        return this.line;
    }

    public final double component3() {
        return this.totalAmt;
    }

    @Nullable
    public final String component4() {
        return this.paymentRefNum;
    }

    @Nullable
    public final QuickBooksReference component5() {
        return this.paymentMethodRef;
    }

    @Nullable
    public final String component6() {
        return this.privateNote;
    }

    @NotNull
    public final QuickBooksSalesReceipt copy(@JsonProperty(value="CustomerRef") @NotNull QuickBooksReference customerRef, @JsonProperty(value="Line") @NotNull List<QuickBooksSalesReceiptLine> line, @JsonProperty(value="TotalAmt") double totalAmt, @JsonProperty(value="PaymentRefNum") @Nullable String paymentRefNum, @JsonProperty(value="PaymentMethodRef") @Nullable QuickBooksReference paymentMethodRef, @JsonProperty(value="PrivateNote") @Nullable String privateNote) {
        Intrinsics.checkNotNullParameter((Object)customerRef, (String)"customerRef");
        Intrinsics.checkNotNullParameter(line, (String)"line");
        return new QuickBooksSalesReceipt(customerRef, line, totalAmt, paymentRefNum, paymentMethodRef, privateNote);
    }

    public static /* synthetic */ QuickBooksSalesReceipt copy$default(QuickBooksSalesReceipt quickBooksSalesReceipt, QuickBooksReference quickBooksReference, List list, double d, String string, QuickBooksReference quickBooksReference2, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            quickBooksReference = quickBooksSalesReceipt.customerRef;
        }
        if ((n & 2) != 0) {
            list = quickBooksSalesReceipt.line;
        }
        if ((n & 4) != 0) {
            d = quickBooksSalesReceipt.totalAmt;
        }
        if ((n & 8) != 0) {
            string = quickBooksSalesReceipt.paymentRefNum;
        }
        if ((n & 0x10) != 0) {
            quickBooksReference2 = quickBooksSalesReceipt.paymentMethodRef;
        }
        if ((n & 0x20) != 0) {
            string2 = quickBooksSalesReceipt.privateNote;
        }
        return quickBooksSalesReceipt.copy(quickBooksReference, list, d, string, quickBooksReference2, string2);
    }

    @NotNull
    public String toString() {
        return "QuickBooksSalesReceipt(customerRef=" + this.customerRef + ", line=" + this.line + ", totalAmt=" + this.totalAmt + ", paymentRefNum=" + this.paymentRefNum + ", paymentMethodRef=" + this.paymentMethodRef + ", privateNote=" + this.privateNote + ")";
    }

    public int hashCode() {
        int result2 = this.customerRef.hashCode();
        result2 = result2 * 31 + ((Object)this.line).hashCode();
        result2 = result2 * 31 + Double.hashCode(this.totalAmt);
        result2 = result2 * 31 + (this.paymentRefNum == null ? 0 : this.paymentRefNum.hashCode());
        result2 = result2 * 31 + (this.paymentMethodRef == null ? 0 : this.paymentMethodRef.hashCode());
        result2 = result2 * 31 + (this.privateNote == null ? 0 : this.privateNote.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksSalesReceipt)) {
            return false;
        }
        QuickBooksSalesReceipt quickBooksSalesReceipt = (QuickBooksSalesReceipt)other;
        if (!Intrinsics.areEqual((Object)this.customerRef, (Object)quickBooksSalesReceipt.customerRef)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.line, quickBooksSalesReceipt.line)) {
            return false;
        }
        if (Double.compare(this.totalAmt, quickBooksSalesReceipt.totalAmt) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentRefNum, (Object)quickBooksSalesReceipt.paymentRefNum)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentMethodRef, (Object)quickBooksSalesReceipt.paymentMethodRef)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.privateNote, (Object)quickBooksSalesReceipt.privateNote);
    }
}

