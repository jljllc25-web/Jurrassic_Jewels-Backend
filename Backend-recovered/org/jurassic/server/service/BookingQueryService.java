/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.data.domain.Page
 *  org.springframework.data.domain.PageRequest
 *  org.springframework.data.domain.Pageable
 *  org.springframework.data.domain.Sort
 *  org.springframework.data.domain.Sort$Direction
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package org.jurassic.server.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.dto.AdminBookingQueryResponse;
import org.jurassic.server.dto.BookingQueryResponse;
import org.jurassic.server.dto.BookingQueryStats;
import org.jurassic.server.dto.CreateBookingQueryRequest;
import org.jurassic.server.dto.UpdateBookingQueryStatusRequest;
import org.jurassic.server.entity.Booking;
import org.jurassic.server.entity.BookingQuery;
import org.jurassic.server.entity.BookingQueryStatus;
import org.jurassic.server.entity.User;
import org.jurassic.server.repository.BookingQueryRepository;
import org.jurassic.server.repository.BookingRepository;
import org.jurassic.server.repository.UserRepository;
import org.jurassic.server.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0017J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001b2\u0006\u0010\u001c\u001a\u00020\u0013H\u0017J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u001b2\u0006\u0010\u001f\u001a\u00020 H\u0017J\b\u0010!\u001a\u00020\"H\u0017J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020&H\u0012J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020&H\u0012J*\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010)\u001a\u00020 2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0017J\u0018\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020,H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2={"Lorg/jurassic/server/service/BookingQueryService;", "", "bookingQueryRepository", "Lorg/jurassic/server/repository/BookingQueryRepository;", "bookingRepository", "Lorg/jurassic/server/repository/BookingRepository;", "userRepository", "Lorg/jurassic/server/repository/UserRepository;", "emailService", "Lorg/jurassic/server/service/EmailService;", "(Lorg/jurassic/server/repository/BookingQueryRepository;Lorg/jurassic/server/repository/BookingRepository;Lorg/jurassic/server/repository/UserRepository;Lorg/jurassic/server/service/EmailService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "createBookingQuery", "Lorg/jurassic/server/dto/BookingQueryResponse;", "request", "Lorg/jurassic/server/dto/CreateBookingQueryRequest;", "userId", "", "getAllBookingQueries", "Lorg/springframework/data/domain/Page;", "Lorg/jurassic/server/dto/AdminBookingQueryResponse;", "page", "", "size", "getBookingQueriesByBookingId", "", "bookingId", "getBookingQueriesByBookingIdAdmin", "getBookingQueriesByStatus", "status", "", "getBookingQueryStats", "Lorg/jurassic/server/dto/BookingQueryStats;", "getUserBookingQueries", "mapToAdminResponse", "bookingQuery", "Lorg/jurassic/server/entity/BookingQuery;", "mapToResponse", "searchBookingQueries", "searchTerm", "updateBookingQueryStatus", "id", "Lorg/jurassic/server/dto/UpdateBookingQueryStatusRequest;", "server"})
@SourceDebugExtension(value={"SMAP\nBookingQueryService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingQueryService.kt\norg/jurassic/server/service/BookingQueryService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1549#2:202\n1620#2,3:203\n1549#2:206\n1620#2,3:207\n1549#2:210\n1620#2,3:211\n1549#2:214\n1620#2,3:215\n*S KotlinDebug\n*F\n+ 1 BookingQueryService.kt\norg/jurassic/server/service/BookingQueryService\n*L\n66#1:202\n66#1:203,3\n75#1:206\n75#1:207,3\n81#1:210\n81#1:211,3\n100#1:214\n100#1:215,3\n*E\n"})
public class BookingQueryService {
    @NotNull
    private final BookingQueryRepository bookingQueryRepository;
    @NotNull
    private final BookingRepository bookingRepository;
    @NotNull
    private final UserRepository userRepository;
    @NotNull
    private final EmailService emailService;
    private final Logger logger;

    public BookingQueryService(@NotNull BookingQueryRepository bookingQueryRepository, @NotNull BookingRepository bookingRepository, @NotNull UserRepository userRepository, @NotNull EmailService emailService) {
        Intrinsics.checkNotNullParameter((Object)bookingQueryRepository, (String)"bookingQueryRepository");
        Intrinsics.checkNotNullParameter((Object)bookingRepository, (String)"bookingRepository");
        Intrinsics.checkNotNullParameter((Object)userRepository, (String)"userRepository");
        Intrinsics.checkNotNullParameter((Object)emailService, (String)"emailService");
        this.bookingQueryRepository = bookingQueryRepository;
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.emailService = emailService;
        this.logger = LoggerFactory.getLogger(BookingQueryService.class);
    }

