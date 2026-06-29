package org.jurassic.server.service

import org.jurassic.server.config.RecaptchaConfig
import org.slf4j.LoggerFactory
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.BodyInserters
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Mono

data class RecaptchaVerifyResponse(
    val success: Boolean = false,
    val score: Double? = null,
    val action: String? = null,
    val challenge_ts: String? = null,
    val hostname: String? = null,
    val errorCodes: List<String>? = null
)

@Service
class RecaptchaService(
    private val recaptchaConfig: RecaptchaConfig,
    private val webClientBuilder: WebClient.Builder
) {
    private val logger = LoggerFactory.getLogger(RecaptchaService::class.java)
    private val verifyUrl = "https://www.google.com/recaptcha/api/siteverify"

    fun isEnabled(): Boolean = recaptchaConfig.enabled && recaptchaConfig.secretKey.isNotBlank()

    suspend fun verify(token: String?, expectedAction: String? = null): Boolean {
        if (!isEnabled()) return true
        if (token.isNullOrBlank()) return false

        return try {
            val client = webClientBuilder.build()
            val response = client.post()
                .uri(verifyUrl)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData("secret", recaptchaConfig.secretKey)
                    .with("response", token))
                .retrieve()
                .bodyToMono(RecaptchaVerifyResponse::class.java)
                .onErrorResume { ex ->
                    logger.error("reCAPTCHA verification call failed: ${ex.message}", ex)
                    Mono.just(RecaptchaVerifyResponse(success = false))
                }
                .block()

            val scoreOk = response?.score?.let { it >= recaptchaConfig.minimumScore } ?: true
            val actionOk = expectedAction?.let { it == response?.action } ?: true

            val result = (response?.success == true) && scoreOk && actionOk
            if (!result) {
                logger.warn("reCAPTCHA failed: success=${response?.success} score=${response?.score} action=${response?.action} errors=${response?.errorCodes}")
            }
            result
        } catch (e: Exception) {
            logger.error("reCAPTCHA verification exception: ${e.message}", e)
            false
        }
    }
}


