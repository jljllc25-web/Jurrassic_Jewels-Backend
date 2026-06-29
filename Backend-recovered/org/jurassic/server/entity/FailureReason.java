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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lorg/jurassic/server/entity/FailureReason;", "", "(Ljava/lang/String;I)V", "CHARGE_FAILED", "BOOKING_PERSIST_FAILED", "INSUFFICIENT_FUNDS", "REVERSAL_NEEDED", "REVERSAL_FAILED", "UNKNOWN", "server"})
public final class FailureReason
extends Enum<FailureReason> {
    public static final /* enum */ FailureReason CHARGE_FAILED = new FailureReason();
    public static final /* enum */ FailureReason BOOKING_PERSIST_FAILED = new FailureReason();
    public static final /* enum */ FailureReason INSUFFICIENT_FUNDS = new FailureReason();
    public static final /* enum */ FailureReason REVERSAL_NEEDED = new FailureReason();
    public static final /* enum */ FailureReason REVERSAL_FAILED = new FailureReason();
    public static final /* enum */ FailureReason UNKNOWN = new FailureReason();
    private static final /* synthetic */ FailureReason[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static FailureReason[] values() {
        return (FailureReason[])$VALUES.clone();
    }

    public static FailureReason valueOf(String value) {
        return Enum.valueOf(FailureReason.class, value);
    }

    @NotNull
    public static EnumEntries<FailureReason> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = failureReasonArray = new FailureReason[]{FailureReason.CHARGE_FAILED, FailureReason.BOOKING_PERSIST_FAILED, FailureReason.INSUFFICIENT_FUNDS, FailureReason.REVERSAL_NEEDED, FailureReason.REVERSAL_FAILED, FailureReason.UNKNOWN};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

