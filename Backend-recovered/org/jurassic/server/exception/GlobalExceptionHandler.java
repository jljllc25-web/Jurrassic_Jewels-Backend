/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  org.jetbrains.annotations.NotNull
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.http.HttpStatus
 *  org.springframework.http.HttpStatusCode
 *  org.springframework.http.ResponseEntity
 *  org.springframework.security.authentication.BadCredentialsException
 *  org.springframework.validation.FieldError
 *  org.springframework.web.bind.MethodArgumentNotValidException
 *  org.springframework.web.bind.annotation.ExceptionHandler
 *  org.springframework.web.bind.annotation.RestControllerAdvice
 *  org.springframework.web.context.request.WebRequest
 */
package org.jurassic.server.exception;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.exception.BookingCreationException;
import org.jurassic.server.exception.ErrorResponse;
import org.jurassic.server.exception.ExpiredAccessTokenException;
import org.jurassic.server.exception.ExpiredRefreshTokenException;
import org.jurassic.server.exception.InvalidGrantException;
import org.jurassic.server.exception.PaymentFailedException;
import org.jurassic.server.exception.QuickBooksOAuthException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fH\u0017J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\u0010\t\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\"\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\u0010\t\u001a\u00060\u001dj\u0002`\u001e2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\fH\u0017R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lorg/jurassic/server/exception/GlobalExceptionHandler;", "", "()V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "handleBadCredentialsException", "Lorg/springframework/http/ResponseEntity;", "Lorg/jurassic/server/exception/ErrorResponse;", "ex", "Lorg/springframework/security/authentication/BadCredentialsException;", "request", "Lorg/springframework/web/context/request/WebRequest;", "handleBookingCreation", "Lorg/jurassic/server/exception/BookingCreationException;", "handleExpiredAccessTokenException", "Lorg/jurassic/server/exception/ExpiredAccessTokenException;", "handleExpiredRefreshTokenException", "Lorg/jurassic/server/exception/ExpiredRefreshTokenException;", "handleGenericException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "handleInvalidGrantException", "Lorg/jurassic/server/exception/InvalidGrantException;", "handlePaymentFailed", "Lorg/jurassic/server/exception/PaymentFailedException;", "handleQuickBooksOAuthException", "Lorg/jurassic/server/exception/QuickBooksOAuthException;", "handleRuntimeException", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "handleValidationExceptions", "Lorg/springframework/web/bind/MethodArgumentNotValidException;", "server"})
@SourceDebugExtension(value={"SMAP\nGlobalExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlobalExceptionHandler.kt\norg/jurassic/server/exception/GlobalExceptionHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n1179#2,2:179\n1253#2,4:181\n*S KotlinDebug\n*F\n+ 1 GlobalExceptionHandler.kt\norg/jurassic/server/exception/GlobalExceptionHandler\n*L\n74#1:179,2\n74#1:181,4\n*E\n"})
public class GlobalExceptionHandler {
    private final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(value={PaymentFailedException.class})
    @NotNull
    public ResponseEntity<ErrorResponse> handlePaymentFailed(@NotNull PaymentFailedException ex, @NotNull WebRequest request) {
        Intrinsics.checkNotNullParameter((Object)ex, (String)"ex");
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.error("Payment failed on " + request.getDescription(false) + ": " + ex.getMessage(), (Throwable)ex);
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        int n = HttpStatus.BAD_REQUEST.value();
        String string = ex.getMessage();
        if (string == null) {
            string = "Payment processing failed";
        }
        String string2 = request.getDescription(false);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getDescription(...)");
        ErrorResponse errorResponse = new ErrorResponse(localDateTime, n, "Payment Failed", string, string2, null, null, 96, null);
        ResponseEntity responseEntity = ResponseEntity.badRequest().body((Object)errorResponse);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
        return responseEntity;
    }

    @ExceptionHandler(value={BookingCreationException.class})
    @NotNull
    public ResponseEntity<ErrorResponse> handleBookingCreation(@NotNull BookingCreationException ex, @NotNull WebRequest request) {
        Intrinsics.checkNotNullParameter((Object)ex, (String)"ex");
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.error("Booking creation failed on " + request.getDescription(false) + ": " + ex.getMessage(), (Throwable)ex);
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        int n = HttpStatus.BAD_REQUEST.value();
        String string = ex.getMessage();
        if (string == null) {
            string = "Booking creation failed";
        }
        String string2 = request.getDescription(false);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getDescription(...)");
        ErrorResponse errorResponse = new ErrorResponse(localDateTime, n, "Booking Failed", string, string2, null, null, 96, null);
        ResponseEntity responseEntity = ResponseEntity.badRequest().body((Object)errorResponse);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
        return responseEntity;
    }

