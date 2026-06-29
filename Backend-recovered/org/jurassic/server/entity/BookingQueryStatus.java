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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lorg/jurassic/server/entity/BookingQueryStatus;", "", "(Ljava/lang/String;I)V", "NEW", "IN_PROGRESS", "RESPONDED", "CLOSED", "server"})
public final class BookingQueryStatus
extends Enum<BookingQueryStatus> {
    public static final /* enum */ BookingQueryStatus NEW = new BookingQueryStatus();
    public static final /* enum */ BookingQueryStatus IN_PROGRESS = new BookingQueryStatus();
    public static final /* enum */ BookingQueryStatus RESPONDED = new BookingQueryStatus();
    public static final /* enum */ BookingQueryStatus CLOSED = new BookingQueryStatus();
    private static final /* synthetic */ BookingQueryStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static BookingQueryStatus[] values() {
        return (BookingQueryStatus[])$VALUES.clone();
    }

    public static BookingQueryStatus valueOf(String value) {
        return Enum.valueOf(BookingQueryStatus.class, value);
    }

    @NotNull
    public static EnumEntries<BookingQueryStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = bookingQueryStatusArray = new BookingQueryStatus[]{BookingQueryStatus.NEW, BookingQueryStatus.IN_PROGRESS, BookingQueryStatus.RESPONDED, BookingQueryStatus.CLOSED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

