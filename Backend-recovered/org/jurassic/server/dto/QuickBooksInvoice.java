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
import org.jurassic.server.dto.QuickBooksAccountingAddress;
import org.jurassic.server.dto.QuickBooksEmailAddress;
import org.jurassic.server.dto.QuickBooksInvoiceLine;
import org.jurassic.server.dto.QuickBooksMemo;
import org.jurassic.server.dto.QuickBooksReference;
import org.jurassic.server.dto.QuickBooksTxnTaxDetail;

@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00a3\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0002\u0010\u0018J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0016H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u0010\u00103\u001a\u0004\u0018\u00010\u0016H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\u00ac\u0001\u0010<\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u00c6\u0001\u00a2\u0006\u0002\u0010=J\u0013\u0010>\u001a\u00020\u00162\b\u0010?\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010@\u001a\u00020AH\u00d6\u0001J\t\u0010B\u001a\u00020\bH\u00d6\u0001R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\n\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0013\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.\u00a8\u0006C"}, d2={"Lorg/jurassic/server/dto/QuickBooksInvoice;", "", "customerRef", "Lorg/jurassic/server/dto/QuickBooksReference;", "line", "", "Lorg/jurassic/server/dto/QuickBooksInvoiceLine;", "docNumber", "", "txnDate", "dueDate", "privateNote", "billEmail", "Lorg/jurassic/server/dto/QuickBooksEmailAddress;", "billAddr", "Lorg/jurassic/server/dto/QuickBooksAccountingAddress;", "customerMemo", "Lorg/jurassic/server/dto/QuickBooksMemo;", "txnTaxDetail", "Lorg/jurassic/server/dto/QuickBooksTxnTaxDetail;", "globalTaxCalculation", "allowOnlineCreditCardPayment", "", "allowOnlineACHPayment", "(Lorg/jurassic/server/dto/QuickBooksReference;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksEmailAddress;Lorg/jurassic/server/dto/QuickBooksAccountingAddress;Lorg/jurassic/server/dto/QuickBooksMemo;Lorg/jurassic/server/dto/QuickBooksTxnTaxDetail;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAllowOnlineACHPayment", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAllowOnlineCreditCardPayment", "getBillAddr", "()Lorg/jurassic/server/dto/QuickBooksAccountingAddress;", "getBillEmail", "()Lorg/jurassic/server/dto/QuickBooksEmailAddress;", "getCustomerMemo", "()Lorg/jurassic/server/dto/QuickBooksMemo;", "getCustomerRef", "()Lorg/jurassic/server/dto/QuickBooksReference;", "getDocNumber", "()Ljava/lang/String;", "getDueDate", "getGlobalTaxCalculation", "getLine", "()Ljava/util/List;", "getPrivateNote", "getTxnDate", "getTxnTaxDetail", "()Lorg/jurassic/server/dto/QuickBooksTxnTaxDetail;", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lorg/jurassic/server/dto/QuickBooksReference;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksEmailAddress;Lorg/jurassic/server/dto/QuickBooksAccountingAddress;Lorg/jurassic/server/dto/QuickBooksMemo;Lorg/jurassic/server/dto/QuickBooksTxnTaxDetail;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lorg/jurassic/server/dto/QuickBooksInvoice;", "equals", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksInvoice {
    @NotNull
    private final QuickBooksReference customerRef;
    @NotNull
    private final List<QuickBooksInvoiceLine> line;
    @Nullable
    private final String docNumber;
    @Nullable
    private final String txnDate;
    @Nullable
    private final String dueDate;
    @Nullable
    private final String privateNote;
    @Nullable
    private final QuickBooksEmailAddress billEmail;
    @Nullable
    private final QuickBooksAccountingAddress billAddr;
    @Nullable
    private final QuickBooksMemo customerMemo;
    @Nullable
    private final QuickBooksTxnTaxDetail txnTaxDetail;
    @Nullable
    private final String globalTaxCalculation;
    @Nullable
    private final Boolean allowOnlineCreditCardPayment;
    @Nullable
    private final Boolean allowOnlineACHPayment;

    public QuickBooksInvoice(@JsonProperty(value="CustomerRef") @NotNull QuickBooksReference customerRef, @JsonProperty(value="Line") @NotNull List<QuickBooksInvoiceLine> line, @JsonProperty(value="DocNumber") @Nullable String docNumber, @JsonProperty(value="TxnDate") @Nullable String txnDate, @JsonProperty(value="DueDate") @Nullable String dueDate, @JsonProperty(value="PrivateNote") @Nullable String privateNote, @JsonProperty(value="BillEmail") @Nullable QuickBooksEmailAddress billEmail, @JsonProperty(value="BillAddr") @Nullable QuickBooksAccountingAddress billAddr, @JsonProperty(value="CustomerMemo") @Nullable QuickBooksMemo customerMemo, @JsonProperty(value="TxnTaxDetail") @Nullable QuickBooksTxnTaxDetail txnTaxDetail, @JsonProperty(value="GlobalTaxCalculation") @Nullable String globalTaxCalculation, @JsonProperty(value="AllowOnlineCreditCardPayment") @Nullable Boolean allowOnlineCreditCardPayment, @JsonProperty(value="AllowOnlineACHPayment") @Nullable Boolean allowOnlineACHPayment) {
        Intrinsics.checkNotNullParameter((Object)customerRef, (String)"customerRef");
        Intrinsics.checkNotNullParameter(line, (String)"line");
        this.customerRef = customerRef;
        this.line = line;
        this.docNumber = docNumber;
        this.txnDate = txnDate;
        this.dueDate = dueDate;
        this.privateNote = privateNote;
        this.billEmail = billEmail;
        this.billAddr = billAddr;
        this.customerMemo = customerMemo;
        this.txnTaxDetail = txnTaxDetail;
        this.globalTaxCalculation = globalTaxCalculation;
        this.allowOnlineCreditCardPayment = allowOnlineCreditCardPayment;
        this.allowOnlineACHPayment = allowOnlineACHPayment;
    }

    public /* synthetic */ QuickBooksInvoice(QuickBooksReference quickBooksReference, List list, String string, String string2, String string3, String string4, QuickBooksEmailAddress quickBooksEmailAddress, QuickBooksAccountingAddress quickBooksAccountingAddress, QuickBooksMemo quickBooksMemo, QuickBooksTxnTaxDetail quickBooksTxnTaxDetail, String string5, Boolean bl, Boolean bl2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string = null;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        if ((n & 0x10) != 0) {
            string3 = null;
        }
        if ((n & 0x20) != 0) {
            string4 = null;
        }
        if ((n & 0x40) != 0) {
            quickBooksEmailAddress = null;
        }
        if ((n & 0x80) != 0) {
            quickBooksAccountingAddress = null;
        }
        if ((n & 0x100) != 0) {
            quickBooksMemo = null;
        }
        if ((n & 0x200) != 0) {
            quickBooksTxnTaxDetail = null;
        }
        if ((n & 0x400) != 0) {
            string5 = null;
        }
        if ((n & 0x800) != 0) {
            bl = true;
        }
        if ((n & 0x1000) != 0) {
            bl2 = true;
        }
        this(quickBooksReference, list, string, string2, string3, string4, quickBooksEmailAddress, quickBooksAccountingAddress, quickBooksMemo, quickBooksTxnTaxDetail, string5, bl, bl2);
    }

    @NotNull
    public final QuickBooksReference getCustomerRef() {
        return this.customerRef;
    }

    @NotNull
    public final List<QuickBooksInvoiceLine> getLine() {
        return this.line;
    }

    @Nullable
    public final String getDocNumber() {
        return this.docNumber;
    }

    @Nullable
    public final String getTxnDate() {
        return this.txnDate;
    }

    @Nullable
    public final String getDueDate() {
        return this.dueDate;
    }

    @Nullable
    public final String getPrivateNote() {
        return this.privateNote;
    }

    @Nullable
    public final QuickBooksEmailAddress getBillEmail() {
        return this.billEmail;
    }

    @Nullable
    public final QuickBooksAccountingAddress getBillAddr() {
        return this.billAddr;
    }

    @Nullable
    public final QuickBooksMemo getCustomerMemo() {
        return this.customerMemo;
    }

    @Nullable
    public final QuickBooksTxnTaxDetail getTxnTaxDetail() {
        return this.txnTaxDetail;
    }

    @Nullable
    public final String getGlobalTaxCalculation() {
        return this.globalTaxCalculation;
    }

    @Nullable
    public final Boolean getAllowOnlineCreditCardPayment() {
        return this.allowOnlineCreditCardPayment;
    }

    @Nullable
    public final Boolean getAllowOnlineACHPayment() {
        return this.allowOnlineACHPayment;
    }

    @NotNull
    public final QuickBooksReference component1() {
        return this.customerRef;
    }

    @NotNull
    public final List<QuickBooksInvoiceLine> component2() {
        return this.line;
    }

    @Nullable
    public final String component3() {
        return this.docNumber;
    }

    @Nullable
    public final String component4() {
        return this.txnDate;
    }

    @Nullable
    public final String component5() {
        return this.dueDate;
    }

    @Nullable
    public final String component6() {
        return this.privateNote;
    }

    @Nullable
    public final QuickBooksEmailAddress component7() {
        return this.billEmail;
    }

    @Nullable
    public final QuickBooksAccountingAddress component8() {
        return this.billAddr;
    }

    @Nullable
    public final QuickBooksMemo component9() {
        return this.customerMemo;
    }

    @Nullable
    public final QuickBooksTxnTaxDetail component10() {
        return this.txnTaxDetail;
    }

    @Nullable
    public final String component11() {
        return this.globalTaxCalculation;
    }

    @Nullable
    public final Boolean component12() {
        return this.allowOnlineCreditCardPayment;
    }

    @Nullable
    public final Boolean component13() {
        return this.allowOnlineACHPayment;
    }

    @NotNull
    public final QuickBooksInvoice copy(@JsonProperty(value="CustomerRef") @NotNull QuickBooksReference customerRef, @JsonProperty(value="Line") @NotNull List<QuickBooksInvoiceLine> line, @JsonProperty(value="DocNumber") @Nullable String docNumber, @JsonProperty(value="TxnDate") @Nullable String txnDate, @JsonProperty(value="DueDate") @Nullable String dueDate, @JsonProperty(value="PrivateNote") @Nullable String privateNote, @JsonProperty(value="BillEmail") @Nullable QuickBooksEmailAddress billEmail, @JsonProperty(value="BillAddr") @Nullable QuickBooksAccountingAddress billAddr, @JsonProperty(value="CustomerMemo") @Nullable QuickBooksMemo customerMemo, @JsonProperty(value="TxnTaxDetail") @Nullable QuickBooksTxnTaxDetail txnTaxDetail, @JsonProperty(value="GlobalTaxCalculation") @Nullable String globalTaxCalculation, @JsonProperty(value="AllowOnlineCreditCardPayment") @Nullable Boolean allowOnlineCreditCardPayment, @JsonProperty(value="AllowOnlineACHPayment") @Nullable Boolean allowOnlineACHPayment) {
        Intrinsics.checkNotNullParameter((Object)customerRef, (String)"customerRef");
        Intrinsics.checkNotNullParameter(line, (String)"line");
        return new QuickBooksInvoice(customerRef, line, docNumber, txnDate, dueDate, privateNote, billEmail, billAddr, customerMemo, txnTaxDetail, globalTaxCalculation, allowOnlineCreditCardPayment, allowOnlineACHPayment);
    }

    public static /* synthetic */ QuickBooksInvoice copy$default(QuickBooksInvoice quickBooksInvoice, QuickBooksReference quickBooksReference, List list, String string, String string2, String string3, String string4, QuickBooksEmailAddress quickBooksEmailAddress, QuickBooksAccountingAddress quickBooksAccountingAddress, QuickBooksMemo quickBooksMemo, QuickBooksTxnTaxDetail quickBooksTxnTaxDetail, String string5, Boolean bl, Boolean bl2, int n, Object object) {
        if ((n & 1) != 0) {
            quickBooksReference = quickBooksInvoice.customerRef;
        }
        if ((n & 2) != 0) {
            list = quickBooksInvoice.line;
        }
        if ((n & 4) != 0) {
            string = quickBooksInvoice.docNumber;
        }
        if ((n & 8) != 0) {
            string2 = quickBooksInvoice.txnDate;
        }
        if ((n & 0x10) != 0) {
            string3 = quickBooksInvoice.dueDate;
        }
        if ((n & 0x20) != 0) {
            string4 = quickBooksInvoice.privateNote;
        }
        if ((n & 0x40) != 0) {
            quickBooksEmailAddress = quickBooksInvoice.billEmail;
        }
        if ((n & 0x80) != 0) {
            quickBooksAccountingAddress = quickBooksInvoice.billAddr;
        }
        if ((n & 0x100) != 0) {
            quickBooksMemo = quickBooksInvoice.customerMemo;
        }
        if ((n & 0x200) != 0) {
            quickBooksTxnTaxDetail = quickBooksInvoice.txnTaxDetail;
        }
        if ((n & 0x400) != 0) {
            string5 = quickBooksInvoice.globalTaxCalculation;
        }
        if ((n & 0x800) != 0) {
            bl = quickBooksInvoice.allowOnlineCreditCardPayment;
        }
        if ((n & 0x1000) != 0) {
            bl2 = quickBooksInvoice.allowOnlineACHPayment;
        }
        return quickBooksInvoice.copy(quickBooksReference, list, string, string2, string3, string4, quickBooksEmailAddress, quickBooksAccountingAddress, quickBooksMemo, quickBooksTxnTaxDetail, string5, bl, bl2);
    }

    @NotNull
    public String toString() {
        return "QuickBooksInvoice(customerRef=" + this.customerRef + ", line=" + this.line + ", docNumber=" + this.docNumber + ", txnDate=" + this.txnDate + ", dueDate=" + this.dueDate + ", privateNote=" + this.privateNote + ", billEmail=" + this.billEmail + ", billAddr=" + this.billAddr + ", customerMemo=" + this.customerMemo + ", txnTaxDetail=" + this.txnTaxDetail + ", globalTaxCalculation=" + this.globalTaxCalculation + ", allowOnlineCreditCardPayment=" + this.allowOnlineCreditCardPayment + ", allowOnlineACHPayment=" + this.allowOnlineACHPayment + ")";
    }

    public int hashCode() {
        int result2 = this.customerRef.hashCode();
        result2 = result2 * 31 + ((Object)this.line).hashCode();
        result2 = result2 * 31 + (this.docNumber == null ? 0 : this.docNumber.hashCode());
        result2 = result2 * 31 + (this.txnDate == null ? 0 : this.txnDate.hashCode());
        result2 = result2 * 31 + (this.dueDate == null ? 0 : this.dueDate.hashCode());
        result2 = result2 * 31 + (this.privateNote == null ? 0 : this.privateNote.hashCode());
        result2 = result2 * 31 + (this.billEmail == null ? 0 : this.billEmail.hashCode());
        result2 = result2 * 31 + (this.billAddr == null ? 0 : this.billAddr.hashCode());
        result2 = result2 * 31 + (this.customerMemo == null ? 0 : this.customerMemo.hashCode());
        result2 = result2 * 31 + (this.txnTaxDetail == null ? 0 : this.txnTaxDetail.hashCode());
        result2 = result2 * 31 + (this.globalTaxCalculation == null ? 0 : this.globalTaxCalculation.hashCode());
        result2 = result2 * 31 + (this.allowOnlineCreditCardPayment == null ? 0 : ((Object)this.allowOnlineCreditCardPayment).hashCode());
        result2 = result2 * 31 + (this.allowOnlineACHPayment == null ? 0 : ((Object)this.allowOnlineACHPayment).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksInvoice)) {
            return false;
        }
        QuickBooksInvoice quickBooksInvoice = (QuickBooksInvoice)other;
        if (!Intrinsics.areEqual((Object)this.customerRef, (Object)quickBooksInvoice.customerRef)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.line, quickBooksInvoice.line)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.docNumber, (Object)quickBooksInvoice.docNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.txnDate, (Object)quickBooksInvoice.txnDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dueDate, (Object)quickBooksInvoice.dueDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.privateNote, (Object)quickBooksInvoice.privateNote)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.billEmail, (Object)quickBooksInvoice.billEmail)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.billAddr, (Object)quickBooksInvoice.billAddr)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.customerMemo, (Object)quickBooksInvoice.customerMemo)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.txnTaxDetail, (Object)quickBooksInvoice.txnTaxDetail)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.globalTaxCalculation, (Object)quickBooksInvoice.globalTaxCalculation)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.allowOnlineCreditCardPayment, (Object)quickBooksInvoice.allowOnlineCreditCardPayment)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.allowOnlineACHPayment, (Object)quickBooksInvoice.allowOnlineACHPayment);
    }
}

