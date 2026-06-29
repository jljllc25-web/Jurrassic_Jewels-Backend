package org.jurassic.server.repository

import org.jurassic.server.entity.BookingConfig
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface BookingConfigRepository : JpaRepository<BookingConfig, Long> {
    fun findByConfigKey(configKey: String): BookingConfig?
}
