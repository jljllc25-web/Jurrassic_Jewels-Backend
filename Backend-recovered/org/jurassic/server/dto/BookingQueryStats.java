/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001c"}, d2={"Lorg/jurassic/server/dto/BookingQueryStats;", "", "totalQueries", "", "newQueries", "inProgressQueries", "respondedQueries", "closedQueries", "(JJJJJ)V", "getClosedQueries", "()J", "getInProgressQueries", "getNewQueries", "getRespondedQueries", "getTotalQueries", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "server"})
public final class BookingQueryStats {
    private final long totalQueries;
    private final long newQueries;
    private final long inProgressQueries;
    private final long respondedQueries;
    private final long closedQueries;

    public BookingQueryStats(long totalQueries, long newQueries, long inProgressQueries, long respondedQueries, long closedQueries) {
        this.totalQueries = totalQueries;
        this.newQueries = newQueries;
        this.inProgressQueries = inProgressQueries;
        this.respondedQueries = respondedQueries;
        this.closedQueries = closedQueries;
    }

    public final long getTotalQueries() {
        return this.totalQueries;
    }

    public final long getNewQueries() {
        return this.newQueries;
    }

    public final long getInProgressQueries() {
        return this.inProgressQueries;
    }

    public final long getRespondedQueries() {
        return this.respondedQueries;
    }

    public final long getClosedQueries() {
        return this.closedQueries;
    }

    public final long component1() {
        return this.totalQueries;
    }

    public final long component2() {
        return this.newQueries;
    }

    public final long component3() {
        return this.inProgressQueries;
    }

    public final long component4() {
        return this.respondedQueries;
    }

    public final long component5() {
        return this.closedQueries;
    }

    @NotNull
    public final BookingQueryStats copy(long totalQueries, long newQueries, long inProgressQueries, long respondedQueries, long closedQueries) {
        return new BookingQueryStats(totalQueries, newQueries, inProgressQueries, respondedQueries, closedQueries);
    }

    public static /* synthetic */ BookingQueryStats copy$default(BookingQueryStats bookingQueryStats, long l, long l2, long l3, long l4, long l5, int n, Object object) {
        if ((n & 1) != 0) {
            l = bookingQueryStats.totalQueries;
        }
        if ((n & 2) != 0) {
            l2 = bookingQueryStats.newQueries;
        }
        if ((n & 4) != 0) {
            l3 = bookingQueryStats.inProgressQueries;
        }
        if ((n & 8) != 0) {
            l4 = bookingQueryStats.respondedQueries;
        }
        if ((n & 0x10) != 0) {
            l5 = bookingQueryStats.closedQueries;
        }
        return bookingQueryStats.copy(l, l2, l3, l4, l5);
    }

    @NotNull
    public String toString() {
        return "BookingQueryStats(totalQueries=" + this.totalQueries + ", newQueries=" + this.newQueries + ", inProgressQueries=" + this.inProgressQueries + ", respondedQueries=" + this.respondedQueries + ", closedQueries=" + this.closedQueries + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.totalQueries);
        result2 = result2 * 31 + Long.hashCode(this.newQueries);
        result2 = result2 * 31 + Long.hashCode(this.inProgressQueries);
        result2 = result2 * 31 + Long.hashCode(this.respondedQueries);
        result2 = result2 * 31 + Long.hashCode(this.closedQueries);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingQueryStats)) {
            return false;
        }
        BookingQueryStats bookingQueryStats = (BookingQueryStats)other;
        if (this.totalQueries != bookingQueryStats.totalQueries) {
            return false;
        }
        if (this.newQueries != bookingQueryStats.newQueries) {
            return false;
        }
        if (this.inProgressQueries != bookingQueryStats.inProgressQueries) {
            return false;
        }
        if (this.respondedQueries != bookingQueryStats.respondedQueries) {
            return false;
        }
        return this.closedQueries == bookingQueryStats.closedQueries;
    }
}

