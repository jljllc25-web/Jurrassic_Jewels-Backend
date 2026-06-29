/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  jakarta.validation.Valid
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.http.HttpHeaders
 *  org.springframework.http.MediaType
 *  org.springframework.http.ResponseEntity
 *  org.springframework.http.ResponseEntity$BodyBuilder
 *  org.springframework.security.core.Authentication
 *  org.springframework.security.core.GrantedAuthority
 *  org.springframework.security.core.context.SecurityContextHolder
 *  org.springframework.validation.annotation.Validated
 *  org.springframework.web.bind.annotation.DeleteMapping
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PatchMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.PutMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestHeader
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 */
package org.jurassic.server.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.BookingPaymentRequest;
import org.jurassic.server.dto.BookingPaymentResponse;
import org.jurassic.server.dto.BookingResponse;
import org.jurassic.server.dto.CheckAvailabilityRequest;
import org.jurassic.server.dto.CheckAvailabilityResponse;
import org.jurassic.server.dto.CreateHoldRequest;
import org.jurassic.server.dto.CreateHoldResponse;
import org.jurassic.server.dto.QuickBooksOperationResult;
import org.jurassic.server.dto.RecaptchaPayload;
import org.jurassic.server.dto.RescheduleEligibilityResponse;
import org.jurassic.server.dto.RescheduleRequest;
import org.jurassic.server.dto.RescheduleResponse;
import org.jurassic.server.entity.Booking;
import org.jurassic.server.entity.IdempotencyKey;
import org.jurassic.server.entity.User;
import org.jurassic.server.entity.UserRole;
import org.jurassic.server.repository.BookingRepository;
import org.jurassic.server.repository.IdempotencyKeyRepository;
import org.jurassic.server.repository.UserRepository;
import org.jurassic.server.security.CustomUserDetails;
import org.jurassic.server.service.AnalyticsService;
import org.jurassic.server.service.BookingService;
import org.jurassic.server.service.QuickBooksAccountingService;
import org.jurassic.server.service.RecaptchaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/bookings"})
@Validated
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u0019H\u0017J\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010\u001b\u001a\u00020\u001cH\u0017J\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010\u001d\u001a\u00020\u001eH\u0017J\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010 \u001a\u00020\u0019H\u0017J$\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010\"\u001a\u00020#2\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\u001cH\u0017J\u0018\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010\u001d\u001a\u00020&H\u0017J\u0018\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010 \u001a\u00020\u0019H\u0017J\u0018\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010 \u001a\u00020\u0019H\u0017J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0017J\"\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010+\u001a\u00020\u001c2\b\b\u0001\u0010,\u001a\u00020\u001cH\u0017J\u0018\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010 \u001a\u00020\u0019H\u0017J\u0018\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010/\u001a\u00020\u001cH\u0017J\u000e\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0017J\u0018\u00101\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010\u001b\u001a\u00020\u001cH\u0017J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0017J\u0018\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u00104\u001a\u00020\u0019H\u0017J\u001a\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c060\u0017H\u0017J0\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010 \u001a\u00020\u00192\u0016\b\u0001\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0018\u000106H\u0017J\"\u00109\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010 \u001a\u00020\u00192\b\b\u0001\u0010:\u001a\u00020;H\u0017J\u000e\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0017J.\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0001\u0010 \u001a\u00020\u00192\u0014\b\u0001\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c06H\u0017J$\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0014\b\u0001\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020@06H\u0017J$\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0014\b\u0001\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020@06H\u0017J$\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0014\b\u0001\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020@06H\u0017J$\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0014\b\u0001\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020D06H\u0017J$\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0014\b\u0001\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020D06H\u0017R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006F"}, d2={"Lorg/jurassic/server/controller/BookingController;", "", "bookingService", "Lorg/jurassic/server/service/BookingService;", "userRepository", "Lorg/jurassic/server/repository/UserRepository;", "bookingRepository", "Lorg/jurassic/server/repository/BookingRepository;", "idempotencyKeyRepository", "Lorg/jurassic/server/repository/IdempotencyKeyRepository;", "recaptchaService", "Lorg/jurassic/server/service/RecaptchaService;", "analyticsService", "Lorg/jurassic/server/service/AnalyticsService;", "quickBooksAccountingService", "Lorg/jurassic/server/service/QuickBooksAccountingService;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "(Lorg/jurassic/server/service/BookingService;Lorg/jurassic/server/repository/UserRepository;Lorg/jurassic/server/repository/BookingRepository;Lorg/jurassic/server/repository/IdempotencyKeyRepository;Lorg/jurassic/server/service/RecaptchaService;Lorg/jurassic/server/service/AnalyticsService;Lorg/jurassic/server/service/QuickBooksAccountingService;Lcom/fasterxml/jackson/databind/ObjectMapper;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "cancelHold", "Lorg/springframework/http/ResponseEntity;", "holdId", "", "checkAvailability", "date", "", "request", "Lorg/jurassic/server/dto/CheckAvailabilityRequest;", "checkRescheduleEligibility", "bookingId", "createBookingWithPayment", "bookingPaymentRequest", "Lorg/jurassic/server/dto/BookingPaymentRequest;", "idempotencyKey", "createHold", "Lorg/jurassic/server/dto/CreateHoldRequest;", "deleteBooking", "downloadInvoice", "getAllBookedDates", "getAvailabilityForDateRange", "startDate", "endDate", "getBooking", "getBookingByConfirmationNumber", "confirmationNumber", "getBookingConfig", "getBookingsByDate", "getCurrentUserBookings", "getUserBookings", "userId", "healthCheck", "", "refundBooking", "body", "rescheduleBooking", "rescheduleRequest", "Lorg/jurassic/server/dto/RescheduleRequest;", "testAuthentication", "updateBookingStatus", "statusUpdate", "updateDepositPerGuest", "", "updateHoldDuration", "updateMaxCapacity", "updateStandardPackagePrice", "", "updateTrophyPackagePrice", "server"})
@SourceDebugExtension(value={"SMAP\nBookingController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingController.kt\norg/jurassic/server/controller/BookingController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,977:1\n1549#2:978\n1620#2,3:979\n*S KotlinDebug\n*F\n+ 1 BookingController.kt\norg/jurassic/server/controller/BookingController\n*L\n744#1:978\n744#1:979,3\n*E\n"})
public class BookingController {
    @NotNull
    private final BookingService bookingService;
    @NotNull
    private final UserRepository userRepository;
    @NotNull
    private final BookingRepository bookingRepository;
    @NotNull
    private final IdempotencyKeyRepository idempotencyKeyRepository;
    @NotNull
    private final RecaptchaService recaptchaService;
    @NotNull
    private final AnalyticsService analyticsService;
    @NotNull
    private final QuickBooksAccountingService quickBooksAccountingService;
    @NotNull
    private final ObjectMapper objectMapper;
    private final Logger logger;

