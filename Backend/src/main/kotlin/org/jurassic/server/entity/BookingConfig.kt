package org.jurassic.server.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "booking_config")
data class BookingConfig(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    
    @Column(name = "config_key", unique = true, nullable = false)
    val configKey: String,
    
    @Column(name = "config_value", nullable = false)
    val configValue: String,
    
    @Column(name = "description")
    val description: String? = null,
    
    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    
    @Column(name = "updated_at")
    val updatedAt: LocalDateTime? = null
) {
    // JPA requires a no-arg constructor
    constructor() : this(
        id = null,
        configKey = "",
        configValue = "",
        description = null,
        createdAt = LocalDateTime.now(),
        updatedAt = null
    )
}
