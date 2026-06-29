/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.scheduling.annotation.Scheduled
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package org.jurassic.server.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.entity.Booking;
import org.jurassic.server.entity.BookingStatus;
import org.jurassic.server.repository.BookingRepository;
import org.jurassic.server.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0012J\b\u0010\u000f\u001a\u00020\u000eH\u0012J\b\u0010\u0010\u001a\u00020\u000eH\u0017J\b\u0010\u0011\u001a\u00020\u000eH\u0017J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lorg/jurassic/server/service/BookingReminderService;", "", "bookingRepository", "Lorg/jurassic/server/repository/BookingRepository;", "emailService", "Lorg/jurassic/server/service/EmailService;", "(Lorg/jurassic/server/repository/BookingRepository;Lorg/jurassic/server/service/EmailService;)V", "is24HrRunning", "Ljava/util/concurrent/atomic/AtomicBoolean;", "is72HrRunning", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "doSend24HourReminders", "", "doSend72HourReminders", "send24HourReminders", "send72HourReminders", "sendAllPendingReminders", "", "", "", "server"})
@SourceDebugExtension(value={"SMAP\nBookingReminderService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingReminderService.kt\norg/jurassic/server/service/BookingReminderService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1855#2,2:195\n1855#2,2:197\n1855#2,2:199\n1855#2,2:201\n*S KotlinDebug\n*F\n+ 1 BookingReminderService.kt\norg/jurassic/server/service/BookingReminderService\n*L\n62#1:195,2\n113#1:197,2\n155#1:199,2\n174#1:201,2\n*E\n"})
public class BookingReminderService {
    @NotNull
    private final BookingRepository bookingRepository;
    @NotNull
    private final EmailService emailService;
    private final Logger logger;
    @NotNull
    private final AtomicBoolean is72HrRunning;
    @NotNull
    private final AtomicBoolean is24HrRunning;

