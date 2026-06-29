/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.springframework.boot.autoconfigure.SpringBootApplication
 *  org.springframework.boot.context.properties.EnableConfigurationProperties
 *  org.springframework.scheduling.annotation.EnableScheduling
 */
package org.jurassic.server;

import kotlin.Metadata;
import org.jurassic.server.config.GooglePlacesConfig;
import org.jurassic.server.config.QuickBooksConfig;
import org.jurassic.server.config.QuickBooksTokenRefreshConfig;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableConfigurationProperties(value={QuickBooksConfig.class, QuickBooksTokenRefreshConfig.class, GooglePlacesConfig.class})
@EnableScheduling
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lorg/jurassic/server/ServerApplication;", "", "()V", "server"})
public class ServerApplication {
}

