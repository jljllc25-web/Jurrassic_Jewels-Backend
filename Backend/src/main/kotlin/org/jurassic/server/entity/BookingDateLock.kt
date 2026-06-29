package org.jurassic.server.entity

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "booking_date_locks", indexes = [
    Index(name = "idx_booking_date_lock_date", columnList = "lock_date", unique = true)
])
data class BookingDateLock(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(name = "lock_date", nullable = false, unique = true)
    val lockDate: LocalDate,

    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at", nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now()
) {
    constructor() : this(
        id = null,
        lockDate = LocalDate.now(),
        createdAt = LocalDateTime.now(),
        updatedAt = LocalDateTime.now()
    )
}


