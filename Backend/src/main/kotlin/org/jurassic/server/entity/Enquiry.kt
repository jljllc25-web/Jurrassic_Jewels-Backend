package org.jurassic.server.entity

import jakarta.persistence.*
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import java.time.LocalDateTime

@Entity
@Table(name = "enquiries")
data class Enquiry(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    
    @NotBlank(message = "First name is required")
    @Column(name = "first_name", nullable = false)
    val firstName: String = "",
    
    @NotBlank(message = "Last name is required")
    @Column(name = "last_name", nullable = false)
    val lastName: String = "",
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Column(nullable = false)
    val email: String = "",
    
    @NotBlank(message = "Phone number is required")
    @Column(nullable = false)
    val phone: String = "",
    
    @Column(nullable = false)
    val country: String = "",
    
    @Column(name = "message", columnDefinition = "TEXT")
    val message: String? = null,
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: EnquiryStatus = EnquiryStatus.NEW,
    
    @Column(name = "admin_notes", columnDefinition = "TEXT")
    val adminNotes: String? = null,
    
    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    
    @Column(name = "updated_at")
    val updatedAt: LocalDateTime? = null,
    
    @Column(name = "responded_at")
    val respondedAt: LocalDateTime? = null
) {
    // JPA requires a no-arg constructor
    constructor() : this(
        id = null,
        firstName = "",
        lastName = "",
        email = "",
        phone = "",
        country = "",
        message = null,
        status = EnquiryStatus.NEW,
        adminNotes = null,
        createdAt = LocalDateTime.now(),
        updatedAt = null,
        respondedAt = null
    )
}

enum class EnquiryStatus {
    NEW,           // New enquiry received
    IN_PROGRESS,   // Admin is working on it
    RESPONDED,     // Admin has responded
    CLOSED,        // Enquiry resolved and closed
    SPAM           // Marked as spam
}

