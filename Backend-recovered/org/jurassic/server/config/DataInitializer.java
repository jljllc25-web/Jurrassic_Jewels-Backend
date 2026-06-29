/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.boot.CommandLineRunner
 *  org.springframework.security.crypto.password.PasswordEncoder
 *  org.springframework.stereotype.Component
 */
package org.jurassic.server.config;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jurassic.server.repository.BookingConfigRepository;
import org.jurassic.server.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J%\u0010\f\u001a\u00020\r2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000f\"\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\rH\u0012R\u0012\u0010\u0003\u001a\u00020\u00048\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u000b8\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lorg/jurassic/server/config/DataInitializer;", "Lorg/springframework/boot/CommandLineRunner;", "()V", "bookingConfigRepository", "Lorg/jurassic/server/repository/BookingConfigRepository;", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "passwordEncoder", "Lorg/springframework/security/crypto/password/PasswordEncoder;", "userRepository", "Lorg/jurassic/server/repository/UserRepository;", "run", "", "args", "", "", "([Ljava/lang/String;)V", "validateInitialData", "server"})
@SourceDebugExtension(value={"SMAP\nDataInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataInitializer.kt\norg/jurassic/server/config/DataInitializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1855#2,2:62\n1855#2,2:64\n*S KotlinDebug\n*F\n+ 1 DataInitializer.kt\norg/jurassic/server/config/DataInitializer\n*L\n37#1:62,2\n47#1:64,2\n*E\n"})
public class DataInitializer
implements CommandLineRunner {
    private final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BookingConfigRepository bookingConfigRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public void run(String ... args) {
        Intrinsics.checkNotNullParameter((Object)args, (String)"args");
        this.validateInitialData();
    }

    private void validateInitialData() {
        Object[] objectArray = new String[]{"admin", "test", "test2"};
        List requiredUsers = CollectionsKt.listOf((Object[])objectArray);
        Iterable $this$forEach$iv = requiredUsers;
        boolean $i$f$forEach22 = false;
        for (Object element$iv : $this$forEach$iv) {
            String username = (String)element$iv;
            boolean bl = false;
            UserRepository userRepository = this.userRepository;
            if (userRepository == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"userRepository");
                userRepository = null;
            }
            if (userRepository.existsByUsername(username)) {
                this.logger.info("User '" + username + "' exists as expected");
                continue;
            }
            this.logger.warn("User '" + username + "' is missing - check migration V3");
        }
        Object[] $i$f$forEach22 = new String[]{"max_capacity", "hold_duration_minutes", "deposit_per_guest", "total_per_guest"};
        List requiredConfigs = CollectionsKt.listOf((Object[])$i$f$forEach22);
        Iterable $this$forEach$iv2 = requiredConfigs;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv2) {
            String configKey = (String)element$iv;
            boolean bl = false;
            BookingConfigRepository bookingConfigRepository = this.bookingConfigRepository;
            if (bookingConfigRepository == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"bookingConfigRepository");
                bookingConfigRepository = null;
            }
            if (bookingConfigRepository.findByConfigKey(configKey) != null) {
                this.logger.info("Config '" + configKey + "' exists as expected");
                continue;
            }
            String string = configKey;
            String migrationVersion = (Intrinsics.areEqual((Object)string, (Object)"deposit_per_guest") ? true : Intrinsics.areEqual((Object)string, (Object)"total_per_guest")) ? "V5" : "V3";
            this.logger.warn("Config '" + configKey + "' is missing - check migration " + migrationVersion);
        }
        this.logger.info("Data validation completed");
    }
}

