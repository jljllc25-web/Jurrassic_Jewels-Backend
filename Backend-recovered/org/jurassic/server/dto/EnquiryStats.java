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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001f"}, d2={"Lorg/jurassic/server/dto/EnquiryStats;", "", "totalEnquiries", "", "newEnquiries", "inProgressEnquiries", "respondedEnquiries", "closedEnquiries", "spamEnquiries", "(JJJJJJ)V", "getClosedEnquiries", "()J", "getInProgressEnquiries", "getNewEnquiries", "getRespondedEnquiries", "getSpamEnquiries", "getTotalEnquiries", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "server"})
public final class EnquiryStats {
    private final long totalEnquiries;
    private final long newEnquiries;
    private final long inProgressEnquiries;
    private final long respondedEnquiries;
    private final long closedEnquiries;
    private final long spamEnquiries;

    public EnquiryStats(long totalEnquiries, long newEnquiries, long inProgressEnquiries, long respondedEnquiries, long closedEnquiries, long spamEnquiries) {
        this.totalEnquiries = totalEnquiries;
        this.newEnquiries = newEnquiries;
        this.inProgressEnquiries = inProgressEnquiries;
        this.respondedEnquiries = respondedEnquiries;
        this.closedEnquiries = closedEnquiries;
        this.spamEnquiries = spamEnquiries;
    }

    public final long getTotalEnquiries() {
        return this.totalEnquiries;
    }

    public final long getNewEnquiries() {
        return this.newEnquiries;
    }

    public final long getInProgressEnquiries() {
        return this.inProgressEnquiries;
    }

    public final long getRespondedEnquiries() {
        return this.respondedEnquiries;
    }

    public final long getClosedEnquiries() {
        return this.closedEnquiries;
    }

    public final long getSpamEnquiries() {
        return this.spamEnquiries;
    }

    public final long component1() {
        return this.totalEnquiries;
    }

    public final long component2() {
        return this.newEnquiries;
    }

    public final long component3() {
        return this.inProgressEnquiries;
    }

    public final long component4() {
        return this.respondedEnquiries;
    }

    public final long component5() {
        return this.closedEnquiries;
    }

    public final long component6() {
        return this.spamEnquiries;
    }

    @NotNull
    public final EnquiryStats copy(long totalEnquiries, long newEnquiries, long inProgressEnquiries, long respondedEnquiries, long closedEnquiries, long spamEnquiries) {
        return new EnquiryStats(totalEnquiries, newEnquiries, inProgressEnquiries, respondedEnquiries, closedEnquiries, spamEnquiries);
    }

    public static /* synthetic */ EnquiryStats copy$default(EnquiryStats enquiryStats, long l, long l2, long l3, long l4, long l5, long l6, int n, Object object) {
        if ((n & 1) != 0) {
            l = enquiryStats.totalEnquiries;
        }
        if ((n & 2) != 0) {
            l2 = enquiryStats.newEnquiries;
        }
        if ((n & 4) != 0) {
            l3 = enquiryStats.inProgressEnquiries;
        }
        if ((n & 8) != 0) {
            l4 = enquiryStats.respondedEnquiries;
        }
        if ((n & 0x10) != 0) {
            l5 = enquiryStats.closedEnquiries;
        }
        if ((n & 0x20) != 0) {
            l6 = enquiryStats.spamEnquiries;
        }
        return enquiryStats.copy(l, l2, l3, l4, l5, l6);
    }

    @NotNull
    public String toString() {
        return "EnquiryStats(totalEnquiries=" + this.totalEnquiries + ", newEnquiries=" + this.newEnquiries + ", inProgressEnquiries=" + this.inProgressEnquiries + ", respondedEnquiries=" + this.respondedEnquiries + ", closedEnquiries=" + this.closedEnquiries + ", spamEnquiries=" + this.spamEnquiries + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.totalEnquiries);
        result2 = result2 * 31 + Long.hashCode(this.newEnquiries);
        result2 = result2 * 31 + Long.hashCode(this.inProgressEnquiries);
        result2 = result2 * 31 + Long.hashCode(this.respondedEnquiries);
        result2 = result2 * 31 + Long.hashCode(this.closedEnquiries);
        result2 = result2 * 31 + Long.hashCode(this.spamEnquiries);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnquiryStats)) {
            return false;
        }
        EnquiryStats enquiryStats = (EnquiryStats)other;
        if (this.totalEnquiries != enquiryStats.totalEnquiries) {
            return false;
        }
        if (this.newEnquiries != enquiryStats.newEnquiries) {
            return false;
        }
        if (this.inProgressEnquiries != enquiryStats.inProgressEnquiries) {
            return false;
        }
        if (this.respondedEnquiries != enquiryStats.respondedEnquiries) {
            return false;
        }
        if (this.closedEnquiries != enquiryStats.closedEnquiries) {
            return false;
        }
        return this.spamEnquiries == enquiryStats.spamEnquiries;
    }
}

