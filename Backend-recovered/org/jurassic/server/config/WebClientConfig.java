/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.resolver.AddressResolverGroup
 *  io.netty.resolver.DefaultAddressResolverGroup
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.boot.web.reactive.function.client.WebClientCustomizer
 *  org.springframework.context.annotation.Bean
 *  org.springframework.context.annotation.Configuration
 *  org.springframework.http.client.reactive.ClientHttpConnector
 *  org.springframework.http.client.reactive.ReactorClientHttpConnector
 *  org.springframework.web.reactive.function.client.WebClient$Builder
 *  reactor.netty.http.client.HttpClient
 */
package org.jurassic.server.config;

import io.netty.resolver.AddressResolverGroup;
import io.netty.resolver.DefaultAddressResolverGroup;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.springframework.boot.web.reactive.function.client.WebClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ClientHttpConnector;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

@Configuration
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0017\u00a8\u0006\u0005"}, d2={"Lorg/jurassic/server/config/WebClientConfig;", "", "()V", "webClientCustomizer", "Lorg/springframework/boot/web/reactive/function/client/WebClientCustomizer;", "server"})
public class WebClientConfig {
    @Bean
    @NotNull
    public WebClientCustomizer webClientCustomizer() {
        return WebClientConfig::webClientCustomizer$lambda$0;
    }

    private static final void webClientCustomizer$lambda$0(WebClient.Builder builder) {
        Intrinsics.checkNotNullParameter((Object)builder, (String)"builder");
        HttpClient httpClient = ((HttpClient)HttpClient.create().resolver((AddressResolverGroup)DefaultAddressResolverGroup.INSTANCE)).responseTimeout(Duration.ofSeconds(30L));
        Intrinsics.checkNotNullExpressionValue((Object)httpClient, (String)"responseTimeout(...)");
        HttpClient httpClient2 = httpClient;
        builder.clientConnector((ClientHttpConnector)new ReactorClientHttpConnector(httpClient2));
    }
}

