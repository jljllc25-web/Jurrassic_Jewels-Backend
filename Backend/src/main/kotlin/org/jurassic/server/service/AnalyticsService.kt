package org.jurassic.server.service

import org.jurassic.server.config.AnalyticsProperties
import org.slf4j.LoggerFactory
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.BodyInserters
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Mono

@Service
class AnalyticsService(
    private val webClientBuilder: WebClient.Builder,
    private val analyticsProperties: AnalyticsProperties
) {
    private val logger = LoggerFactory.getLogger(AnalyticsService::class.java)

    private val endpointBase = "https://www.google-analytics.com/mp/collect"

    fun isEnabled(): Boolean {
        return analyticsProperties.enabled && !analyticsProperties.apiSecret.isNullOrBlank() && !analyticsProperties.measurementId.isNullOrBlank()
    }

    fun sendEvent(clientId: String, userId: String? = null, name: String, params: Map<String, Any?> = emptyMap()) {
        if (!isEnabled()) {
            return
        }

        val payload = mutableMapOf<String, Any>(
            "client_id" to clientId,
            "events" to listOf(
                mapOf(
                    "name" to name,
                    "params" to params.filterValues { it != null }
                )
            )
        )
        if (!userId.isNullOrBlank()) {
            payload["user_id"] = userId
        }

        val url = "$endpointBase?measurement_id=${analyticsProperties.measurementId}&api_secret=${analyticsProperties.apiSecret}"

        val client = webClientBuilder.build()
        client.post()
            .uri(url)
            .contentType(MediaType.APPLICATION_JSON)
            .body(BodyInserters.fromValue(payload))
            .retrieve()
            .bodyToMono(String::class.java)
            .onErrorResume { e ->
                logger.warn("GA4 event send failed: ${'$'}{e.message}")
                Mono.empty()
            }
            .subscribe({
                // Successful send; GA4 may return empty body
            }, { e ->
                logger.warn("GA4 event subscribe error: ${'$'}{e.message}")
            })
    }

    fun sendPurchase(
        clientId: String,
        userId: String? = null,
        transactionId: String,
        value: Double,
        currency: String,
        items: List<Map<String, Any?>> = emptyList(),
        additionalParams: Map<String, Any?> = emptyMap()
    ) {
        val params = mutableMapOf<String, Any?>(
            "transaction_id" to transactionId,
            "value" to value,
            "currency" to currency,
            "items" to items
        )
        params.putAll(additionalParams)

        sendEvent(
            clientId = clientId,
            userId = userId,
            name = "purchase",
            params = params
        )
    }
}


