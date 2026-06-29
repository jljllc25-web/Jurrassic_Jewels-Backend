package org.jurassic.server.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.stereotype.Component

@Component
@ConfigurationProperties(prefix = "ga4")
class AnalyticsProperties {
    var measurementId: String? = null
    var apiSecret: String? = null
    var enabled: Boolean = false
}


