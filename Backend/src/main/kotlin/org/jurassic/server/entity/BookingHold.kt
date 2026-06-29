package org.jurassic.server.entity

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "booking_holds", indexes = [
    Index(name = "idx_booking_hold_date", columnList = "selected_date"),
    Index(name = "idx_booking_hold_status", columnList = "status"),
    Index(name = "idx_booking_hold_expires", columnList = "expires_at")
])
data class BookingHold(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    val user: User? = null,

    @Column(name = "selected_date", nullable = false)
    val selectedDate: LocalDate,

    @Column(name = "number_of_guests", nullable = false)
    val numberOfGuests: Int,

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    val status: BookingHoldStatus = BookingHoldStatus.ACTIVE,

    @Column(name = "expires_at", nullable = false)
    val expiresAt: LocalDateTime,

    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at", nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now()
) {
    // JPA requires a no-arg constructor
    constructor() : this(
        id = null,
        user = null,
        selectedDate = LocalDate.now(),
        numberOfGuests = 1,
        status = BookingHoldStatus.ACTIVE,
        expiresAt = LocalDateTime.now().plusMinutes(5),
        createdAt = LocalDateTime.now(),
        updatedAt = LocalDateTime.now()
    )
}

enum class BookingHoldStatus {
    ACTIVE,
    CONSUMED,
    CANCELLED,
    EXPIRED
}


