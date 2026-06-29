/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package org.jurassic.server.controller;

import jakarta.validation.Valid;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.dto.AuthResponse;
import org.jurassic.server.dto.ForgotPasswordRequest;
import org.jurassic.server.dto.GoogleSignInRequest;
import org.jurassic.server.dto.GuestRegisterRequest;
import org.jurassic.server.dto.LoginRequest;
import org.jurassic.server.dto.RefreshTokenRequest;
import org.jurassic.server.dto.RegisterRequest;
import org.jurassic.server.dto.ResetPasswordRequest;
import org.jurassic.server.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/auth"})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\b\u001a\u00020\tH\u0017J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\f\u001a\u00020\rH\u0017J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\f\u001a\u00020\u000fH\u0017J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0017J\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\f\u001a\u00020\u0014H\u0017J\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\u0016\u001a\u00020\u0017H\u0017J\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u0017J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lorg/jurassic/server/controller/AuthController;", "", "authService", "Lorg/jurassic/server/service/AuthService;", "(Lorg/jurassic/server/service/AuthService;)V", "forgotPassword", "Lorg/springframework/http/ResponseEntity;", "", "forgotPasswordRequest", "Lorg/jurassic/server/dto/ForgotPasswordRequest;", "googleSignIn", "Lorg/jurassic/server/dto/AuthResponse;", "request", "Lorg/jurassic/server/dto/GoogleSignInRequest;", "guestRegister", "Lorg/jurassic/server/dto/GuestRegisterRequest;", "login", "loginRequest", "Lorg/jurassic/server/dto/LoginRequest;", "refreshToken", "Lorg/jurassic/server/dto/RefreshTokenRequest;", "register", "registerRequest", "Lorg/jurassic/server/dto/RegisterRequest;", "resetPassword", "resetPasswordRequest", "Lorg/jurassic/server/dto/ResetPasswordRequest;", "test", "server"})
public class AuthController {
    @NotNull
    private final AuthService authService;

    public AuthController(@NotNull AuthService authService) {
        Intrinsics.checkNotNullParameter((Object)authService, (String)"authService");
        this.authService = authService;
    }

    @PostMapping(value={"/register"})
    @NotNull
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody @NotNull RegisterRequest registerRequest) {
        Intrinsics.checkNotNullParameter((Object)registerRequest, (String)"registerRequest");
        AuthResponse response2 = this.authService.register(registerRequest);
        ResponseEntity responseEntity = ResponseEntity.ok((Object)response2);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/login"})
    @NotNull
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody @NotNull LoginRequest loginRequest) {
        Intrinsics.checkNotNullParameter((Object)loginRequest, (String)"loginRequest");
        AuthResponse response2 = this.authService.login(loginRequest);
        ResponseEntity responseEntity = ResponseEntity.ok((Object)response2);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/guest-register"})
    @NotNull
    public ResponseEntity<AuthResponse> guestRegister(@Valid @RequestBody @NotNull GuestRegisterRequest request) {
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        AuthResponse response2 = this.authService.guestRegister(request.getEmail(), request.getFirstName(), request.getLastName(), request.getPhone());
        ResponseEntity responseEntity = ResponseEntity.ok((Object)response2);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/google-signin"})
    @NotNull
    public ResponseEntity<AuthResponse> googleSignIn(@Valid @RequestBody @NotNull GoogleSignInRequest request) {
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        AuthResponse response2 = this.authService.googleSignIn(request.getIdToken());
        ResponseEntity responseEntity = ResponseEntity.ok((Object)response2);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/forgot-password"})
    @NotNull
    public ResponseEntity<String> forgotPassword(@Valid @RequestBody @NotNull ForgotPasswordRequest forgotPasswordRequest) {
        Intrinsics.checkNotNullParameter((Object)forgotPasswordRequest, (String)"forgotPasswordRequest");
        this.authService.forgotPassword(forgotPasswordRequest.getEmail());
        ResponseEntity responseEntity = ResponseEntity.ok((Object)"Password reset link sent to your email");
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/reset-password"})
    @NotNull
    public ResponseEntity<String> resetPassword(@Valid @RequestBody @NotNull ResetPasswordRequest resetPasswordRequest) {
        Intrinsics.checkNotNullParameter((Object)resetPasswordRequest, (String)"resetPasswordRequest");
        this.authService.resetPassword(resetPasswordRequest.getToken(), resetPasswordRequest.getNewPassword());
        ResponseEntity responseEntity = ResponseEntity.ok((Object)"Password has been reset successfully");
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/refresh"})
    @NotNull
    public ResponseEntity<AuthResponse> refreshToken(@Valid @RequestBody @NotNull RefreshTokenRequest request) {
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        AuthResponse response2 = this.authService.refreshToken(request.getRefreshToken());
        ResponseEntity responseEntity = ResponseEntity.ok((Object)response2);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @GetMapping(value={"/test"})
    @NotNull
    public ResponseEntity<String> test() {
        ResponseEntity responseEntity = ResponseEntity.ok((Object)"Authentication API is working!");
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }
}

