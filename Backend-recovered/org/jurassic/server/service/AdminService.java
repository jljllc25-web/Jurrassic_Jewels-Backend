/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.data.domain.Page
 *  org.springframework.data.domain.PageRequest
 *  org.springframework.data.domain.Pageable
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package org.jurassic.server.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.AdminBookingDto;
import org.jurassic.server.dto.AdminUserDto;
import org.jurassic.server.dto.EnquiryStats;
import org.jurassic.server.dto.QuickBooksOperationResult;
import org.jurassic.server.entity.Booking;
import org.jurassic.server.entity.BookingStatus;
import org.jurassic.server.entity.PaymentFailure;
import org.jurassic.server.entity.RefundStatus;
import org.jurassic.server.entity.User;
import org.jurassic.server.repository.BookingQueryRepository;
import org.jurassic.server.repository.BookingRepository;
import org.jurassic.server.repository.PaymentFailureRepository;
import org.jurassic.server.repository.UserRepository;
import org.jurassic.server.service.BookingService;
import org.jurassic.server.service.EmailService;
import org.jurassic.server.service.EnquiryService;
import org.jurassic.server.service.QuickBooksService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0017J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0017J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017JP\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010\u001d2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\u001dH\u0017J\u0014\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010+H\u0017J(\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\u0010)\u001a\u0004\u0018\u00010\u001dH\u0017J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0017H\u0017J$\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u001d2\b\u00104\u001a\u0004\u0018\u00010\u001dH\u0017J\u0010\u00105\u001a\u0002002\u0006\u00106\u001a\u000202H\u0016J\u0018\u00107\u001a\u00020\u00182\u0006\u00101\u001a\u0002022\u0006\u0010#\u001a\u00020\u001dH\u0017J\u0018\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u0002022\u0006\u0010:\u001a\u00020;H\u0017J\u0010\u0010<\u001a\u0002002\u0006\u00101\u001a\u000202H\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006="}, d2={"Lorg/jurassic/server/service/AdminService;", "", "userRepository", "Lorg/jurassic/server/repository/UserRepository;", "bookingRepository", "Lorg/jurassic/server/repository/BookingRepository;", "bookingQueryRepository", "Lorg/jurassic/server/repository/BookingQueryRepository;", "enquiryService", "Lorg/jurassic/server/service/EnquiryService;", "bookingService", "Lorg/jurassic/server/service/BookingService;", "paymentFailureRepository", "Lorg/jurassic/server/repository/PaymentFailureRepository;", "quickBooksService", "Lorg/jurassic/server/service/QuickBooksService;", "emailService", "Lorg/jurassic/server/service/EmailService;", "(Lorg/jurassic/server/repository/UserRepository;Lorg/jurassic/server/repository/BookingRepository;Lorg/jurassic/server/repository/BookingQueryRepository;Lorg/jurassic/server/service/EnquiryService;Lorg/jurassic/server/service/BookingService;Lorg/jurassic/server/repository/PaymentFailureRepository;Lorg/jurassic/server/service/QuickBooksService;Lorg/jurassic/server/service/EmailService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "getAllBookings", "", "Lorg/jurassic/server/dto/AdminBookingDto;", "getAllUsers", "Lorg/jurassic/server/dto/AdminUserDto;", "getBookingsByDate", "dateString", "", "getBookingsPaged", "Lorg/springframework/data/domain/Page;", "page", "", "size", "status", "Lorg/jurassic/server/entity/BookingStatus;", "packageType", "dateFrom", "Ljava/time/LocalDate;", "dateTo", "search", "getDashboardStats", "", "getUsersPaged", "listRefundableFailures", "Lorg/jurassic/server/entity/PaymentFailure;", "refundBooking", "Lorg/jurassic/server/dto/QuickBooksOperationResult;", "bookingId", "", "amount", "description", "refundFailure", "failureId", "updateBookingStatus", "updateUserStatus", "userId", "isActive", "", "voidBookingPayment", "server"})
@SourceDebugExtension(value={"SMAP\nAdminService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdminService.kt\norg/jurassic/server/service/AdminService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,246:1\n1549#2:247\n1620#2,3:248\n1549#2:251\n1620#2,3:252\n1549#2:255\n1620#2,3:256\n*S KotlinDebug\n*F\n+ 1 AdminService.kt\norg/jurassic/server/service/AdminService\n*L\n37#1:247\n37#1:248,3\n46#1:251\n46#1:252,3\n56#1:255\n56#1:256,3\n*E\n"})
public class AdminService {
    @NotNull
    private final UserRepository userRepository;
    @NotNull
    private final BookingRepository bookingRepository;
    @NotNull
    private final BookingQueryRepository bookingQueryRepository;
    @NotNull
    private final EnquiryService enquiryService;
    @NotNull
    private final BookingService bookingService;
    @NotNull
    private final PaymentFailureRepository paymentFailureRepository;
    @NotNull
    private final QuickBooksService quickBooksService;
    @NotNull
    private final EmailService emailService;
    private final Logger logger;

