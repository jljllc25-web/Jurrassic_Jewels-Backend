/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.cloud.Service
 *  com.google.cloud.storage.Storage
 *  com.google.cloud.storage.StorageOptions
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.context.annotation.Bean
 *  org.springframework.context.annotation.Configuration
 */
package org.jurassic.server.config;

import com.google.cloud.Service;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0017\u00a8\u0006\u0005"}, d2={"Lorg/jurassic/server/config/GcsConfig;", "", "()V", "storage", "Lcom/google/cloud/storage/Storage;", "server"})
public class GcsConfig {
    @Bean
    @NotNull
    public Storage storage() {
        Service service = StorageOptions.getDefaultInstance().getService();
        Intrinsics.checkNotNullExpressionValue((Object)service, (String)"getService(...)");
        return (Storage)service;
    }
}

