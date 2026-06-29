package org.jurassic.server.repository

import org.jurassic.server.entity.BookingHold
import org.jurassic.server.entity.BookingHoldStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Lock
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDate
import java.time.LocalDateTime
import jakarta.persistence.LockModeType

@Repository
interface BookingHoldRepository : JpaRepository<BookingHold, Long> {
    @Query("SELECT COALESCE(SUM(h.numberOfGuests), 0) FROM BookingHold h WHERE h.selectedDate = :date AND h.status = 'ACTIVE' AND h.expiresAt > :now")
    fun sumActiveGuestHoldsByDate(@Param("date") date: LocalDate, @Param("now") now: LocalDateTime): Int

    @Query("SELECT h FROM BookingHold h WHERE h.id = :id AND h.status = 'ACTIVE' AND h.expiresAt > :now")
    fun findActiveById(@Param("id") id: Long, @Param("now") now: LocalDateTime): BookingHold?

    fun findByIdAndUserId(id: Long, userId: Long): BookingHold?

    @Query("SELECT h FROM BookingHold h WHERE h.user.id = :userId AND h.selectedDate = :date AND h.status = 'ACTIVE' AND h.expiresAt > :now")
    fun findActiveByUserAndDate(@Param("userId") userId: Long, @Param("date") date: LocalDate, @Param("now") now: LocalDateTime): List<BookingHold>
}


