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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lorg/jurassic/server/entity/UserRole;", "", "(Ljava/lang/String;I)V", "USER", "ADMIN", "server"})
public final class UserRole
extends Enum<UserRole> {
    public static final /* enum */ UserRole USER = new UserRole();
    public static final /* enum */ UserRole ADMIN = new UserRole();
    private static final /* synthetic */ UserRole[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static UserRole[] values() {
        return (UserRole[])$VALUES.clone();
    }

    public static UserRole valueOf(String value) {
        return Enum.valueOf(UserRole.class, value);
    }

    @NotNull
    public static EnumEntries<UserRole> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = userRoleArray = new UserRole[]{UserRole.USER, UserRole.ADMIN};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

