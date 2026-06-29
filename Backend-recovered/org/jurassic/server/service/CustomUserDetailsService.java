/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.security.core.userdetails.UserDetails
 *  org.springframework.security.core.userdetails.UserDetailsService
 *  org.springframework.security.core.userdetails.UsernameNotFoundException
 *  org.springframework.stereotype.Service
 */
package org.jurassic.server.service;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.entity.User;
import org.jurassic.server.repository.UserRepository;
import org.jurassic.server.security.CustomUserDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lorg/jurassic/server/service/CustomUserDetailsService;", "Lorg/springframework/security/core/userdetails/UserDetailsService;", "userRepository", "Lorg/jurassic/server/repository/UserRepository;", "(Lorg/jurassic/server/repository/UserRepository;)V", "loadUserByUsername", "Lorg/springframework/security/core/userdetails/UserDetails;", "usernameOrEmail", "", "server"})
public class CustomUserDetailsService
implements UserDetailsService {
    @NotNull
    private final UserRepository userRepository;

    public CustomUserDetailsService(@NotNull UserRepository userRepository) {
        Intrinsics.checkNotNullParameter((Object)userRepository, (String)"userRepository");
        this.userRepository = userRepository;
    }

    @NotNull
    public UserDetails loadUserByUsername(@NotNull String usernameOrEmail) {
        Intrinsics.checkNotNullParameter((Object)usernameOrEmail, (String)"usernameOrEmail");
        User user = this.userRepository.findByUsername(usernameOrEmail).orElseGet(() -> CustomUserDetailsService.loadUserByUsername$lambda$0(this, usernameOrEmail));
        if (user == null) {
            throw new UsernameNotFoundException("User not found with username or email: " + usernameOrEmail);
        }
        User user2 = user;
        return new CustomUserDetails(user2);
    }

    private static final User loadUserByUsername$lambda$0(CustomUserDetailsService this$0, String $usernameOrEmail) {
        Intrinsics.checkNotNullParameter((Object)this$0, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)$usernameOrEmail, (String)"$usernameOrEmail");
        return this$0.userRepository.findByEmail($usernameOrEmail).orElse(null);
    }
}

