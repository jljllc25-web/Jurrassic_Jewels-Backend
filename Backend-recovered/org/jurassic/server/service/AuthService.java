/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  kotlin.Metadata
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.security.authentication.AuthenticationManager
 *  org.springframework.security.authentication.UsernamePasswordAuthenticationToken
 *  org.springframework.security.core.Authentication
 *  org.springframework.security.crypto.password.PasswordEncoder
 *  org.springframework.stereotype.Service
 */
package org.jurassic.server.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.time.LocalDateTime;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.AuthResponse;
import org.jurassic.server.dto.LoginRequest;
import org.jurassic.server.dto.RegisterRequest;
import org.jurassic.server.dto.UserDto;
import org.jurassic.server.entity.PasswordResetToken;
import org.jurassic.server.entity.User;
import org.jurassic.server.entity.UserRole;
import org.jurassic.server.repository.PasswordResetTokenRepository;
import org.jurassic.server.repository.UserRepository;
import org.jurassic.server.security.JwtTokenProvider;
import org.jurassic.server.service.EmailService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0012J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J.\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0010H\u0016J\u0010\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020$H\u0016J\u0018\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0010H\u0016J\f\u0010(\u001a\u00020)*\u00020\u0016H\u0012R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00108\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2={"Lorg/jurassic/server/service/AuthService;", "", "userRepository", "Lorg/jurassic/server/repository/UserRepository;", "passwordEncoder", "Lorg/springframework/security/crypto/password/PasswordEncoder;", "jwtTokenProvider", "Lorg/jurassic/server/security/JwtTokenProvider;", "authenticationManager", "Lorg/springframework/security/authentication/AuthenticationManager;", "passwordResetTokenRepository", "Lorg/jurassic/server/repository/PasswordResetTokenRepository;", "emailService", "Lorg/jurassic/server/service/EmailService;", "(Lorg/jurassic/server/repository/UserRepository;Lorg/springframework/security/crypto/password/PasswordEncoder;Lorg/jurassic/server/security/JwtTokenProvider;Lorg/springframework/security/authentication/AuthenticationManager;Lorg/jurassic/server/repository/PasswordResetTokenRepository;Lorg/jurassic/server/service/EmailService;)V", "frontendBaseUrl", "", "forgotPassword", "", "email", "generateAndStoreRefreshToken", "user", "Lorg/jurassic/server/entity/User;", "googleSignIn", "Lorg/jurassic/server/dto/AuthResponse;", "idToken", "guestRegister", "firstName", "lastName", "phone", "login", "loginRequest", "Lorg/jurassic/server/dto/LoginRequest;", "refreshToken", "register", "registerRequest", "Lorg/jurassic/server/dto/RegisterRequest;", "resetPassword", "token", "newPassword", "toUserDto", "Lorg/jurassic/server/dto/UserDto;", "server"})
public class AuthService {
    @NotNull
    private final UserRepository userRepository;
    @NotNull
    private final PasswordEncoder passwordEncoder;
    @NotNull
    private final JwtTokenProvider jwtTokenProvider;
    @NotNull
    private final AuthenticationManager authenticationManager;
    @NotNull
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    @NotNull
    private final EmailService emailService;
    @Value(value="${frontend.base-url}")
    private String frontendBaseUrl;

    public AuthService(@NotNull UserRepository userRepository, @NotNull PasswordEncoder passwordEncoder, @NotNull JwtTokenProvider jwtTokenProvider, @NotNull AuthenticationManager authenticationManager, @NotNull PasswordResetTokenRepository passwordResetTokenRepository, @NotNull EmailService emailService) {
        Intrinsics.checkNotNullParameter((Object)userRepository, (String)"userRepository");
        Intrinsics.checkNotNullParameter((Object)passwordEncoder, (String)"passwordEncoder");
        Intrinsics.checkNotNullParameter((Object)jwtTokenProvider, (String)"jwtTokenProvider");
        Intrinsics.checkNotNullParameter((Object)authenticationManager, (String)"authenticationManager");
        Intrinsics.checkNotNullParameter((Object)passwordResetTokenRepository, (String)"passwordResetTokenRepository");
        Intrinsics.checkNotNullParameter((Object)emailService, (String)"emailService");
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
        this.authenticationManager = authenticationManager;
        this.passwordResetTokenRepository = passwordResetTokenRepository;
        this.emailService = emailService;
    }

