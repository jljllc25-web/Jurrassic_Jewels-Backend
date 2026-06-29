package org.jurassic.server.config

import org.jurassic.server.entity.User
import org.jurassic.server.entity.UserRole
import org.jurassic.server.entity.BookingConfig
import org.jurassic.server.repository.UserRepository
import org.jurassic.server.repository.BookingConfigRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.CommandLineRunner
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component
import org.slf4j.LoggerFactory

@Component
class DataInitializer : CommandLineRunner {

    private val logger = LoggerFactory.getLogger(DataInitializer::class.java)

    @Autowired
    private lateinit var userRepository: UserRepository

    @Autowired
    private lateinit var bookingConfigRepository: BookingConfigRepository

    @Autowired
    private lateinit var passwordEncoder: PasswordEncoder

    override fun run(vararg args: String?) {
        // Data initialization is now handled by Flyway migrations
        // This component can be used for runtime data validation or additional setup
        validateInitialData()
    }

    private fun validateInitialData() {
        // Validate that required users exist (created by migrations)
        val requiredUsers = listOf("admin", "test", "test2")
        requiredUsers.forEach { username ->
            if (userRepository.existsByUsername(username)) {
                logger.info("User '$username' exists as expected")
            } else {
                logger.warn("User '$username' is missing - check migration V3")
            }
        }

        // Validate that required config exists (created by migrations)
        val requiredConfigs = listOf("max_capacity", "hold_duration_minutes")
        requiredConfigs.forEach { configKey ->
            if (bookingConfigRepository.findByConfigKey(configKey) != null) {
                logger.info("Config '$configKey' exists as expected")
            } else {
                logger.warn("Config '$configKey' is missing - check migration V3")
            }
        }
        
        logger.info("Data validation completed")
    }
}