    public AdminService(@NotNull UserRepository userRepository, @NotNull BookingRepository bookingRepository, @NotNull BookingQueryRepository bookingQueryRepository, @NotNull EnquiryService enquiryService, @NotNull BookingService bookingService, @NotNull PaymentFailureRepository paymentFailureRepository, @NotNull QuickBooksService quickBooksService, @NotNull EmailService emailService) {
        Intrinsics.checkNotNullParameter((Object)userRepository, (String)"userRepository");
        Intrinsics.checkNotNullParameter((Object)bookingRepository, (String)"bookingRepository");
        Intrinsics.checkNotNullParameter((Object)bookingQueryRepository, (String)"bookingQueryRepository");
        Intrinsics.checkNotNullParameter((Object)enquiryService, (String)"enquiryService");
        Intrinsics.checkNotNullParameter((Object)bookingService, (String)"bookingService");
        Intrinsics.checkNotNullParameter((Object)paymentFailureRepository, (String)"paymentFailureRepository");
        Intrinsics.checkNotNullParameter((Object)quickBooksService, (String)"quickBooksService");
        Intrinsics.checkNotNullParameter((Object)emailService, (String)"emailService");
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
        this.bookingQueryRepository = bookingQueryRepository;
        this.enquiryService = enquiryService;
        this.bookingService = bookingService;
        this.paymentFailureRepository = paymentFailureRepository;
        this.quickBooksService = quickBooksService;
        this.emailService = emailService;
        this.logger = LoggerFactory.getLogger(AdminService.class);
    }

