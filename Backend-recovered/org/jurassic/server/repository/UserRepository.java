/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.springframework.data.domain.Page
 *  org.springframework.data.domain.Pageable
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.data.jpa.repository.Query
 *  org.springframework.data.repository.query.Param
 *  org.springframework.stereotype.Repository
 */
package org.jurassic.server.repository;

import java.util.Optional;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\bH&J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\n\u001a\u00020\bH&J\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u0014H'\u00a8\u0006\u0015"}, d2={"Lorg/jurassic/server/repository/UserRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Lorg/jurassic/server/entity/User;", "", "countByIsActiveTrue", "existsByEmail", "", "email", "", "existsByUsername", "username", "findByEmail", "Ljava/util/Optional;", "findByRefreshToken", "refreshToken", "findByUsername", "findUsersFiltered", "Lorg/springframework/data/domain/Page;", "search", "pageable", "Lorg/springframework/data/domain/Pageable;", "server"})
public interface UserRepository
extends JpaRepository<User, Long> {
    @NotNull
    public Optional<User> findByUsername(@NotNull String var1);

    @NotNull
    public Optional<User> findByEmail(@NotNull String var1);

    public boolean existsByUsername(@NotNull String var1);

    public boolean existsByEmail(@NotNull String var1);

    @Nullable
    public User findByRefreshToken(@NotNull String var1);

    public long countByIsActiveTrue();

    @Query(value="\n        SELECT u FROM User u\n        WHERE :search IS NULL OR :search = '' OR\n            LOWER(u.username) LIKE LOWER(CONCAT('%', :search, '%')) OR\n            LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%')) OR\n            LOWER(u.firstName) LIKE LOWER(CONCAT('%', :search, '%')) OR\n            LOWER(u.lastName) LIKE LOWER(CONCAT('%', :search, '%'))\n        ORDER BY u.createdAt DESC\n    ")
    @NotNull
    public Page<User> findUsersFiltered(@Param(value="search") @Nullable String var1, @NotNull Pageable var2);
}

