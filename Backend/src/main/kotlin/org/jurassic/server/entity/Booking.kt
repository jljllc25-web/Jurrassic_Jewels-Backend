package org.jurassic.server.entity

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "bookings")
data class Booking(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    val user: User? = null,
    
    @Column(name = "selected_date", nullable = false)
    val selectedDate: LocalDate = LocalDate.now(),
    
    @Column(name = "number_of_guests", nullable = false)
    val numberOfGuests: Int = 1,
    
    @Column(name = "first_name", nullable = false)
    val firstName: String = "",
    
    @Column(name = "last_name", nullable = false)
    val lastName: String = "",
    
    @Column(name = "address_line1")
    val addressLine1: String? = null,
    
    @Column(name = "address_line2")
    val addressLine2: String? = null,
    
    @Column
    val city: String? = null,
    
    @Column
    val state: String? = null,
    
    @Column
    val country: String? = null,
    
    @Column(nullable = false)
    val email: String = "",
    
    @Column(nullable = false)
    val phone: String = "",
    
    @Column(name = "deposit_amount", nullable = false)
    val depositAmount: BigDecimal = BigDecimal.ZERO,
    
    @Column(name = "total_amount", nullable = false)
    val totalAmount: BigDecimal = BigDecimal.ZERO,
    
    @Column(name = "payment_id")
    val paymentId: String? = null,
    
    // Payment provider and charge details
    @Column(name = "payment_provider")
    val paymentProvider: String? = null,
    
    @Column(name = "payment_status")
    val paymentStatus: String? = null,
    
    @Column(name = "payment_currency")
    val paymentCurrency: String? = null,
    
    @Column(name = "payment_amount")
    val paymentAmount: BigDecimal? = null,
    
    @Column(name = "payment_description")
    val paymentDescription: String? = null,
    
    @Column(name = "payment_created_at")
    val paymentCreatedAt: String? = null,
    
    @Column(name = "payment_updated_at")
    val paymentUpdatedAt: String? = null,
    
    @Column(name = "payment_realm_id")
    val paymentRealmId: String? = null,
    
    @Column(name = "confirmation_number", unique = true)
    val confirmationNumber: String? = null,
    
    @Enumerated(EnumType.STRING)
    @Column(name = "booking_status", nullable = false)
    val status: BookingStatus = BookingStatus.PENDING,
    
    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    
    @Column(name = "updated_at", nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class BookingStatus {
    PENDING,
    CONFIRMED,
    CANCELLED,
    COMPLETED
}
