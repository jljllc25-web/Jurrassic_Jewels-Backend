/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.data.jpa.repository.Query
 *  org.springframework.data.repository.query.Param
 *  org.springframework.stereotype.Repository
 */
package org.jurassic.server.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.entity.BookingHold;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H'J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u00032\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H'J\u001a\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H&J\u001c\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H'J2\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\t2\b\b\u0001\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H'\u00a8\u0006\u0015"}, d2={"Lorg/jurassic/server/repository/BookingHoldRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lorg/jurassic/server/entity/BookingHold;", "", "findActiveById", "id", "now", "Ljava/time/LocalDateTime;", "findActiveByUserAndDate", "", "userId", "date", "Ljava/time/LocalDate;", "findByIdAndUserId", "sumActiveGuestHoldsByDate", "", "sumActiveGuestHoldsByDateRange", "", "", "startDate", "endDate", "server"})
public interface BookingHoldRepository
extends JpaRepository<BookingHold, Long> {
    @Query(value="SELECT COALESCE(SUM(h.numberOfGuests), 0) FROM BookingHold h WHERE h.selectedDate = :date AND h.status = 'ACTIVE' AND h.expiresAt > :now")
    public int sumActiveGuestHoldsByDate(@Param(value="date") @NotNull LocalDate var1, @Param(value="now") @NotNull LocalDateTime var2);

    @Query(value="SELECT h FROM BookingHold h WHERE h.id = :id AND h.status = 'ACTIVE' AND h.expiresAt > :now")
    @Nullable
    public BookingHold findActiveById(@Param(value="id") long var1, @Param(value="now") @NotNull LocalDateTime var3);

    @Nullable
    public BookingHold findByIdAndUserId(long var1, long var3);

    @Query(value="SELECT h FROM BookingHold h WHERE h.user.id = :userId AND h.selectedDate = :date AND h.status = 'ACTIVE' AND h.expiresAt > :now")
    @NotNull
    public List<BookingHold> findActiveByUserAndDate(@Param(value="userId") long var1, @Param(value="date") @NotNull LocalDate var3, @Param(value="now") @NotNull LocalDateTime var4);

    @Query(value="\n        SELECT h.selectedDate, COALESCE(SUM(h.numberOfGuests), 0) \n        FROM BookingHold h \n        WHERE h.selectedDate BETWEEN :startDate AND :endDate \n        AND h.status = 'ACTIVE' AND h.expiresAt > :now\n        GROUP BY h.selectedDate\n    ")
    @NotNull
    public List<Object[]> sumActiveGuestHoldsByDateRange(@Param(value="startDate") @NotNull LocalDate var1, @Param(value="endDate") @NotNull LocalDate var2, @Param(value="now") @NotNull LocalDateTime var3);
}

