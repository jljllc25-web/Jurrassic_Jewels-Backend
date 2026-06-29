package org.jurassic.server

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling
import org.jurassic.server.config.QuickBooksConfig
import org.jurassic.server.config.QuickBooksTokenRefreshConfig

@SpringBootApplication
@EnableConfigurationProperties(QuickBooksConfig::class, QuickBooksTokenRefreshConfig::class)
@EnableScheduling
class ServerApplication

fun main(args: Array<String>) {
    runApplication<ServerApplication>(*args)
}
