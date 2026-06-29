package org.jurassic.server.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@ConfigurationProperties(prefix = "quickbooks")
data class QuickBooksConfig(
    var clientId: String = "",
    var clientSecret: String = "",
    var redirectUri: String = "",
    var environment: String = "production",
    var paymentsBaseUrl: String = "https://sandbox.api.intuit.com/quickbooks/v4/payments",
    var oauthBaseUrl: String = "https://oauth.platform.intuit.com/oauth2/v1",
    var accountingBaseUrl: String = "https://sandbox-quickbooks.api.intuit.com"
) {
    fun isSandbox(): Boolean {
        val result = environment.equals("sandbox", ignoreCase = true)
        println("🔍 QuickBooks Environment Debug:")
        println("   Environment value: '$environment'")
        println("   Is sandbox: $result")
        println("   Expected: 'sandbox' for dev profile, 'production' for prod profile")
        return result
    }
    
    fun resolvePaymentsUrl(): String = if (isSandbox()) {
        "https://sandbox.api.intuit.com/quickbooks/v4/payments"
    } else {
        "https://api.intuit.com/quickbooks/v4/payments"
    }
    
    fun resolveAccountingUrl(): String = if (isSandbox()) {
        "https://sandbox-quickbooks.api.intuit.com"
    } else {
        "https://quickbooks.api.intuit.com"
    }
    
    fun getOAuthBaseUrl(): String = "https://oauth.platform.intuit.com/oauth2/v1"
    
    fun getEnvironmentInfo(): String = if (isSandbox()) {
        "SANDBOX (Development/Testing - No Real Payments)"
    } else {
        "PRODUCTION (Live Environment - Real Payments)"
    }
}