    @NotNull
    public AuthResponse register(@NotNull RegisterRequest registerRequest) {
        Intrinsics.checkNotNullParameter((Object)registerRequest, (String)"registerRequest");
        if (this.userRepository.existsByUsername(registerRequest.getUsername())) {
            throw new RuntimeException("Username is already taken!");
        }
        if (this.userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new RuntimeException("Email is already in use!");
        }
        String string = registerRequest.getUsername();
        String string2 = registerRequest.getEmail();
        String string3 = this.passwordEncoder.encode((CharSequence)registerRequest.getPassword());
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"encode(...)");
        User user = new User(null, string, string2, string3, registerRequest.getFirstName(), registerRequest.getLastName(), registerRequest.getPhoneNumber(), UserRole.USER, false, null, null, null, null, 7937, null);
        Object object = this.userRepository.save(user);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        User savedUser = (User)object;
        String token = this.jwtTokenProvider.generateTokenFromUsername(savedUser.getUsername());
        String refreshToken = this.generateAndStoreRefreshToken(savedUser);
        return new AuthResponse(token, null, this.toUserDto(savedUser), refreshToken, 2, null);
    }

    @NotNull
    public AuthResponse login(@NotNull LoginRequest loginRequest) {
        Intrinsics.checkNotNullParameter((Object)loginRequest, (String)"loginRequest");
        Authentication authentication = this.authenticationManager.authenticate((Authentication)new UsernamePasswordAuthenticationToken((Object)loginRequest.getUsernameOrEmail(), (Object)loginRequest.getPassword()));
        Intrinsics.checkNotNullExpressionValue((Object)authentication, (String)"authenticate(...)");
        Authentication authentication2 = authentication;
        String token = this.jwtTokenProvider.generateToken(authentication2);
        String string = authentication2.getName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getName(...)");
        User user = this.userRepository.findByUsername(string).orElseGet(() -> AuthService.login$lambda$0(this, authentication2));
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        User user2 = user;
        String refreshToken = this.generateAndStoreRefreshToken(user2);
        return new AuthResponse(token, null, this.toUserDto(user2), refreshToken, 2, null);
    }

    @NotNull
    public AuthResponse refreshToken(@NotNull String refreshToken) {
        Intrinsics.checkNotNullParameter((Object)refreshToken, (String)"refreshToken");
        User user = this.userRepository.findByRefreshToken(refreshToken);
        if (user == null) {
            throw new RuntimeException("Invalid refresh token");
        }
        User user2 = user;
        LocalDateTime localDateTime = user2.getRefreshTokenExpiry();
        if (!(localDateTime != null ? !localDateTime.isBefore(LocalDateTime.now()) : false)) {
            throw new RuntimeException("Refresh token has expired. Please log in again.");
        }
        String newJwt = this.jwtTokenProvider.generateTokenFromUsername(user2.getUsername());
        String newRefreshToken = this.generateAndStoreRefreshToken(user2);
        return new AuthResponse(newJwt, null, this.toUserDto(user2), newRefreshToken, 2, null);
    }

    private String generateAndStoreRefreshToken(User user) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        String token = string;
        user.setRefreshToken(token);
        user.setRefreshTokenExpiry(LocalDateTime.now().plusDays(30L));
        this.userRepository.save(user);
        return token;
    }

    public void forgotPassword(@NotNull String email) {
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        User user = this.userRepository.findByEmail(email).orElseThrow(() -> AuthService.forgotPassword$lambda$1(email));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        String token = string;
        LocalDateTime expiryDate = LocalDateTime.now().plusHours(1L);
        Intrinsics.checkNotNull((Object)user);
        Intrinsics.checkNotNull((Object)expiryDate);
        PasswordResetToken passwordResetToken = new PasswordResetToken(null, token, user, expiryDate, 1, null);
        this.passwordResetTokenRepository.save(passwordResetToken);
        String string2 = this.frontendBaseUrl;
        if (string2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"frontendBaseUrl");
            string2 = null;
        }
        String resetUrl = string2 + "/reset-password?token=" + token;
        String message = "To reset your password, click the link below:\n" + resetUrl;
        this.emailService.sendSimpleMessage(user.getEmail(), "Password Reset Request", message);
    }

    public void resetPassword(@NotNull String token, @NotNull String newPassword) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)newPassword, (String)"newPassword");
        PasswordResetToken passwordResetToken = this.passwordResetTokenRepository.findByToken(token).orElseThrow(AuthService::resetPassword$lambda$2);
        if (passwordResetToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Password reset token has expired");
        }
        User user = passwordResetToken.getUser();
        String string = this.passwordEncoder.encode((CharSequence)newPassword);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encode(...)");
        user.setPassword(string);
        this.userRepository.save(user);
        this.passwordResetTokenRepository.delete(passwordResetToken);
    }

    @NotNull
    public AuthResponse guestRegister(@NotNull String email, @Nullable String firstName, @Nullable String lastName, @Nullable String phone) {
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        User existing = this.userRepository.findByEmail(email).orElse(null);
        if (existing != null) {
            String token = this.jwtTokenProvider.generateTokenFromUsername(existing.getUsername());
            String refreshToken = this.generateAndStoreRefreshToken(existing);
            return new AuthResponse(token, null, this.toUserDto(existing), refreshToken, 2, null);
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        String uuid = StringsKt.take((String)string, (int)8);
        String username = "guest_" + uuid;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
        String randomPassword = string2;
        String string3 = this.passwordEncoder.encode((CharSequence)randomPassword);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"encode(...)");
        String string4 = phone;
        if (string4 == null) {
            string4 = "";
        }
        User user = new User(null, username, email, string3, firstName, lastName, string4, UserRole.USER, false, null, null, null, null, 7937, null);
        Object object = this.userRepository.save(user);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        User savedUser = (User)object;
        String token = this.jwtTokenProvider.generateTokenFromUsername(savedUser.getUsername());
        String refreshToken = this.generateAndStoreRefreshToken(savedUser);
        return new AuthResponse(token, null, this.toUserDto(savedUser), refreshToken, 2, null);
    }

    @NotNull
    public AuthResponse googleSignIn(@NotNull String idToken) {
        Intrinsics.checkNotNullParameter((Object)idToken, (String)"idToken");
        String url = "https://oauth2.googleapis.com/tokeninfo?id_token=" + URLEncoder.encode(idToken, "UTF-8");
        URLConnection uRLConnection = new URI(url).toURL().openConnection();
        Intrinsics.checkNotNull((Object)uRLConnection, (String)"null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection connection = (HttpURLConnection)uRLConnection;
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);
        if (connection.getResponseCode() != 200) {
            throw new RuntimeException("Invalid Google ID token");
        }
        InputStream inputStream = connection.getInputStream();
        Intrinsics.checkNotNullExpressionValue((Object)inputStream, (String)"getInputStream(...)");
        InputStream inputStream2 = inputStream;
        Charset charset = Charsets.UTF_8;
        Reader reader = new InputStreamReader(inputStream2, charset);
        int n = 8192;
        String responseBody = TextStreamsKt.readText((Reader)(reader instanceof BufferedReader ? (BufferedReader)reader : new BufferedReader(reader, n)));
        ObjectMapper mapper = new ObjectMapper();
        JsonNode tokenInfo = mapper.readTree(responseBody);
        JsonNode jsonNode = tokenInfo.get("email");
        String string = jsonNode != null ? jsonNode.asText() : null;
        if (string == null) {
            throw new RuntimeException("Email not found in Google token");
        }
        String email = string;
        JsonNode jsonNode2 = tokenInfo.get("given_name");
        String givenName = jsonNode2 != null ? jsonNode2.asText() : null;
        JsonNode jsonNode3 = tokenInfo.get("family_name");
        String familyName = jsonNode3 != null ? jsonNode3.asText() : null;
        User existing = this.userRepository.findByEmail(email).orElse(null);
        if (existing != null) {
            String token = this.jwtTokenProvider.generateTokenFromUsername(existing.getUsername());
            String refreshToken = this.generateAndStoreRefreshToken(existing);
            return new AuthResponse(token, null, this.toUserDto(existing), refreshToken, 2, null);
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
        String uuid = StringsKt.take((String)string2, (int)8);
        String username = "google_" + uuid;
        String string3 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toString(...)");
        String randomPassword = string3;
        String string4 = this.passwordEncoder.encode((CharSequence)randomPassword);
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"encode(...)");
        User user = new User(null, username, email, string4, givenName, familyName, null, UserRole.USER, false, null, null, null, null, 7937, null);
        Object object = this.userRepository.save(user);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        User savedUser = (User)object;
        String token = this.jwtTokenProvider.generateTokenFromUsername(savedUser.getUsername());
        String refreshToken = this.generateAndStoreRefreshToken(savedUser);
        return new AuthResponse(token, null, this.toUserDto(savedUser), refreshToken, 2, null);
    }

    private UserDto toUserDto(User $this$toUserDto) {
        Long l = $this$toUserDto.getId();
        Intrinsics.checkNotNull((Object)l);
        return new UserDto(l, $this$toUserDto.getUsername(), $this$toUserDto.getEmail(), $this$toUserDto.getFirstName(), $this$toUserDto.getLastName(), $this$toUserDto.getPhoneNumber(), $this$toUserDto.getRole().name());
    }

    private static final User login$lambda$0(AuthService this$0, Authentication $authentication) {
        Intrinsics.checkNotNullParameter((Object)this$0, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)$authentication, (String)"$authentication");
        UserRepository userRepository = this$0.userRepository;
        String string = $authentication.getName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getName(...)");
        return userRepository.findByEmail(string).orElse(null);
    }

    private static final RuntimeException forgotPassword$lambda$1(String $email) {
        Intrinsics.checkNotNullParameter((Object)$email, (String)"$email");
        return new RuntimeException("User with email " + $email + " not found");
    }

    private static final RuntimeException resetPassword$lambda$2() {
        return new RuntimeException("Invalid password reset token");
    }
}