    @ExceptionHandler(value={RuntimeException.class})
    @NotNull
    public ResponseEntity<ErrorResponse> handleRuntimeException(@NotNull RuntimeException ex, @NotNull WebRequest request) {
        Intrinsics.checkNotNullParameter((Object)ex, (String)"ex");
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.warn("RuntimeException on " + request.getDescription(false) + ": " + ex.getMessage(), (Throwable)ex);
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        int n = HttpStatus.BAD_REQUEST.value();
        String string = ex.getMessage();
        if (string == null) {
            string = "An error occurred";
        }
        String string2 = request.getDescription(false);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getDescription(...)");
        ErrorResponse errorResponse = new ErrorResponse(localDateTime, n, "Bad Request", string, string2, null, null, 96, null);
        ResponseEntity responseEntity = ResponseEntity.badRequest().body((Object)errorResponse);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
        return responseEntity;
    }

    @ExceptionHandler(value={BadCredentialsException.class})
    @NotNull
    public ResponseEntity<ErrorResponse> handleBadCredentialsException(@NotNull BadCredentialsException ex, @NotNull WebRequest request) {
        Intrinsics.checkNotNullParameter((Object)ex, (String)"ex");
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.warn("Bad credentials on " + request.getDescription(false));
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        int n = HttpStatus.UNAUTHORIZED.value();
        String string = request.getDescription(false);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getDescription(...)");
        ErrorResponse errorResponse = new ErrorResponse(localDateTime, n, "Unauthorized", "Invalid username or password", string, null, null, 96, null);
        ResponseEntity responseEntity = ResponseEntity.status((HttpStatusCode)((HttpStatusCode)HttpStatus.UNAUTHORIZED)).body((Object)errorResponse);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
        return responseEntity;
    }

