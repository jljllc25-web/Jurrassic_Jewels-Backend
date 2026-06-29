/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010JT\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00d6\u0001J\t\u0010#\u001a\u00020$H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\t\u0010\u0012R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016\u00a8\u0006%"}, d2={"Lorg/jurassic/server/dto/DateOverrideDto;", "", "date", "Ljava/time/LocalDate;", "maxCapacity", "", "standardPrice", "Ljava/math/BigDecimal;", "trophyPrice", "isClosed", "", "dummyBookedSlots", "(Ljava/time/LocalDate;Ljava/lang/Integer;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getDate", "()Ljava/time/LocalDate;", "getDummyBookedSlots", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMaxCapacity", "getStandardPrice", "()Ljava/math/BigDecimal;", "getTrophyPrice", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/time/LocalDate;Ljava/lang/Integer;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Boolean;Ljava/lang/Integer;)Lorg/jurassic/server/dto/DateOverrideDto;", "equals", "other", "hashCode", "toString", "", "server"})
public final class DateOverrideDto {
    @NotNull
    private final LocalDate date;
    @Nullable
    private final Integer maxCapacity;
    @Nullable
    private final BigDecimal standardPrice;
    @Nullable
    private final BigDecimal trophyPrice;
    @Nullable
    private final Boolean isClosed;
    @Nullable
    private final Integer dummyBookedSlots;

    public DateOverrideDto(@NotNull LocalDate date, @Nullable Integer maxCapacity, @Nullable BigDecimal standardPrice, @Nullable BigDecimal trophyPrice, @Nullable Boolean isClosed, @Nullable Integer dummyBookedSlots) {
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        this.date = date;
        this.maxCapacity = maxCapacity;
        this.standardPrice = standardPrice;
        this.trophyPrice = trophyPrice;
        this.isClosed = isClosed;
        this.dummyBookedSlots = dummyBookedSlots;
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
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
        return this.date;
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
    public final DateOverrideDto copy(@NotNull LocalDate date, @Nullable Integer maxCapacity, @Nullable BigDecimal standardPrice, @Nullable BigDecimal trophyPrice, @Nullable Boolean isClosed, @Nullable Integer dummyBookedSlots) {
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        return new DateOverrideDto(date, maxCapacity, standardPrice, trophyPrice, isClosed, dummyBookedSlots);
    }

    public static /* synthetic */ DateOverrideDto copy$default(DateOverrideDto dateOverrideDto, LocalDate localDate, Integer n, BigDecimal bigDecimal, BigDecimal bigDecimal2, Boolean bl, Integer n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            localDate = dateOverrideDto.date;
        }
        if ((n3 & 2) != 0) {
            n = dateOverrideDto.maxCapacity;
        }
        if ((n3 & 4) != 0) {
            bigDecimal = dateOverrideDto.standardPrice;
        }
        if ((n3 & 8) != 0) {
            bigDecimal2 = dateOverrideDto.trophyPrice;
        }
        if ((n3 & 0x10) != 0) {
            bl = dateOverrideDto.isClosed;
        }
        if ((n3 & 0x20) != 0) {
            n2 = dateOverrideDto.dummyBookedSlots;
        }
        return dateOverrideDto.copy(localDate, n, bigDecimal, bigDecimal2, bl, n2);
    }

    @NotNull
    public String toString() {
        return "DateOverrideDto(date=" + this.date + ", maxCapacity=" + this.maxCapacity + ", standardPrice=" + this.standardPrice + ", trophyPrice=" + this.trophyPrice + ", isClosed=" + this.isClosed + ", dummyBookedSlots=" + this.dummyBookedSlots + ")";
    }

    public int hashCode() {
        int result2 = this.date.hashCode();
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
        if (!(other instanceof DateOverrideDto)) {
            return false;
        }
        DateOverrideDto dateOverrideDto = (DateOverrideDto)other;
        if (!Intrinsics.areEqual((Object)this.date, (Object)dateOverrideDto.date)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.maxCapacity, (Object)dateOverrideDto.maxCapacity)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.standardPrice, (Object)dateOverrideDto.standardPrice)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.trophyPrice, (Object)dateOverrideDto.trophyPrice)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isClosed, (Object)dateOverrideDto.isClosed)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.dummyBookedSlots, (Object)dateOverrideDto.dummyBookedSlots);
    }
}

