/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00a8\u0006\f"}, d2={"Lorg/jurassic/server/exception/QuickBooksOAuthException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "realmId", "", "errorCode", "message", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getErrorCode", "()Ljava/lang/String;", "getMessage", "getRealmId", "server"})
public final class QuickBooksOAuthException
extends RuntimeException {
    @NotNull
    private final String realmId;
    @NotNull
    private final String errorCode;
    @Nullable
    private final String message;

    public QuickBooksOAuthException(@NotNull String realmId, @NotNull String errorCode, @Nullable String message) {
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        Intrinsics.checkNotNullParameter((Object)errorCode, (String)"errorCode");
        super(message);
        this.realmId = realmId;
        this.errorCode = errorCode;
        this.message = message;
    }

    @NotNull
    public final String getRealmId() {
        return this.realmId;
    }

    @NotNull
    public final String getErrorCode() {
        return this.errorCode;
    }

    @Override
    @Nullable
    public String getMessage() {
        return this.message;
    }
}

