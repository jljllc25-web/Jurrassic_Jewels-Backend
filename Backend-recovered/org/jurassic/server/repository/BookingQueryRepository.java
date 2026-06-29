/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.data.domain.Page
 *  org.springframework.data.domain.Pageable
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.data.jpa.repository.Query
 *  org.springframework.data.repository.query.Param
 *  org.springframework.stereotype.Repository
 */
package org.jurassic.server.repository;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.entity.BookingQuery;
import org.jurassic.server.entity.BookingQueryStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\n\u001a\u00020\u0003H&J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000eH'\u00a8\u0006\u0016"}, d2={"Lorg/jurassic/server/repository/BookingQueryRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lorg/jurassic/server/entity/BookingQuery;", "", "countByBookingId", "bookingId", "countByStatus", "status", "Lorg/jurassic/server/entity/BookingQueryStatus;", "countByUserId", "userId", "findAll", "Lorg/springframework/data/domain/Page;", "pageable", "Lorg/springframework/data/domain/Pageable;", "findByBookingIdOrderByCreatedAtDesc", "", "findByStatusOrderByCreatedAtDesc", "findByUserIdOrderByCreatedAtDesc", "searchBookingQueries", "searchTerm", "", "server"})
public interface BookingQueryRepository
extends JpaRepository<BookingQuery, Long> {
    @NotNull
    public List<BookingQuery> findByBookingIdOrderByCreatedAtDesc(long var1);

    @NotNull
    public List<BookingQuery> findByUserIdOrderByCreatedAtDesc(long var1);

    @NotNull
    public List<BookingQuery> findByStatusOrderByCreatedAtDesc(@NotNull BookingQueryStatus var1);

    @NotNull
    public Page<BookingQuery> findAll(@NotNull Pageable var1);

    @Query(value="SELECT bq FROM BookingQuery bq WHERE LOWER(bq.queryMessage) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(bq.adminResponse) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(bq.adminNotes) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    @NotNull
    public Page<BookingQuery> searchBookingQueries(@Param(value="searchTerm") @NotNull String var1, @NotNull Pageable var2);

    public long countByStatus(@NotNull BookingQueryStatus var1);

    public long countByBookingId(long var1);

    public long countByUserId(long var1);
}

