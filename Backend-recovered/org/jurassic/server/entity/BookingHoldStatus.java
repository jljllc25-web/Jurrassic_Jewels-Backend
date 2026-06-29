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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lorg/jurassic/server/entity/BookingHoldStatus;", "", "(Ljava/lang/String;I)V", "ACTIVE", "CONSUMED", "CANCELLED", "EXPIRED", "server"})
public final class BookingHoldStatus
extends Enum<BookingHoldStatus> {
    public static final /* enum */ BookingHoldStatus ACTIVE = new BookingHoldStatus();
    public static final /* enum */ BookingHoldStatus CONSUMED = new BookingHoldStatus();
    public static final /* enum */ BookingHoldStatus CANCELLED = new BookingHoldStatus();
    public static final /* enum */ BookingHoldStatus EXPIRED = new BookingHoldStatus();
    private static final /* synthetic */ BookingHoldStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static BookingHoldStatus[] values() {
        return (BookingHoldStatus[])$VALUES.clone();
    }

    public static BookingHoldStatus valueOf(String value) {
        return Enum.valueOf(BookingHoldStatus.class, value);
    }

    @NotNull
    public static EnumEntries<BookingHoldStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = bookingHoldStatusArray = new BookingHoldStatus[]{BookingHoldStatus.ACTIVE, BookingHoldStatus.CONSUMED, BookingHoldStatus.CANCELLED, BookingHoldStatus.EXPIRED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

