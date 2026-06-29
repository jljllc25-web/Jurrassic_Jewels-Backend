package org.jurassic.server.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "quickbooks.token-refresh")
data class QuickBooksTokenRefreshConfig(
    var enabled: Boolean = true,
    var checkIntervalMinutes: Int = 30,
    var proactiveCheckIntervalMinutes: Int = 15,
    var proactiveThresholdHours: Int = 1
)
