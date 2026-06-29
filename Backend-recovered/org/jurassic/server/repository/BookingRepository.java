/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.springframework.data.domain.Page
 *  org.springframework.data.domain.Pageable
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
import org.jurassic.server.entity.Booking;
import org.jurassic.server.entity.BookingStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\fH'JR\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\f2\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0015H'J?\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0018H'\u00a2\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\b\b\u0001\u0010\u001c\u001a\u00020\u001dH'J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u0010H&J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010!\u001a\u00020\u0010H&J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020\u0010H&J\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020\u0010H'J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\b\u001a\u00020\u0003H&J\u0012\u0010&\u001a\u00020'2\b\b\u0001\u0010\u000b\u001a\u00020\fH'J(\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\n2\b\b\u0001\u0010+\u001a\u00020\f2\b\b\u0001\u0010,\u001a\u00020\fH'\u00a8\u0006-"}, d2={"Lorg/jurassic/server/repository/BookingRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lorg/jurassic/server/entity/Booking;", "", "countByStatus", "status", "Lorg/jurassic/server/entity/BookingStatus;", "countByUserId", "userId", "findBookingsByDate", "", "date", "Ljava/time/LocalDate;", "findBookingsFiltered", "Lorg/springframework/data/domain/Page;", "packageType", "", "dateFrom", "dateTo", "search", "pageable", "Lorg/springframework/data/domain/Pageable;", "findBookingsNeedingReminder", "reminder72HrSent", "", "reminder24HrSent", "(Ljava/time/LocalDate;Lorg/jurassic/server/entity/BookingStatus;Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/util/List;", "findBookingsWithFailedConfirmationEmail", "cutoff", "Ljava/time/LocalDateTime;", "findByConfirmationNumber", "confirmationNumber", "findByEmail", "email", "findByPaymentId", "paymentId", "findByStatus", "findByUserId", "sumGuestsByDate", "", "sumGuestsByDateRange", "", "", "startDate", "endDate", "server"})
public interface BookingRepository
extends JpaRepository<Booking, Long> {
    @NotNull
    public List<Booking> findByUserId(long var1);

    @NotNull
    public List<Booking> findByEmail(@NotNull String var1);

    @Nullable
    public Booking findByConfirmationNumber(@NotNull String var1);

    @Nullable
    public Booking findByPaymentId(@NotNull String var1);

    @Query(value="SELECT COALESCE(SUM(b.numberOfGuests), 0) FROM Booking b WHERE b.selectedDate = :date AND b.status IN ('PENDING', 'CONFIRMED')")
    public int sumGuestsByDate(@Param(value="date") @NotNull LocalDate var1);

    @Query(value="SELECT b FROM Booking b WHERE b.selectedDate = :date AND b.status IN ('PENDING', 'CONFIRMED')")
    @NotNull
    public List<Booking> findBookingsByDate(@Param(value="date") @NotNull LocalDate var1);

    @Query(value="SELECT b FROM Booking b WHERE b.status = :status")
    @NotNull
    public List<Booking> findByStatus(@Param(value="status") @NotNull String var1);

    public long countByUserId(long var1);

    public long countByStatus(@NotNull BookingStatus var1);

    @Query(value="\n        SELECT b FROM Booking b \n        WHERE b.selectedDate = :date \n        AND b.status = :status \n        AND (:reminder72HrSent IS NULL OR b.reminder72HrSent = :reminder72HrSent)\n        AND (:reminder24HrSent IS NULL OR b.reminder24HrSent = :reminder24HrSent)\n    ")
    @NotNull
    public List<Booking> findBookingsNeedingReminder(@Param(value="date") @NotNull LocalDate var1, @Param(value="status") @NotNull BookingStatus var2, @Param(value="reminder72HrSent") @Nullable Boolean var3, @Param(value="reminder24HrSent") @Nullable Boolean var4);

    @Query(value="\n        SELECT b FROM Booking b \n        WHERE b.confirmationEmailSent = false \n        AND b.status IN ('PENDING', 'CONFIRMED')\n        AND b.paymentId IS NOT NULL\n        AND b.createdAt > :cutoff\n    ")
    @NotNull
    public List<Booking> findBookingsWithFailedConfirmationEmail(@Param(value="cutoff") @NotNull LocalDateTime var1);

    @Query(value="\n        SELECT b.selectedDate, COALESCE(SUM(b.numberOfGuests), 0) \n        FROM Booking b \n        WHERE b.selectedDate BETWEEN :startDate AND :endDate \n        AND b.status IN ('PENDING', 'CONFIRMED')\n        GROUP BY b.selectedDate\n    ")
    @NotNull
    public List<Object[]> sumGuestsByDateRange(@Param(value="startDate") @NotNull LocalDate var1, @Param(value="endDate") @NotNull LocalDate var2);

    @Query(value="\n        SELECT b FROM Booking b\n        WHERE (:status IS NULL OR b.status = :status)\n        AND (:packageType IS NULL OR b.packageType = :packageType)\n        AND (:dateFrom IS NULL OR b.selectedDate >= :dateFrom)\n        AND (:dateTo IS NULL OR b.selectedDate <= :dateTo)\n        AND (:search IS NULL OR :search = '' OR\n            LOWER(b.firstName) LIKE LOWER(CONCAT('%', :search, '%')) OR\n            LOWER(b.lastName) LIKE LOWER(CONCAT('%', :search, '%')) OR\n            LOWER(b.email) LIKE LOWER(CONCAT('%', :search, '%')) OR\n            LOWER(b.confirmationNumber) LIKE LOWER(CONCAT('%', :search, '%')))\n        ORDER BY b.createdAt DESC\n    ")
    @NotNull
    public Page<Booking> findBookingsFiltered(@Param(value="status") @Nullable BookingStatus var1, @Param(value="packageType") @Nullable String var2, @Param(value="dateFrom") @Nullable LocalDate var3, @Param(value="dateTo") @Nullable LocalDate var4, @Param(value="search") @Nullable String var5, @NotNull Pageable var6);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ List findBookingsNeedingReminder$default(BookingRepository bookingRepository, LocalDate localDate, BookingStatus bookingStatus, Boolean bl, Boolean bl2, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findBookingsNeedingReminder");
            }
            if ((n & 4) != 0) {
                bl = null;
            }
            if ((n & 8) != 0) {
                bl2 = null;
            }
            return bookingRepository.findBookingsNeedingReminder(localDate, bookingStatus, bl, bl2);
        }
    }
}

