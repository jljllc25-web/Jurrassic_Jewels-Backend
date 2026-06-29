/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.PaymentDeviceInfo;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n\u00a8\u0006\u0016"}, d2={"Lorg/jurassic/server/dto/PaymentContext;", "", "mobile", "", "isEcommerce", "deviceInfo", "Lorg/jurassic/server/dto/PaymentDeviceInfo;", "(ZZLorg/jurassic/server/dto/PaymentDeviceInfo;)V", "getDeviceInfo", "()Lorg/jurassic/server/dto/PaymentDeviceInfo;", "()Z", "getMobile", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "server"})
public final class PaymentContext {
    private final boolean mobile;
    private final boolean isEcommerce;
    @Nullable
    private final PaymentDeviceInfo deviceInfo;

    public PaymentContext(boolean mobile, boolean isEcommerce, @Nullable PaymentDeviceInfo deviceInfo) {
        this.mobile = mobile;
        this.isEcommerce = isEcommerce;
        this.deviceInfo = deviceInfo;
    }

    public /* synthetic */ PaymentContext(boolean bl, boolean bl2, PaymentDeviceInfo paymentDeviceInfo, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            bl2 = true;
        }
        if ((n & 4) != 0) {
            paymentDeviceInfo = null;
        }
        this(bl, bl2, paymentDeviceInfo);
    }

    public final boolean getMobile() {
        return this.mobile;
    }

    public final boolean isEcommerce() {
        return this.isEcommerce;
    }

    @Nullable
    public final PaymentDeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public final boolean component1() {
        return this.mobile;
    }

    public final boolean component2() {
        return this.isEcommerce;
    }

    @Nullable
    public final PaymentDeviceInfo component3() {
        return this.deviceInfo;
    }

    @NotNull
    public final PaymentContext copy(boolean mobile, boolean isEcommerce, @Nullable PaymentDeviceInfo deviceInfo) {
        return new PaymentContext(mobile, isEcommerce, deviceInfo);
    }

    public static /* synthetic */ PaymentContext copy$default(PaymentContext paymentContext, boolean bl, boolean bl2, PaymentDeviceInfo paymentDeviceInfo, int n, Object object) {
        if ((n & 1) != 0) {
            bl = paymentContext.mobile;
        }
        if ((n & 2) != 0) {
            bl2 = paymentContext.isEcommerce;
        }
        if ((n & 4) != 0) {
            paymentDeviceInfo = paymentContext.deviceInfo;
        }
        return paymentContext.copy(bl, bl2, paymentDeviceInfo);
    }

    @NotNull
    public String toString() {
        return "PaymentContext(mobile=" + this.mobile + ", isEcommerce=" + this.isEcommerce + ", deviceInfo=" + this.deviceInfo + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.mobile);
        result2 = result2 * 31 + Boolean.hashCode(this.isEcommerce);
        result2 = result2 * 31 + (this.deviceInfo == null ? 0 : this.deviceInfo.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentContext)) {
            return false;
        }
        PaymentContext paymentContext = (PaymentContext)other;
        if (this.mobile != paymentContext.mobile) {
            return false;
        }
        if (this.isEcommerce != paymentContext.isEcommerce) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.deviceInfo, (Object)paymentContext.deviceInfo);
    }

    public PaymentContext() {
        this(false, false, null, 7, null);
    }
}