    public BookingReminderService(@NotNull BookingRepository bookingRepository, @NotNull EmailService emailService) {
        Intrinsics.checkNotNullParameter((Object)bookingRepository, (String)"bookingRepository");
        Intrinsics.checkNotNullParameter((Object)emailService, (String)"emailService");
        this.bookingRepository = bookingRepository;
        this.emailService = emailService;
        this.logger = LoggerFactory.getLogger(BookingReminderService.class);
        this.is72HrRunning = new AtomicBoolean(false);
        this.is24HrRunning = new AtomicBoolean(false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Scheduled(cron="0 15 * * * *")
    @Transactional
    public void send72HourReminders() {
        if (!this.is72HrRunning.compareAndSet(false, true)) {
            this.logger.warn("Skipping 72-hour reminder job -- previous run still active");
            return;
        }
        try {
            this.doSend72HourReminders();
        }
        finally {
            this.is72HrRunning.set(false);
        }
    }

    private void doSend72HourReminders() {
        this.logger.info("Starting 72-hour reminder email job");
        LocalDate targetDate = LocalDate.now().plusDays(3L);
        try {
            Intrinsics.checkNotNull((Object)targetDate);
            List bookings = BookingRepository.DefaultImpls.findBookingsNeedingReminder$default(this.bookingRepository, targetDate, BookingStatus.CONFIRMED, false, null, 8, null);
            this.logger.info("Found " + bookings.size() + " bookings needing 72-hour reminders for date: " + targetDate);
            Iterable $this$forEach$iv = bookings;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Booking booking = (Booking)element$iv;
                boolean bl = false;
                try {
                    this.emailService.send72HourReminder(booking);
                    Booking updatedBooking = Booking.copy$default(booking, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, true, false, null, null, null, null, null, null, Integer.MAX_VALUE, 127, null);
                    this.bookingRepository.save(updatedBooking);
                    this.logger.info("Successfully sent 72-hour reminder for booking ID: " + booking.getId() + ", confirmation: " + booking.getConfirmationNumber());
                }
                catch (Exception e) {
                    this.logger.error("Failed to send 72-hour reminder for booking ID: " + booking.getId(), (Throwable)e);
                }
            }
            this.logger.info("Completed 72-hour reminder email job. Sent " + bookings.size() + " reminders");
        }
        catch (Exception e) {
            this.logger.error("Error in 72-hour reminder job", (Throwable)e);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Scheduled(cron="0 30 * * * *")
    @Transactional
    public void send24HourReminders() {
        if (!this.is24HrRunning.compareAndSet(false, true)) {
            this.logger.warn("Skipping 24-hour reminder job -- previous run still active");
            return;
        }
        try {
            this.doSend24HourReminders();
        }
        finally {
            this.is24HrRunning.set(false);
        }
    }

    private void doSend24HourReminders() {
        this.logger.info("Starting 24-hour reminder email job");
        LocalDate targetDate = LocalDate.now().plusDays(1L);
        try {
            Intrinsics.checkNotNull((Object)targetDate);
            List bookings = BookingRepository.DefaultImpls.findBookingsNeedingReminder$default(this.bookingRepository, targetDate, BookingStatus.CONFIRMED, null, false, 4, null);
            this.logger.info("Found " + bookings.size() + " bookings needing 24-hour reminders for date: " + targetDate);
            Iterable $this$forEach$iv = bookings;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Booking booking = (Booking)element$iv;
                boolean bl = false;
                try {
                    this.emailService.send24HourReminder(booking);
                    Booking updatedBooking = Booking.copy$default(booking, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, true, null, null, null, null, null, null, -1, 126, null);
                    this.bookingRepository.save(updatedBooking);
                    this.logger.info("Successfully sent 24-hour reminder for booking ID: " + booking.getId() + ", confirmation: " + booking.getConfirmationNumber());
                }
                catch (Exception e) {
                    this.logger.error("Failed to send 24-hour reminder for booking ID: " + booking.getId(), (Throwable)e);
                }
            }
            this.logger.info("Completed 24-hour reminder email job. Sent " + bookings.size() + " reminders");
        }
        catch (Exception e) {
            this.logger.error("Error in 24-hour reminder job", (Throwable)e);
        }
    }

    @Transactional
    @NotNull
    public Map<String, Integer> sendAllPendingReminders() {
        this.logger.info("Manually triggered: sending all pending reminders");
        int reminder72Count = 0;
        int reminder24Count = 0;
        LocalDate targetDate72 = LocalDate.now().plusDays(3L);
        Intrinsics.checkNotNull((Object)targetDate72);
        List bookings72 = BookingRepository.DefaultImpls.findBookingsNeedingReminder$default(this.bookingRepository, targetDate72, BookingStatus.CONFIRMED, false, null, 8, null);
        Iterable $this$forEach$iv = bookings72;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Booking booking = (Booking)element$iv;
            boolean bl = false;
            try {
                this.emailService.send72HourReminder(booking);
                Booking updatedBooking = Booking.copy$default(booking, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, true, false, null, null, null, null, null, null, Integer.MAX_VALUE, 127, null);
                this.bookingRepository.save(updatedBooking);
                int n = reminder72Count;
                reminder72Count = n + 1;
            }
            catch (Exception e) {
                this.logger.error("Failed to send 72-hour reminder for booking ID: " + booking.getId(), (Throwable)e);
            }
        }
        LocalDate targetDate24 = LocalDate.now().plusDays(1L);
        Intrinsics.checkNotNull((Object)targetDate24);
        List bookings24 = BookingRepository.DefaultImpls.findBookingsNeedingReminder$default(this.bookingRepository, targetDate24, BookingStatus.CONFIRMED, null, false, 4, null);
        Iterable $this$forEach$iv2 = bookings24;
        boolean $i$f$forEach2 = false;
        for (Object element$iv : $this$forEach$iv2) {
            Booking booking = (Booking)element$iv;
            boolean bl = false;
            try {
                this.emailService.send24HourReminder(booking);
                Booking updatedBooking = Booking.copy$default(booking, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, true, null, null, null, null, null, null, -1, 126, null);
                this.bookingRepository.save(updatedBooking);
                int n = reminder24Count;
                reminder24Count = n + 1;
            }
            catch (Exception e) {
                this.logger.error("Failed to send 24-hour reminder for booking ID: " + booking.getId(), (Throwable)e);
            }
        }
        this.logger.info("Manual reminder job completed. 72-hour: " + reminder72Count + ", 24-hour: " + reminder24Count);
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"reminder72HoursSent", (Object)reminder72Count), TuplesKt.to((Object)"reminder24HoursSent", (Object)reminder24Count)};
        return MapsKt.mapOf((Pair[])pairArray);
    }
}