    @Transactional
    @NotNull
    public BookingQueryResponse createBookingQuery(@NotNull CreateBookingQueryRequest request, long userId) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        Booking booking = (Booking)this.bookingRepository.findById(request.getBookingId()).orElseThrow(() -> BookingQueryService.createBookingQuery$lambda$0(request));
        User user = (User)this.userRepository.findById(userId).orElseThrow(() -> BookingQueryService.createBookingQuery$lambda$1(userId));
        User user2 = booking.getUser();
        if (user2 != null) {
            Long l = user2.getId();
            long l2 = userId;
            bl = l != null && l == l2;
        } else {
            bl = false;
        }
        if (!bl) {
            throw new IllegalArgumentException("You can only create queries for your own bookings");
        }
        String string = request.getQueryMessage();
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        BookingQuery bookingQuery = new BookingQuery(null, booking, user, string, BookingQueryStatus.NEW, null, null, localDateTime, null, null, 865, null);
        Object object = this.bookingQueryRepository.save(bookingQuery);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        BookingQuery savedQuery = (BookingQuery)object;
        this.logger.info("Booking query created with ID: " + savedQuery.getId() + " for booking: " + request.getBookingId());
        return this.mapToResponse(savedQuery);
    }

    /*
     * WARNING - void declaration
     */
    @Transactional(readOnly=true)
    @NotNull
    public List<BookingQueryResponse> getBookingQueriesByBookingId(long bookingId, long userId) {
        void $this$mapTo$iv$iv;
        boolean bl;
        Booking booking = (Booking)this.bookingRepository.findById(bookingId).orElseThrow(() -> BookingQueryService.getBookingQueriesByBookingId$lambda$2(bookingId));
        User user = booking.getUser();
        if (user != null) {
            Long l = user.getId();
            long l2 = userId;
            bl = l != null && l == l2;
        } else {
            bl = false;
        }
        if (!bl) {
            throw new IllegalArgumentException("You can only view queries for your own bookings");
        }
        List<BookingQuery> queries = this.bookingQueryRepository.findByBookingIdOrderByCreatedAtDesc(bookingId);
        Iterable $this$map$iv = queries;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            BookingQuery bookingQuery = (BookingQuery)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl2 = false;
            collection.add(this.mapToResponse((BookingQuery)it));
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @Transactional(readOnly=true)
    @NotNull
    public List<BookingQueryResponse> getBookingQueriesByBookingIdAdmin(long bookingId) {
        void $this$mapTo$iv$iv;
        this.bookingRepository.findById(bookingId).orElseThrow(() -> BookingQueryService.getBookingQueriesByBookingIdAdmin$lambda$4(bookingId));
        List<BookingQuery> queries = this.bookingQueryRepository.findByBookingIdOrderByCreatedAtDesc(bookingId);
        Iterable $this$map$iv = queries;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            BookingQuery bookingQuery = (BookingQuery)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.mapToResponse((BookingQuery)it));
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @Transactional(readOnly=true)
    @NotNull
    public List<BookingQueryResponse> getUserBookingQueries(long userId) {
        void $this$mapTo$iv$iv;
        List<BookingQuery> queries = this.bookingQueryRepository.findByUserIdOrderByCreatedAtDesc(userId);
        Iterable $this$map$iv = queries;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            BookingQuery bookingQuery = (BookingQuery)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.mapToResponse((BookingQuery)it));
        }
        return (List)destination$iv$iv;
    }

    @Transactional(readOnly=true)
    @NotNull
    public Page<AdminBookingQueryResponse> getAllBookingQueries(int page, int size) {
        String[] stringArray = new String[]{"createdAt"};
        PageRequest pageRequest = PageRequest.of((int)page, (int)size, (Sort)Sort.by((Sort.Direction)Sort.Direction.DESC, (String[])stringArray));
        Intrinsics.checkNotNullExpressionValue((Object)pageRequest, (String)"of(...)");
        Pageable pageable = (Pageable)pageRequest;
        Page<BookingQuery> queries = this.bookingQueryRepository.findAll(pageable);
        Page page2 = queries.map(arg_0 -> BookingQueryService.getAllBookingQueries$lambda$7((Function1)new Function1<BookingQuery, AdminBookingQueryResponse>(this){
            final /* synthetic */ BookingQueryService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final AdminBookingQueryResponse invoke(BookingQuery it) {
                Intrinsics.checkNotNull((Object)it);
                return BookingQueryService.access$mapToAdminResponse(this.this$0, it);
            }
        }, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)page2, (String)"map(...)");
        return page2;
    }

    public static /* synthetic */ Page getAllBookingQueries$default(BookingQueryService bookingQueryService, int n, int n2, int n3, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAllBookingQueries");
        }
        if ((n3 & 1) != 0) {
            n = 0;
        }
        if ((n3 & 2) != 0) {
            n2 = 20;
        }
        return bookingQueryService.getAllBookingQueries(n, n2);
    }

    /*
     * WARNING - void declaration
     */
    @Transactional(readOnly=true)
    @NotNull
    public List<AdminBookingQueryResponse> getBookingQueriesByStatus(@NotNull String status) {
        void $this$mapTo$iv$iv;
        BookingQueryStatus bookingQueryStatus;
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        try {
            String string = status.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
            bookingQueryStatus = BookingQueryStatus.valueOf(string);
        }
        catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
        BookingQueryStatus queryStatus = bookingQueryStatus;
        List<BookingQuery> queries = this.bookingQueryRepository.findByStatusOrderByCreatedAtDesc(queryStatus);
        Iterable $this$map$iv = queries;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            BookingQuery bookingQuery = (BookingQuery)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.mapToAdminResponse((BookingQuery)it));
        }
        return (List)destination$iv$iv;
    }

    @Transactional
    @NotNull
    public AdminBookingQueryResponse updateBookingQueryStatus(long id, @NotNull UpdateBookingQueryStatusRequest request) {
        BookingQueryStatus bookingQueryStatus;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        BookingQuery bookingQuery = (BookingQuery)this.bookingQueryRepository.findById(id).orElseThrow(() -> BookingQueryService.updateBookingQueryStatus$lambda$9(id));
        try {
            String string = request.getStatus().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
            bookingQueryStatus = BookingQueryStatus.valueOf(string);
        }
        catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status: " + request.getStatus());
        }
        BookingQueryStatus queryStatus = bookingQueryStatus;
        Intrinsics.checkNotNull((Object)bookingQuery);
        BookingQuery updatedQuery = BookingQuery.copy$default(bookingQuery, null, null, null, null, queryStatus, request.getAdminResponse(), request.getAdminNotes(), null, LocalDateTime.now(), queryStatus == BookingQueryStatus.RESPONDED ? LocalDateTime.now() : bookingQuery.getRespondedAt(), 143, null);
        Object object = this.bookingQueryRepository.save(updatedQuery);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        BookingQuery savedQuery = (BookingQuery)object;
        this.logger.info("Booking query " + id + " status updated to: " + request.getStatus());
        if (queryStatus == BookingQueryStatus.RESPONDED && request.getAdminResponse() != null) {
            try {
                Booking booking = savedQuery.getBooking();
                if (booking != null) {
                    this.emailService.sendBookingQueryResponse(booking, savedQuery.getQueryMessage(), request.getAdminResponse());
                    this.logger.info("Booking query response email sent to customer for query ID: " + id);
                } else {
                    this.logger.warn("Could not send email for query " + id + ": booking is null");
                }
            }
            catch (Exception e) {
                this.logger.error("Failed to send booking query response email for query ID: " + id, (Throwable)e);
            }
        }
        return this.mapToAdminResponse(savedQuery);
    }

    @Transactional(readOnly=true)
    @NotNull
    public Page<AdminBookingQueryResponse> searchBookingQueries(@NotNull String searchTerm, int page, int size) {
        Intrinsics.checkNotNullParameter((Object)searchTerm, (String)"searchTerm");
        String[] stringArray = new String[]{"createdAt"};
        PageRequest pageRequest = PageRequest.of((int)page, (int)size, (Sort)Sort.by((Sort.Direction)Sort.Direction.DESC, (String[])stringArray));
        Intrinsics.checkNotNullExpressionValue((Object)pageRequest, (String)"of(...)");
        Pageable pageable = (Pageable)pageRequest;
        Page<BookingQuery> queries = this.bookingQueryRepository.searchBookingQueries(searchTerm, pageable);
        Page page2 = queries.map(arg_0 -> BookingQueryService.searchBookingQueries$lambda$10((Function1)new Function1<BookingQuery, AdminBookingQueryResponse>(this){
            final /* synthetic */ BookingQueryService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final AdminBookingQueryResponse invoke(BookingQuery it) {
                Intrinsics.checkNotNull((Object)it);
                return BookingQueryService.access$mapToAdminResponse(this.this$0, it);
            }
        }, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)page2, (String)"map(...)");
        return page2;
    }

    public static /* synthetic */ Page searchBookingQueries$default(BookingQueryService bookingQueryService, String string, int n, int n2, int n3, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchBookingQueries");
        }
        if ((n3 & 2) != 0) {
            n = 0;
        }
        if ((n3 & 4) != 0) {
            n2 = 20;
        }
        return bookingQueryService.searchBookingQueries(string, n, n2);
    }

    @Transactional(readOnly=true)
    @NotNull
    public BookingQueryStats getBookingQueryStats() {
        return new BookingQueryStats(this.bookingQueryRepository.count(), this.bookingQueryRepository.countByStatus(BookingQueryStatus.NEW), this.bookingQueryRepository.countByStatus(BookingQueryStatus.IN_PROGRESS), this.bookingQueryRepository.countByStatus(BookingQueryStatus.RESPONDED), this.bookingQueryRepository.countByStatus(BookingQueryStatus.CLOSED));
    }

    private BookingQueryResponse mapToResponse(BookingQuery bookingQuery) {
        Long l = bookingQuery.getId();
        Intrinsics.checkNotNull((Object)l);
        long l2 = l;
        Booking booking = bookingQuery.getBooking();
        Long l3 = booking != null ? booking.getId() : null;
        Intrinsics.checkNotNull((Object)l3);
        long l4 = l3;
        User user = bookingQuery.getUser();
        Long l5 = user != null ? user.getId() : null;
        Intrinsics.checkNotNull((Object)l5);
        return new BookingQueryResponse(l2, l4, l5, bookingQuery.getQueryMessage(), bookingQuery.getStatus().name(), bookingQuery.getAdminResponse(), bookingQuery.getAdminNotes(), bookingQuery.getCreatedAt(), bookingQuery.getUpdatedAt(), bookingQuery.getRespondedAt());
    }

    private AdminBookingQueryResponse mapToAdminResponse(BookingQuery bookingQuery) {
        Object object;
        Object object2;
        Object object3;
        Long l = bookingQuery.getId();
        Intrinsics.checkNotNull((Object)l);
        long l2 = l;
        Booking booking = bookingQuery.getBooking();
        Long l3 = booking != null ? booking.getId() : null;
        Intrinsics.checkNotNull((Object)l3);
        long l4 = l3;
        User user = bookingQuery.getUser();
        Long l5 = user != null ? user.getId() : null;
        Intrinsics.checkNotNull((Object)l5);
        long l6 = l5;
        Object object4 = bookingQuery.getUser();
        if (object4 == null || (object4 = ((User)object4).getFirstName()) == null) {
            object4 = "";
        }
        if ((object3 = bookingQuery.getUser()) == null || (object3 = ((User)object3).getLastName()) == null) {
            object3 = "";
        }
        if ((object2 = bookingQuery.getUser()) == null || (object2 = ((User)object2).getEmail()) == null) {
            object2 = "";
        }
        if ((object = bookingQuery.getBooking()) == null || (object = ((Booking)object).getSelectedDate()) == null || (object = ((LocalDate)object).toString()) == null) {
            object = "";
        }
        Booking booking2 = bookingQuery.getBooking();
        return new AdminBookingQueryResponse(l2, l4, l6, (String)object4, (String)object3, (String)object2, (String)object, booking2 != null ? booking2.getConfirmationNumber() : null, bookingQuery.getQueryMessage(), bookingQuery.getStatus().name(), bookingQuery.getAdminResponse(), bookingQuery.getAdminNotes(), bookingQuery.getCreatedAt(), bookingQuery.getUpdatedAt(), bookingQuery.getRespondedAt());
    }

    private static final IllegalArgumentException createBookingQuery$lambda$0(CreateBookingQueryRequest $request) {
        Intrinsics.checkNotNullParameter((Object)$request, (String)"$request");
        return new IllegalArgumentException("Booking not found with id: " + $request.getBookingId());
    }

    private static final IllegalArgumentException createBookingQuery$lambda$1(long $userId) {
        return new IllegalArgumentException("User not found with id: " + $userId);
    }

    private static final IllegalArgumentException getBookingQueriesByBookingId$lambda$2(long $bookingId) {
        return new IllegalArgumentException("Booking not found with id: " + $bookingId);
    }

    private static final IllegalArgumentException getBookingQueriesByBookingIdAdmin$lambda$4(long $bookingId) {
        return new IllegalArgumentException("Booking not found with id: " + $bookingId);
    }

    private static final AdminBookingQueryResponse getAllBookingQueries$lambda$7(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (AdminBookingQueryResponse)$tmp0.invoke(p0);
    }

    private static final IllegalArgumentException updateBookingQueryStatus$lambda$9(long $id) {
        return new IllegalArgumentException("Booking query not found with id: " + $id);
    }

    private static final AdminBookingQueryResponse searchBookingQueries$lambda$10(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (AdminBookingQueryResponse)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ AdminBookingQueryResponse access$mapToAdminResponse(BookingQueryService $this, BookingQuery bookingQuery) {
        return $this.mapToAdminResponse(bookingQuery);
    }
}

