/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.annotation.PreDestroy
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.CoroutineContext$Key
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineExceptionHandler
 *  kotlinx.coroutines.CoroutineExceptionHandler$Key
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.SupervisorKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.dao.DataIntegrityViolationException
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.TransactionStatus
 *  org.springframework.transaction.annotation.Transactional
 *  org.springframework.transaction.support.TransactionTemplate
 */
package org.jurassic.server.service;

import jakarta.annotation.PreDestroy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.BookingPaymentRequest;
import org.jurassic.server.dto.BookingPaymentResponse;
import org.jurassic.server.dto.BookingResponse;
import org.jurassic.server.dto.CheckAvailabilityResponse;
import org.jurassic.server.dto.PaymentContext;
import org.jurassic.server.dto.PaymentDeviceInfo;
import org.jurassic.server.dto.PaymentResponse;
import org.jurassic.server.dto.QuickBooksCard;
import org.jurassic.server.dto.QuickBooksCardTokenRequest;
import org.jurassic.server.dto.QuickBooksCardTokenResponse;
import org.jurassic.server.dto.QuickBooksChargeRequest;
import org.jurassic.server.dto.QuickBooksChargeResult;
import org.jurassic.server.dto.QuickBooksContext;
import org.jurassic.server.dto.QuickBooksDeviceInfo;
import org.jurassic.server.dto.QuickBooksOperationResult;
import org.jurassic.server.dto.RescheduleEligibilityResponse;
import org.jurassic.server.dto.RescheduleRequest;
import org.jurassic.server.dto.RescheduleResponse;
import org.jurassic.server.entity.Booking;
import org.jurassic.server.entity.BookingConfig;
import org.jurassic.server.entity.BookingDateLock;
import org.jurassic.server.entity.BookingHold;
import org.jurassic.server.entity.BookingHoldStatus;
import org.jurassic.server.entity.BookingStatus;
import org.jurassic.server.entity.DateOverride;
import org.jurassic.server.entity.FailureReason;
import org.jurassic.server.entity.PackageType;
import org.jurassic.server.entity.PaymentFailure;
import org.jurassic.server.entity.User;
import org.jurassic.server.exception.BookingCreationException;
import org.jurassic.server.exception.PaymentFailedException;
import org.jurassic.server.repository.BookingConfigRepository;
import org.jurassic.server.repository.BookingDateLockRepository;
import org.jurassic.server.repository.BookingHoldRepository;
import org.jurassic.server.repository.BookingRepository;
import org.jurassic.server.repository.DateOverrideRepository;
import org.jurassic.server.repository.PaymentFailureRepository;
import org.jurassic.server.repository.UserRepository;
import org.jurassic.server.service.EmailService;
import org.jurassic.server.service.QuickBooksAccountingService;
import org.jurassic.server.service.QuickBooksService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00f8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\u0002\u0010\u0018J \u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\"H\u0012J\u001f\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010.H\u0017\u00a2\u0006\u0002\u00100J\u001c\u00101\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0001022\u0006\u00103\u001a\u000204H\u0016J)\u00101\u001a\u0002052\u0006\u00103\u001a\u0002042\u0006\u00106\u001a\u0002072\n\b\u0002\u00108\u001a\u0004\u0018\u00010.H\u0016\u00a2\u0006\u0002\u00109J\u0018\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0016J/\u0010=\u001a\u00020>2\u0006\u0010-\u001a\u00020.2\u0006\u0010?\u001a\u0002042\u0006\u00106\u001a\u0002072\b\u0010/\u001a\u0004\u0018\u00010.H\u0017\u00a2\u0006\u0002\u0010@J!\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0016\u00a2\u0006\u0002\u0010EJ3\u0010F\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020H0G2\u0006\u0010?\u001a\u0002042\u0006\u00106\u001a\u0002072\b\u0010/\u001a\u0004\u0018\u00010.H\u0017\u00a2\u0006\u0002\u0010IJ\u0018\u0010J\u001a\u00020K2\u0006\u0010<\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0016J\b\u0010L\u001a\u00020\"H\u0012J\u0014\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020702H\u0016J0\u0010N\u001a\u001a\u0012\u0004\u0012\u00020\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000102022\u0006\u0010O\u001a\u0002042\u0006\u0010P\u001a\u000204H\u0016J\u0012\u0010Q\u001a\u0004\u0018\u00010R2\u0006\u0010<\u001a\u00020.H\u0016J\u0012\u0010S\u001a\u0004\u0018\u00010R2\u0006\u0010T\u001a\u00020\"H\u0016J\u0014\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000102H\u0016J\u0016\u0010V\u001a\b\u0012\u0004\u0012\u00020R0W2\u0006\u00103\u001a\u000204H\u0016J\b\u0010X\u001a\u00020\u001aH\u0016J\u0010\u0010Y\u001a\u0002072\u0006\u00103\u001a\u000204H\u0012J\b\u0010Z\u001a\u000207H\u0016J\b\u0010[\u001a\u000207H\u0012J\b\u0010\\\u001a\u00020\u001aH\u0012J\b\u0010]\u001a\u00020\u001aH\u0016J\b\u0010^\u001a\u00020\u001aH\u0012J\u0016\u0010_\u001a\b\u0012\u0004\u0012\u00020R0W2\u0006\u0010/\u001a\u00020.H\u0016J(\u0010`\u001a\u00020a2\u0006\u0010<\u001a\u00020.2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\"H\u0016J0\u0010c\u001a\u00020a2\u0006\u0010<\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\"H\u0016J \u0010d\u001a\u00020e2\u0006\u0010<\u001a\u00020.2\u0006\u0010f\u001a\u00020g2\u0006\u0010/\u001a\u00020.H\u0017J\b\u0010h\u001a\u00020KH\u0017J \u0010i\u001a\u00020R2\u0006\u0010<\u001a\u00020.2\u0006\u0010j\u001a\u00020\"2\u0006\u0010/\u001a\u00020.H\u0016J\u0016\u0010k\u001a\u00020K2\f\u0010l\u001a\b\u0012\u0004\u0012\u0002070WH\u0016J\u0010\u0010m\u001a\u00020K2\u0006\u0010n\u001a\u00020\u001aH\u0016J\u0010\u0010o\u001a\u00020K2\u0006\u0010p\u001a\u000207H\u0016J\u0010\u0010q\u001a\u00020K2\u0006\u0010r\u001a\u000207H\u0016J\u0018\u0010s\u001a\u00020K2\u0006\u0010O\u001a\u00020\"2\u0006\u0010P\u001a\u00020\"H\u0017J\u0010\u0010t\u001a\u00020K2\u0006\u0010u\u001a\u00020\u001aH\u0016J\u0010\u0010v\u001a\u00020K2\u0006\u0010u\u001a\u00020\u001aH\u0016J)\u0010w\u001a\u00020K2\u0006\u00103\u001a\u0002042\u0006\u00106\u001a\u0002072\n\b\u0002\u00108\u001a\u0004\u0018\u00010.H\u0012\u00a2\u0006\u0002\u0010xJ\u0010\u0010y\u001a\u00020a2\u0006\u0010<\u001a\u00020.H\u0016J\f\u0010z\u001a\u00020R*\u00020{H\u0012R\u000e\u0010\u0019\u001a\u00020\u001aX\u0092D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0092D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0092D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020\"8\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000R\u0012\u0010#\u001a\u00020\"8\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n &*\u0004\u0018\u00010%0%X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006|"}, d2={"Lorg/jurassic/server/service/BookingService;", "", "bookingRepository", "Lorg/jurassic/server/repository/BookingRepository;", "userRepository", "Lorg/jurassic/server/repository/UserRepository;", "bookingConfigRepository", "Lorg/jurassic/server/repository/BookingConfigRepository;", "quickBooksService", "Lorg/jurassic/server/service/QuickBooksService;", "quickBooksAccountingService", "Lorg/jurassic/server/service/QuickBooksAccountingService;", "bookingHoldRepository", "Lorg/jurassic/server/repository/BookingHoldRepository;", "bookingDateLockRepository", "Lorg/jurassic/server/repository/BookingDateLockRepository;", "dateOverrideRepository", "Lorg/jurassic/server/repository/DateOverrideRepository;", "paymentFailureRepository", "Lorg/jurassic/server/repository/PaymentFailureRepository;", "emailService", "Lorg/jurassic/server/service/EmailService;", "transactionTemplate", "Lorg/springframework/transaction/support/TransactionTemplate;", "(Lorg/jurassic/server/repository/BookingRepository;Lorg/jurassic/server/repository/UserRepository;Lorg/jurassic/server/repository/BookingConfigRepository;Lorg/jurassic/server/service/QuickBooksService;Lorg/jurassic/server/service/QuickBooksAccountingService;Lorg/jurassic/server/repository/BookingHoldRepository;Lorg/jurassic/server/repository/BookingDateLockRepository;Lorg/jurassic/server/repository/DateOverrideRepository;Lorg/jurassic/server/repository/PaymentFailureRepository;Lorg/jurassic/server/service/EmailService;Lorg/springframework/transaction/support/TransactionTemplate;)V", "DEFAULT_DEPOSIT_PER_GUEST", "", "DEFAULT_STANDARD_PACKAGE_PRICE", "DEFAULT_TROPHY_PACKAGE_PRICE", "backgroundScope", "Lkotlinx/coroutines/CoroutineScope;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "defaultHoldDurationMins", "", "defaultMaxCapacity", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "attemptAutoReversal", "", "realmId", "chargeId", "amount", "cancelHold", "holdId", "", "userId", "(JLjava/lang/Long;)Z", "checkAvailability", "", "date", "Ljava/time/LocalDate;", "Lorg/jurassic/server/dto/CheckAvailabilityResponse;", "numberOfGuests", "", "excludeHoldId", "(Ljava/time/LocalDate;ILjava/lang/Long;)Lorg/jurassic/server/dto/CheckAvailabilityResponse;", "checkRescheduleEligibility", "Lorg/jurassic/server/dto/RescheduleEligibilityResponse;", "bookingId", "consumeHold", "Lorg/jurassic/server/entity/BookingHold;", "selectedDate", "(JLjava/time/LocalDate;ILjava/lang/Long;)Lorg/jurassic/server/entity/BookingHold;", "createBookingWithPayment", "Lorg/jurassic/server/dto/BookingPaymentResponse;", "bookingPaymentRequest", "Lorg/jurassic/server/dto/BookingPaymentRequest;", "(Lorg/jurassic/server/dto/BookingPaymentRequest;Ljava/lang/Long;)Lorg/jurassic/server/dto/BookingPaymentResponse;", "createHold", "Lkotlin/Pair;", "Ljava/time/LocalDateTime;", "(Ljava/time/LocalDate;ILjava/lang/Long;)Lkotlin/Pair;", "deleteBooking", "", "generateConfirmationNumber", "getAllBookedDates", "getAvailabilityForDateRange", "startDate", "endDate", "getBooking", "Lorg/jurassic/server/dto/BookingResponse;", "getBookingByConfirmationNumber", "confirmationNumber", "getBookingConfig", "getBookingsByDate", "", "getDepositPerGuest", "getEffectiveMaxCapacityForDate", "getHoldDurationMinutes", "getMaxCapacity", "getStandardPackagePrice", "getTotalPerGuest", "getTrophyPackagePrice", "getUserBookings", "refundBookingAsAdmin", "Lorg/jurassic/server/dto/QuickBooksOperationResult;", "description", "refundBookingForUser", "rescheduleBooking", "Lorg/jurassic/server/dto/RescheduleResponse;", "rescheduleRequest", "Lorg/jurassic/server/dto/RescheduleRequest;", "shutdown", "updateBookingStatus", "newStatus", "updateClosedDays", "closedDays", "updateDepositPerGuest", "newDeposit", "updateHoldDurationMinutes", "newDuration", "updateMaxCapacity", "newCapacity", "updateSeasonDates", "updateStandardPackagePrice", "newPrice", "updateTrophyPackagePrice", "validateBookingAvailability", "(Ljava/time/LocalDate;ILjava/lang/Long;)V", "voidBookingPaymentAsAdmin", "toBookingResponse", "Lorg/jurassic/server/entity/Booking;", "server"})
@SourceDebugExtension(value={"SMAP\nBookingService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingService.kt\norg/jurassic/server/service/BookingService\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1077:1\n44#2,4:1078\n1549#3:1082\n1620#3,3:1083\n1549#3:1086\n1620#3,3:1087\n1179#3,2:1090\n1253#3,4:1092\n1194#3,2:1103\n1222#3,4:1105\n1179#3,2:1109\n1253#3,4:1111\n1179#3,2:1115\n1253#3,4:1117\n1855#3,2:1122\n494#4,7:1096\n1#5:1121\n*S KotlinDebug\n*F\n+ 1 BookingService.kt\norg/jurassic/server/service/BookingService\n*L\n53#1:1078,4\n670#1:1082\n670#1:1083,3\n674#1:1086\n674#1:1087,3\n702#1:1090,2\n702#1:1092,4\n716#1:1103,2\n716#1:1105,4\n719#1:1109,2\n719#1:1111,4\n722#1:1115,2\n722#1:1117,4\n801#1:1122,2\n707#1:1096,7\n*E\n"})
public class BookingService {
    @NotNull
    private final BookingRepository bookingRepository;
    @NotNull
    private final UserRepository userRepository;
    @NotNull
    private final BookingConfigRepository bookingConfigRepository;
    @NotNull
    private final QuickBooksService quickBooksService;
    @NotNull
    private final QuickBooksAccountingService quickBooksAccountingService;
    @NotNull
    private final BookingHoldRepository bookingHoldRepository;
    @NotNull
    private final BookingDateLockRepository bookingDateLockRepository;
    @NotNull
    private final DateOverrideRepository dateOverrideRepository;
    @NotNull
    private final PaymentFailureRepository paymentFailureRepository;
    @NotNull
    private final EmailService emailService;
    @NotNull
    private final TransactionTemplate transactionTemplate;
    private final Logger logger;
    @NotNull
    private final CoroutineExceptionHandler coroutineExceptionHandler;
    @NotNull
    private final CoroutineScope backgroundScope;
    @Value(value="${booking.max-capacity:4}")
    private String defaultMaxCapacity;
    @Value(value="${booking.hold-duration-mins:5}")
    private String defaultHoldDurationMins;
    private final double DEFAULT_DEPOSIT_PER_GUEST;
    private final double DEFAULT_STANDARD_PACKAGE_PRICE;
    private final double DEFAULT_TROPHY_PACKAGE_PRICE;

    public BookingService(@NotNull BookingRepository bookingRepository, @NotNull UserRepository userRepository, @NotNull BookingConfigRepository bookingConfigRepository, @NotNull QuickBooksService quickBooksService, @NotNull QuickBooksAccountingService quickBooksAccountingService, @NotNull BookingHoldRepository bookingHoldRepository, @NotNull BookingDateLockRepository bookingDateLockRepository, @NotNull DateOverrideRepository dateOverrideRepository, @NotNull PaymentFailureRepository paymentFailureRepository, @NotNull EmailService emailService, @NotNull TransactionTemplate transactionTemplate) {
        Intrinsics.checkNotNullParameter((Object)bookingRepository, (String)"bookingRepository");
        Intrinsics.checkNotNullParameter((Object)userRepository, (String)"userRepository");
        Intrinsics.checkNotNullParameter((Object)bookingConfigRepository, (String)"bookingConfigRepository");
        Intrinsics.checkNotNullParameter((Object)quickBooksService, (String)"quickBooksService");
        Intrinsics.checkNotNullParameter((Object)quickBooksAccountingService, (String)"quickBooksAccountingService");
        Intrinsics.checkNotNullParameter((Object)bookingHoldRepository, (String)"bookingHoldRepository");
        Intrinsics.checkNotNullParameter((Object)bookingDateLockRepository, (String)"bookingDateLockRepository");
        Intrinsics.checkNotNullParameter((Object)dateOverrideRepository, (String)"dateOverrideRepository");
        Intrinsics.checkNotNullParameter((Object)paymentFailureRepository, (String)"paymentFailureRepository");
        Intrinsics.checkNotNullParameter((Object)emailService, (String)"emailService");
        Intrinsics.checkNotNullParameter((Object)transactionTemplate, (String)"transactionTemplate");
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.bookingConfigRepository = bookingConfigRepository;
        this.quickBooksService = quickBooksService;
        this.quickBooksAccountingService = quickBooksAccountingService;
        this.bookingHoldRepository = bookingHoldRepository;
        this.bookingDateLockRepository = bookingDateLockRepository;
        this.dateOverrideRepository = dateOverrideRepository;
        this.paymentFailureRepository = paymentFailureRepository;
        this.emailService = emailService;
        this.transactionTemplate = transactionTemplate;
        this.logger = LoggerFactory.getLogger(BookingService.class);
        boolean $i$f$CoroutineExceptionHandler = false;
        CoroutineExceptionHandler.Key key = CoroutineExceptionHandler.Key;
        this.coroutineExceptionHandler = new CoroutineExceptionHandler(key, this){
            final /* synthetic */ BookingService this$0;
            {
                this.this$0 = bookingService;
                super((CoroutineContext.Key)$super_call_param$1);
            }

            public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
                Throwable throwable = exception;
                boolean bl = false;
                BookingService.access$getLogger$p(this.this$0).error("Uncaught exception in background coroutine", throwable);
            }
        };
        this.backgroundScope = CoroutineScopeKt.CoroutineScope((CoroutineContext)SupervisorKt.SupervisorJob$default(null, (int)1, null).plus((CoroutineContext)Dispatchers.getIO()).plus((CoroutineContext)this.coroutineExceptionHandler));
        this.DEFAULT_DEPOSIT_PER_GUEST = 350.0;
        this.DEFAULT_STANDARD_PACKAGE_PRICE = 1500.0;
        this.DEFAULT_TROPHY_PACKAGE_PRICE = 2500.0;
    }

    @PreDestroy
    public void shutdown() {
        this.logger.info("Shutting down BookingService background scope");
        CoroutineScopeKt.cancel$default((CoroutineScope)this.backgroundScope, null, (int)1, null);
    }

    private double getStandardPackagePrice() {
        BookingConfig dbConfig = this.bookingConfigRepository.findByConfigKey("standard_package_price");
        Object object = dbConfig;
        return object != null && (object = ((BookingConfig)object).getConfigValue()) != null && (object = StringsKt.toDoubleOrNull((String)object)) != null ? (Double)object : this.DEFAULT_STANDARD_PACKAGE_PRICE;
    }

    private double getTrophyPackagePrice() {
        BookingConfig dbConfig = this.bookingConfigRepository.findByConfigKey("total_per_guest");
        Object object = dbConfig;
        return object != null && (object = ((BookingConfig)object).getConfigValue()) != null && (object = StringsKt.toDoubleOrNull((String)object)) != null ? (Double)object : this.DEFAULT_TROPHY_PACKAGE_PRICE;
    }

    private int getMaxCapacity() {
        int n;
        BookingConfig dbConfig = this.bookingConfigRepository.findByConfigKey("max_capacity");
        if (dbConfig != null) {
            int n2;
            try {
                n2 = Integer.parseInt(dbConfig.getConfigValue());
            }
            catch (NumberFormatException e) {
                this.logger.warn("Invalid max capacity in database: " + dbConfig.getConfigValue() + ", using default value 4");
                n2 = 4;
            }
            return n2;
        }
        try {
            String string = this.defaultMaxCapacity;
            if (string == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"defaultMaxCapacity");
                string = null;
            }
            n = Integer.parseInt(string);
        }
        catch (NumberFormatException e) {
            String string = this.defaultMaxCapacity;
            if (string == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"defaultMaxCapacity");
                string = null;
            }
            this.logger.warn("Invalid max capacity configuration: " + string + ", using default value 4");
            n = 4;
        }
        return n;
    }

    private int getEffectiveMaxCapacityForDate(LocalDate date) {
        DateOverride override;
        DateOverride dateOverride;
        try {
            dateOverride = this.dateOverrideRepository.findById(date).orElse(null);
        }
        catch (Exception exception) {
            dateOverride = null;
        }
        DateOverride dateOverride2 = override = dateOverride;
        if (dateOverride2 != null ? Intrinsics.areEqual((Object)dateOverride2.isClosed(), (Object)true) : false) {
            return 0;
        }
        Object object = override;
        return object != null && (object = ((DateOverride)object).getMaxCapacity()) != null ? ((Integer)object).intValue() : this.getMaxCapacity();
    }

    public void updateMaxCapacity(int newCapacity) {
        BookingConfig existingConfig = this.bookingConfigRepository.findByConfigKey("max_capacity");
        if (existingConfig != null) {
            BookingConfig updatedConfig = BookingConfig.copy$default(existingConfig, null, null, String.valueOf(newCapacity), null, null, LocalDateTime.now(), 27, null);
            this.bookingConfigRepository.save(updatedConfig);
        } else {
            BookingConfig newConfig = new BookingConfig(null, "max_capacity", String.valueOf(newCapacity), "Maximum number of anglers allowed per day", null, null, 49, null);
            this.bookingConfigRepository.save(newConfig);
        }
        this.logger.info("Updated max capacity to: " + newCapacity);
    }

    public int getHoldDurationMinutes() {
        int n;
        BookingConfig dbConfig = this.bookingConfigRepository.findByConfigKey("hold_duration_minutes");
        if (dbConfig != null) {
            int n2;
            try {
                n2 = Integer.parseInt(dbConfig.getConfigValue());
            }
            catch (NumberFormatException e) {
                this.logger.warn("Invalid hold duration in database: " + dbConfig.getConfigValue() + ", using default 5");
                n2 = 5;
            }
            return n2;
        }
        try {
            String string = this.defaultHoldDurationMins;
            if (string == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"defaultHoldDurationMins");
                string = null;
            }
            n = Integer.parseInt(string);
        }
        catch (NumberFormatException e) {
            String string = this.defaultHoldDurationMins;
            if (string == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"defaultHoldDurationMins");
                string = null;
            }
            this.logger.warn("Invalid hold duration configuration: " + string + ", using default 5");
            n = 5;
        }
        return n;
    }

    public double getDepositPerGuest() {
        BookingConfig dbConfig = this.bookingConfigRepository.findByConfigKey("deposit_per_guest");
        if (dbConfig != null) {
            double d;
            try {
                d = Double.parseDouble(dbConfig.getConfigValue());
            }
            catch (NumberFormatException e) {
                this.logger.warn("Invalid deposit per guest in database: " + dbConfig.getConfigValue() + ", using default " + this.DEFAULT_DEPOSIT_PER_GUEST);
                d = this.DEFAULT_DEPOSIT_PER_GUEST;
            }
            return d;
        }
        return this.DEFAULT_DEPOSIT_PER_GUEST;
    }

    public double getTotalPerGuest() {
        BookingConfig dbConfig = this.bookingConfigRepository.findByConfigKey("total_per_guest");
        if (dbConfig != null) {
            double d;
            try {
                d = Double.parseDouble(dbConfig.getConfigValue());
            }
            catch (NumberFormatException e) {
                this.logger.warn("Invalid total per guest in database: " + dbConfig.getConfigValue() + ", using default " + this.DEFAULT_TROPHY_PACKAGE_PRICE);
                d = this.DEFAULT_TROPHY_PACKAGE_PRICE;
            }
            return d;
        }
        return this.DEFAULT_TROPHY_PACKAGE_PRICE;
    }

    private boolean attemptAutoReversal(String realmId, String chargeId, String amount) {
        int attempt;
        int n;
        int n2 = 3;
        for (n = 0; n < n2; ++n) {
            attempt = n;
            boolean bl = false;
            try {
                this.logger.info("Attempting to void charge " + chargeId + " (attempt " + (attempt + 1) + "/3)");
                BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksOperationResult>, Object>(this, realmId, chargeId, null){
                    int label;
                    final /* synthetic */ BookingService this$0;
                    final /* synthetic */ String $realmId;
                    final /* synthetic */ String $chargeId;
                    {
                        this.this$0 = $receiver;
                        this.$realmId = $realmId;
                        this.$chargeId = $chargeId;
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
                                Object object3 = BookingService.access$getQuickBooksService$p(this.this$0).voidCharge(this.$realmId, this.$chargeId, (Continuation<? super QuickBooksOperationResult>)((Continuation)this));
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
                    public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksOperationResult> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)1, null);
                this.logger.info("Successfully voided charge " + chargeId + " during auto-reversal");
                return true;
            }
            catch (Exception e) {
                this.logger.warn("Void attempt " + (attempt + 1) + "/3 failed for charge " + chargeId + ": " + e.getMessage());
                if (attempt >= 2) continue;
                Thread.sleep(1000L * (long)(attempt + 1));
                continue;
            }
        }
        n2 = 3;
        for (n = 0; n < n2; ++n) {
            attempt = n;
            boolean bl = false;
            try {
                this.logger.info("Attempting to refund charge " + chargeId + " amount " + amount + " (attempt " + (attempt + 1) + "/3)");
                BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksOperationResult>, Object>(this, realmId, chargeId, amount, null){
                    int label;
                    final /* synthetic */ BookingService this$0;
                    final /* synthetic */ String $realmId;
                    final /* synthetic */ String $chargeId;
                    final /* synthetic */ String $amount;
                    {
                        this.this$0 = $receiver;
                        this.$realmId = $realmId;
                        this.$chargeId = $chargeId;
                        this.$amount = $amount;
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
                                Object object3 = BookingService.access$getQuickBooksService$p(this.this$0).refundCharge(this.$realmId, this.$chargeId, this.$amount, "Automatic reversal due to post-charge failure", (Continuation<? super QuickBooksOperationResult>)((Continuation)this));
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
                    public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksOperationResult> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)1, null);
                this.logger.info("Successfully refunded charge " + chargeId + " during auto-reversal");
                return true;
            }
            catch (Exception e) {
                this.logger.error("Refund attempt " + (attempt + 1) + "/3 failed for charge " + chargeId + ": " + e.getMessage(), (Throwable)e);
                if (attempt >= 2) continue;
                Thread.sleep(1000L * (long)(attempt + 1));
                continue;
            }
        }
        return false;
    }

    @NotNull
    public QuickBooksOperationResult refundBookingForUser(long bookingId, long userId, @Nullable String amount, @Nullable String description) {
        boolean bl;
        Booking booking = (Booking)this.bookingRepository.findById(bookingId).orElseThrow(BookingService::refundBookingForUser$lambda$3);
        User user = booking.getUser();
        if (user != null) {
            Long l = user.getId();
            long l2 = userId;
            bl = l != null && l == l2;
        } else {
            bl = false;
        }
        if (!bl) {
            throw new RuntimeException("You can only refund your own bookings");
        }
        String string = booking.getPaymentId();
        if (string == null) {
            throw new RuntimeException("No payment associated with this booking");
        }
        String paymentId = string;
        String string2 = booking.getPaymentRealmId();
        if (string2 == null) {
            throw new RuntimeException("No payment realmId stored for this booking");
        }
        String realmId = string2;
        return (QuickBooksOperationResult)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksOperationResult>, Object>(this, realmId, paymentId, amount, description, null){
            int label;
            final /* synthetic */ BookingService this$0;
            final /* synthetic */ String $realmId;
            final /* synthetic */ String $paymentId;
            final /* synthetic */ String $amount;
            final /* synthetic */ String $description;
            {
                this.this$0 = $receiver;
                this.$realmId = $realmId;
                this.$paymentId = $paymentId;
                this.$amount = $amount;
                this.$description = $description;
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
                        Object object3 = BookingService.access$getQuickBooksService$p(this.this$0).refundCharge(this.$realmId, this.$paymentId, this.$amount, this.$description, (Continuation<? super QuickBooksOperationResult>)((Continuation)this));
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
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksOperationResult> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
    }

    public static /* synthetic */ QuickBooksOperationResult refundBookingForUser$default(BookingService bookingService, long l, long l2, String string, String string2, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refundBookingForUser");
        }
        if ((n & 4) != 0) {
            string = null;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        return bookingService.refundBookingForUser(l, l2, string, string2);
    }

    @NotNull
    public QuickBooksOperationResult refundBookingAsAdmin(long bookingId, @Nullable String amount, @Nullable String description) {
        Booking booking = (Booking)this.bookingRepository.findById(bookingId).orElseThrow(BookingService::refundBookingAsAdmin$lambda$4);
        String string = booking.getPaymentId();
        if (string == null) {
            throw new RuntimeException("No payment associated with this booking");
        }
        String paymentId = string;
        String string2 = booking.getPaymentRealmId();
        if (string2 == null) {
            throw new RuntimeException("No payment realmId stored for this booking");
        }
        String realmId = string2;
        return (QuickBooksOperationResult)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksOperationResult>, Object>(this, realmId, paymentId, amount, description, null){
            int label;
            final /* synthetic */ BookingService this$0;
            final /* synthetic */ String $realmId;
            final /* synthetic */ String $paymentId;
            final /* synthetic */ String $amount;
            final /* synthetic */ String $description;
            {
                this.this$0 = $receiver;
                this.$realmId = $realmId;
                this.$paymentId = $paymentId;
                this.$amount = $amount;
                this.$description = $description;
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
                        Object object3 = BookingService.access$getQuickBooksService$p(this.this$0).refundCharge(this.$realmId, this.$paymentId, this.$amount, this.$description, (Continuation<? super QuickBooksOperationResult>)((Continuation)this));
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
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksOperationResult> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
    }

    public static /* synthetic */ QuickBooksOperationResult refundBookingAsAdmin$default(BookingService bookingService, long l, String string, String string2, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refundBookingAsAdmin");
        }
        if ((n & 2) != 0) {
            string = null;
        }
        if ((n & 4) != 0) {
            string2 = null;
        }
        return bookingService.refundBookingAsAdmin(l, string, string2);
    }

    @NotNull
    public QuickBooksOperationResult voidBookingPaymentAsAdmin(long bookingId) {
        Booking booking = (Booking)this.bookingRepository.findById(bookingId).orElseThrow(BookingService::voidBookingPaymentAsAdmin$lambda$5);
        String string = booking.getPaymentId();
        if (string == null) {
            throw new RuntimeException("No payment associated with this booking");
        }
        String paymentId = string;
        String string2 = booking.getPaymentRealmId();
        if (string2 == null) {
            throw new RuntimeException("No payment realmId stored for this booking");
        }
        String realmId = string2;
        return (QuickBooksOperationResult)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksOperationResult>, Object>(this, realmId, paymentId, null){
            int label;
            final /* synthetic */ BookingService this$0;
            final /* synthetic */ String $realmId;
            final /* synthetic */ String $paymentId;
            {
                this.this$0 = $receiver;
                this.$realmId = $realmId;
                this.$paymentId = $paymentId;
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
                        Object object3 = BookingService.access$getQuickBooksService$p(this.this$0).voidCharge(this.$realmId, this.$paymentId, (Continuation<? super QuickBooksOperationResult>)((Continuation)this));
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
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksOperationResult> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
    }

    public void updateHoldDurationMinutes(int newDuration) {
        BookingConfig existingConfig = this.bookingConfigRepository.findByConfigKey("hold_duration_minutes");
        if (existingConfig != null) {
            BookingConfig updatedConfig = BookingConfig.copy$default(existingConfig, null, null, String.valueOf(newDuration), null, null, LocalDateTime.now(), 27, null);
            this.bookingConfigRepository.save(updatedConfig);
        } else {
            BookingConfig newConfig = new BookingConfig(null, "hold_duration_minutes", String.valueOf(newDuration), "Hold duration for booking holds in minutes", null, null, 49, null);
            this.bookingConfigRepository.save(newConfig);
        }
        this.logger.info("Updated hold duration to: " + newDuration + " minutes");
    }

    public void updateDepositPerGuest(double newDeposit) {
        BookingConfig existingConfig = this.bookingConfigRepository.findByConfigKey("deposit_per_guest");
        if (existingConfig != null) {
            BookingConfig updatedConfig = BookingConfig.copy$default(existingConfig, null, null, String.valueOf(newDeposit), null, null, LocalDateTime.now(), 27, null);
            this.bookingConfigRepository.save(updatedConfig);
        } else {
            BookingConfig newConfig = new BookingConfig(null, "deposit_per_guest", String.valueOf(newDeposit), "Deposit amount per guest", null, null, 49, null);
            this.bookingConfigRepository.save(newConfig);
        }
        this.logger.info("Updated deposit per guest to: " + newDeposit);
    }

    public void updateTrophyPackagePrice(double newPrice) {
        BookingConfig existingConfig = this.bookingConfigRepository.findByConfigKey("total_per_guest");
        if (existingConfig != null) {
            BookingConfig updatedConfig = BookingConfig.copy$default(existingConfig, null, null, String.valueOf(newPrice), null, null, LocalDateTime.now(), 27, null);
            this.bookingConfigRepository.save(updatedConfig);
        } else {
            BookingConfig newConfig = new BookingConfig(null, "total_per_guest", String.valueOf(newPrice), "Total amount per guest for the Trophy Package", null, null, 49, null);
            this.bookingConfigRepository.save(newConfig);
        }
        this.logger.info("Updated Trophy Package price to: " + newPrice);
    }

    public void updateStandardPackagePrice(double newPrice) {
        BookingConfig existingConfig = this.bookingConfigRepository.findByConfigKey("standard_package_price");
        if (existingConfig != null) {
            BookingConfig updatedConfig = BookingConfig.copy$default(existingConfig, null, null, String.valueOf(newPrice), null, null, LocalDateTime.now(), 27, null);
            this.bookingConfigRepository.save(updatedConfig);
        } else {
            BookingConfig newConfig = new BookingConfig(null, "standard_package_price", String.valueOf(newPrice), "Total amount per guest for the Standard Package", null, null, 49, null);
            this.bookingConfigRepository.save(newConfig);
        }
        this.logger.info("Updated Standard Package price to: " + newPrice);
    }

    public void updateClosedDays(@NotNull List<Integer> closedDays) {
        Intrinsics.checkNotNullParameter(closedDays, (String)"closedDays");
        String daysString = CollectionsKt.joinToString$default((Iterable)closedDays, (CharSequence)",", null, null, (int)0, null, null, (int)62, null);
        BookingConfig existingConfig = this.bookingConfigRepository.findByConfigKey("closed_days");
        if (existingConfig != null) {
            BookingConfig updatedConfig = BookingConfig.copy$default(existingConfig, null, null, daysString, null, null, LocalDateTime.now(), 27, null);
            this.bookingConfigRepository.save(updatedConfig);
        } else {
            BookingConfig newConfig = new BookingConfig(null, "closed_days", daysString, "Default closed days of the week (0=Sunday, 6=Saturday)", null, null, 49, null);
            this.bookingConfigRepository.save(newConfig);
        }
        this.logger.info("Updated default closed days to: " + daysString);
    }

    @Transactional
    public void updateSeasonDates(@NotNull String startDate, @NotNull String endDate) {
        Intrinsics.checkNotNullParameter((Object)startDate, (String)"startDate");
        Intrinsics.checkNotNullParameter((Object)endDate, (String)"endDate");
        BookingConfig startConfig = this.bookingConfigRepository.findByConfigKey("season_start");
        if (startConfig != null) {
            this.bookingConfigRepository.save(BookingConfig.copy$default(startConfig, null, null, startDate, null, null, LocalDateTime.now(), 27, null));
        } else {
            this.bookingConfigRepository.save(new BookingConfig(null, "season_start", startDate, "Season start date", null, null, 49, null));
        }
        BookingConfig endConfig = this.bookingConfigRepository.findByConfigKey("season_end");
        if (endConfig != null) {
            this.bookingConfigRepository.save(BookingConfig.copy$default(endConfig, null, null, endDate, null, null, LocalDateTime.now(), 27, null));
        } else {
            this.bookingConfigRepository.save(new BookingConfig(null, "season_end", endDate, "Season end date", null, null, 49, null));
        }
        this.logger.info("Updated season dates to: " + startDate + " - " + endDate);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public BookingPaymentResponse createBookingWithPayment(@NotNull BookingPaymentRequest bookingPaymentRequest, @Nullable Long userId) {
        QuickBooksContext quickBooksContext;
        Object tokenResponse2;
        Object $this$createBookingWithPayment_u24lambda_u247;
        Object object;
        User user;
        PackageType packageType;
        Intrinsics.checkNotNullParameter((Object)bookingPaymentRequest, (String)"bookingPaymentRequest");
        LocalDate bookingDate = bookingPaymentRequest.getBookingData().getSelectedDate();
        int guests = bookingPaymentRequest.getBookingData().getNumberOfGuests();
        String pkg = bookingPaymentRequest.getBookingData().getPackageType();
        Object[] objectArray = new Object[]{bookingDate, guests, pkg, userId};
        this.logger.info("Starting booking flow: date={}, guests={}, package={}, userId={}", objectArray);
        Long holdId = bookingPaymentRequest.getHoldId();
        LocalDate selectedDate = bookingPaymentRequest.getBookingData().getSelectedDate();
        try {
            String string = bookingPaymentRequest.getBookingData().getPackageType().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
            packageType = PackageType.valueOf(string);
        }
        catch (IllegalArgumentException e) {
            throw new BookingCreationException("Invalid package type: " + bookingPaymentRequest.getBookingData().getPackageType(), null, 2, null);
        }
        PackageType packageType2 = packageType;
        double totalAmountPerGuest = switch (WhenMappings.$EnumSwitchMapping$0[packageType2.ordinal()]) {
            case 1 -> this.getStandardPackagePrice();
            case 2 -> this.getTrophyPackagePrice();
            default -> throw new NoWhenBranchMatchedException();
        };
        double depositAmount = this.getDepositPerGuest() * (double)bookingPaymentRequest.getBookingData().getNumberOfGuests();
        double totalAmount = totalAmountPerGuest * (double)bookingPaymentRequest.getBookingData().getNumberOfGuests();
        double submittedAmount = bookingPaymentRequest.getPaymentData().getAmount();
        if (BigDecimal.valueOf(submittedAmount).compareTo(BigDecimal.valueOf(depositAmount)) != 0) {
            throw new PaymentFailedException("Payment amount mismatch: submitted=" + submittedAmount + ", expected=" + depositAmount, null, 2, null);
        }
        String submittedCurrency = bookingPaymentRequest.getPaymentData().getCurrency();
        String string = submittedCurrency.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
        if (!Intrinsics.areEqual((Object)string, (Object)"USD")) {
            throw new PaymentFailedException("Unsupported currency: " + submittedCurrency + ". Only USD is accepted.", null, 2, null);
        }
        this.validateBookingAvailability(selectedDate, bookingPaymentRequest.getBookingData().getNumberOfGuests(), holdId);
        Long l = userId;
        if (l != null) {
            User foundUser;
            long it = ((Number)l).longValue();
            boolean bl = false;
            User user2 = foundUser = (User)this.userRepository.findById(it).orElse(null);
            User user3 = foundUser;
            this.logger.info("Found user: " + (user2 != null ? user2.getUsername() : null) + " (ID: " + (user3 != null ? user3.getId() : null) + ")");
            v6 = foundUser;
        } else {
            v6 = user = null;
        }
        if (userId != null && user == null) {
            this.logger.warn("User ID " + userId + " provided but user not found in database");
        }
        if ((object = bookingPaymentRequest.getPaymentData().getMetadata()) == null || (object = object.get("realmId")) == null) {
            throw new PaymentFailedException("QuickBooks realmId is required for payment processing", null, 2, null);
        }
        Object realmId = object;
        String string2 = bookingPaymentRequest.getPaymentData().getPaymentToken();
        if (string2 == null) {
            $this$createBookingWithPayment_u24lambda_u247 = this;
            boolean bl = false;
            QuickBooksCard quickBooksCard = bookingPaymentRequest.getPaymentData().getCard();
            if (quickBooksCard == null) {
                throw new PaymentFailedException("Either paymentToken or card must be provided", null, 2, null);
            }
            QuickBooksCard card = quickBooksCard;
            tokenResponse2 = (QuickBooksCardTokenResponse)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksCardTokenResponse>, Object>((BookingService)$this$createBookingWithPayment_u24lambda_u247, (String)realmId, card, null){
                int label;
                final /* synthetic */ BookingService $this_run;
                final /* synthetic */ String $realmId;
                final /* synthetic */ QuickBooksCard $card;
                {
                    this.$this_run = $receiver;
                    this.$realmId = $realmId;
                    this.$card = $card;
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
                            Object object3 = BookingService.access$getQuickBooksService$p(this.$this_run).createCardToken(this.$realmId, new QuickBooksCardTokenRequest(this.$card), (Continuation<? super QuickBooksCardTokenResponse>)((Continuation)this));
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
                public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksCardTokenResponse> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
            string2 = ((QuickBooksCardTokenResponse)tokenResponse2).getValue();
        }
        String tokenValue2 = string2;
        String string3 = String.valueOf(depositAmount);
        String string4 = bookingPaymentRequest.getPaymentData().getCurrency();
        String string5 = tokenValue2;
        PaymentContext paymentContext = bookingPaymentRequest.getPaymentData().getContext();
        if (paymentContext != null) {
            QuickBooksDeviceInfo quickBooksDeviceInfo;
            void context;
            PaymentContext bl = paymentContext;
            String string6 = string5;
            String string7 = string4;
            String string8 = string3;
            boolean bl2 = false;
            boolean bl3 = context.getMobile();
            boolean bl4 = context.isEcommerce();
            PaymentDeviceInfo paymentDeviceInfo = context.getDeviceInfo();
            if (paymentDeviceInfo != null) {
                void di;
                tokenResponse2 = paymentDeviceInfo;
                boolean bl5 = bl4;
                boolean bl6 = bl3;
                boolean bl7 = false;
                QuickBooksDeviceInfo quickBooksDeviceInfo2 = new QuickBooksDeviceInfo(di.getIpAddress(), di.getDeviceId(), di.getType(), di.getMacAddress(), di.getLatitude(), di.getLongitude(), di.getPhoneNumber());
                bl3 = bl6;
                bl4 = bl5;
                quickBooksDeviceInfo = quickBooksDeviceInfo2;
            } else {
                quickBooksDeviceInfo = null;
            }
            QuickBooksDeviceInfo quickBooksDeviceInfo3 = quickBooksDeviceInfo;
            boolean bl8 = bl4;
            boolean bl9 = bl3;
            QuickBooksContext quickBooksContext2 = new QuickBooksContext(bl9, bl8, quickBooksDeviceInfo3);
            string3 = string8;
            string4 = string7;
            string5 = string6;
            quickBooksContext = quickBooksContext2;
        } else {
            quickBooksContext = null;
        }
        String string9 = bookingPaymentRequest.getPaymentData().getDescription();
        QuickBooksContext quickBooksContext3 = quickBooksContext;
        String string10 = string5;
        String string11 = string4;
        String string12 = string3;
        QuickBooksChargeRequest chargeRequest = new QuickBooksChargeRequest(string12, string11, string10, quickBooksContext3, string9);
        Object[] bl = new Object[]{realmId, depositAmount, bookingPaymentRequest.getPaymentData().getCurrency()};
        this.logger.info("Initiating QuickBooks charge: realmId={}, amount={}, currency={}", bl);
        try {
            $this$createBookingWithPayment_u24lambda_u247 = (QuickBooksChargeResult)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksChargeResult>, Object>(this, (String)realmId, chargeRequest, null){
                int label;
                final /* synthetic */ BookingService this$0;
                final /* synthetic */ String $realmId;
                final /* synthetic */ QuickBooksChargeRequest $chargeRequest;
                {
                    this.this$0 = $receiver;
                    this.$realmId = $realmId;
                    this.$chargeRequest = $chargeRequest;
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
                            Object object3 = BookingService.access$getQuickBooksService$p(this.this$0).createCharge(this.$realmId, this.$chargeRequest, (Continuation<? super QuickBooksChargeResult>)((Continuation)this));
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
                public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super QuickBooksChargeResult> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
        }
        catch (Exception e) {
            try {
                User user4 = user;
                this.paymentFailureRepository.save(new PaymentFailure(null, null, (String)realmId, user4 != null ? user4.getId() : null, bookingPaymentRequest.getBookingData().getSelectedDate().toString(), bookingPaymentRequest.getBookingData().getNumberOfGuests(), String.valueOf(depositAmount), FailureReason.CHARGE_FAILED, false, e.getMessage(), null, null, 3073, null));
            }
            catch (Exception saveErr) {
                this.logger.warn("Failed to persist payment failure record: " + saveErr.getMessage());
            }
            throw new PaymentFailedException("Payment charge failed: " + e.getMessage(), e);
        }
        Object chargeResult2 = $this$createBookingWithPayment_u24lambda_u247;
        String chargeId = ((QuickBooksChargeResult)chargeResult2).getCharge().getId();
        String chargeStatus = ((QuickBooksChargeResult)chargeResult2).getCharge().getStatus();
        if (!Intrinsics.areEqual((Object)chargeStatus, (Object)"CAPTURED")) {
            this.logger.error("Charge " + chargeId + " has unexpected status: " + chargeStatus);
            try {
                this.attemptAutoReversal((String)realmId, chargeId, String.valueOf(depositAmount));
            }
            catch (Exception e) {
                this.logger.warn("Auto-reversal failed for uncaptured charge " + chargeId + ": " + e.getMessage());
            }
            throw new PaymentFailedException("Payment was not captured (status: " + chargeStatus + "). Please try again.", null, 2, null);
        }
        Object[] e = new Object[]{chargeId, chargeStatus, depositAmount};
        this.logger.info("Charge successful: chargeId={}, status={}, amount={}", e);
        try {
            PaymentResponse paymentResponse = new PaymentResponse(((QuickBooksChargeResult)chargeResult2).getCharge().getId(), Double.parseDouble(((QuickBooksChargeResult)chargeResult2).getCharge().getAmount()), ((QuickBooksChargeResult)chargeResult2).getCharge().getCurrency(), ((QuickBooksChargeResult)chargeResult2).getCharge().getStatus(), ((QuickBooksChargeResult)chargeResult2).getCharge().getDescription(), ((QuickBooksChargeResult)chargeResult2).getCharge().getCreated(), ((QuickBooksChargeResult)chargeResult2).getIntuitTid());
            String confirmationNumber = this.generateConfirmationNumber();
            Booking booking = (Booking)this.transactionTemplate.execute(arg_0 -> BookingService.createBookingWithPayment$lambda$10(this, selectedDate, bookingPaymentRequest, holdId, user, packageType2, depositAmount, totalAmount, paymentResponse, (QuickBooksChargeResult)chargeResult2, (String)realmId, confirmationNumber, userId, arg_0));
            if (booking == null) {
                throw new RuntimeException("Transaction returned null unexpectedly");
            }
            Booking savedBooking = booking;
            this.logger.info("Booking created successfully with ID: " + savedBooking.getId() + ", confirmation number: " + confirmationNumber);
            BuildersKt.launch$default((CoroutineScope)this.backgroundScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(bookingPaymentRequest, this, (String)realmId, depositAmount, totalAmount, (QuickBooksChargeResult)chargeResult2, savedBooking, null){
                Object L$0;
                int label;
                final /* synthetic */ BookingPaymentRequest $bookingPaymentRequest;
                final /* synthetic */ BookingService this$0;
                final /* synthetic */ String $realmId;
                final /* synthetic */ double $depositAmount;
                final /* synthetic */ double $totalAmount;
                final /* synthetic */ QuickBooksChargeResult $chargeResult;
                final /* synthetic */ Booking $savedBooking;
                {
                    this.$bookingPaymentRequest = $bookingPaymentRequest;
                    this.this$0 = $receiver;
                    this.$realmId = $realmId;
                    this.$depositAmount = $depositAmount;
                    this.$totalAmount = $totalAmount;
                    this.$chargeResult = $chargeResult;
                    this.$savedBooking = $savedBooking;
                    super(2, $completion);
                }

                /*
                 * Exception decompiling
                 */
                @Nullable
                public final Object invokeSuspend(@NotNull Object var1_1) {
                    /*
                     * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                     * 
                     * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                     *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                     *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                     *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                     *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                     *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                     *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                     *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                     *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                     *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                     *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                     *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                     *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                     *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                     *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                     *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                     *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredExpressionStatement.dump(StructuredExpressionStatement.java:29)
                     *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                     *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                     *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                     *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredTry.dump(StructuredTry.java:79)
                     *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                     *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                     *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                     *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                     *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                     *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                     *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                     *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                     *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                     *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                     *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                     *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                     *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                     *     at org.benf.cfr.reader.Main.main(Main.java:54)
                     */
                    throw new IllegalStateException("Decompilation failed");
                }

                @NotNull
                public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                }

                @Nullable
                public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)3, null);
            Long l2 = savedBooking.getId();
            Intrinsics.checkNotNull((Object)l2);
            return new BookingPaymentResponse(l2, paymentResponse, confirmationNumber);
        }
        catch (Exception e2) {
            this.logger.error("Post-charge failure encountered; attempting automatic reversal for charge " + chargeId + ": " + e2.getMessage(), (Throwable)e2);
            boolean reversed = false;
            try {
                reversed = this.attemptAutoReversal((String)realmId, chargeId, String.valueOf(depositAmount));
            }
            catch (Exception reversalError) {
                this.logger.error("Automatic reversal attempt failed for charge " + chargeId + ": " + reversalError.getMessage(), (Throwable)reversalError);
            }
            try {
                User user5 = user;
                this.paymentFailureRepository.save(new PaymentFailure(null, chargeId, (String)realmId, user5 != null ? user5.getId() : null, bookingPaymentRequest.getBookingData().getSelectedDate().toString(), bookingPaymentRequest.getBookingData().getNumberOfGuests(), String.valueOf(depositAmount), reversed ? FailureReason.REVERSAL_NEEDED : FailureReason.REVERSAL_FAILED, !reversed, e2.getMessage(), null, null, 3073, null));
            }
            catch (Exception saveErr) {
                this.logger.warn("Failed to persist payment failure record: " + saveErr.getMessage());
            }
            if (holdId != null) {
                try {
                    this.cancelHold(holdId, userId);
                }
                catch (Exception holdErr) {
                    this.logger.warn("Failed to cancel hold " + holdId + " after failure: " + holdErr.getMessage());
                }
            }
            Object msg = reversed ? "Booking creation failed after payment. Your charge was automatically reversed." : "Booking creation failed after payment and automatic reversal did not complete. Please contact support with payment ID " + chargeId + ".";
            throw new RuntimeException((String)msg, e2);
        }
    }

    public static /* synthetic */ BookingPaymentResponse createBookingWithPayment$default(BookingService bookingService, BookingPaymentRequest bookingPaymentRequest, Long l, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBookingWithPayment");
        }
        if ((n & 2) != 0) {
            l = null;
        }
        return bookingService.createBookingWithPayment(bookingPaymentRequest, l);
    }

    @Nullable
    public BookingResponse getBooking(long bookingId) {
        Booking booking = this.bookingRepository.findById(bookingId).orElse(null);
        if (booking == null) {
            return null;
        }
        Booking booking2 = booking;
        return this.toBookingResponse(booking2);
    }

    @Nullable
    public BookingResponse getBookingByConfirmationNumber(@NotNull String confirmationNumber) {
        Intrinsics.checkNotNullParameter((Object)confirmationNumber, (String)"confirmationNumber");
        Booking booking = this.bookingRepository.findByConfirmationNumber(confirmationNumber);
        if (booking == null) {
            return null;
        }
        Booking booking2 = booking;
        return this.toBookingResponse(booking2);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public List<BookingResponse> getUserBookings(long userId) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = this.bookingRepository.findByUserId(userId);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Booking booking = (Booking)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toBookingResponse((Booking)it));
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public List<BookingResponse> getBookingsByDate(@NotNull LocalDate date) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        Iterable $this$map$iv = this.bookingRepository.findBookingsByDate(date);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Booking booking = (Booking)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toBookingResponse((Booking)it));
        }
        return (List)destination$iv$iv;
    }

    @NotNull
    public Map<String, Object> checkAvailability(@NotNull LocalDate date) {
        DateOverride dateOverride;
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        int existingBookedGuests = this.bookingRepository.sumGuestsByDate(date);
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        int activeHoldGuests = this.bookingHoldRepository.sumActiveGuestHoldsByDate(date, localDateTime);
        int maxCapacityValue = this.getEffectiveMaxCapacityForDate(date);
        try {
            dateOverride = this.dateOverrideRepository.findById(date).orElse(null);
        }
        catch (Exception exception) {
            dateOverride = null;
        }
        DateOverride override = dateOverride;
        int maxDummyAllowed = maxCapacityValue > 0 ? maxCapacityValue : 0;
        Object object = override;
        int rawDummy = object != null && (object = ((DateOverride)object).getDummyBookedSlots()) != null ? (Integer)object : 0;
        int dummyBooked = RangesKt.coerceAtMost((int)RangesKt.coerceAtLeast((int)rawDummy, (int)0), (int)maxDummyAllowed);
        int availableSpotsRaw = maxCapacityValue - existingBookedGuests - activeHoldGuests - dummyBooked;
        int availableSpots = availableSpotsRaw < 0 ? 0 : availableSpotsRaw;
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"date", (Object)date.toString()), TuplesKt.to((Object)"existingBookings", (Object)existingBookedGuests), TuplesKt.to((Object)"maxCapacity", (Object)maxCapacityValue), TuplesKt.to((Object)"availableSpots", (Object)availableSpots), TuplesKt.to((Object)"isAvailable", (Object)(availableSpots > 0 ? 1 : 0))};
        return MapsKt.mapOf((Pair[])pairArray);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public Map<String, Integer> getAllBookedDates() {
        void $this$associateTo$iv$iv;
        LocalDate startDate = LocalDate.now().plusDays(1L);
        LocalDate endDate = LocalDate.of(2026, 9, 5);
        Intrinsics.checkNotNull((Object)startDate);
        Intrinsics.checkNotNull((Object)endDate);
        Iterable $this$associate$iv = this.bookingRepository.sumGuestsByDateRange(startDate, endDate);
        boolean $i$f$associate = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        Iterable iterable = $this$associate$iv;
        Map map = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateTo = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv) {
            Map map2 = map;
            Object[] row = (Object[])element$iv$iv;
            boolean bl = false;
            Object object = row[0];
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type java.time.LocalDate");
            LocalDate date = (LocalDate)object;
            Object object2 = row[1];
            Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.Number");
            int guests = ((Number)object2).intValue();
            Pair pair = TuplesKt.to((Object)date.toString(), (Object)guests);
            map2.put(pair.getFirst(), pair.getSecond());
        }
        Map $this$filterValues$iv = map;
        boolean $i$f$filterValues = false;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry : $this$filterValues$iv.entrySet()) {
            int it = ((Number)entry.getValue()).intValue();
            boolean bl = false;
            if (!(it > 0)) continue;
            result$iv.put(entry.getKey(), entry.getValue());
        }
        return result$iv;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public Map<String, Map<String, Object>> getAvailabilityForDateRange(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        void $this$associateTo$iv$iv;
        void $this$associate$iv;
        Object row;
        void $this$associateTo$iv$iv2;
        void $this$associate$iv2;
        void $this$associateByTo$iv$iv;
        void $this$associateBy$iv;
        Intrinsics.checkNotNullParameter((Object)startDate, (String)"startDate");
        Intrinsics.checkNotNullParameter((Object)endDate, (String)"endDate");
        Map availability = new LinkedHashMap();
        int defaultMaxCapacityValue = this.getMaxCapacity();
        LocalDateTime now = LocalDateTime.now();
        Iterable iterable = this.dateOverrideRepository.findAllByOverrideDateBetween(startDate, endDate);
        boolean $i$f$associateBy22 = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
        void var10_11 = $this$associateBy$iv;
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv : $this$associateByTo$iv$iv) {
            void it;
            DateOverride dateOverride = (DateOverride)element$iv$iv;
            Map map = destination$iv$iv;
            boolean bl = false;
            map.put(it.getOverrideDate(), element$iv$iv);
        }
        Map overrides = destination$iv$iv;
        Iterable $i$f$associateBy22 = this.bookingRepository.sumGuestsByDateRange(startDate, endDate);
        boolean $i$f$associate22 = false;
        int capacity$iv2 = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv2, (int)10)), (int)16);
        destination$iv$iv = $this$associate$iv2;
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
        boolean $i$f$associateTo = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv2) {
            Map bl = destination$iv$iv2;
            row = (Pair)element$iv$iv;
            boolean bl2 = false;
            Object object = row[0];
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type java.time.LocalDate");
            LocalDate localDate = (LocalDate)object;
            Object object2 = row[1];
            Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.Number");
            row = TuplesKt.to((Object)localDate, (Object)((Number)object2).intValue());
            bl.put(row.getFirst(), row.getSecond());
        }
        Map guestsByDate = destination$iv$iv2;
        Intrinsics.checkNotNull((Object)now);
        Iterable $i$f$associate22 = this.bookingHoldRepository.sumActiveGuestHoldsByDateRange(startDate, endDate, now);
        boolean $i$f$associate = false;
        int capacity$iv3 = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        destination$iv$iv2 = $this$associate$iv;
        Map destination$iv$iv3 = new LinkedHashMap(capacity$iv3);
        boolean $i$f$associateTo2 = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv) {
            row = destination$iv$iv3;
            Pair row2 = (Pair)element$iv$iv;
            boolean bl = false;
            Object object = row2[0];
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type java.time.LocalDate");
            LocalDate localDate = (LocalDate)object;
            Object object3 = row2[1];
            Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.Number");
            row2 = TuplesKt.to((Object)localDate, (Object)((Number)object3).intValue());
            row.put(row2.getFirst(), row2.getSecond());
        }
        Map holdsByDate = destination$iv$iv3;
        LocalDate currentDate = startDate;
        while (!currentDate.isAfter(endDate)) {
            int n;
            DateOverride override;
            Integer n2 = (Integer)guestsByDate.get(currentDate);
            int existingBookedGuests = n2 != null ? n2 : 0;
            Integer n3 = (Integer)holdsByDate.get(currentDate);
            int activeHoldGuests = n3 != null ? n3 : 0;
            DateOverride dateOverride = override = (DateOverride)overrides.get(currentDate);
            boolean isClosed = dateOverride != null ? Intrinsics.areEqual((Object)dateOverride.isClosed(), (Object)true) : false;
            if (isClosed) {
                n = 0;
            } else {
                DateOverride dateOverride2 = override;
                n = (dateOverride2 != null ? dateOverride2.getMaxCapacity() : null) != null ? override.getMaxCapacity() : defaultMaxCapacityValue;
            }
            int effectiveMaxCapacity = n;
            int maxDummyAllowed = effectiveMaxCapacity > 0 ? effectiveMaxCapacity : 0;
            Object object = override;
            int rawDummy = object != null && (object = ((DateOverride)object).getDummyBookedSlots()) != null ? (Integer)object : 0;
            int dummyBooked = RangesKt.coerceAtMost((int)RangesKt.coerceAtLeast((int)rawDummy, (int)0), (int)maxDummyAllowed);
            int availableSpotsRaw = effectiveMaxCapacity - existingBookedGuests - activeHoldGuests - dummyBooked;
            int availableSpots = availableSpotsRaw < 0 ? 0 : availableSpotsRaw;
            Object object4 = new Pair[]{TuplesKt.to((Object)"existingBookings", (Object)existingBookedGuests), TuplesKt.to((Object)"maxCapacity", (Object)effectiveMaxCapacity), TuplesKt.to((Object)"availableSpots", (Object)availableSpots), TuplesKt.to((Object)"isAvailable", (Object)(!isClosed && availableSpots > 0 ? 1 : 0)), TuplesKt.to((Object)"isAtCapacity", (Object)(effectiveMaxCapacity <= 0 || existingBookedGuests + activeHoldGuests + dummyBooked >= effectiveMaxCapacity ? 1 : 0))};
            Map dayInfo = MapsKt.mutableMapOf((Pair[])object4);
            if (override != null) {
                BigDecimal it;
                if (override.getStandardPrice() != null) {
                    boolean bl = false;
                    dayInfo.put("standardPrice", it);
                }
                if (override.getTrophyPrice() != null) {
                    boolean bl = false;
                    dayInfo.put("trophyPrice", it);
                }
                Boolean bl = override.isClosed();
                if (bl != null) {
                    boolean it2 = bl;
                    boolean bl3 = false;
                    Boolean bl4 = it2;
                    dayInfo.put("isClosed", bl4);
                }
                Integer n4 = dummyBooked;
                dayInfo.put("dummyBookedSlots", n4);
                dayInfo.put("hasOverride", true);
            } else {
                dayInfo.put("hasOverride", false);
            }
            object4 = availability;
            String string = currentDate.toString();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
            object4.put(string, dayInfo);
            Intrinsics.checkNotNullExpressionValue((Object)currentDate.plusDays(1L), (String)"plusDays(...)");
        }
        return availability;
    }

    @NotNull
    public Map<String, Object> getBookingConfig() {
        Pair[] pairArray = new Pair[8];
        pairArray[0] = TuplesKt.to((Object)"maxCapacity", (Object)this.getMaxCapacity());
        pairArray[1] = TuplesKt.to((Object)"depositPerGuest", (Object)this.getDepositPerGuest());
        pairArray[2] = TuplesKt.to((Object)"standardPackagePrice", (Object)this.getStandardPackagePrice());
        pairArray[3] = TuplesKt.to((Object)"trophyPackagePrice", (Object)this.getTrophyPackagePrice());
        pairArray[4] = TuplesKt.to((Object)"seasonStart", (Object)"2026-05-16");
        pairArray[5] = TuplesKt.to((Object)"seasonEnd", (Object)"2026-09-05");
        Object[] objectArray = new Integer[]{0, 3};
        pairArray[6] = TuplesKt.to((Object)"closedDays", (Object)CollectionsKt.listOf((Object[])objectArray));
        pairArray[7] = TuplesKt.to((Object)"holdDurationMinutes", (Object)this.getHoldDurationMinutes());
        return MapsKt.mapOf((Pair[])pairArray);
    }

    @Transactional
    @NotNull
    public Pair<Long, LocalDateTime> createHold(@NotNull LocalDate selectedDate, int numberOfGuests, @Nullable Long userId) {
        User user;
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        LocalDateTime now = LocalDateTime.now();
        if (this.bookingDateLockRepository.lockByDate(selectedDate) == null) {
            try {
                this.bookingDateLockRepository.save(new BookingDateLock(null, selectedDate, null, null, 13, null));
            }
            catch (DataIntegrityViolationException dataIntegrityViolationException) {
                // empty catch block
            }
            this.bookingDateLockRepository.lockByDate(selectedDate);
        }
        this.validateBookingAvailability(selectedDate, numberOfGuests, null);
        long durationMins = this.getHoldDurationMinutes();
        LocalDateTime expiresAt = now.plusMinutes(durationMins);
        Long l = userId;
        if (l != null) {
            long it = ((Number)l).longValue();
            boolean bl = false;
            v1 = this.userRepository.findById(it).orElse(null);
        } else {
            v1 = user = null;
        }
        if (userId != null) {
            long l2 = userId;
            Intrinsics.checkNotNull((Object)now);
            List<BookingHold> activeExisting = this.bookingHoldRepository.findActiveByUserAndDate(l2, selectedDate, now);
            Iterable $this$forEach$iv = activeExisting;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                BookingHold existing = (BookingHold)element$iv;
                boolean bl = false;
                BookingHold updated = BookingHold.copy$default(existing, null, null, null, 0, BookingHoldStatus.CANCELLED, null, null, now, 111, null);
                this.bookingHoldRepository.save(updated);
            }
        }
        Intrinsics.checkNotNull((Object)expiresAt);
        Intrinsics.checkNotNull((Object)now);
        BookingHold hold = new BookingHold(null, user, selectedDate, numberOfGuests, BookingHoldStatus.ACTIVE, expiresAt, now, now, 1, null);
        Object object = this.bookingHoldRepository.save(hold);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        BookingHold saved = (BookingHold)object;
        Long l3 = saved.getId();
        Intrinsics.checkNotNull((Object)l3);
        return TuplesKt.to((Object)l3, (Object)expiresAt);
    }

    @Transactional
    public boolean cancelHold(long holdId, @Nullable Long userId) {
        LocalDateTime now = LocalDateTime.now();
        BookingHold bookingHold = this.bookingHoldRepository.findById(holdId).orElse(null);
        if (bookingHold == null) {
            return false;
        }
        BookingHold hold = bookingHold;
        if (hold.getStatus() != BookingHoldStatus.ACTIVE || hold.getExpiresAt().isBefore(now)) {
            return false;
        }
        if (userId != null) {
            User user = hold.getUser();
            if (!Intrinsics.areEqual((Object)(user != null ? user.getId() : null), (Object)userId)) {
                throw new RuntimeException("You can only cancel your own hold");
            }
        }
        Intrinsics.checkNotNull((Object)now);
        BookingHold updated = BookingHold.copy$default(hold, null, null, null, 0, BookingHoldStatus.CANCELLED, null, null, now, 111, null);
        this.bookingHoldRepository.save(updated);
        return true;
    }

    @Transactional
    @NotNull
    public BookingHold consumeHold(long holdId, @NotNull LocalDate selectedDate, int numberOfGuests, @Nullable Long userId) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        LocalDateTime now = LocalDateTime.now();
        Intrinsics.checkNotNull((Object)now);
        BookingHold bookingHold = this.bookingHoldRepository.findActiveById(holdId, now);
        if (bookingHold == null) {
            throw new RuntimeException("Hold is not active or has expired");
        }
        BookingHold hold = bookingHold;
        if (!Intrinsics.areEqual((Object)hold.getSelectedDate(), (Object)selectedDate) || hold.getNumberOfGuests() != numberOfGuests) {
            throw new RuntimeException("Hold does not match booking details");
        }
        if (userId != null) {
            User user = hold.getUser();
            if (!Intrinsics.areEqual((Object)(user != null ? user.getId() : null), (Object)userId)) {
                throw new RuntimeException("Hold does not belong to the current user");
            }
        }
        BookingHold updated = BookingHold.copy$default(hold, null, null, null, 0, BookingHoldStatus.CONSUMED, null, null, now, 111, null);
        Object object = this.bookingHoldRepository.save(updated);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        return (BookingHold)object;
    }

    @NotNull
    public CheckAvailabilityResponse checkAvailability(@NotNull LocalDate date, int numberOfGuests, @Nullable Long excludeHoldId) {
        DateOverride excludeHoldGuests2;
        int n;
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        int existingBookedGuests = this.bookingRepository.sumGuestsByDate(date);
        if (excludeHoldId != null) {
            BookingHold excludeHold;
            LocalDateTime localDateTime = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
            int allActiveHolds = this.bookingHoldRepository.sumActiveGuestHoldsByDate(date, localDateTime);
            long l = excludeHoldId;
            LocalDateTime localDateTime2 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime2, (String)"now(...)");
            BookingHold bookingHold = excludeHold = this.bookingHoldRepository.findActiveById(l, localDateTime2);
            int excludeHoldGuests2 = bookingHold != null ? bookingHold.getNumberOfGuests() : 0;
            this.logger.info("Availability check for " + date + ": excluding hold " + excludeHoldId + " with " + excludeHoldGuests2 + " guests from total active holds " + allActiveHolds);
            n = allActiveHolds - excludeHoldGuests2;
        } else {
            LocalDateTime localDateTime = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
            n = this.bookingHoldRepository.sumActiveGuestHoldsByDate(date, localDateTime);
        }
        int activeHoldGuests = n;
        int maxCapacityValue = this.getEffectiveMaxCapacityForDate(date);
        try {
            excludeHoldGuests2 = this.dateOverrideRepository.findById(date).orElse(null);
        }
        catch (Exception exception) {
            excludeHoldGuests2 = null;
        }
        DateOverride override = excludeHoldGuests2;
        int maxDummyAllowed = maxCapacityValue > 0 ? maxCapacityValue : 0;
        Object object = override;
        int rawDummy = object != null && (object = ((DateOverride)object).getDummyBookedSlots()) != null ? (Integer)object : 0;
        int dummyBooked = RangesKt.coerceAtMost((int)RangesKt.coerceAtLeast((int)rawDummy, (int)0), (int)maxDummyAllowed);
        int remainingRaw = maxCapacityValue - existingBookedGuests - activeHoldGuests - dummyBooked;
        int remaining = remainingRaw < 0 ? 0 : remainingRaw;
        boolean available = numberOfGuests <= remaining;
        String message = available ? "Slots are available for your booking" : "Not enough availability for " + numberOfGuests + " guests on " + date + ". Only " + remaining + " spots remaining.";
        this.logger.info("Availability check for " + date + ": maxCapacity=" + maxCapacityValue + ", existingBookings=" + existingBookedGuests + ", activeHolds=" + activeHoldGuests + ", remaining=" + remaining + ", requested=" + numberOfGuests + ", available=" + available);
        return new CheckAvailabilityResponse(available, remaining, maxCapacityValue, existingBookedGuests, activeHoldGuests, message);
    }

    public static /* synthetic */ CheckAvailabilityResponse checkAvailability$default(BookingService bookingService, LocalDate localDate, int n, Long l, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkAvailability");
        }
        if ((n2 & 4) != 0) {
            l = null;
        }
        return bookingService.checkAvailability(localDate, n, l);
    }

    private void validateBookingAvailability(LocalDate date, int numberOfGuests, Long excludeHoldId) {
        CheckAvailabilityResponse availability = this.checkAvailability(date, numberOfGuests, excludeHoldId);
        if (!availability.getAvailable()) {
            throw new RuntimeException(availability.getMessage());
        }
    }

    static /* synthetic */ void validateBookingAvailability$default(BookingService bookingService, LocalDate localDate, int n, Long l, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validateBookingAvailability");
        }
        if ((n2 & 4) != 0) {
            l = null;
        }
        bookingService.validateBookingAvailability(localDate, n, l);
    }

    private String generateConfirmationNumber() {
        long timestamp = System.currentTimeMillis();
        int random = new Random().nextInt(1000);
        String string = "%03d";
        Object[] objectArray = new Object[]{random};
        String string2 = String.format(string, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"format(...)");
        return "JB" + timestamp + string2;
    }

    @NotNull
    public BookingResponse updateBookingStatus(long bookingId, @NotNull String newStatus, long userId) {
        BookingStatus bookingStatus;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)newStatus, (String)"newStatus");
        Booking booking = this.bookingRepository.findById(bookingId).orElse(null);
        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }
        Booking booking2 = booking;
        User user = booking2.getUser();
        if (user != null) {
            Long l = user.getId();
            long l2 = userId;
            bl = l != null && l == l2;
        } else {
            bl = false;
        }
        if (!bl) {
            throw new RuntimeException("You can only update your own bookings");
        }
        try {
            String string = newStatus.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
            bookingStatus = BookingStatus.valueOf(string);
        }
        catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid status: " + newStatus);
        }
        BookingStatus validStatus = bookingStatus;
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        Booking updatedBooking = Booking.copy$default(booking2, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, validStatus, null, localDateTime, false, false, false, null, null, null, null, null, null, -671088641, 127, null);
        Object object = this.bookingRepository.save(updatedBooking);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        Booking savedBooking = (Booking)object;
        return this.toBookingResponse(savedBooking);
    }

    public void deleteBooking(long bookingId, long userId) {
        boolean bl;
        Booking booking = this.bookingRepository.findById(bookingId).orElse(null);
        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }
        Booking booking2 = booking;
        User user = booking2.getUser();
        if (user != null) {
            Long l = user.getId();
            long l2 = userId;
            bl = l != null && l == l2;
        } else {
            bl = false;
        }
        if (!bl) {
            throw new RuntimeException("You can only delete your own bookings");
        }
        if (booking2.getStatus() == BookingStatus.CONFIRMED || booking2.getStatus() == BookingStatus.COMPLETED) {
            throw new RuntimeException("Cannot delete confirmed or completed bookings");
        }
        this.bookingRepository.delete(booking2);
    }

    @NotNull
    public RescheduleEligibilityResponse checkRescheduleEligibility(long bookingId, long userId) {
        LocalDate bookingDate;
        boolean bl;
        Booking booking = this.bookingRepository.findById(bookingId).orElse(null);
        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }
        Booking booking2 = booking;
        User user = booking2.getUser();
        if (user != null) {
            Long l = user.getId();
            long l2 = userId;
            bl = l != null && l == l2;
        } else {
            bl = false;
        }
        if (!bl) {
            throw new RuntimeException("You can only reschedule your own bookings");
        }
        if (booking2.getStatus() != BookingStatus.CONFIRMED) {
            LocalDate localDate = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDate, (String)"now(...)");
            return new RescheduleEligibilityResponse(false, localDate, booking2.getSelectedDate(), 0L, "Only confirmed bookings can be rescheduled");
        }
        LocalDate currentDate = LocalDate.now();
        long daysUntilBooking = ChronoUnit.DAYS.between(currentDate, bookingDate = booking2.getSelectedDate());
        if (daysUntilBooking < 10L) {
            Intrinsics.checkNotNull((Object)currentDate);
            return new RescheduleEligibilityResponse(false, currentDate, bookingDate, daysUntilBooking, "Bookings can only be rescheduled if they are at least 10 days away. Your booking is in " + daysUntilBooking + " days.");
        }
        Intrinsics.checkNotNull((Object)currentDate);
        return new RescheduleEligibilityResponse(true, currentDate, bookingDate, daysUntilBooking, "Your booking is eligible for rescheduling. You can reschedule to any available date.");
    }

    @Transactional
    @NotNull
    public RescheduleResponse rescheduleBooking(long bookingId, @NotNull RescheduleRequest rescheduleRequest, long userId) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)rescheduleRequest, (String)"rescheduleRequest");
        Booking booking = this.bookingRepository.findById(bookingId).orElse(null);
        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }
        Booking booking2 = booking;
        User user = booking2.getUser();
        if (user != null) {
            Long l = user.getId();
            long l2 = userId;
            bl = l != null && l == l2;
        } else {
            bl = false;
        }
        if (!bl) {
            throw new RuntimeException("You can only reschedule your own bookings");
        }
        RescheduleEligibilityResponse eligibility = this.checkRescheduleEligibility(bookingId, userId);
        if (!eligibility.getCanReschedule()) {
            throw new RuntimeException(eligibility.getMessage());
        }
        if (booking2.getStatus() != BookingStatus.CONFIRMED) {
            throw new RuntimeException("Only confirmed bookings can be rescheduled");
        }
        LocalDate oldDate = booking2.getSelectedDate();
        LocalDate newDate = rescheduleRequest.getNewSelectedDate();
        int newNumberOfGuests = booking2.getNumberOfGuests();
        this.validateBookingAvailability(newDate, newNumberOfGuests, null);
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        Booking updatedBooking = Booking.copy$default(booking2, null, null, newDate, newNumberOfGuests, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, localDateTime, false, false, false, null, null, null, null, null, null, -536870925, 127, null);
        Object object = this.bookingRepository.save(updatedBooking);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        Booking savedBooking = (Booking)object;
        this.logger.info("Booking " + bookingId + " rescheduled from " + oldDate + " to " + newDate + " for " + newNumberOfGuests + " guests");
        BuildersKt.launch$default((CoroutineScope)this.backgroundScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, savedBooking, oldDate, null){
            int label;
            final /* synthetic */ BookingService this$0;
            final /* synthetic */ Booking $savedBooking;
            final /* synthetic */ LocalDate $oldDate;
            {
                this.this$0 = $receiver;
                this.$savedBooking = $savedBooking;
                this.$oldDate = $oldDate;
                super(2, $completion);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        try {
                            BookingService.access$getEmailService$p(this.this$0).sendRescheduleConfirmation(this.$savedBooking, this.$oldDate);
                            BookingService.access$getLogger$p(this.this$0).info("Reschedule confirmation email sent for booking ID: " + this.$savedBooking.getId());
                        }
                        catch (Exception e) {
                            BookingService.access$getLogger$p(this.this$0).error("Failed to send reschedule confirmation email", (Throwable)e);
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        Long l = savedBooking.getId();
        Intrinsics.checkNotNull((Object)l);
        long l3 = l;
        String string = savedBooking.getConfirmationNumber();
        Intrinsics.checkNotNull((Object)string);
        return new RescheduleResponse(l3, oldDate, newDate, newNumberOfGuests, string, "Booking successfully rescheduled from " + oldDate + " to " + newDate);
    }

    private BookingResponse toBookingResponse(Booking $this$toBookingResponse) {
        Long l = $this$toBookingResponse.getId();
        Intrinsics.checkNotNull((Object)l);
        long l2 = l;
        LocalDate localDate = $this$toBookingResponse.getSelectedDate();
        int n = $this$toBookingResponse.getNumberOfGuests();
        String string = $this$toBookingResponse.getPackageType().name();
        String string2 = $this$toBookingResponse.getFirstName();
        String string3 = $this$toBookingResponse.getLastName();
        String string4 = $this$toBookingResponse.getAddressLine1();
        String string5 = $this$toBookingResponse.getAddressLine2();
        String string6 = $this$toBookingResponse.getCity();
        String string7 = $this$toBookingResponse.getState();
        String string8 = $this$toBookingResponse.getCountry();
        String string9 = $this$toBookingResponse.getEmail();
        String string10 = $this$toBookingResponse.getPhone();
        BigDecimal bigDecimal = $this$toBookingResponse.getDepositAmount();
        BigDecimal bigDecimal2 = $this$toBookingResponse.getTotalAmount();
        String string11 = $this$toBookingResponse.getPaymentId();
        String string12 = $this$toBookingResponse.getConfirmationNumber();
        String string13 = $this$toBookingResponse.getInvoiceId();
        String string14 = $this$toBookingResponse.getStatus().name();
        String string15 = $this$toBookingResponse.getCreatedAt().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string15, (String)"toString(...)");
        String string16 = $this$toBookingResponse.getUpdatedAt().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string16, (String)"toString(...)");
        return new BookingResponse(l2, localDate, n, string, string2, string3, string4, string5, string6, string7, string8, string9, string10, bigDecimal, bigDecimal2, string11, string12, string13, string14, string15, string16);
    }

    private static final RuntimeException refundBookingForUser$lambda$3() {
        return new RuntimeException("Booking not found");
    }

    private static final RuntimeException refundBookingAsAdmin$lambda$4() {
        return new RuntimeException("Booking not found");
    }

    private static final RuntimeException voidBookingPaymentAsAdmin$lambda$5() {
        return new RuntimeException("Booking not found");
    }

    private static final Booking createBookingWithPayment$lambda$10(BookingService this$0, LocalDate $selectedDate, BookingPaymentRequest $bookingPaymentRequest, Long $holdId, User $user, PackageType $packageType, double $depositAmount, double $totalAmount, PaymentResponse $paymentResponse, QuickBooksChargeResult $chargeResult, String $realmId, String $confirmationNumber, Long $userId, TransactionStatus transactionStatus) {
        Intrinsics.checkNotNullParameter((Object)this$0, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)$selectedDate, (String)"$selectedDate");
        Intrinsics.checkNotNullParameter((Object)$bookingPaymentRequest, (String)"$bookingPaymentRequest");
        Intrinsics.checkNotNullParameter((Object)((Object)$packageType), (String)"$packageType");
        Intrinsics.checkNotNullParameter((Object)$paymentResponse, (String)"$paymentResponse");
        Intrinsics.checkNotNullParameter((Object)$chargeResult, (String)"$chargeResult");
        Intrinsics.checkNotNullParameter((Object)$realmId, (String)"$realmId");
        Intrinsics.checkNotNullParameter((Object)$confirmationNumber, (String)"$confirmationNumber");
        Intrinsics.checkNotNullParameter((Object)transactionStatus, (String)"<anonymous parameter 0>");
        BookingDateLock existingLock = this$0.bookingDateLockRepository.lockByDate($selectedDate);
        if (existingLock == null) {
            try {
                this$0.bookingDateLockRepository.save(new BookingDateLock(null, $selectedDate, null, null, 13, null));
            }
            catch (DataIntegrityViolationException dataIntegrityViolationException) {
                // empty catch block
            }
            this$0.bookingDateLockRepository.lockByDate($selectedDate);
        }
        this$0.validateBookingAvailability($selectedDate, $bookingPaymentRequest.getBookingData().getNumberOfGuests(), $holdId);
        LocalDate localDate = $bookingPaymentRequest.getBookingData().getSelectedDate();
        int n = $bookingPaymentRequest.getBookingData().getNumberOfGuests();
        String string = $bookingPaymentRequest.getBookingData().getFirstName();
        String string2 = $bookingPaymentRequest.getBookingData().getLastName();
        String string3 = $bookingPaymentRequest.getBookingData().getAddressLine1();
        String string4 = $bookingPaymentRequest.getBookingData().getAddressLine2();
        String string5 = $bookingPaymentRequest.getBookingData().getCity();
        String string6 = $bookingPaymentRequest.getBookingData().getState();
        String string7 = $bookingPaymentRequest.getBookingData().getCountry();
        String string8 = $bookingPaymentRequest.getBookingData().getEmail();
        String string9 = $bookingPaymentRequest.getBookingData().getPhone();
        BigDecimal bigDecimal = BigDecimal.valueOf($depositAmount);
        Intrinsics.checkNotNullExpressionValue((Object)bigDecimal, (String)"valueOf(...)");
        BigDecimal bigDecimal2 = BigDecimal.valueOf($totalAmount);
        Intrinsics.checkNotNullExpressionValue((Object)bigDecimal2, (String)"valueOf(...)");
        Booking booking = new Booking(null, $user, localDate, n, $packageType, string, string2, string3, string4, string5, string6, string7, string8, string9, bigDecimal, bigDecimal2, $paymentResponse.getId(), "quickbooks", $paymentResponse.getStatus(), $paymentResponse.getCurrency(), BigDecimal.valueOf($paymentResponse.getAmount()), $paymentResponse.getDescription(), $paymentResponse.getCreatedAt(), $chargeResult.getCharge().getUpdated(), $realmId, $confirmationNumber, null, BookingStatus.CONFIRMED, null, null, false, false, false, null, null, null, null, null, null, -201326591, 127, null);
        if ($holdId != null) {
            try {
                this$0.consumeHold($holdId, $bookingPaymentRequest.getBookingData().getSelectedDate(), $bookingPaymentRequest.getBookingData().getNumberOfGuests(), $userId);
            }
            catch (Exception e) {
                this$0.logger.warn("Failed to consume hold " + $holdId + " after payment: " + e.getMessage());
            }
        }
        return (Booking)this$0.bookingRepository.save(booking);
    }

    public static final /* synthetic */ QuickBooksService access$getQuickBooksService$p(BookingService $this) {
        return $this.quickBooksService;
    }

    public static final /* synthetic */ QuickBooksAccountingService access$getQuickBooksAccountingService$p(BookingService $this) {
        return $this.quickBooksAccountingService;
    }

    public static final /* synthetic */ BookingRepository access$getBookingRepository$p(BookingService $this) {
        return $this.bookingRepository;
    }

    public static final /* synthetic */ Logger access$getLogger$p(BookingService $this) {
        return $this.logger;
    }

    public static final /* synthetic */ EmailService access$getEmailService$p(BookingService $this) {
        return $this.emailService;
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[PackageType.values().length];
            try {
                nArray[PackageType.STANDARD.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[PackageType.TROPHY.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

