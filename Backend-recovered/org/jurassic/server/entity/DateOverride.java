/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.Id
 *  jakarta.persistence.Table
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity
@Table(name="date_overrides")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJT\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00d6\u0001J\t\u0010#\u001a\u00020$H\u00d6\u0001R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\t\u0010\u0010R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016\u00a8\u0006%"}, d2={"Lorg/jurassic/server/entity/DateOverride;", "", "overrideDate", "Ljava/time/LocalDate;", "maxCapacity", "", "standardPrice", "Ljava/math/BigDecimal;", "trophyPrice", "isClosed", "", "dummyBookedSlots", "(Ljava/time/LocalDate;Ljava/lang/Integer;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getDummyBookedSlots", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMaxCapacity", "getOverrideDate", "()Ljava/time/LocalDate;", "getStandardPrice", "()Ljava/math/BigDecimal;", "getTrophyPrice", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/time/LocalDate;Ljava/lang/Integer;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Boolean;Ljava/lang/Integer;)Lorg/jurassic/server/entity/DateOverride;", "equals", "other", "hashCode", "toString", "", "server"})
public final class DateOverride {
    @Id
    @Column(name="override_date")
    @NotNull
    private final LocalDate overrideDate;
    @Column(name="max_capacity")
    @Nullable
    private final Integer maxCapacity;
    @Column(name="standard_price")
    @Nullable
    private final BigDecimal standardPrice;
    @Column(name="trophy_price")
    @Nullable
    private final BigDecimal trophyPrice;
    @Column(name="is_closed")
    @Nullable
    private final Boolean isClosed;
    @Column(name="dummy_booked_slots")
    @Nullable
    private final Integer dummyBookedSlots;

    public DateOverride(@NotNull LocalDate overrideDate, @Nullable Integer maxCapacity, @Nullable BigDecimal standardPrice, @Nullable BigDecimal trophyPrice, @Nullable Boolean isClosed, @Nullable Integer dummyBookedSlots) {
        Intrinsics.checkNotNullParameter((Object)overrideDate, (String)"overrideDate");
        this.overrideDate = overrideDate;
        this.maxCapacity = maxCapacity;
        this.standardPrice = standardPrice;
        this.trophyPrice = trophyPrice;
        this.isClosed = isClosed;
        this.dummyBookedSlots = dummyBookedSlots;
    }

    @NotNull
    public final LocalDate getOverrideDate() {
        return this.overrideDate;
    }

    @Nullable
    public final Integer getMaxCapacity() {
        return this.maxCapacity;
    }

    @Nullable
    public final BigDecimal getStandardPrice() {
        return this.standardPrice;
    }

    @Nullable
    public final BigDecimal getTrophyPrice() {
        return this.trophyPrice;
    }

    @Nullable
    public final Boolean isClosed() {
        return this.isClosed;
    }

    @Nullable
    public final Integer getDummyBookedSlots() {
        return this.dummyBookedSlots;
    }

    @NotNull
    public final LocalDate component1() {
        return this.overrideDate;
    }

    @Nullable
    public final Integer component2() {
        return this.maxCapacity;
    }

    @Nullable
    public final BigDecimal component3() {
        return this.standardPrice;
    }

    @Nullable
    public final BigDecimal component4() {
        return this.trophyPrice;
    }

    @Nullable
    public final Boolean component5() {
        return this.isClosed;
    }

    @Nullable
    public final Integer component6() {
        return this.dummyBookedSlots;
    }

    @NotNull
    public final DateOverride copy(@NotNull LocalDate overrideDate, @Nullable Integer maxCapacity, @Nullable BigDecimal standardPrice, @Nullable BigDecimal trophyPrice, @Nullable Boolean isClosed, @Nullable Integer dummyBookedSlots) {
        Intrinsics.checkNotNullParameter((Object)overrideDate, (String)"overrideDate");
        return new DateOverride(overrideDate, maxCapacity, standardPrice, trophyPrice, isClosed, dummyBookedSlots);
    }

    public static /* synthetic */ DateOverride copy$default(DateOverride dateOverride, LocalDate localDate, Integer n, BigDecimal bigDecimal, BigDecimal bigDecimal2, Boolean bl, Integer n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            localDate = dateOverride.overrideDate;
        }
        if ((n3 & 2) != 0) {
            n = dateOverride.maxCapacity;
        }
        if ((n3 & 4) != 0) {
            bigDecimal = dateOverride.standardPrice;
        }
        if ((n3 & 8) != 0) {
            bigDecimal2 = dateOverride.trophyPrice;
        }
        if ((n3 & 0x10) != 0) {
            bl = dateOverride.isClosed;
        }
        if ((n3 & 0x20) != 0) {
            n2 = dateOverride.dummyBookedSlots;
        }
        return dateOverride.copy(localDate, n, bigDecimal, bigDecimal2, bl, n2);
    }

    @NotNull
    public String toString() {
        return "DateOverride(overrideDate=" + this.overrideDate + ", maxCapacity=" + this.maxCapacity + ", standardPrice=" + this.standardPrice + ", trophyPrice=" + this.trophyPrice + ", isClosed=" + this.isClosed + ", dummyBookedSlots=" + this.dummyBookedSlots + ")";
    }

    public int hashCode() {
        int result2 = this.overrideDate.hashCode();
        result2 = result2 * 31 + (this.maxCapacity == null ? 0 : ((Object)this.maxCapacity).hashCode());
        result2 = result2 * 31 + (this.standardPrice == null ? 0 : this.standardPrice.hashCode());
        result2 = result2 * 31 + (this.trophyPrice == null ? 0 : this.trophyPrice.hashCode());
        result2 = result2 * 31 + (this.isClosed == null ? 0 : ((Object)this.isClosed).hashCode());
        result2 = result2 * 31 + (this.dummyBookedSlots == null ? 0 : ((Object)this.dummyBookedSlots).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateOverride)) {
            return false;
        }
        DateOverride dateOverride = (DateOverride)other;
        if (!Intrinsics.areEqual((Object)this.overrideDate, (Object)dateOverride.overrideDate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.maxCapacity, (Object)dateOverride.maxCapacity)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.standardPrice, (Object)dateOverride.standardPrice)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.trophyPrice, (Object)dateOverride.trophyPrice)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isClosed, (Object)dateOverride.isClosed)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.dummyBookedSlots, (Object)dateOverride.dummyBookedSlots);
    }

    public DateOverride() {
    }
}

