/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.springframework.data.domain.Page
 *  org.springframework.format.annotation.DateTimeFormat
 *  org.springframework.format.annotation.DateTimeFormat$ISO
 *  org.springframework.http.ResponseEntity
 *  org.springframework.security.access.prepost.PreAuthorize
 *  org.springframework.web.bind.annotation.CrossOrigin
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.PutMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 */
package org.jurassic.server.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.AdminBookingDto;
import org.jurassic.server.dto.AdminUserDto;
import org.jurassic.server.dto.DateOverrideDto;
import org.jurassic.server.dto.QuickBooksOperationResult;
import org.jurassic.server.entity.BookingStatus;
import org.jurassic.server.entity.DateOverride;
import org.jurassic.server.entity.PaymentFailure;
import org.jurassic.server.repository.DateOverrideRepository;
import org.jurassic.server.service.AdminService;
import org.jurassic.server.service.BookingReminderService;
import org.jurassic.server.service.BookingService;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/admin"})
@CrossOrigin(origins={"*"})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0017J\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0\fH\u0017J\u001e\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\b\b\u0001\u0010\u0012\u001a\u00020\u0013H\u0017Jd\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00150\f2\b\b\u0001\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u00172\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u00132\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u00132\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u0013H\u0017J\u001a\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010 0\fH\u0017J(\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\r0\f2\b\b\u0001\u0010#\u001a\u00020\u001c2\b\b\u0001\u0010$\u001a\u00020\u001cH\u0017J4\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00150\f2\b\b\u0001\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u00172\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u0013H\u0017J\u0014\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\r0\fH\u0017J>\u0010(\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010 0\f2\b\b\u0001\u0010)\u001a\u00020*2\n\b\u0001\u0010+\u001a\u0004\u0018\u00010\u00132\n\b\u0001\u0010,\u001a\u0004\u0018\u00010\u0013H\u0017J&\u0010-\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010 0\f2\b\b\u0001\u0010.\u001a\u00020*H\u0017J\u001c\u0010/\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010 0\fH\u0017J\"\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0001\u0010)\u001a\u00020*2\b\b\u0001\u0010\u0019\u001a\u00020\u0013H\u0017J*\u00101\u001a\b\u0012\u0004\u0012\u0002020\f2\u001a\b\u0001\u00103\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\r0 H\u0017J\u0018\u00104\u001a\b\u0012\u0004\u0012\u00020\"0\f2\b\b\u0001\u00105\u001a\u000206H\u0017J$\u00107\u001a\b\u0012\u0004\u0012\u0002020\f2\u0014\b\u0001\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130 H\u0017J\"\u00108\u001a\b\u0012\u0004\u0012\u00020\u00100\f2\b\b\u0001\u00109\u001a\u00020*2\b\b\u0001\u0010:\u001a\u00020;H\u0017J&\u0010<\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010 0\f2\b\b\u0001\u0010)\u001a\u00020*H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006="}, d2={"Lorg/jurassic/server/controller/AdminController;", "", "adminService", "Lorg/jurassic/server/service/AdminService;", "bookingService", "Lorg/jurassic/server/service/BookingService;", "dateOverrideRepository", "Lorg/jurassic/server/repository/DateOverrideRepository;", "bookingReminderService", "Lorg/jurassic/server/service/BookingReminderService;", "(Lorg/jurassic/server/service/AdminService;Lorg/jurassic/server/service/BookingService;Lorg/jurassic/server/repository/DateOverrideRepository;Lorg/jurassic/server/service/BookingReminderService;)V", "getAllBookings", "Lorg/springframework/http/ResponseEntity;", "", "Lorg/jurassic/server/dto/AdminBookingDto;", "getAllUsers", "Lorg/jurassic/server/dto/AdminUserDto;", "getBookingsByDate", "date", "", "getBookingsPaged", "Lorg/springframework/data/domain/Page;", "page", "", "size", "status", "packageType", "dateFrom", "Ljava/time/LocalDate;", "dateTo", "search", "getDashboardStats", "", "getDateOverrides", "Lorg/jurassic/server/entity/DateOverride;", "startDate", "endDate", "getUsersPaged", "listRefundableFailures", "Lorg/jurassic/server/entity/PaymentFailure;", "refundBookingAsAdmin", "bookingId", "", "amount", "description", "refundFailure", "failureId", "sendPendingReminders", "updateBookingStatus", "updateClosedDays", "", "payload", "updateDateOverride", "overrideDto", "Lorg/jurassic/server/dto/DateOverrideDto;", "updateSeasonDates", "updateUserStatus", "userId", "isActive", "", "voidBookingPaymentAsAdmin", "server"})
public class AdminController {
    @NotNull
    private final AdminService adminService;
    @NotNull
    private final BookingService bookingService;
    @NotNull
    private final DateOverrideRepository dateOverrideRepository;
    @NotNull
    private final BookingReminderService bookingReminderService;

    public AdminController(@NotNull AdminService adminService, @NotNull BookingService bookingService, @NotNull DateOverrideRepository dateOverrideRepository, @NotNull BookingReminderService bookingReminderService) {
        Intrinsics.checkNotNullParameter((Object)adminService, (String)"adminService");
        Intrinsics.checkNotNullParameter((Object)bookingService, (String)"bookingService");
        Intrinsics.checkNotNullParameter((Object)dateOverrideRepository, (String)"dateOverrideRepository");
        Intrinsics.checkNotNullParameter((Object)bookingReminderService, (String)"bookingReminderService");
        this.adminService = adminService;
        this.bookingService = bookingService;
        this.dateOverrideRepository = dateOverrideRepository;
        this.bookingReminderService = bookingReminderService;
    }

    @GetMapping(value={"/users"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<List<AdminUserDto>> getAllUsers() {
        List<AdminUserDto> users = this.adminService.getAllUsers();
        ResponseEntity responseEntity = ResponseEntity.ok(users);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @GetMapping(value={"/bookings"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<List<AdminBookingDto>> getAllBookings() {
        List<AdminBookingDto> bookings = this.adminService.getAllBookings();
        ResponseEntity responseEntity = ResponseEntity.ok(bookings);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @GetMapping(value={"/bookings/paged"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Page<AdminBookingDto>> getBookingsPaged(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size, @RequestParam(required=false) @Nullable String status, @RequestParam(required=false) @Nullable String packageType, @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) @Nullable LocalDate dateFrom, @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) @Nullable LocalDate dateTo, @RequestParam(required=false) @Nullable String search) {
        String string;
        BookingStatus bookingStatus;
        String string2 = status;
        if (string2 != null) {
            BookingStatus bookingStatus2;
            String it = string2;
            boolean bl = false;
            try {
                String string3 = it.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toUpperCase(...)");
                bookingStatus2 = BookingStatus.valueOf(string3);
            }
            catch (IllegalArgumentException e) {
                bookingStatus2 = null;
            }
            bookingStatus = bookingStatus2;
        } else {
            bookingStatus = null;
        }
        BookingStatus bookingStatus3 = bookingStatus;
        String string4 = packageType;
        if (string4 != null) {
            String string5 = string4.toUpperCase(Locale.ROOT);
            string = string5;
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"toUpperCase(...)");
        } else {
            string = null;
        }
        Page<AdminBookingDto> result2 = this.adminService.getBookingsPaged(page, size, bookingStatus3, string, dateFrom, dateTo, search);
        ResponseEntity responseEntity = ResponseEntity.ok(result2);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @GetMapping(value={"/users/paged"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Page<AdminUserDto>> getUsersPaged(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size, @RequestParam(required=false) @Nullable String search) {
        Page<AdminUserDto> result2 = this.adminService.getUsersPaged(page, size, search);
        ResponseEntity responseEntity = ResponseEntity.ok(result2);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @GetMapping(value={"/bookings/by-date/{date}"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<List<AdminBookingDto>> getBookingsByDate(@PathVariable @NotNull String date) {
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        List<AdminBookingDto> bookings = this.adminService.getBookingsByDate(date);
        ResponseEntity responseEntity = ResponseEntity.ok(bookings);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @GetMapping(value={"/dashboard"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        Map<String, Object> stats = this.adminService.getDashboardStats();
        ResponseEntity responseEntity = ResponseEntity.ok(stats);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PutMapping(value={"/users/{userId}/status"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<AdminUserDto> updateUserStatus(@PathVariable long userId, @RequestParam boolean isActive) {
        AdminUserDto updatedUser = this.adminService.updateUserStatus(userId, isActive);
        ResponseEntity responseEntity = ResponseEntity.ok((Object)updatedUser);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PutMapping(value={"/bookings/{bookingId}/status"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<AdminBookingDto> updateBookingStatus(@PathVariable long bookingId, @RequestParam @NotNull String status) {
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        AdminBookingDto updatedBooking = this.adminService.updateBookingStatus(bookingId, status);
        ResponseEntity responseEntity = ResponseEntity.ok((Object)updatedBooking);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/bookings/{bookingId}/refund"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Map<String, Object>> refundBookingAsAdmin(@PathVariable long bookingId, @RequestParam(required=false) @Nullable String amount, @RequestParam(required=false) @Nullable String description) {
        QuickBooksOperationResult result2 = this.adminService.refundBooking(bookingId, amount, description);
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"status", (Object)"refunded"), TuplesKt.to((Object)"bookingId", (Object)bookingId), TuplesKt.to((Object)"amount", (Object)amount), TuplesKt.to((Object)"intuitTid", (Object)result2.getIntuitTid()), TuplesKt.to((Object)"providerResponse", result2.getBody())};
        ResponseEntity responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/bookings/{bookingId}/void"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Map<String, Object>> voidBookingPaymentAsAdmin(@PathVariable long bookingId) {
        QuickBooksOperationResult result2 = this.adminService.voidBookingPayment(bookingId);
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"status", (Object)"voided"), TuplesKt.to((Object)"bookingId", (Object)bookingId), TuplesKt.to((Object)"intuitTid", (Object)result2.getIntuitTid()), TuplesKt.to((Object)"providerResponse", result2.getBody())};
        ResponseEntity responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PutMapping(value={"/config/closed-days"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Unit> updateClosedDays(@RequestBody @NotNull Map<String, ? extends List<Integer>> payload) {
        Intrinsics.checkNotNullParameter(payload, (String)"payload");
        List<Integer> list = payload.get("closedDays");
        if (list == null) {
            throw new IllegalArgumentException("Missing 'closedDays' in request body");
        }
        List<Integer> closedDays = list;
        this.bookingService.updateClosedDays(closedDays);
        ResponseEntity responseEntity = ResponseEntity.ok().build();
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"build(...)");
        return responseEntity;
    }

    @PutMapping(value={"/config/season-dates"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Unit> updateSeasonDates(@RequestBody @NotNull Map<String, String> payload) {
        Intrinsics.checkNotNullParameter(payload, (String)"payload");
        String string = payload.get("startDate");
        if (string == null) {
            throw new IllegalArgumentException("Missing 'startDate' in request body");
        }
        String startDate = string;
        String string2 = payload.get("endDate");
        if (string2 == null) {
            throw new IllegalArgumentException("Missing 'endDate' in request body");
        }
        String endDate = string2;
        this.bookingService.updateSeasonDates(startDate, endDate);
        ResponseEntity responseEntity = ResponseEntity.ok().build();
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"build(...)");
        return responseEntity;
    }

    @GetMapping(value={"/refunds"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<List<PaymentFailure>> listRefundableFailures() {
        List<PaymentFailure> items = this.adminService.listRefundableFailures();
        ResponseEntity responseEntity = ResponseEntity.ok(items);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/refunds/{failureId}/refund"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Map<String, Object>> refundFailure(@PathVariable long failureId) {
        QuickBooksOperationResult result2 = this.adminService.refundFailure(failureId);
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"status", (Object)"refunded"), TuplesKt.to((Object)"failureId", (Object)failureId), TuplesKt.to((Object)"intuitTid", (Object)result2.getIntuitTid()), TuplesKt.to((Object)"providerResponse", result2.getBody())};
        ResponseEntity responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @GetMapping(value={"/date-overrides"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<List<DateOverride>> getDateOverrides(@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) @NotNull LocalDate startDate, @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter((Object)startDate, (String)"startDate");
        Intrinsics.checkNotNullParameter((Object)endDate, (String)"endDate");
        List<DateOverride> overrides = this.dateOverrideRepository.findAllByOverrideDateBetween(startDate, endDate);
        ResponseEntity responseEntity = ResponseEntity.ok(overrides);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/date-overrides"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<DateOverride> updateDateOverride(@RequestBody @NotNull DateOverrideDto overrideDto) {
        Intrinsics.checkNotNullParameter((Object)overrideDto, (String)"overrideDto");
        DateOverride override = new DateOverride(overrideDto.getDate(), overrideDto.getMaxCapacity(), overrideDto.getStandardPrice(), overrideDto.getTrophyPrice(), overrideDto.isClosed(), overrideDto.getDummyBookedSlots());
        Object object = this.dateOverrideRepository.save(override);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        DateOverride savedOverride = (DateOverride)object;
        ResponseEntity responseEntity = ResponseEntity.ok((Object)savedOverride);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/reminders/send"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Map<String, Object>> sendPendingReminders() {
        Map<String, Integer> results = this.bookingReminderService.sendAllPendingReminders();
        Pair[] pairArray = new Pair[4];
        pairArray[0] = TuplesKt.to((Object)"success", (Object)true);
        pairArray[1] = TuplesKt.to((Object)"message", (Object)"Reminder emails processed");
        Integer n = results.get("reminder72HoursSent");
        pairArray[2] = TuplesKt.to((Object)"reminder72HoursSent", (Object)(n != null ? n : 0));
        Integer n2 = results.get("reminder24HoursSent");
        pairArray[3] = TuplesKt.to((Object)"reminder24HoursSent", (Object)(n2 != null ? n2 : 0));
        ResponseEntity responseEntity = ResponseEntity.ok((Object)MapsKt.mapOf((Pair[])pairArray));
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }
}

