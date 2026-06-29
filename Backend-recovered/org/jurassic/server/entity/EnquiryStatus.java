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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lorg/jurassic/server/entity/EnquiryStatus;", "", "(Ljava/lang/String;I)V", "NEW", "IN_PROGRESS", "RESPONDED", "CLOSED", "SPAM", "server"})
public final class EnquiryStatus
extends Enum<EnquiryStatus> {
    public static final /* enum */ EnquiryStatus NEW = new EnquiryStatus();
    public static final /* enum */ EnquiryStatus IN_PROGRESS = new EnquiryStatus();
    public static final /* enum */ EnquiryStatus RESPONDED = new EnquiryStatus();
    public static final /* enum */ EnquiryStatus CLOSED = new EnquiryStatus();
    public static final /* enum */ EnquiryStatus SPAM = new EnquiryStatus();
    private static final /* synthetic */ EnquiryStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static EnquiryStatus[] values() {
        return (EnquiryStatus[])$VALUES.clone();
    }

    public static EnquiryStatus valueOf(String value) {
        return Enum.valueOf(EnquiryStatus.class, value);
    }

    @NotNull
    public static EnumEntries<EnquiryStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = enquiryStatusArray = new EnquiryStatus[]{EnquiryStatus.NEW, EnquiryStatus.IN_PROGRESS, EnquiryStatus.RESPONDED, EnquiryStatus.CLOSED, EnquiryStatus.SPAM};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