    /*
     * WARNING - void declaration
     */
    @Transactional(readOnly=true)
    @NotNull
    public List<AdminUserDto> getAllUsers() {
        void $this$mapTo$iv$iv;
        List list = this.userRepository.findAll();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"findAll(...)");
        List users = list;
        Iterable $this$map$iv = users;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void user;
            User user2 = (User)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            Long l = user.getId();
            Intrinsics.checkNotNull((Object)l);
            long bookingCount = this.bookingRepository.countByUserId(l);
            Intrinsics.checkNotNull((Object)user);
            collection.add(AdminUserDto.Companion.fromUser((User)user, bookingCount));
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @Transactional(readOnly=true)
    @NotNull
    public List<AdminBookingDto> getAllBookings() {
        void $this$mapTo$iv$iv;
        List list = this.bookingRepository.findAll();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"findAll(...)");
        List bookings = list;
        Iterable $this$map$iv = bookings;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void booking;
            Booking booking2 = (Booking)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            Long l = booking.getId();
            Intrinsics.checkNotNull((Object)l);
            long openQueryCount = this.bookingQueryRepository.countByBookingId(l);
            Intrinsics.checkNotNull((Object)booking);
            collection.add(AdminBookingDto.Companion.fromBooking((Booking)booking, openQueryCount));
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @Transactional(readOnly=true)
    @NotNull
    public List<AdminBookingDto> getBookingsByDate(@NotNull String dateString) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)dateString, (String)"dateString");
        LocalDate date = LocalDate.parse(dateString);
        Intrinsics.checkNotNull((Object)date);
        List<Booking> bookings = this.bookingRepository.findBookingsByDate(date);
        Iterable $this$map$iv = bookings;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void booking;
            Booking booking2 = (Booking)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            Long l = booking.getId();
            Intrinsics.checkNotNull((Object)l);
            long openQueryCount = this.bookingQueryRepository.countByBookingId(l);
            collection.add(AdminBookingDto.Companion.fromBooking((Booking)booking, openQueryCount));
        }
        return (List)destination$iv$iv;
    }

    @Transactional(readOnly=true)
    @NotNull
    public Page<AdminBookingDto> getBookingsPaged(int page, int size, @Nullable BookingStatus status, @Nullable String packageType, @Nullable LocalDate dateFrom, @Nullable LocalDate dateTo, @Nullable String search) {
        PageRequest pageRequest = PageRequest.of((int)page, (int)size);
        Intrinsics.checkNotNullExpressionValue((Object)pageRequest, (String)"of(...)");
        PageRequest pageable = pageRequest;
        Page<Booking> bookingsPage = this.bookingRepository.findBookingsFiltered(status, packageType, dateFrom, dateTo, search, (Pageable)pageable);
        Page page2 = bookingsPage.map(arg_0 -> AdminService.getBookingsPaged$lambda$3((Function1)new Function1<Booking, AdminBookingDto>(this){
            final /* synthetic */ AdminService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final AdminBookingDto invoke(Booking booking) {
                BookingQueryRepository bookingQueryRepository = AdminService.access$getBookingQueryRepository$p(this.this$0);
                Long l = booking.getId();
                Intrinsics.checkNotNull((Object)l);
                long openQueryCount = bookingQueryRepository.countByBookingId(l);
                Intrinsics.checkNotNull((Object)booking);
                return AdminBookingDto.Companion.fromBooking(booking, openQueryCount);
            }
        }, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)page2, (String)"map(...)");
        return page2;
    }

    @Transactional(readOnly=true)
    @NotNull
    public Page<AdminUserDto> getUsersPaged(int page, int size, @Nullable String search) {
        PageRequest pageRequest = PageRequest.of((int)page, (int)size);
        Intrinsics.checkNotNullExpressionValue((Object)pageRequest, (String)"of(...)");
        PageRequest pageable = pageRequest;
        Page<User> usersPage = this.userRepository.findUsersFiltered(search, (Pageable)pageable);
        Page page2 = usersPage.map(arg_0 -> AdminService.getUsersPaged$lambda$4((Function1)new Function1<User, AdminUserDto>(this){
            final /* synthetic */ AdminService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final AdminUserDto invoke(User user) {
                BookingRepository bookingRepository = AdminService.access$getBookingRepository$p(this.this$0);
                Long l = user.getId();
                Intrinsics.checkNotNull((Object)l);
                long bookingCount = bookingRepository.countByUserId(l);
                Intrinsics.checkNotNull((Object)user);
                return AdminUserDto.Companion.fromUser(user, bookingCount);
            }
        }, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)page2, (String)"map(...)");
        return page2;
    }

    @Transactional(readOnly=true)
    @NotNull
    public Map<String, Object> getDashboardStats() {
        long totalUsers = this.userRepository.count();
        long totalBookings = this.bookingRepository.count();
        long activeUsers = this.userRepository.countByIsActiveTrue();
        long pendingBookings = this.bookingRepository.countByStatus(BookingStatus.PENDING);
        long confirmedBookings = this.bookingRepository.countByStatus(BookingStatus.CONFIRMED);
        long completedBookings = this.bookingRepository.countByStatus(BookingStatus.COMPLETED);
        long cancelledBookings = this.bookingRepository.countByStatus(BookingStatus.CANCELLED);
        EnquiryStats enquiryStats = this.enquiryService.getEnquiryStats();
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"totalUsers", (Object)totalUsers), TuplesKt.to((Object)"totalBookings", (Object)totalBookings), TuplesKt.to((Object)"activeUsers", (Object)activeUsers), TuplesKt.to((Object)"pendingBookings", (Object)pendingBookings), TuplesKt.to((Object)"confirmedBookings", (Object)confirmedBookings), TuplesKt.to((Object)"completedBookings", (Object)completedBookings), TuplesKt.to((Object)"cancelledBookings", (Object)cancelledBookings), TuplesKt.to((Object)"totalEnquiries", (Object)enquiryStats.getTotalEnquiries()), TuplesKt.to((Object)"newEnquiries", (Object)enquiryStats.getNewEnquiries()), TuplesKt.to((Object)"inProgressEnquiries", (Object)enquiryStats.getInProgressEnquiries()), TuplesKt.to((Object)"respondedEnquiries", (Object)enquiryStats.getRespondedEnquiries()), TuplesKt.to((Object)"closedEnquiries", (Object)enquiryStats.getClosedEnquiries()), TuplesKt.to((Object)"spamEnquiries", (Object)enquiryStats.getSpamEnquiries())};
        return MapsKt.mapOf((Pair[])pairArray);
    }

    @Transactional
    @NotNull
    public AdminUserDto updateUserStatus(long userId, boolean isActive) {
        User user = (User)this.userRepository.findById(userId).orElseThrow(() -> AdminService.updateUserStatus$lambda$5(userId));
        Intrinsics.checkNotNull((Object)user);
        User updatedUser = User.copy$default(user, null, null, null, null, null, null, null, null, isActive, null, LocalDateTime.now(), null, null, 6911, null);
        Object object = this.userRepository.save(updatedUser);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        User savedUser = (User)object;
        Long l = savedUser.getId();
        Intrinsics.checkNotNull((Object)l);
        long bookingCount = this.bookingRepository.countByUserId(l);
        return AdminUserDto.Companion.fromUser(savedUser, bookingCount);
    }

    @Transactional
    @NotNull
    public AdminBookingDto updateBookingStatus(long bookingId, @NotNull String status) {
        Booking booking;
        BookingStatus bookingStatus;
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Booking booking2 = (Booking)this.bookingRepository.findById(bookingId).orElseThrow(() -> AdminService.updateBookingStatus$lambda$6(bookingId));
        try {
            String string = status.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
            bookingStatus = BookingStatus.valueOf(string);
        }
        catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid booking status: " + status);
        }
        BookingStatus bookingStatus2 = bookingStatus;
        BookingStatus oldStatus = booking2.getStatus();
        LocalDateTime now = LocalDateTime.now();
        if (bookingStatus2 == BookingStatus.CANCELLED) {
            long daysUntilBooking = ChronoUnit.DAYS.between(LocalDate.now(), booking2.getSelectedDate());
            boolean eligibleForRefund = daysUntilBooking >= 10L && booking2.getPaymentId() != null;
            BookingStatus bookingStatus3 = BookingStatus.CANCELLED;
            RefundStatus refundStatus = eligibleForRefund ? RefundStatus.PENDING : RefundStatus.NOT_ELIGIBLE;
            BigDecimal bigDecimal = eligibleForRefund ? booking2.getDepositAmount() : null;
            Intrinsics.checkNotNull((Object)booking2);
            Intrinsics.checkNotNull((Object)now);
            booking = Booking.copy$default(booking2, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, bookingStatus3, null, now, false, false, false, "Cancelled by admin", now, refundStatus, bigDecimal, null, null, -671088641, 97, null);
        } else {
            Intrinsics.checkNotNull((Object)booking2);
            Intrinsics.checkNotNull((Object)now);
            booking = Booking.copy$default(booking2, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, bookingStatus2, null, now, false, false, false, null, null, null, null, null, null, -671088641, 127, null);
        }
        Booking updatedBooking = booking;
        Object object = this.bookingRepository.save(updatedBooking);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        Booking savedBooking = (Booking)object;
        if (oldStatus != BookingStatus.CANCELLED && bookingStatus2 == BookingStatus.CANCELLED) {
            try {
                this.emailService.sendCancellationConfirmation(savedBooking, "Your booking was cancelled by the administrator.");
                this.logger.info("Cancellation confirmation email sent for booking ID: " + savedBooking.getId());
            }
            catch (Exception e) {
                this.logger.error("Failed to send cancellation confirmation email for booking ID: " + savedBooking.getId(), (Throwable)e);
            }
        }
        Long l = savedBooking.getId();
        Intrinsics.checkNotNull((Object)l);
        long openQueryCount = this.bookingQueryRepository.countByBookingId(l);
        return AdminBookingDto.Companion.fromBooking(savedBooking, openQueryCount);
    }

    @Transactional
    @NotNull
    public QuickBooksOperationResult refundBooking(long bookingId, @Nullable String amount, @Nullable String description) {
        QuickBooksOperationResult result2 = this.bookingService.refundBookingAsAdmin(bookingId, amount, description);
        Booking booking = (Booking)this.bookingRepository.findById(bookingId).orElseThrow(() -> AdminService.refundBooking$lambda$7(bookingId));
        LocalDateTime now = LocalDateTime.now();
        Object object = amount;
        if (object == null || (object = StringsKt.toBigDecimalOrNull((String)object)) == null) {
            object = booking.getDepositAmount();
        }
        Object refundedAmount = object;
        RefundStatus refundStatus = RefundStatus.REFUNDED;
        String string = result2.getIntuitTid();
        Intrinsics.checkNotNull((Object)booking);
        Intrinsics.checkNotNull((Object)now);
        Booking updated = Booking.copy$default(booking, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, now, false, false, false, null, null, refundStatus, (BigDecimal)refundedAmount, now, string, -536870913, 7, null);
        Object object2 = this.bookingRepository.save(updated);
        Intrinsics.checkNotNullExpressionValue((Object)object2, (String)"save(...)");
        Booking saved = (Booking)object2;
        try {
            this.emailService.sendRefundConfirmation(saved, (BigDecimal)refundedAmount);
        }
        catch (Exception e) {
            this.logger.warn("Refund processed but failed to send refund email for booking ID: " + bookingId, (Throwable)e);
        }
        return result2;
    }

    @Transactional
    @NotNull
    public QuickBooksOperationResult voidBookingPayment(long bookingId) {
        return this.bookingService.voidBookingPaymentAsAdmin(bookingId);
    }

    @Transactional(readOnly=true)
    @NotNull
    public List<PaymentFailure> listRefundableFailures() {
        return this.paymentFailureRepository.findByNeedsRefundTrue();
    }

    @NotNull
    public QuickBooksOperationResult refundFailure(long failureId) {
        PaymentFailure failure = (PaymentFailure)this.paymentFailureRepository.findById(failureId).orElseThrow(() -> AdminService.refundFailure$lambda$8(failureId));
        if (!failure.getNeedsRefund()) {
            throw new IllegalStateException("This item is not marked as needing refund");
        }
        String string = failure.getPaymentId();
        if (string == null) {
            throw new IllegalStateException("No paymentId associated with this failure");
        }
        String paymentId = string;
        String string2 = failure.getRealmId();
        if (string2 == null) {
            throw new IllegalStateException("No realmId associated with this failure");
        }
        String realmId = string2;
        QuickBooksOperationResult result2 = (QuickBooksOperationResult)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QuickBooksOperationResult>, Object>(this, realmId, paymentId, failure, null){
            int label;
            final /* synthetic */ AdminService this$0;
            final /* synthetic */ String $realmId;
            final /* synthetic */ String $paymentId;
            final /* synthetic */ PaymentFailure $failure;
            {
                this.this$0 = $receiver;
                this.$realmId = $realmId;
                this.$paymentId = $paymentId;
                this.$failure = $failure;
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
                        Object object3 = AdminService.access$getQuickBooksService$p(this.this$0).refundCharge(this.$realmId, this.$paymentId, this.$failure.getAmount(), "Admin refund for failure " + this.$failure.getId(), (Continuation<? super QuickBooksOperationResult>)((Continuation)this));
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
        String string3 = result2.getIntuitTid();
        Object[] objectArray = new String[]{failure.getMessage(), "Refunded by admin"};
        String string4 = CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOfNotNull((Object[])objectArray), (CharSequence)" | ", null, null, (int)0, null, null, (int)62, null);
        Intrinsics.checkNotNull((Object)failure);
        PaymentFailure updated = PaymentFailure.copy$default(failure, null, null, null, null, null, null, null, null, false, string4, string3, null, 2303, null);
        this.paymentFailureRepository.save(updated);
        return result2;
    }

    private static final AdminBookingDto getBookingsPaged$lambda$3(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (AdminBookingDto)$tmp0.invoke(p0);
    }

    private static final AdminUserDto getUsersPaged$lambda$4(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (AdminUserDto)$tmp0.invoke(p0);
    }

    private static final IllegalArgumentException updateUserStatus$lambda$5(long $userId) {
        return new IllegalArgumentException("User not found with id: " + $userId);
    }

    private static final IllegalArgumentException updateBookingStatus$lambda$6(long $bookingId) {
        return new IllegalArgumentException("Booking not found with id: " + $bookingId);
    }

    private static final IllegalArgumentException refundBooking$lambda$7(long $bookingId) {
        return new IllegalArgumentException("Booking not found with id: " + $bookingId);
    }

    private static final IllegalArgumentException refundFailure$lambda$8(long $failureId) {
        return new IllegalArgumentException("Refund item not found: " + $failureId);
    }

    public static final /* synthetic */ BookingQueryRepository access$getBookingQueryRepository$p(AdminService $this) {
        return $this.bookingQueryRepository;
    }

    public static final /* synthetic */ BookingRepository access$getBookingRepository$p(AdminService $this) {
        return $this.bookingRepository;
    }

    public static final /* synthetic */ QuickBooksService access$getQuickBooksService$p(AdminService $this) {
        return $this.quickBooksService;
    }
}