    public BookingController(@NotNull BookingService bookingService, @NotNull UserRepository userRepository, @NotNull BookingRepository bookingRepository, @NotNull IdempotencyKeyRepository idempotencyKeyRepository, @NotNull RecaptchaService recaptchaService, @NotNull AnalyticsService analyticsService, @NotNull QuickBooksAccountingService quickBooksAccountingService, @NotNull ObjectMapper objectMapper) {
        Intrinsics.checkNotNullParameter((Object)bookingService, (String)"bookingService");
        Intrinsics.checkNotNullParameter((Object)userRepository, (String)"userRepository");
        Intrinsics.checkNotNullParameter((Object)bookingRepository, (String)"bookingRepository");
        Intrinsics.checkNotNullParameter((Object)idempotencyKeyRepository, (String)"idempotencyKeyRepository");
        Intrinsics.checkNotNullParameter((Object)recaptchaService, (String)"recaptchaService");
        Intrinsics.checkNotNullParameter((Object)analyticsService, (String)"analyticsService");
        Intrinsics.checkNotNullParameter((Object)quickBooksAccountingService, (String)"quickBooksAccountingService");
        Intrinsics.checkNotNullParameter((Object)objectMapper, (String)"objectMapper");
        this.bookingService = bookingService;
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
        this.idempotencyKeyRepository = idempotencyKeyRepository;
        this.recaptchaService = recaptchaService;
        this.analyticsService = analyticsService;
        this.quickBooksAccountingService = quickBooksAccountingService;
        this.objectMapper = objectMapper;
        this.logger = LoggerFactory.getLogger(BookingController.class);
    }

