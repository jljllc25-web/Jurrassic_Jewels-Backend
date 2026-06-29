/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.Id
 *  jakarta.persistence.Table
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity
@Table(name="idempotency_keys")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0017\u001a\u00020\bH\u00c6\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e"}, d2={"Lorg/jurassic/server/entity/IdempotencyKey;", "", "idempotencyKey", "", "responseBody", "statusCode", "", "createdAt", "Ljava/time/LocalDateTime;", "expiresAt", "(Ljava/lang/String;Ljava/lang/String;ILjava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getExpiresAt", "getIdempotencyKey", "()Ljava/lang/String;", "getResponseBody", "getStatusCode", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "server"})
public final class IdempotencyKey {
    @Id
    @Column(name="idempotency_key", length=64)
    @NotNull
    private final String idempotencyKey;
    @Column(name="response_body", columnDefinition="TEXT")
    @Nullable
    private final String responseBody;
    @Column(name="status_code", nullable=false)
    private final int statusCode;
    @Column(name="created_at")
    @NotNull
    private final LocalDateTime createdAt;
    @Column(name="expires_at", nullable=false)
    @NotNull
    private final LocalDateTime expiresAt;

    public IdempotencyKey(@NotNull String idempotencyKey, @Nullable String responseBody, int statusCode, @NotNull LocalDateTime createdAt, @NotNull LocalDateTime expiresAt) {
        Intrinsics.checkNotNullParameter((Object)idempotencyKey, (String)"idempotencyKey");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)expiresAt, (String)"expiresAt");
        this.idempotencyKey = idempotencyKey;
        this.responseBody = responseBody;
        this.statusCode = statusCode;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
    }

    public /* synthetic */ IdempotencyKey(String string, String string2, int n, LocalDateTime localDateTime, LocalDateTime localDateTime2, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            string2 = null;
        }
        if ((n2 & 4) != 0) {
            n = 200;
        }
        if ((n2 & 8) != 0) {
            LocalDateTime localDateTime3 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime3, (String)"now(...)");
            localDateTime = localDateTime3;
        }
        this(string, string2, n, localDateTime, localDateTime2);
    }

    @NotNull
    public final String getIdempotencyKey() {
        return this.idempotencyKey;
    }

    @Nullable
    public final String getResponseBody() {
        return this.responseBody;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    public final LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final LocalDateTime getExpiresAt() {
        return this.expiresAt;
    }

    @NotNull
    public final String component1() {
        return this.idempotencyKey;
    }

    @Nullable
    public final String component2() {
        return this.responseBody;
    }

    public final int component3() {
        return this.statusCode;
    }

    @NotNull
    public final LocalDateTime component4() {
        return this.createdAt;
    }

    @NotNull
    public final LocalDateTime component5() {
        return this.expiresAt;
    }

    @NotNull
    public final IdempotencyKey copy(@NotNull String idempotencyKey, @Nullable String responseBody, int statusCode, @NotNull LocalDateTime createdAt, @NotNull LocalDateTime expiresAt) {
        Intrinsics.checkNotNullParameter((Object)idempotencyKey, (String)"idempotencyKey");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)expiresAt, (String)"expiresAt");
        return new IdempotencyKey(idempotencyKey, responseBody, statusCode, createdAt, expiresAt);
    }

    public static /* synthetic */ IdempotencyKey copy$default(IdempotencyKey idempotencyKey, String string, String string2, int n, LocalDateTime localDateTime, LocalDateTime localDateTime2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = idempotencyKey.idempotencyKey;
        }
        if ((n2 & 2) != 0) {
            string2 = idempotencyKey.responseBody;
        }
        if ((n2 & 4) != 0) {
            n = idempotencyKey.statusCode;
        }
        if ((n2 & 8) != 0) {
            localDateTime = idempotencyKey.createdAt;
        }
        if ((n2 & 0x10) != 0) {
            localDateTime2 = idempotencyKey.expiresAt;
        }
        return idempotencyKey.copy(string, string2, n, localDateTime, localDateTime2);
    }

    @NotNull
    public String toString() {
        return "IdempotencyKey(idempotencyKey=" + this.idempotencyKey + ", responseBody=" + this.responseBody + ", statusCode=" + this.statusCode + ", createdAt=" + this.createdAt + ", expiresAt=" + this.expiresAt + ")";
    }

    public int hashCode() {
        int result2 = this.idempotencyKey.hashCode();
        result2 = result2 * 31 + (this.responseBody == null ? 0 : this.responseBody.hashCode());
        result2 = result2 * 31 + Integer.hashCode(this.statusCode);
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + this.expiresAt.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdempotencyKey)) {
            return false;
        }
        IdempotencyKey idempotencyKey = (IdempotencyKey)other;
        if (!Intrinsics.areEqual((Object)this.idempotencyKey, (Object)idempotencyKey.idempotencyKey)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.responseBody, (Object)idempotencyKey.responseBody)) {
            return false;
        }
        if (this.statusCode != idempotencyKey.statusCode) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)idempotencyKey.createdAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.expiresAt, (Object)idempotencyKey.expiresAt);
    }

    public IdempotencyKey() {
    }
}