    /*
     * WARNING - void declaration
     */
    @ExceptionHandler(value={MethodArgumentNotValidException.class})
    @NotNull
    public ResponseEntity<ErrorResponse> handleValidationExceptions(@NotNull MethodArgumentNotValidException ex, @NotNull WebRequest request) {
        void $this$associateTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)ex, (String)"ex");
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        List list = ex.getBindingResult().getFieldErrors();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getFieldErrors(...)");
        Iterable $this$associate$iv = list;
        boolean $i$f$associate = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        Iterable iterable = $this$associate$iv;
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateTo = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv) {
            Map map = destination$iv$iv;
            FieldError it = (FieldError)element$iv$iv;
            boolean bl = false;
            String string = it.getField();
            String string2 = it.getDefaultMessage();
            if (string2 == null) {
                string2 = "Invalid value";
            }
            Pair pair = TuplesKt.to((Object)string, (Object)string2);
            map.put(pair.getFirst(), pair.getSecond());
        }
        Map errors = destination$iv$iv;
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        int n = HttpStatus.BAD_REQUEST.value();
        String string = request.getDescription(false);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getDescription(...)");
        ErrorResponse errorResponse = new ErrorResponse(localDateTime, n, "Validation Error", "Validation failed", string, null, errors, 32, null);
        ResponseEntity responseEntity = ResponseEntity.badRequest().body((Object)errorResponse);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
        return responseEntity;
    }

    @ExceptionHandler(value={ExpiredAccessTokenException.class})
    @NotNull
    public ResponseEntity<ErrorResponse> handleExpiredAccessTokenException(@NotNull ExpiredAccessTokenException ex, @NotNull WebRequest request) {
        Intrinsics.checkNotNullParameter((Object)ex, (String)"ex");
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.warn("Expired access token for realm " + ex.getRealmId() + " on " + request.getDescription(false));
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        int n = HttpStatus.UNAUTHORIZED.value();
        String string = request.getDescription(false);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getDescription(...)");
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"realmId", (Object)ex.getRealmId()), TuplesKt.to((Object)"errorCode", (Object)"TOKEN_EXPIRED")};
        ErrorResponse errorResponse = new ErrorResponse(localDateTime, n, "Auth Error Access", "Access token has expired. Please refresh your session.", string, null, MapsKt.mapOf((Pair[])pairArray), 32, null);
        ResponseEntity responseEntity = ResponseEntity.status((HttpStatusCode)((HttpStatusCode)HttpStatus.UNAUTHORIZED)).body((Object)errorResponse);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
        return responseEntity;
    }

    @ExceptionHandler(value={ExpiredRefreshTokenException.class})
    @NotNull
    public ResponseEntity<ErrorResponse> handleExpiredRefreshTokenException(@NotNull ExpiredRefreshTokenException ex, @NotNull WebRequest request) {
        Intrinsics.checkNotNullParameter((Object)ex, (String)"ex");
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.warn("Expired refresh token for realm " + ex.getRealmId() + " on " + request.getDescription(false));
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        int n = HttpStatus.UNAUTHORIZED.value();
        String string = request.getDescription(false);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getDescription(...)");
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"realmId", (Object)ex.getRealmId()), TuplesKt.to((Object)"errorCode", (Object)"REFRESH_TOKEN_EXPIRED")};
        ErrorResponse errorResponse = new ErrorResponse(localDateTime, n, "Auth Error Refresh", "Refresh token has expired. Please re-authenticate with QuickBooks.", string, null, MapsKt.mapOf((Pair[])pairArray), 32, null);
        ResponseEntity responseEntity = ResponseEntity.status((HttpStatusCode)((HttpStatusCode)HttpStatus.UNAUTHORIZED)).body((Object)errorResponse);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
        return responseEntity;
    }

    @ExceptionHandler(value={InvalidGrantException.class})
    @NotNull
    public ResponseEntity<ErrorResponse> handleInvalidGrantException(@NotNull InvalidGrantException ex, @NotNull WebRequest request) {
        Intrinsics.checkNotNullParameter((Object)ex, (String)"ex");
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.warn("Invalid grant for realm " + ex.getRealmId() + " on " + request.getDescription(false));
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        int n = HttpStatus.UNAUTHORIZED.value();
        String string = request.getDescription(false);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getDescription(...)");
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"realmId", (Object)ex.getRealmId()), TuplesKt.to((Object)"errorCode", (Object)"INVALID_GRANT")};
        ErrorResponse errorResponse = new ErrorResponse(localDateTime, n, "Auth Error Grant", "Invalid grant. Please re-authorize your QuickBooks connection.", string, null, MapsKt.mapOf((Pair[])pairArray), 32, null);
        ResponseEntity responseEntity = ResponseEntity.status((HttpStatusCode)((HttpStatusCode)HttpStatus.UNAUTHORIZED)).body((Object)errorResponse);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
        return responseEntity;
    }

    @ExceptionHandler(value={QuickBooksOAuthException.class})
    @NotNull
    public ResponseEntity<ErrorResponse> handleQuickBooksOAuthException(@NotNull QuickBooksOAuthException ex, @NotNull WebRequest request) {
        Intrinsics.checkNotNullParameter((Object)ex, (String)"ex");
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.error("QuickBooks OAuth error for realm " + ex.getRealmId() + " on " + request.getDescription(false) + ": " + ex.getMessage(), (Throwable)ex);
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        int n = HttpStatus.UNAUTHORIZED.value();
        String string = ex.getMessage();
        if (string == null) {
            string = "QuickBooks authentication failed";
        }
        String string2 = request.getDescription(false);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getDescription(...)");
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"realmId", (Object)ex.getRealmId()), TuplesKt.to((Object)"errorCode", (Object)ex.getErrorCode())};
        ErrorResponse errorResponse = new ErrorResponse(localDateTime, n, "QuickBooks OAuth Error", string, string2, null, MapsKt.mapOf((Pair[])pairArray), 32, null);
        ResponseEntity responseEntity = ResponseEntity.status((HttpStatusCode)((HttpStatusCode)HttpStatus.UNAUTHORIZED)).body((Object)errorResponse);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
        return responseEntity;
    }

    @ExceptionHandler(value={Exception.class})
    @NotNull
    public ResponseEntity<ErrorResponse> handleGenericException(@NotNull Exception ex, @NotNull WebRequest request) {
        Intrinsics.checkNotNullParameter((Object)ex, (String)"ex");
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.error("Unhandled exception on " + request.getDescription(false), (Throwable)ex);
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        int n = HttpStatus.INTERNAL_SERVER_ERROR.value();
        String string = request.getDescription(false);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getDescription(...)");
        ErrorResponse errorResponse = new ErrorResponse(localDateTime, n, "Internal Server Error", "An unexpected error occurred", string, null, null, 96, null);
        ResponseEntity responseEntity = ResponseEntity.status((HttpStatusCode)((HttpStatusCode)HttpStatus.INTERNAL_SERVER_ERROR)).body((Object)errorResponse);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
        return responseEntity;
    }
}

