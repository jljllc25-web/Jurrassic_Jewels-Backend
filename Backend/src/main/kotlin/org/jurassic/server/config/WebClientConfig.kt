package org.jurassic.server.config

import io.netty.resolver.DefaultAddressResolverGroup
import org.springframework.boot.web.reactive.function.client.WebClientCustomizer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.client.reactive.ReactorClientHttpConnector
import org.springframework.web.reactive.function.client.WebClient
import reactor.netty.http.client.HttpClient
import java.time.Duration

@Configuration
class WebClientConfig {
    @Bean
    fun webClientCustomizer(): WebClientCustomizer {
        return WebClientCustomizer { builder: WebClient.Builder ->
            val httpClient = HttpClient.create()
                .resolver(DefaultAddressResolverGroup.INSTANCE)
                .responseTimeout(Duration.ofSeconds(30))

            builder.clientConnector(ReactorClientHttpConnector(httpClient))
        }
    }
}


