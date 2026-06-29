/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.data.jpa.repository.JpaRepository
 */
package org.jurassic.server.repository;

import java.util.Optional;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.entity.PasswordResetToken;
import org.springframework.data.jpa.repository.JpaRepository;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&\u00a8\u0006\b"}, d2={"Lorg/jurassic/server/repository/PasswordResetTokenRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lorg/jurassic/server/entity/PasswordResetToken;", "", "findByToken", "Ljava/util/Optional;", "token", "", "server"})
public interface PasswordResetTokenRepository
extends JpaRepository<PasswordResetToken, Long> {
    @NotNull
    public Optional<PasswordResetToken> findByToken(@NotNull String var1);
}