    @PostMapping(value={"/payment"})
    @NotNull
    public ResponseEntity<Object> createBookingWithPayment(@Valid @RequestBody @NotNull BookingPaymentRequest bookingPaymentRequest, @RequestHeader(value="Idempotency-Key", required=false) @Nullable String idempotencyKey) {
        Long l;
        Authentication authentication;
        Object recaptchaAction;
        IdempotencyKey existing;
        Intrinsics.checkNotNullParameter((Object)bookingPaymentRequest, (String)"bookingPaymentRequest");
        this.logger.info("Received booking payment request for " + bookingPaymentRequest.getBookingData().getNumberOfGuests() + " guests");
        if (idempotencyKey != null && (existing = (IdempotencyKey)this.idempotencyKeyRepository.findById(idempotencyKey).orElse(null)) != null && existing.getExpiresAt().isAfter(LocalDateTime.now())) {
            this.logger.info("Returning cached response for idempotency key: " + idempotencyKey);
            String[] stringArray = new String[]{"application/json"};
            ResponseEntity responseEntity = ((ResponseEntity.BodyBuilder)ResponseEntity.status((int)existing.getStatusCode()).header("Content-Type", stringArray)).body((Object)existing.getResponseBody());
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
            return responseEntity;
        }
        RecaptchaPayload recaptchaPayload = bookingPaymentRequest.getRecaptcha();
        String recaptchaToken = recaptchaPayload != null ? recaptchaPayload.getRecaptchaToken() : null;
        Object object = bookingPaymentRequest.getRecaptcha();
        if (object == null || (object = ((RecaptchaPayload)object).getRecaptchaAction()) == null) {
            object = "booking_payment";
        }
        if (!((Boolean)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, recaptchaToken, (String)(recaptchaAction = object), null){
            int label;
            final /* synthetic */ BookingController this$0;
            final /* synthetic */ String $recaptchaToken;
            final /* synthetic */ String $recaptchaAction;
            {
                this.this$0 = $receiver;
                this.$recaptchaToken = $recaptchaToken;
                this.$recaptchaAction = $recaptchaAction;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = BookingController.access$getRecaptchaService$p(this.this$0).verify(this.$recaptchaToken, this.$recaptchaAction, (Continuation<? super Boolean>)((Continuation)this));
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null)).booleanValue()) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"reCAPTCHA verification failed"), TuplesKt.to((Object)"message", (Object)"Unable to verify you are human. Please try again."), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity = ResponseEntity.status((int)400).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"body(...)");
            return responseEntity;
        }
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if ((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails) {
            Object object2 = authentication.getPrincipal();
            Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
            l = ((CustomUserDetails)object2).getUserId();
        } else {
            this.logger.warn("No authenticated user found, creating booking without user association");
            l = null;
        }
        Long userId = l;
        this.logger.info("Creating booking for user ID: " + userId);
        BookingPaymentResponse response2 = this.bookingService.createBookingWithPayment(bookingPaymentRequest, userId);
        try {
            Object object3 = bookingPaymentRequest.getPaymentData().getMetadata();
            if (object3 == null || (object3 = object3.get("ga_client_id")) == null) {
                Map<String, String> map = bookingPaymentRequest.getPaymentData().getMetadata();
                object3 = map != null ? map.get("client_id") : null;
                if (object3 == null) {
                    object3 = "server-" + response2.getConfirmationNumber();
                }
            }
            Map<String, String> clientId = object3;
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"item_id", (Object)"fishing_trip"), TuplesKt.to((Object)"item_name", (Object)"Guided Fishing Trip"), TuplesKt.to((Object)"quantity", (Object)bookingPaymentRequest.getBookingData().getNumberOfGuests()), TuplesKt.to((Object)"price", (Object)bookingPaymentRequest.getPaymentData().getAmount())};
            List items = CollectionsKt.listOf((Object)MapsKt.mapOf((Pair[])pairArray));
            Long l2 = userId;
            String string = l2 != null ? l2.toString() : null;
            String string2 = response2.getPayment().getId();
            double d = response2.getPayment().getAmount();
            String string3 = response2.getPayment().getCurrency();
            pairArray = new Pair[3];
            Map<String, String> map = bookingPaymentRequest.getPaymentData().getMetadata();
            pairArray[0] = TuplesKt.to((Object)"coupon", (Object)(map != null ? map.get("coupon") : null));
            pairArray[1] = TuplesKt.to((Object)"affiliation", (Object)"Jurassic Jewels");
            String string4 = bookingPaymentRequest.getPaymentData().getPaymentMethod();
            if (string4 == null) {
                string4 = "card";
            }
            pairArray[2] = TuplesKt.to((Object)"payment_type", (Object)string4);
            this.analyticsService.sendPurchase((String)((Object)clientId), string, string2, d, string3, items, MapsKt.mapOf((Pair[])pairArray));
        }
        catch (Exception e) {
            this.logger.warn("Failed to send analytics for booking: " + e.getMessage());
        }
        if (idempotencyKey != null) {
            try {
                String responseJson = this.objectMapper.writeValueAsString((Object)response2);
                LocalDateTime localDateTime = LocalDateTime.now().plusHours(24L);
                Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"plusHours(...)");
                this.idempotencyKeyRepository.save(new IdempotencyKey(idempotencyKey, responseJson, 200, null, localDateTime, 8, null));
            }
            catch (Exception e) {
                this.logger.warn("Failed to store idempotency key: " + e.getMessage());
            }
        }
        ResponseEntity responseEntity = ResponseEntity.ok((Object)response2);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/{bookingId}/refund"})
    @NotNull
    public ResponseEntity<Object> refundBooking(@PathVariable long bookingId, @RequestBody(required=false) @Nullable Map<String, String> body) {
        ResponseEntity responseEntity;
        Long userId;
        Authentication authentication;
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if ((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails) {
            Object object = authentication.getPrincipal();
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
            v2 = ((CustomUserDetails)object).getUserId();
        } else {
            v2 = userId = null;
        }
        if (userId == null) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to request a refund"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Map<String, String> map = body;
        String amount = map != null ? map.get("amount") : null;
        Map<String, String> map2 = body;
        String description = map2 != null ? map2.get("description") : null;
        try {
            QuickBooksOperationResult result2 = this.bookingService.refundBookingForUser(bookingId, userId, amount, description);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"status", (Object)"refunded"), TuplesKt.to((Object)"bookingId", (Object)bookingId), TuplesKt.to((Object)"amount", (Object)amount), TuplesKt.to((Object)"intuitTid", (Object)result2.getIntuitTid()), TuplesKt.to((Object)"providerResponse", result2.getBody())};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error issuing refund for booking " + bookingId + ": " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Refund failed");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity3 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @PostMapping(value={"/holds"})
    @NotNull
    public ResponseEntity<Object> createHold(@Valid @RequestBody @NotNull CreateHoldRequest request) {
        ResponseEntity responseEntity;
        Long userId;
        Authentication authentication;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if ((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails) {
            Object object = authentication.getPrincipal();
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
            v2 = ((CustomUserDetails)object).getUserId();
        } else {
            v2 = userId = null;
        }
        if (userId == null) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        try {
            Pair<Long, LocalDateTime> pair = this.bookingService.createHold(request.getSelectedDate(), request.getNumberOfGuests(), userId);
            long holdId = ((Number)pair.component1()).longValue();
            LocalDateTime expiresAt = (LocalDateTime)pair.component2();
            String string = expiresAt.atZone(ZoneId.systemDefault()).toInstant().toString();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
            CreateHoldResponse response2 = new CreateHoldResponse(holdId, string, this.bookingService.getHoldDurationMinutes());
            responseEntity = ResponseEntity.ok((Object)response2);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[2];
            String string = e.getMessage();
            if (string == null) {
                string = "Failed to create hold";
            }
            pairArray[0] = TuplesKt.to((Object)"error", (Object)string);
            pairArray[1] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity3 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @DeleteMapping(value={"/holds/{holdId}"})
    @NotNull
    public ResponseEntity<Object> cancelHold(@PathVariable long holdId) {
        ResponseEntity responseEntity;
        Long userId;
        Authentication authentication;
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if ((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails) {
            Object object = authentication.getPrincipal();
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
            v2 = ((CustomUserDetails)object).getUserId();
        } else {
            v2 = userId = null;
        }
        if (userId == null) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        try {
            boolean ok = this.bookingService.cancelHold(holdId, userId);
            responseEntity = ok ? ResponseEntity.ok((Object)MapsKt.mapOf((Pair)TuplesKt.to((Object)"message", (Object)"Hold cancelled"))) : ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair)TuplesKt.to((Object)"error", (Object)"Hold not active")));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[2];
            String string = e.getMessage();
            if (string == null) {
                string = "Failed to cancel hold";
            }
            pairArray[0] = TuplesKt.to((Object)"error", (Object)string);
            pairArray[1] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity3 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @PostMapping(value={"/check-availability"})
    @NotNull
    public ResponseEntity<Object> checkAvailability(@Valid @RequestBody @NotNull CheckAvailabilityRequest request) {
        ResponseEntity responseEntity;
        Long userId;
        Authentication authentication;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.info("Checking availability for " + request.getNumberOfGuests() + " guests on " + request.getSelectedDate());
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if ((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails) {
            Object object = authentication.getPrincipal();
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
            v2 = ((CustomUserDetails)object).getUserId();
        } else {
            this.logger.warn("No authenticated user found for availability check");
            v2 = userId = null;
        }
        if (userId == null) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Unauthorized"), TuplesKt.to((Object)"message", (Object)"Authentication required"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        try {
            CheckAvailabilityResponse result2 = this.bookingService.checkAvailability(request.getSelectedDate(), request.getNumberOfGuests(), request.getHoldId());
            responseEntity = ResponseEntity.ok((Object)result2);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error checking availability: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Availability check failed");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity3 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @GetMapping(value={"/{bookingId}"})
    @NotNull
    public ResponseEntity<Object> getBooking(@PathVariable long bookingId) {
        ResponseEntity responseEntity;
        this.logger.info("Retrieving booking with ID: " + bookingId);
        try {
            BookingResponse booking = this.bookingService.getBooking(bookingId);
            responseEntity = booking != null ? ResponseEntity.ok((Object)booking) : ResponseEntity.notFound().build();
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error retrieving booking: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to retrieve booking");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/confirmation/{confirmationNumber}"})
    @NotNull
    public ResponseEntity<Object> getBookingByConfirmationNumber(@PathVariable @NotNull String confirmationNumber) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)confirmationNumber, (String)"confirmationNumber");
        this.logger.info("Retrieving booking with confirmation number: " + confirmationNumber);
        try {
            BookingResponse booking = this.bookingService.getBookingByConfirmationNumber(confirmationNumber);
            responseEntity = booking != null ? ResponseEntity.ok((Object)booking) : ResponseEntity.notFound().build();
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error retrieving booking by confirmation number: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to retrieve booking");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/user/{userId}"})
    @NotNull
    public ResponseEntity<Object> getUserBookings(@PathVariable long userId) {
        ResponseEntity responseEntity;
        this.logger.info("Retrieving bookings for user ID: " + userId);
        try {
            List<BookingResponse> bookings = this.bookingService.getUserBookings(userId);
            responseEntity = ResponseEntity.ok(bookings);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error retrieving user bookings: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to retrieve user bookings");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/user/me"})
    @NotNull
    public ResponseEntity<Object> getCurrentUserBookings() {
        ResponseEntity responseEntity;
        Authentication authentication;
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to view bookings"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        this.logger.info("Retrieving bookings for current user ID: " + userId);
        try {
            List<BookingResponse> bookings = this.bookingService.getUserBookings(userId);
            responseEntity = ResponseEntity.ok(bookings);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error retrieving current user bookings: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to retrieve user bookings");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity3 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @GetMapping(value={"/availability/{date}"})
    @NotNull
    public ResponseEntity<Object> checkAvailability(@PathVariable @NotNull String date) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        this.logger.info("Checking availability for date: " + date);
        try {
            LocalDate localDate = LocalDate.parse(date);
            Intrinsics.checkNotNull((Object)localDate);
            Map<String, Object> availability = this.bookingService.checkAvailability(localDate);
            responseEntity = ResponseEntity.ok(availability);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error checking availability: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to check availability");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/date/{date}"})
    @NotNull
    public ResponseEntity<Object> getBookingsByDate(@PathVariable @NotNull String date) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        this.logger.info("Retrieving bookings for date: " + date);
        try {
            LocalDate localDate = LocalDate.parse(date);
            Intrinsics.checkNotNull((Object)localDate);
            List<BookingResponse> bookings = this.bookingService.getBookingsByDate(localDate);
            responseEntity = ResponseEntity.ok(bookings);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error retrieving bookings by date: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to retrieve bookings by date");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/health"})
    @NotNull
    public ResponseEntity<Map<String, String>> healthCheck() {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"status", (Object)"healthy"), TuplesKt.to((Object)"service", (Object)"Booking API")};
        ResponseEntity responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @GetMapping(value={"/booked-dates"})
    @NotNull
    public ResponseEntity<Object> getAllBookedDates() {
        ResponseEntity responseEntity;
        this.logger.info("Retrieving all booked dates");
        try {
            Map<String, Integer> bookedDates = this.bookingService.getAllBookedDates();
            responseEntity = ResponseEntity.ok(bookedDates);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error retrieving booked dates: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to retrieve booked dates");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/availability/range"})
    @NotNull
    public ResponseEntity<Object> getAvailabilityForDateRange(@RequestParam @NotNull String startDate, @RequestParam @NotNull String endDate) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)startDate, (String)"startDate");
        Intrinsics.checkNotNullParameter((Object)endDate, (String)"endDate");
        this.logger.info("Retrieving availability for date range: " + startDate + " to " + endDate);
        try {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            Intrinsics.checkNotNull((Object)start);
            Intrinsics.checkNotNull((Object)end);
            Map<String, Map<String, Object>> availability = this.bookingService.getAvailabilityForDateRange(start, end);
            responseEntity = ResponseEntity.ok(availability);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error retrieving availability for date range: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to retrieve availability");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/config"})
    @NotNull
    public ResponseEntity<Object> getBookingConfig() {
        ResponseEntity responseEntity;
        this.logger.info("Retrieving booking configuration");
        try {
            Map<String, Object> config = this.bookingService.getBookingConfig();
            responseEntity = ResponseEntity.ok(config);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error retrieving booking configuration: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to retrieve booking configuration");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity2 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @PutMapping(value={"/config/max-capacity"})
    @NotNull
    public ResponseEntity<Object> updateMaxCapacity(@RequestBody @NotNull Map<String, Integer> request) {
        ResponseEntity responseEntity;
        User user;
        Authentication authentication;
        Intrinsics.checkNotNullParameter(request, (String)"request");
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to update configuration"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        User user2 = user = (User)this.userRepository.findById(userId).orElse(null);
        if ((user2 != null ? user2.getRole() : null) != UserRole.ADMIN) {
            User user3 = user;
            this.logger.warn("Non-admin user " + (user3 != null ? user3.getUsername() : null) + " attempted to update max capacity");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Access denied"), TuplesKt.to((Object)"message", (Object)"Only administrators can update booking configuration"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity3 = ResponseEntity.status((int)403).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity3, (String)"body(...)");
            return responseEntity3;
        }
        Integer n = request.get("maxCapacity");
        if (n == null) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid request"), TuplesKt.to((Object)"message", (Object)"maxCapacity field is required"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity4 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity4, (String)"body(...)");
            return responseEntity4;
        }
        int newCapacity = n;
        if (newCapacity < 1 || newCapacity > 10) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid capacity"), TuplesKt.to((Object)"message", (Object)"Max capacity must be between 1 and 10"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity5 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity5, (String)"body(...)");
            return responseEntity5;
        }
        this.logger.info("Updating max capacity to " + newCapacity + " by admin user: " + user.getUsername());
        try {
            this.bookingService.updateMaxCapacity(newCapacity);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"message", (Object)"Max capacity updated successfully"), TuplesKt.to((Object)"newCapacity", (Object)newCapacity), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error updating max capacity: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to update max capacity");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity6 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity6);
            responseEntity = responseEntity6;
        }
        return responseEntity;
    }

    @PutMapping(value={"/config/hold-duration"})
    @NotNull
    public ResponseEntity<Object> updateHoldDuration(@RequestBody @NotNull Map<String, Integer> request) {
        ResponseEntity responseEntity;
        User user;
        Authentication authentication;
        Intrinsics.checkNotNullParameter(request, (String)"request");
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to update configuration"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        User user2 = user = (User)this.userRepository.findById(userId).orElse(null);
        if ((user2 != null ? user2.getRole() : null) != UserRole.ADMIN) {
            User user3 = user;
            this.logger.warn("Non-admin user " + (user3 != null ? user3.getUsername() : null) + " attempted to update hold duration");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Access denied"), TuplesKt.to((Object)"message", (Object)"Only administrators can update booking configuration"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity3 = ResponseEntity.status((int)403).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity3, (String)"body(...)");
            return responseEntity3;
        }
        Integer n = request.get("holdDurationMinutes");
        if (n == null) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid request"), TuplesKt.to((Object)"message", (Object)"holdDurationMinutes field is required"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity4 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity4, (String)"body(...)");
            return responseEntity4;
        }
        int newDuration = n;
        if (newDuration < 1 || newDuration > 60) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid duration"), TuplesKt.to((Object)"message", (Object)"Hold duration must be between 1 and 60 minutes"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity5 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity5, (String)"body(...)");
            return responseEntity5;
        }
        this.logger.info("Updating hold duration to " + newDuration + " by admin user: " + user.getUsername());
        try {
            this.bookingService.updateHoldDurationMinutes(newDuration);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"message", (Object)"Hold duration updated successfully"), TuplesKt.to((Object)"holdDurationMinutes", (Object)newDuration), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error updating hold duration: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to update hold duration");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity6 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity6);
            responseEntity = responseEntity6;
        }
        return responseEntity;
    }

    @PutMapping(value={"/config/deposit-per-guest"})
    @NotNull
    public ResponseEntity<Object> updateDepositPerGuest(@RequestBody @NotNull Map<String, Integer> request) {
        ResponseEntity responseEntity;
        User user;
        Authentication authentication;
        Intrinsics.checkNotNullParameter(request, (String)"request");
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to update configuration"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        User user2 = user = (User)this.userRepository.findById(userId).orElse(null);
        if ((user2 != null ? user2.getRole() : null) != UserRole.ADMIN) {
            User user3 = user;
            this.logger.warn("Non-admin user " + (user3 != null ? user3.getUsername() : null) + " attempted to update deposit per guest");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Access denied"), TuplesKt.to((Object)"message", (Object)"Only administrators can update booking configuration"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity3 = ResponseEntity.status((int)403).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity3, (String)"body(...)");
            return responseEntity3;
        }
        Integer n = request.get("depositPerGuest");
        if (n == null) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid request"), TuplesKt.to((Object)"message", (Object)"depositPerGuest field is required"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity4 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity4, (String)"body(...)");
            return responseEntity4;
        }
        int newDeposit = n;
        if (newDeposit < 0) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid deposit amount"), TuplesKt.to((Object)"message", (Object)"Deposit per guest must be non-negative"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity5 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity5, (String)"body(...)");
            return responseEntity5;
        }
        this.logger.info("Updating deposit per guest to " + newDeposit + " by admin user: " + user.getUsername());
        try {
            this.bookingService.updateDepositPerGuest(newDeposit);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"message", (Object)"Deposit per guest updated successfully"), TuplesKt.to((Object)"depositPerGuest", (Object)newDeposit), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error updating deposit per guest: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to update deposit per guest");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity6 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity6);
            responseEntity = responseEntity6;
        }
        return responseEntity;
    }

    @PutMapping(value={"/config/trophy-package-price"})
    @NotNull
    public ResponseEntity<Object> updateTrophyPackagePrice(@RequestBody @NotNull Map<String, Double> request) {
        ResponseEntity responseEntity;
        User user;
        Authentication authentication;
        Intrinsics.checkNotNullParameter(request, (String)"request");
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to update configuration"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        User user2 = user = (User)this.userRepository.findById(userId).orElse(null);
        if ((user2 != null ? user2.getRole() : null) != UserRole.ADMIN) {
            User user3 = user;
            this.logger.warn("Non-admin user " + (user3 != null ? user3.getUsername() : null) + " attempted to update trophy package price");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Access denied"), TuplesKt.to((Object)"message", (Object)"Only administrators can update booking configuration"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity3 = ResponseEntity.status((int)403).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity3, (String)"body(...)");
            return responseEntity3;
        }
        Double d = request.get("trophyPackagePrice");
        if (d == null) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid request"), TuplesKt.to((Object)"message", (Object)"trophyPackagePrice field is required"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity4 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity4, (String)"body(...)");
            return responseEntity4;
        }
        double newPrice = d;
        if (newPrice < 0.0) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid price amount"), TuplesKt.to((Object)"message", (Object)"Trophy package price must be non-negative"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity5 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity5, (String)"body(...)");
            return responseEntity5;
        }
        this.logger.info("Updating trophy package price to " + newPrice + " by admin user: " + user.getUsername());
        try {
            this.bookingService.updateTrophyPackagePrice(newPrice);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"message", (Object)"Trophy package price updated successfully"), TuplesKt.to((Object)"trophyPackagePrice", (Object)newPrice), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error updating trophy package price: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to update trophy package price");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity6 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity6);
            responseEntity = responseEntity6;
        }
        return responseEntity;
    }

    @PutMapping(value={"/config/standard-package-price"})
    @NotNull
    public ResponseEntity<Object> updateStandardPackagePrice(@RequestBody @NotNull Map<String, Double> request) {
        ResponseEntity responseEntity;
        User user;
        Authentication authentication;
        Intrinsics.checkNotNullParameter(request, (String)"request");
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to update configuration"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        User user2 = user = (User)this.userRepository.findById(userId).orElse(null);
        if ((user2 != null ? user2.getRole() : null) != UserRole.ADMIN) {
            User user3 = user;
            this.logger.warn("Non-admin user " + (user3 != null ? user3.getUsername() : null) + " attempted to update standard package price");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Access denied"), TuplesKt.to((Object)"message", (Object)"Only administrators can update booking configuration"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity3 = ResponseEntity.status((int)403).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity3, (String)"body(...)");
            return responseEntity3;
        }
        Double d = request.get("standardPackagePrice");
        if (d == null) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid request"), TuplesKt.to((Object)"message", (Object)"standardPackagePrice field is required"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity4 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity4, (String)"body(...)");
            return responseEntity4;
        }
        double newPrice = d;
        if (newPrice < 0.0) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid price amount"), TuplesKt.to((Object)"message", (Object)"Standard package price must be non-negative"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity5 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity5, (String)"body(...)");
            return responseEntity5;
        }
        this.logger.info("Updating standard package price to " + newPrice + " by admin user: " + user.getUsername());
        try {
            this.bookingService.updateStandardPackagePrice(newPrice);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"message", (Object)"Standard package price updated successfully"), TuplesKt.to((Object)"standardPackagePrice", (Object)newPrice), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error updating standard package price: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to update standard package price");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity6 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity6);
            responseEntity = responseEntity6;
        }
        return responseEntity;
    }

    /*
     * WARNING - void declaration
     */
    @GetMapping(value={"/test-auth"})
    @NotNull
    public ResponseEntity<Object> testAuthentication() {
        List list;
        String string;
        Long l;
        Authentication authentication;
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if ((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails) {
            Object object = authentication.getPrincipal();
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
            l = ((CustomUserDetails)object).getUserId();
        } else {
            l = null;
        }
        Long userId = l;
        Pair[] pairArray = new Pair[5];
        Authentication authentication3 = authentication;
        pairArray[0] = TuplesKt.to((Object)"authenticated", (Object)(authentication3 != null ? authentication3.isAuthenticated() : false));
        Object object = authentication;
        if ((object != null && (object = object.getPrincipal()) != null && (object = object.getClass()) != null ? ((Class)object).getSimpleName() : (string = null)) == null) {
            string = "null";
        }
        pairArray[1] = TuplesKt.to((Object)"principal", string);
        pairArray[2] = TuplesKt.to((Object)"userId", (Object)userId);
        Authentication authentication4 = authentication;
        String string2 = authentication4 != null ? authentication4.getName() : null;
        if (string2 == null) {
            string2 = "null";
        }
        pairArray[3] = TuplesKt.to((Object)"username", (Object)string2);
        Pair[] pairArray2 = pairArray;
        int n = 4;
        String string3 = "authorities";
        Object object2 = authentication;
        if (object2 != null && (object2 = object2.getAuthorities()) != null) {
            Collection<String> collection;
            void $this$mapTo$iv$iv;
            void $this$map$iv;
            Iterable iterable = (Iterable)object2;
            String string4 = string3;
            int n2 = n;
            Pair[] pairArray3 = pairArray2;
            boolean $i$f$map = false;
            void var7_9 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void it;
                GrantedAuthority grantedAuthority = (GrantedAuthority)item$iv$iv;
                collection = destination$iv$iv;
                boolean bl = false;
                collection.add(it.getAuthority());
            }
            collection = (List)destination$iv$iv;
            pairArray2 = pairArray3;
            n = n2;
            string3 = string4;
            list = collection;
        } else {
            list = CollectionsKt.emptyList();
        }
        pairArray2[n] = TuplesKt.to((Object)string3, (Object)list);
        Map authInfo = MapsKt.mapOf((Pair[])pairArray);
        this.logger.info("Authentication test result: " + authInfo);
        ResponseEntity responseEntity = ResponseEntity.ok((Object)authInfo);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PatchMapping(value={"/{bookingId}/status"})
    @NotNull
    public ResponseEntity<Object> updateBookingStatus(@PathVariable long bookingId, @RequestBody @NotNull Map<String, String> statusUpdate) {
        ResponseEntity responseEntity;
        Authentication authentication;
        Intrinsics.checkNotNullParameter(statusUpdate, (String)"statusUpdate");
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to update booking status"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        String string = statusUpdate.get("status");
        if (string == null) {
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invalid request"), TuplesKt.to((Object)"message", (Object)"Status field is required"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity3 = ResponseEntity.badRequest().body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity3, (String)"body(...)");
            return responseEntity3;
        }
        String newStatus = string;
        this.logger.info("Updating booking " + bookingId + " status to " + newStatus + " for user ID: " + userId);
        try {
            BookingResponse updatedBooking = this.bookingService.updateBookingStatus(bookingId, newStatus, userId);
            responseEntity = ResponseEntity.ok((Object)updatedBooking);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error updating booking status: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to update booking status");
            String string2 = e.getMessage();
            if (string2 == null) {
                string2 = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string2);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity4 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity4);
            responseEntity = responseEntity4;
        }
        return responseEntity;
    }

    @DeleteMapping(value={"/{bookingId}"})
    @NotNull
    public ResponseEntity<Object> deleteBooking(@PathVariable long bookingId) {
        ResponseEntity responseEntity;
        Authentication authentication;
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to delete booking"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        this.logger.info("Deleting booking " + bookingId + " for user ID: " + userId);
        try {
            this.bookingService.deleteBooking(bookingId, userId);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"message", (Object)"Booking deleted successfully"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error deleting booking: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to delete booking");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity3 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @GetMapping(value={"/{bookingId}/reschedule-eligibility"})
    @NotNull
    public ResponseEntity<Object> checkRescheduleEligibility(@PathVariable long bookingId) {
        ResponseEntity responseEntity;
        Authentication authentication;
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to check reschedule eligibility"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        this.logger.info("Checking reschedule eligibility for booking " + bookingId + " for user ID: " + userId);
        try {
            RescheduleEligibilityResponse eligibility = this.bookingService.checkRescheduleEligibility(bookingId, userId);
            responseEntity = ResponseEntity.ok((Object)eligibility);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error checking reschedule eligibility: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to check reschedule eligibility");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity3 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @PutMapping(value={"/{bookingId}/reschedule"})
    @NotNull
    public ResponseEntity<Object> rescheduleBooking(@PathVariable long bookingId, @Valid @RequestBody @NotNull RescheduleRequest rescheduleRequest) {
        ResponseEntity responseEntity;
        Authentication authentication;
        Intrinsics.checkNotNullParameter((Object)rescheduleRequest, (String)"rescheduleRequest");
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to reschedule booking"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        this.logger.info("Rescheduling booking " + bookingId + " to " + rescheduleRequest.getNewSelectedDate() + " for user ID: " + userId);
        try {
            RescheduleResponse response2 = this.bookingService.rescheduleBooking(bookingId, rescheduleRequest, userId);
            responseEntity = ResponseEntity.ok((Object)response2);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error rescheduling booking: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to reschedule booking");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity3 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @GetMapping(value={"/{bookingId}/invoice/download"})
    @NotNull
    public ResponseEntity<Object> downloadInvoice(@PathVariable long bookingId) {
        ResponseEntity responseEntity;
        Authentication authentication;
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found for invoice download");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to download invoice"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        this.logger.info("Invoice download requested for booking " + bookingId + " by user ID: " + userId);
        try {
            User currentUser;
            Booking booking = this.bookingRepository.findById(bookingId).orElse(null);
            if (booking == null) {
                this.logger.warn("Booking " + bookingId + " not found");
                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Booking not found"), TuplesKt.to((Object)"message", (Object)"The requested booking does not exist"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
                ResponseEntity responseEntity3 = ResponseEntity.status((int)404).body((Object)MapsKt.mapOf((Pair[])pairArray));
                Intrinsics.checkNotNullExpressionValue((Object)responseEntity3, (String)"body(...)");
                return responseEntity3;
            }
            User user = currentUser = (User)this.userRepository.findById(userId).orElse(null);
            boolean isAdmin = (user != null ? user.getRole() : null) == UserRole.ADMIN;
            User user2 = booking.getUser();
            if (!Intrinsics.areEqual((Object)(user2 != null ? user2.getId() : null), (Object)userId) && !isAdmin) {
                User user3 = booking.getUser();
                this.logger.warn("User " + userId + " attempted to download invoice for booking " + bookingId + " owned by user " + (user3 != null ? user3.getId() : null));
                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Access denied"), TuplesKt.to((Object)"message", (Object)"You can only download invoices for your own bookings"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
                ResponseEntity responseEntity4 = ResponseEntity.status((int)403).body((Object)MapsKt.mapOf((Pair[])pairArray));
                Intrinsics.checkNotNullExpressionValue((Object)responseEntity4, (String)"body(...)");
                return responseEntity4;
            }
            String invoiceId = booking.getInvoiceId();
            if (invoiceId == null) {
                this.logger.warn("Booking " + bookingId + " does not have an associated invoice");
                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Invoice not found"), TuplesKt.to((Object)"message", (Object)"This booking does not have an invoice yet. Please try again in a few moments."), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
                ResponseEntity responseEntity5 = ResponseEntity.status((int)404).body((Object)MapsKt.mapOf((Pair[])pairArray));
                Intrinsics.checkNotNullExpressionValue((Object)responseEntity5, (String)"body(...)");
                return responseEntity5;
            }
            String realmId = booking.getPaymentRealmId();
            if (realmId == null) {
                this.logger.error("Booking " + bookingId + " does not have a realm ID");
                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Configuration error"), TuplesKt.to((Object)"message", (Object)"Unable to retrieve invoice. Please contact support."), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
                ResponseEntity responseEntity6 = ResponseEntity.status((int)500).body((Object)MapsKt.mapOf((Pair[])pairArray));
                Intrinsics.checkNotNullExpressionValue((Object)responseEntity6, (String)"body(...)");
                return responseEntity6;
            }
            this.logger.info("Downloading invoice PDF: invoiceId=" + invoiceId + ", realmId=" + realmId);
            byte[] pdfData2 = (byte[])BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super byte[]>, Object>(this, realmId, invoiceId, null){
                int label;
                final /* synthetic */ BookingController this$0;
                final /* synthetic */ String $realmId;
                final /* synthetic */ String $invoiceId;
                {
                    this.this$0 = $receiver;
                    this.$realmId = $realmId;
                    this.$invoiceId = $invoiceId;
                    super(2, $completion);
                }

                /*
                 * WARNING - void declaration
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                @Nullable
                public final Object invokeSuspend(@NotNull Object object) {
                    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)object);
                            this.label = 1;
                            Object object3 = BookingController.access$getQuickBooksAccountingService$p(this.this$0).downloadInvoicePdf(this.$realmId, this.$invoiceId, (Continuation<? super byte[]>)((Continuation)this));
                            if (object3 != object2) return object3;
                            return object2;
                        }
                        case 1: {
                            void $result;
                            ResultKt.throwOnFailure((Object)$result);
                            Object object3 = $result;
                            return object3;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                @NotNull
                public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                }

                @Nullable
                public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super byte[]> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "Invoice_" + booking.getConfirmationNumber() + ".pdf");
            headers.setContentLength((long)pdfData2.length);
            this.logger.info("Successfully downloaded invoice for booking " + bookingId + " (" + pdfData2.length + " bytes)");
            responseEntity = ((ResponseEntity.BodyBuilder)ResponseEntity.ok().headers(headers)).body((Object)pdfData2);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Error downloading invoice for booking " + bookingId + ": " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.status((int)500);
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to download invoice");
            String string = e.getMessage();
            if (string == null) {
                string = "An error occurred while downloading the invoice";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity7 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity7);
            responseEntity = responseEntity7;
        }
        return responseEntity;
    }

    public static final /* synthetic */ RecaptchaService access$getRecaptchaService$p(BookingController $this) {
        return $this.recaptchaService;
    }

    public static final /* synthetic */ QuickBooksAccountingService access$getQuickBooksAccountingService$p(BookingController $this) {
        return $this.quickBooksAccountingService;
    }
}

