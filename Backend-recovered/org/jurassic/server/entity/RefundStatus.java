/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package org.jurassic.server.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lorg/jurassic/server/entity/RefundStatus;", "", "(Ljava/lang/String;I)V", "NONE", "PENDING", "REFUNDED", "NOT_ELIGIBLE", "FAILED", "server"})
public final class RefundStatus
extends Enum<RefundStatus> {
    public static final /* enum */ RefundStatus NONE = new RefundStatus();
    public static final /* enum */ RefundStatus PENDING = new RefundStatus();
    public static final /* enum */ RefundStatus REFUNDED = new RefundStatus();
    public static final /* enum */ RefundStatus NOT_ELIGIBLE = new RefundStatus();
    public static final /* enum */ RefundStatus FAILED = new RefundStatus();
    private static final /* synthetic */ RefundStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static RefundStatus[] values() {
        return (RefundStatus[])$VALUES.clone();
    }

    public static RefundStatus valueOf(String value) {
        return Enum.valueOf(RefundStatus.class, value);
    }

    @NotNull
    public static EnumEntries<RefundStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = refundStatusArray = new RefundStatus[]{RefundStatus.NONE, RefundStatus.PENDING, RefundStatus.REFUNDED, RefundStatus.NOT_ELIGIBLE, RefundStatus.FAILED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

