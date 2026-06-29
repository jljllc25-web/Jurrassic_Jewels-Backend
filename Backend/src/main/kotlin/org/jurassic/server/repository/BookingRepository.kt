package org.jurassic.server.repository

import org.jurassic.server.entity.Booking
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
interface BookingRepository : JpaRepository<Booking, Long> {
    
    fun findByUserId(userId: Long): List<Booking>
    
    fun findByEmail(email: String): List<Booking>
    
    fun findByConfirmationNumber(confirmationNumber: String): Booking?
    
    fun findByPaymentId(paymentId: String): Booking?
    
    // Total guests booked for a date (PENDING + CONFIRMED)
    @Query("SELECT COALESCE(SUM(b.numberOfGuests), 0) FROM Booking b WHERE b.selectedDate = :date AND b.status IN ('PENDING', 'CONFIRMED')")
    fun sumGuestsByDate(@Param("date") date: LocalDate): Int
    
    @Query("SELECT b FROM Booking b WHERE b.selectedDate = :date AND b.status IN ('PENDING', 'CONFIRMED')")
    fun findBookingsByDate(@Param("date") date: LocalDate): List<Booking>
    
    @Query("SELECT b FROM Booking b WHERE b.status = :status")
    fun findByStatus(@Param("status") status: String): List<Booking>
    
    fun countByUserId(userId: Long): Long
    
    fun countByStatus(status: org.jurassic.server.entity.BookingStatus): Long
}
