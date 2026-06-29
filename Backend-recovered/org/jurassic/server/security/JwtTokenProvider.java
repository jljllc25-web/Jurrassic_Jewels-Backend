/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.jsonwebtoken.Claims
 *  io.jsonwebtoken.ExpiredJwtException
 *  io.jsonwebtoken.Jwts
 *  io.jsonwebtoken.MalformedJwtException
 *  io.jsonwebtoken.SignatureAlgorithm
 *  io.jsonwebtoken.SignatureException
 *  io.jsonwebtoken.UnsupportedJwtException
 *  io.jsonwebtoken.security.Keys
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.security.core.Authentication
 *  org.springframework.security.core.userdetails.UserDetails
 *  org.springframework.stereotype.Component
 */
package org.jurassic.server.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import javax.crypto.SecretKey;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006H\u0016R\u0012\u0010\u0003\u001a\u00020\u00048\u0012@\u0012X\u0093\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000R#\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b8RX\u0092\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0018"}, d2={"Lorg/jurassic/server/security/JwtTokenProvider;", "", "()V", "jwtExpirationMs", "", "jwtSecret", "", "signingKey", "Ljavax/crypto/SecretKey;", "kotlin.jvm.PlatformType", "getSigningKey", "()Ljavax/crypto/SecretKey;", "signingKey$delegate", "Lkotlin/Lazy;", "generateToken", "authentication", "Lorg/springframework/security/core/Authentication;", "generateTokenFromUsername", "username", "getUsernameFromJWT", "token", "validateToken", "", "authToken", "server"})
public class JwtTokenProvider {
    @Value(value="${jwt.secret}")
    private String jwtSecret;
    @Value(value="${jwt.expiration}")
    private long jwtExpirationMs;
    @NotNull
    private final Lazy signingKey$delegate = LazyKt.lazy((Function0)((Function0)new Function0<SecretKey>(this){
        final /* synthetic */ JwtTokenProvider this$0;
        {
            this.this$0 = $receiver;
            super(0);
        }

        public final SecretKey invoke() {
            SecretKey secretKey;
            try {
                Base64.Decoder decoder = Base64.getDecoder();
                String string = JwtTokenProvider.access$getJwtSecret$p(this.this$0);
                if (string == null) {
                    Intrinsics.throwUninitializedPropertyAccessException((String)"jwtSecret");
                    string = null;
                }
                byte[] decodedBytes = decoder.decode(string);
                secretKey = Keys.hmacShaKeyFor((byte[])decodedBytes);
            }
            catch (IllegalArgumentException e) {
                String string = JwtTokenProvider.access$getJwtSecret$p(this.this$0);
                if (string == null) {
                    Intrinsics.throwUninitializedPropertyAccessException((String)"jwtSecret");
                    string = null;
                }
                String string2 = string;
                byte[] byArray = string2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
                byte[] keyBytes = byArray;
                if (keyBytes.length < 64) {
                    throw new IllegalStateException("JWT secret is too short (" + keyBytes.length + " bytes). HS512 requires at least 64 bytes. Please set a proper jwt.secret in your configuration.");
                }
                secretKey = Keys.hmacShaKeyFor((byte[])keyBytes);
            }
            return secretKey;
        }
    }));

    private SecretKey getSigningKey() {
        Lazy lazy = this.signingKey$delegate;
        return (SecretKey)lazy.getValue();
    }

    @NotNull
    public String generateToken(@NotNull Authentication authentication) {
        Intrinsics.checkNotNullParameter((Object)authentication, (String)"authentication");
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.springframework.security.core.userdetails.UserDetails");
        UserDetails userPrincipal = (UserDetails)object;
        String string = userPrincipal.getUsername();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getUsername(...)");
        return this.generateTokenFromUsername(string);
    }

    @NotNull
    public String generateTokenFromUsername(@NotNull String username) {
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + this.jwtExpirationMs);
        String string = Jwts.builder().setSubject(username).setIssuedAt(now).setExpiration(expiryDate).signWith((Key)this.getSigningKey(), SignatureAlgorithm.HS512).compact();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"compact(...)");
        return string;
    }

    @NotNull
    public String getUsernameFromJWT(@NotNull String token) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Claims claims = (Claims)Jwts.parserBuilder().setSigningKey((Key)this.getSigningKey()).build().parseClaimsJws(token).getBody();
        String string = claims.getSubject();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSubject(...)");
        return string;
    }

    public boolean validateToken(@NotNull String authToken) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)authToken, (String)"authToken");
        try {
            Jwts.parserBuilder().setSigningKey((Key)this.getSigningKey()).build().parseClaimsJws(authToken);
            bl = true;
        }
        catch (SignatureException ex) {
            bl = false;
        }
        catch (MalformedJwtException ex) {
            bl = false;
        }
        catch (ExpiredJwtException ex) {
            bl = false;
        }
        catch (UnsupportedJwtException ex) {
            bl = false;
        }
        catch (IllegalArgumentException ex) {
            bl = false;
        }
        return bl;
    }

    public static final /* synthetic */ String access$getJwtSecret$p(JwtTokenProvider $this) {
        return $this.jwtSecret;
    }
}

