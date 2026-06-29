/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.boot.SpringApplication
 */
package org.jurassic.server;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.ServerApplication;
import org.springframework.boot.SpringApplication;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006"}, d2={"main", "", "args", "", "", "([Ljava/lang/String;)V", "server"})
@SourceDebugExtension(value={"SMAP\nServerApplication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerApplication.kt\norg/jurassic/server/ServerApplicationKt\n+ 2 SpringApplicationExtensions.kt\norg/springframework/boot/SpringApplicationExtensionsKt\n*L\n1#1,19:1\n34#2:20\n*S KotlinDebug\n*F\n+ 1 ServerApplication.kt\norg/jurassic/server/ServerApplicationKt\n*L\n17#1:20\n*E\n"})
public final class ServerApplicationKt {
    public static final void main(@NotNull String[] args) {
        Intrinsics.checkNotNullParameter((Object)args, (String)"args");
        String[] args$iv = Arrays.copyOf(args, args.length);
        boolean $i$f$runApplication = false;
        Intrinsics.checkNotNullExpressionValue((Object)SpringApplication.run(ServerApplication.class, (String[])Arrays.copyOf(args$iv, args$iv.length)), (String)"run(T::class.java, *args)");
    }
}

