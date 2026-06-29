/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity
@Table(name="quickbooks_merchant_tokens")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003JL\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0005H\u00d6\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f\u00a8\u0006#"}, d2={"Lorg/jurassic/server/entity/QuickBooksMerchantTokens;", "", "id", "", "realmId", "", "accessToken", "refreshToken", "expiresAt", "createdAt", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getAccessToken", "()Ljava/lang/String;", "getCreatedAt", "()J", "getExpiresAt", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRealmId", "getRefreshToken", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)Lorg/jurassic/server/entity/QuickBooksMerchantTokens;", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksMerchantTokens {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Nullable
    private final Long id;
    @Column(name="realm_id", unique=true, nullable=false)
    @NotNull
    private final String realmId;
    @Column(name="access_token", nullable=false, columnDefinition="TEXT")
    @NotNull
    private final String accessToken;
    @Column(name="refresh_token", nullable=false, columnDefinition="TEXT")
    @NotNull
    private final String refreshToken;
    @Column(name="expires_at", nullable=false)
    private final long expiresAt;
    @Column(name="created_at", nullable=false)
    private final long createdAt;

    public QuickBooksMerchantTokens(@Nullable Long id, @NotNull String realmId, @NotNull String accessToken, @NotNull String refreshToken, long expiresAt, long createdAt) {
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        Intrinsics.checkNotNullParameter((Object)refreshToken, (String)"refreshToken");
        this.id = id;
        this.realmId = realmId;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
    }

    public /* synthetic */ QuickBooksMerchantTokens(Long l, String string, String string2, String string3, long l2, long l3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            l = null;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        if ((n & 4) != 0) {
            string2 = "";
        }
        if ((n & 8) != 0) {
            string3 = "";
        }
        if ((n & 0x10) != 0) {
            l2 = 0L;
        }
        if ((n & 0x20) != 0) {
            l3 = 0L;
        }
        this(l, string, string2, string3, l2, l3);
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @NotNull
    public final String getRealmId() {
        return this.realmId;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final long getExpiresAt() {
        return this.expiresAt;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    public final Long component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.realmId;
    }

    @NotNull
    public final String component3() {
        return this.accessToken;
    }

    @NotNull
    public final String component4() {
        return this.refreshToken;
    }

    public final long component5() {
        return this.expiresAt;
    }

    public final long component6() {
        return this.createdAt;
    }

    @NotNull
    public final QuickBooksMerchantTokens copy(@Nullable Long id, @NotNull String realmId, @NotNull String accessToken, @NotNull String refreshToken, long expiresAt, long createdAt) {
        Intrinsics.checkNotNullParameter((Object)realmId, (String)"realmId");
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        Intrinsics.checkNotNullParameter((Object)refreshToken, (String)"refreshToken");
        return new QuickBooksMerchantTokens(id, realmId, accessToken, refreshToken, expiresAt, createdAt);
    }

    public static /* synthetic */ QuickBooksMerchantTokens copy$default(QuickBooksMerchantTokens quickBooksMerchantTokens, Long l, String string, String string2, String string3, long l2, long l3, int n, Object object) {
        if ((n & 1) != 0) {
            l = quickBooksMerchantTokens.id;
        }
        if ((n & 2) != 0) {
            string = quickBooksMerchantTokens.realmId;
        }
        if ((n & 4) != 0) {
            string2 = quickBooksMerchantTokens.accessToken;
        }
        if ((n & 8) != 0) {
            string3 = quickBooksMerchantTokens.refreshToken;
        }
        if ((n & 0x10) != 0) {
            l2 = quickBooksMerchantTokens.expiresAt;
        }
        if ((n & 0x20) != 0) {
            l3 = quickBooksMerchantTokens.createdAt;
        }
        return quickBooksMerchantTokens.copy(l, string, string2, string3, l2, l3);
    }

    @NotNull
    public String toString() {
        return "QuickBooksMerchantTokens(id=" + this.id + ", realmId=" + this.realmId + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", expiresAt=" + this.expiresAt + ", createdAt=" + this.createdAt + ")";
    }

    public int hashCode() {
        int result2 = this.id == null ? 0 : ((Object)this.id).hashCode();
        result2 = result2 * 31 + this.realmId.hashCode();
        result2 = result2 * 31 + this.accessToken.hashCode();
        result2 = result2 * 31 + this.refreshToken.hashCode();
        result2 = result2 * 31 + Long.hashCode(this.expiresAt);
        result2 = result2 * 31 + Long.hashCode(this.createdAt);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksMerchantTokens)) {
            return false;
        }
        QuickBooksMerchantTokens quickBooksMerchantTokens = (QuickBooksMerchantTokens)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)quickBooksMerchantTokens.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.realmId, (Object)quickBooksMerchantTokens.realmId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.accessToken, (Object)quickBooksMerchantTokens.accessToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.refreshToken, (Object)quickBooksMerchantTokens.refreshToken)) {
            return false;
        }
        if (this.expiresAt != quickBooksMerchantTokens.expiresAt) {
            return false;
        }
        return this.createdAt == quickBooksMerchantTokens.createdAt;
    }

    public QuickBooksMerchantTokens() {
        this(null, null, null, null, 0L, 0L, 63, null);
    }
}

