package org.jurassic.server.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@ConfigurationProperties(prefix = "recaptcha")
data class RecaptchaConfig(
    var enabled: Boolean = false,
    var secretKey: String = "",
    var minimumScore: Double = 0.5
)


