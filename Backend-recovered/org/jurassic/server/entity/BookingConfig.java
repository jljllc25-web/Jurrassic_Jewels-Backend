/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.Lob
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
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity
@Table(name="booking_config")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0002BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\t\u0010\u0018\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\nH\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nH\u00c6\u0003JP\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\u0006H\u00d6\u0001R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011\u00a8\u0006%"}, d2={"Lorg/jurassic/server/entity/BookingConfig;", "", "()V", "id", "", "configKey", "", "configValue", "description", "createdAt", "Ljava/time/LocalDateTime;", "updatedAt", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getConfigKey", "()Ljava/lang/String;", "getConfigValue", "getCreatedAt", "()Ljava/time/LocalDateTime;", "getDescription", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Lorg/jurassic/server/entity/BookingConfig;", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class BookingConfig {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Nullable
    private final Long id;
    @Column(name="config_key", unique=true, nullable=false)
    @NotNull
    private final String configKey;
    @Lob
    @Column(name="config_value", nullable=false, columnDefinition="TEXT")
    @NotNull
    private final String configValue;
    @Column(name="description")
    @Nullable
    private final String description;
    @Column(name="created_at", nullable=false)
    @NotNull
    private final LocalDateTime createdAt;
    @Column(name="updated_at")
    @Nullable
    private final LocalDateTime updatedAt;

    public BookingConfig(@Nullable Long id, @NotNull String configKey, @NotNull String configValue, @Nullable String description, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt) {
        Intrinsics.checkNotNullParameter((Object)configKey, (String)"configKey");
        Intrinsics.checkNotNullParameter((Object)configValue, (String)"configValue");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        this.id = id;
        this.configKey = configKey;
        this.configValue = configValue;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public /* synthetic */ BookingConfig(Long l, String string, String string2, String string3, LocalDateTime localDateTime, LocalDateTime localDateTime2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            l = null;
        }
        if ((n & 8) != 0) {
            string3 = null;
        }
        if ((n & 0x10) != 0) {
            LocalDateTime localDateTime3 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime3, (String)"now(...)");
            localDateTime = localDateTime3;
        }
        if ((n & 0x20) != 0) {
            localDateTime2 = null;
        }
        this(l, string, string2, string3, localDateTime, localDateTime2);
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @NotNull
    public final String getConfigKey() {
        return this.configKey;
    }

    @NotNull
    public final String getConfigValue() {
        return this.configValue;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    public final LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public BookingConfig() {
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        this(null, "", "", null, localDateTime, null);
    }

    @Nullable
    public final Long component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.configKey;
    }

    @NotNull
    public final String component3() {
        return this.configValue;
    }

    @Nullable
    public final String component4() {
        return this.description;
    }

    @NotNull
    public final LocalDateTime component5() {
        return this.createdAt;
    }

    @Nullable
    public final LocalDateTime component6() {
        return this.updatedAt;
    }

    @NotNull
    public final BookingConfig copy(@Nullable Long id, @NotNull String configKey, @NotNull String configValue, @Nullable String description, @NotNull LocalDateTime createdAt, @Nullable LocalDateTime updatedAt) {
        Intrinsics.checkNotNullParameter((Object)configKey, (String)"configKey");
        Intrinsics.checkNotNullParameter((Object)configValue, (String)"configValue");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        return new BookingConfig(id, configKey, configValue, description, createdAt, updatedAt);
    }

    public static /* synthetic */ BookingConfig copy$default(BookingConfig bookingConfig, Long l, String string, String string2, String string3, LocalDateTime localDateTime, LocalDateTime localDateTime2, int n, Object object) {
        if ((n & 1) != 0) {
            l = bookingConfig.id;
        }
        if ((n & 2) != 0) {
            string = bookingConfig.configKey;
        }
        if ((n & 4) != 0) {
            string2 = bookingConfig.configValue;
        }
        if ((n & 8) != 0) {
            string3 = bookingConfig.description;
        }
        if ((n & 0x10) != 0) {
            localDateTime = bookingConfig.createdAt;
        }
        if ((n & 0x20) != 0) {
            localDateTime2 = bookingConfig.updatedAt;
        }
        return bookingConfig.copy(l, string, string2, string3, localDateTime, localDateTime2);
    }

    @NotNull
    public String toString() {
        return "BookingConfig(id=" + this.id + ", configKey=" + this.configKey + ", configValue=" + this.configValue + ", description=" + this.description + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public int hashCode() {
        int result2 = this.id == null ? 0 : ((Object)this.id).hashCode();
        result2 = result2 * 31 + this.configKey.hashCode();
        result2 = result2 * 31 + this.configValue.hashCode();
        result2 = result2 * 31 + (this.description == null ? 0 : this.description.hashCode());
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + (this.updatedAt == null ? 0 : this.updatedAt.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingConfig)) {
            return false;
        }
        BookingConfig bookingConfig = (BookingConfig)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)bookingConfig.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.configKey, (Object)bookingConfig.configKey)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.configValue, (Object)bookingConfig.configValue)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)bookingConfig.description)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)bookingConfig.createdAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)bookingConfig.updatedAt);
    }
}

