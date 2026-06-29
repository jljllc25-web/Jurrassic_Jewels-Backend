/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.data.jpa.repository.Modifying
 *  org.springframework.data.jpa.repository.Query
 *  org.springframework.data.repository.query.Param
 *  org.springframework.stereotype.Repository
 */
package org.jurassic.server.repository;

import java.time.LocalDateTime;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.entity.IdempotencyKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H'\u00a8\u0006\b"}, d2={"Lorg/jurassic/server/repository/IdempotencyKeyRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lorg/jurassic/server/entity/IdempotencyKey;", "", "deleteExpired", "", "now", "Ljava/time/LocalDateTime;", "server"})
public interface IdempotencyKeyRepository
extends JpaRepository<IdempotencyKey, String> {
    @Modifying
    @Query(value="DELETE FROM IdempotencyKey k WHERE k.expiresAt < :now")
    public void deleteExpired(@Param(value="now") @NotNull LocalDateTime var1);
}

