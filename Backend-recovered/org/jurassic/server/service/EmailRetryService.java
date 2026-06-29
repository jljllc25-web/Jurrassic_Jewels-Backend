/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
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

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.entity.Booking;
import org.jurassic.server.repository.BookingRepository;
import org.jurassic.server.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0012J\b\u0010\u000e\u001a\u00020\rH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lorg/jurassic/server/service/EmailRetryService;", "", "bookingRepository", "Lorg/jurassic/server/repository/BookingRepository;", "emailService", "Lorg/jurassic/server/service/EmailService;", "(Lorg/jurassic/server/repository/BookingRepository;Lorg/jurassic/server/service/EmailService;)V", "isRunning", "Ljava/util/concurrent/atomic/AtomicBoolean;", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "doRetry", "", "retryFailedConfirmationEmails", "server"})
@SourceDebugExtension(value={"SMAP\nEmailRetryService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailRetryService.kt\norg/jurassic/server/service/EmailRetryService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1855#2,2:64\n*S KotlinDebug\n*F\n+ 1 EmailRetryService.kt\norg/jurassic/server/service/EmailRetryService\n*L\n48#1:64,2\n*E\n"})
public class EmailRetryService {
    @NotNull
    private final BookingRepository bookingRepository;
    @NotNull
    private final EmailService emailService;
    private final Logger logger;
    @NotNull
    private final AtomicBoolean isRunning;

    public EmailRetryService(@NotNull BookingRepository bookingRepository, @NotNull EmailService emailService) {
        Intrinsics.checkNotNullParameter((Object)bookingRepository, (String)"bookingRepository");
        Intrinsics.checkNotNullParameter((Object)emailService, (String)"emailService");
        this.bookingRepository = bookingRepository;
        this.emailService = emailService;
        this.logger = LoggerFactory.getLogger(EmailRetryService.class);
        this.isRunning = new AtomicBoolean(false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Scheduled(cron="0 */10 * * * *")
    @Transactional
    public void retryFailedConfirmationEmails() {
        if (!this.isRunning.compareAndSet(false, true)) {
            this.logger.warn("Skipping email retry job -- previous run still active");
            return;
        }
        try {
            this.doRetry();
        }
        finally {
            this.isRunning.set(false);
        }
    }

    private void doRetry() {
        this.logger.info("Starting confirmation email retry job");
        LocalDateTime cutoff = LocalDateTime.now().minusDays(7L);
        Intrinsics.checkNotNull((Object)cutoff);
        List<Booking> bookings = this.bookingRepository.findBookingsWithFailedConfirmationEmail(cutoff);
        if (bookings.isEmpty()) {
            this.logger.info("No bookings with unsent confirmation emails found");
            return;
        }
        this.logger.info("Found " + bookings.size() + " bookings with unsent confirmation emails");
        int successCount = 0;
        Iterable $this$forEach$iv = bookings;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Booking booking = (Booking)element$iv;
            boolean bl = false;
            try {
                EmailService.sendBookingConfirmation$default(this.emailService, booking, null, 2, null);
                Booking updated = Booking.copy$default(booking, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, false, false, null, null, null, null, null, null, -1073741825, 127, null);
                this.bookingRepository.save(updated);
                ++successCount;
                this.logger.info("Retry succeeded for booking ID: " + booking.getId() + ", confirmation: " + booking.getConfirmationNumber());
            }
            catch (Exception e) {
                this.logger.error("Retry failed for booking ID: " + booking.getId() + ": " + e.getMessage());
            }
        }
        this.logger.info("Email retry job completed. " + successCount + "/" + bookings.size() + " emails sent successfully");
    }
}

