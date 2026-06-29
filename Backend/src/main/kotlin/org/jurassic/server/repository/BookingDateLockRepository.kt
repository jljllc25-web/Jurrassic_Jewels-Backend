package org.jurassic.server.repository

import jakarta.persistence.LockModeType
import org.jurassic.server.entity.BookingDateLock
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Lock
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
interface BookingDateLockRepository : JpaRepository<BookingDateLock, Long> {
    fun findByLockDate(lockDate: LocalDate): BookingDateLock?

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT l FROM BookingDateLock l WHERE l.lockDate = :date")
    fun lockByDate(@Param("date") date: LocalDate): BookingDateLock?
}


