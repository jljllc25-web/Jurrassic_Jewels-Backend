/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.AssertTrue
 *  jakarta.validation.constraints.DecimalMin
 *  jakarta.validation.constraints.NotBlank
 *  jakarta.validation.constraints.NotNull
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.PaymentContext;
import org.jurassic.server.dto.QuickBooksCard;
import org.jurassic.server.dto.RecaptchaPayload;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0002\u0010\u0015J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0010H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003J\t\u0010-\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0017\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rH\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u009f\u0001\u00105\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00c6\u0001J\u0013\u00106\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00108\u001a\u000209H\u00d6\u0001J\b\u0010:\u001a\u00020\u0010H\u0007J\t\u0010;\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(\u00a8\u0006<"}, d2={"Lorg/jurassic/server/dto/PaymentRequest;", "", "amount", "", "currency", "", "paymentToken", "card", "Lorg/jurassic/server/dto/QuickBooksCard;", "description", "paymentMethod", "customerId", "metadata", "", "realmId", "capture", "", "context", "Lorg/jurassic/server/dto/PaymentContext;", "recaptcha", "Lorg/jurassic/server/dto/RecaptchaPayload;", "(DLjava/lang/String;Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksCard;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;ZLorg/jurassic/server/dto/PaymentContext;Lorg/jurassic/server/dto/RecaptchaPayload;)V", "getAmount", "()D", "getCapture", "()Z", "getCard", "()Lorg/jurassic/server/dto/QuickBooksCard;", "getContext", "()Lorg/jurassic/server/dto/PaymentContext;", "getCurrency", "()Ljava/lang/String;", "getCustomerId", "getDescription", "getMetadata", "()Ljava/util/Map;", "getPaymentMethod", "getPaymentToken", "getRealmId", "getRecaptcha", "()Lorg/jurassic/server/dto/RecaptchaPayload;", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "isCardOrTokenProvided", "toString", "server"})
public final class PaymentRequest {
    private final double amount;
    @org.jetbrains.annotations.NotNull
    private final String currency;
    @Nullable
    private final String paymentToken;
    @Nullable
    private final QuickBooksCard card;
    @Nullable
    private final String description;
    @Nullable
    private final String paymentMethod;
    @Nullable
    private final String customerId;
    @Nullable
    private final Map<String, String> metadata;
    @Nullable
    private final String realmId;
    private final boolean capture;
    @Nullable
    private final PaymentContext context;
    @Nullable
    private final RecaptchaPayload recaptcha;

    public PaymentRequest(@NotNull(message="Amount is required") @DecimalMin(value="0.01", message="Amount must be greater than 0") double amount, @NotBlank(message="Currency is required") @org.jetbrains.annotations.NotNull String currency, @Nullable String paymentToken, @Nullable QuickBooksCard card, @Nullable String description, @Nullable String paymentMethod, @Nullable String customerId, @Nullable Map<String, String> metadata, @Nullable String realmId, boolean capture, @Nullable PaymentContext context, @Nullable RecaptchaPayload recaptcha) {
        Intrinsics.checkNotNullParameter((Object)currency, (String)"currency");
        this.amount = amount;
        this.currency = currency;
        this.paymentToken = paymentToken;
        this.card = card;
        this.description = description;
        this.paymentMethod = paymentMethod;
        this.customerId = customerId;
        this.metadata = metadata;
        this.realmId = realmId;
        this.capture = capture;
        this.context = context;
        this.recaptcha = recaptcha;
    }

    public /* synthetic */ PaymentRequest(double d, String string, String string2, QuickBooksCard quickBooksCard, String string3, String string4, String string5, Map map, String string6, boolean bl, PaymentContext paymentContext, RecaptchaPayload recaptchaPayload, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = "USD";
        }
        if ((n & 4) != 0) {
            string2 = null;
        }
        if ((n & 8) != 0) {
            quickBooksCard = null;
        }
        if ((n & 0x10) != 0) {
            string3 = null;
        }
        if ((n & 0x20) != 0) {
            string4 = null;
        }
        if ((n & 0x40) != 0) {
            string5 = null;
        }
        if ((n & 0x80) != 0) {
            map = null;
        }
        if ((n & 0x100) != 0) {
            string6 = null;
        }
        if ((n & 0x200) != 0) {
            bl = true;
        }
        if ((n & 0x400) != 0) {
            paymentContext = null;
        }
        if ((n & 0x800) != 0) {
            recaptchaPayload = null;
        }
        this(d, string, string2, quickBooksCard, string3, string4, string5, map, string6, bl, paymentContext, recaptchaPayload);
    }

    public final double getAmount() {
        return this.amount;
    }

    @org.jetbrains.annotations.NotNull
    public final String getCurrency() {
        return this.currency;
    }

    @Nullable
    public final String getPaymentToken() {
        return this.paymentToken;
    }

    @Nullable
    public final QuickBooksCard getCard() {
        return this.card;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @Nullable
    public final String getCustomerId() {
        return this.customerId;
    }

    @Nullable
    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    @Nullable
    public final String getRealmId() {
        return this.realmId;
    }

    public final boolean getCapture() {
        return this.capture;
    }

    @Nullable
    public final PaymentContext getContext() {
        return this.context;
    }

    @Nullable
    public final RecaptchaPayload getRecaptcha() {
        return this.recaptcha;
    }

    @AssertTrue(message="Either paymentToken or card must be provided")
    public final boolean isCardOrTokenProvided() {
        return this.paymentToken != null || this.card != null;
    }

    public final double component1() {
        return this.amount;
    }

    @org.jetbrains.annotations.NotNull
    public final String component2() {
        return this.currency;
    }

    @Nullable
    public final String component3() {
        return this.paymentToken;
    }

    @Nullable
    public final QuickBooksCard component4() {
        return this.card;
    }

    @Nullable
    public final String component5() {
        return this.description;
    }

    @Nullable
    public final String component6() {
        return this.paymentMethod;
    }

    @Nullable
    public final String component7() {
        return this.customerId;
    }

    @Nullable
    public final Map<String, String> component8() {
        return this.metadata;
    }

    @Nullable
    public final String component9() {
        return this.realmId;
    }

    public final boolean component10() {
        return this.capture;
    }

    @Nullable
    public final PaymentContext component11() {
        return this.context;
    }

    @Nullable
    public final RecaptchaPayload component12() {
        return this.recaptcha;
    }

    @org.jetbrains.annotations.NotNull
    public final PaymentRequest copy(@NotNull(message="Amount is required") @DecimalMin(value="0.01", message="Amount must be greater than 0") double amount, @NotBlank(message="Currency is required") @org.jetbrains.annotations.NotNull String currency, @Nullable String paymentToken, @Nullable QuickBooksCard card, @Nullable String description, @Nullable String paymentMethod, @Nullable String customerId, @Nullable Map<String, String> metadata, @Nullable String realmId, boolean capture, @Nullable PaymentContext context, @Nullable RecaptchaPayload recaptcha) {
        Intrinsics.checkNotNullParameter((Object)currency, (String)"currency");
        return new PaymentRequest(amount, currency, paymentToken, card, description, paymentMethod, customerId, metadata, realmId, capture, context, recaptcha);
    }

    public static /* synthetic */ PaymentRequest copy$default(PaymentRequest paymentRequest, double d, String string, String string2, QuickBooksCard quickBooksCard, String string3, String string4, String string5, Map map, String string6, boolean bl, PaymentContext paymentContext, RecaptchaPayload recaptchaPayload, int n, Object object) {
        if ((n & 1) != 0) {
            d = paymentRequest.amount;
        }
        if ((n & 2) != 0) {
            string = paymentRequest.currency;
        }
        if ((n & 4) != 0) {
            string2 = paymentRequest.paymentToken;
        }
        if ((n & 8) != 0) {
            quickBooksCard = paymentRequest.card;
        }
        if ((n & 0x10) != 0) {
            string3 = paymentRequest.description;
        }
        if ((n & 0x20) != 0) {
            string4 = paymentRequest.paymentMethod;
        }
        if ((n & 0x40) != 0) {
            string5 = paymentRequest.customerId;
        }
        if ((n & 0x80) != 0) {
            map = paymentRequest.metadata;
        }
        if ((n & 0x100) != 0) {
            string6 = paymentRequest.realmId;
        }
        if ((n & 0x200) != 0) {
            bl = paymentRequest.capture;
        }
        if ((n & 0x400) != 0) {
            paymentContext = paymentRequest.context;
        }
        if ((n & 0x800) != 0) {
            recaptchaPayload = paymentRequest.recaptcha;
        }
        return paymentRequest.copy(d, string, string2, quickBooksCard, string3, string4, string5, map, string6, bl, paymentContext, recaptchaPayload);
    }

    @org.jetbrains.annotations.NotNull
    public String toString() {
        return "PaymentRequest(amount=" + this.amount + ", currency=" + this.currency + ", paymentToken=" + this.paymentToken + ", card=" + this.card + ", description=" + this.description + ", paymentMethod=" + this.paymentMethod + ", customerId=" + this.customerId + ", metadata=" + this.metadata + ", realmId=" + this.realmId + ", capture=" + this.capture + ", context=" + this.context + ", recaptcha=" + this.recaptcha + ")";
    }

    public int hashCode() {
        int result2 = Double.hashCode(this.amount);
        result2 = result2 * 31 + this.currency.hashCode();
        result2 = result2 * 31 + (this.paymentToken == null ? 0 : this.paymentToken.hashCode());
        result2 = result2 * 31 + (this.card == null ? 0 : this.card.hashCode());
        result2 = result2 * 31 + (this.description == null ? 0 : this.description.hashCode());
        result2 = result2 * 31 + (this.paymentMethod == null ? 0 : this.paymentMethod.hashCode());
        result2 = result2 * 31 + (this.customerId == null ? 0 : this.customerId.hashCode());
        result2 = result2 * 31 + (this.metadata == null ? 0 : ((Object)this.metadata).hashCode());
        result2 = result2 * 31 + (this.realmId == null ? 0 : this.realmId.hashCode());
        result2 = result2 * 31 + Boolean.hashCode(this.capture);
        result2 = result2 * 31 + (this.context == null ? 0 : this.context.hashCode());
        result2 = result2 * 31 + (this.recaptcha == null ? 0 : this.recaptcha.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentRequest)) {
            return false;
        }
        PaymentRequest paymentRequest = (PaymentRequest)other;
        if (Double.compare(this.amount, paymentRequest.amount) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.currency, (Object)paymentRequest.currency)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentToken, (Object)paymentRequest.paymentToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.card, (Object)paymentRequest.card)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)paymentRequest.description)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentMethod, (Object)paymentRequest.paymentMethod)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.customerId, (Object)paymentRequest.customerId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.metadata, paymentRequest.metadata)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.realmId, (Object)paymentRequest.realmId)) {
            return false;
        }
        if (this.capture != paymentRequest.capture) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.context, (Object)paymentRequest.context)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.recaptcha, (Object)paymentRequest.recaptcha);
    }
}

