/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.activation.DataSource
 *  jakarta.mail.internet.MimeMessage
 *  jakarta.mail.util.ByteArrayDataSource
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.mail.MailException
 *  org.springframework.mail.SimpleMailMessage
 *  org.springframework.mail.javamail.JavaMailSender
 *  org.springframework.mail.javamail.MimeMessageHelper
 *  org.springframework.stereotype.Service
 */
package org.jurassic.server.service;

import jakarta.activation.DataSource;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.util.ByteArrayDataSource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.entity.Booking;
import org.jurassic.server.service.EmailAttachment;
import org.jurassic.server.service.IcsCalendarService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J \u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bH\u0016J\u001c\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0016J8\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0012J.\u0010!\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0012J\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010&\u001a\u00020'H\u0016J\u0018\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010)\u001a\u00020*H\u0016J \u0010+\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0016J\u001a\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u000200H\u0012R\u0012\u0010\u0007\u001a\u00020\b8\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\b8\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2={"Lorg/jurassic/server/service/EmailService;", "", "mailSender", "Lorg/springframework/mail/javamail/JavaMailSender;", "icsCalendarService", "Lorg/jurassic/server/service/IcsCalendarService;", "(Lorg/springframework/mail/javamail/JavaMailSender;Lorg/jurassic/server/service/IcsCalendarService;)V", "fromEmail", "", "frontendBaseUrl", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "send24HourReminder", "", "booking", "Lorg/jurassic/server/entity/Booking;", "send72HourReminder", "sendBookingConfirmation", "invoicePdf", "", "sendBookingQueryResponse", "queryMessage", "adminResponse", "sendCancellationConfirmation", "cancellationReason", "sendEmailWithAttachment", "to", "subject", "text", "attachmentData", "attachmentFilename", "attachmentContentType", "sendEmailWithMultipleAttachments", "attachments", "", "Lorg/jurassic/server/service/EmailAttachment;", "sendRefundConfirmation", "refundedAmount", "Ljava/math/BigDecimal;", "sendRescheduleConfirmation", "oldDate", "Ljava/time/LocalDate;", "sendSimpleMessage", "sendWithRetry", "message", "Ljakarta/mail/internet/MimeMessage;", "maxRetries", "", "server"})
@SourceDebugExtension(value={"SMAP\nEmailService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailService.kt\norg/jurassic/server/service/EmailService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,625:1\n1855#2,2:626\n1#3:628\n*S KotlinDebug\n*F\n+ 1 EmailService.kt\norg/jurassic/server/service/EmailService\n*L\n207#1:626,2\n*E\n"})
public class EmailService {
    @NotNull
    private final JavaMailSender mailSender;
    @NotNull
    private final IcsCalendarService icsCalendarService;
    private final Logger logger;
    @Value(value="${spring.mail.from:info@jurassiclivingjewelsusa.com}")
    private String fromEmail;
    @Value(value="${frontend.base-url}")
    private String frontendBaseUrl;

    public EmailService(@NotNull JavaMailSender mailSender, @NotNull IcsCalendarService icsCalendarService) {
        Intrinsics.checkNotNullParameter((Object)mailSender, (String)"mailSender");
        Intrinsics.checkNotNullParameter((Object)icsCalendarService, (String)"icsCalendarService");
        this.mailSender = mailSender;
        this.icsCalendarService = icsCalendarService;
        this.logger = LoggerFactory.getLogger(EmailService.class);
    }

    private void sendWithRetry(MimeMessage message, int maxRetries) {
        MailException lastException = null;
        for (int i = 0; i < maxRetries; ++i) {
            int attempt = i;
            boolean bl = false;
            try {
                this.mailSender.send(message);
                return;
            }
            catch (MailException e) {
                lastException = e;
                this.logger.warn("Email send attempt " + (attempt + 1) + "/" + maxRetries + " failed: " + e.getMessage());
                if (attempt >= maxRetries - 1) continue;
                Thread.sleep(2000L * (long)(attempt + 1));
                continue;
            }
        }
        MailException mailException = lastException;
        Intrinsics.checkNotNull(mailException);
        throw (Throwable)mailException;
    }

    static /* synthetic */ void sendWithRetry$default(EmailService emailService, MimeMessage mimeMessage, int n, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendWithRetry");
        }
        if ((n2 & 2) != 0) {
            n = 3;
        }
        emailService.sendWithRetry(mimeMessage, n);
    }

    public void sendSimpleMessage(@NotNull String to, @NotNull String subject, @NotNull String text) {
        Intrinsics.checkNotNullParameter((Object)to, (String)"to");
        Intrinsics.checkNotNullParameter((Object)subject, (String)"subject");
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            String string = this.fromEmail;
            if (string == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"fromEmail");
                string = null;
            }
            message.setFrom(string);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            this.mailSender.send(message);
            this.logger.info("Email sent successfully to: " + to + " with subject: " + subject);
        }
        catch (Exception e) {
            this.logger.error("Failed to send email to: " + to + ". Error: " + e.getMessage(), (Throwable)e);
            throw new RuntimeException("Failed to send email: " + e.getMessage(), e);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void sendBookingConfirmation(@NotNull Booking booking, @Nullable byte[] invoicePdf) {
        void $this$sendBookingConfirmation_u24lambda_u242;
        List list;
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter((Object)booking, (String)"booking");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        String formattedDate = booking.getSelectedDate().format(dateFormatter);
        String subject = "Booking Confirmation - Jurassic Living Jewels";
        StringBuilder $this$sendBookingConfirmation_u24lambda_u241 = stringBuilder = new StringBuilder();
        boolean $i$a$-buildString-EmailService$sendBookingConfirmation$emailBody$22 = false;
        StringBuilder stringBuilder2 = $this$sendBookingConfirmation_u24lambda_u241.append("Dear " + booking.getFirstName() + " " + booking.getLastName() + ",");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingConfirmation_u24lambda_u241.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder3 = $this$sendBookingConfirmation_u24lambda_u241.append("Your booking is confirmed.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder4 = $this$sendBookingConfirmation_u24lambda_u241.append("Confirmation #: " + booking.getConfirmationNumber());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder5 = $this$sendBookingConfirmation_u24lambda_u241.append("Date: " + formattedDate);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingConfirmation_u24lambda_u241.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder6 = $this$sendBookingConfirmation_u24lambda_u241.append("Full details are in the attached PDF invoice.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder7 = $this$sendBookingConfirmation_u24lambda_u241.append("An .ics calendar file is also attached to add this trip to your calendar.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingConfirmation_u24lambda_u241.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder8 = $this$sendBookingConfirmation_u24lambda_u241;
        String string = this.frontendBaseUrl;
        if (string == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"frontendBaseUrl");
            string = null;
        }
        StringBuilder stringBuilder9 = stringBuilder8.append("Manage your booking: " + string + "/bookings");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingConfirmation_u24lambda_u241.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder10 = $this$sendBookingConfirmation_u24lambda_u241.append("Thank you,\nJurassic Living Jewels");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder10, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder10.append('\n'), (String)"append(...)");
        String string2 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
        String emailBody = string2;
        byte[] icsFile = this.icsCalendarService.generateIcsFile(booking);
        List $i$a$-buildString-EmailService$sendBookingConfirmation$emailBody$22 = list = CollectionsKt.createListBuilder();
        String string3 = emailBody;
        String string4 = subject;
        String string5 = booking.getEmail();
        EmailService emailService = this;
        boolean bl = false;
        $this$sendBookingConfirmation_u24lambda_u242.add(new EmailAttachment(icsFile, "Fishing_Trip_" + booking.getConfirmationNumber() + ".ics", "text/calendar"));
        if (invoicePdf != null) {
            $this$sendBookingConfirmation_u24lambda_u242.add(new EmailAttachment(invoicePdf, "Invoice_" + booking.getConfirmationNumber() + ".pdf", "application/pdf"));
        }
        Unit unit = Unit.INSTANCE;
        emailService.sendEmailWithMultipleAttachments(string5, string4, string3, CollectionsKt.build((List)list));
        this.logger.info("Booking confirmation email with calendar file sent for booking ID: " + booking.getId() + ", confirmation: " + booking.getConfirmationNumber());
    }

    public static /* synthetic */ void sendBookingConfirmation$default(EmailService emailService, Booking booking, byte[] byArray, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendBookingConfirmation");
        }
        if ((n & 2) != 0) {
            byArray = null;
        }
        emailService.sendBookingConfirmation(booking, byArray);
    }

    private void sendEmailWithAttachment(String to, String subject, String text, byte[] attachmentData, String attachmentFilename, String attachmentContentType) {
        try {
            MimeMessage mimeMessage = this.mailSender.createMimeMessage();
            Intrinsics.checkNotNullExpressionValue((Object)mimeMessage, (String)"createMimeMessage(...)");
            MimeMessage mimeMessage2 = mimeMessage;
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage2, true, "UTF-8");
            String string = this.fromEmail;
            if (string == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"fromEmail");
                string = null;
            }
            helper.setFrom(string);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text);
            ByteArrayDataSource dataSource = new ByteArrayDataSource(attachmentData, attachmentContentType);
            helper.addAttachment(attachmentFilename, (DataSource)dataSource);
            EmailService.sendWithRetry$default(this, mimeMessage2, 0, 2, null);
            this.logger.info("Email with attachment sent successfully to: " + to + " with subject: " + subject);
        }
        catch (Exception e) {
            this.logger.error("Failed to send email with attachment to: " + to + ". Error: " + e.getMessage(), (Throwable)e);
            throw new RuntimeException("Failed to send email with attachment: " + e.getMessage(), e);
        }
    }

    private void sendEmailWithMultipleAttachments(String to, String subject, String text, List<EmailAttachment> attachments) {
        try {
            MimeMessage mimeMessage = this.mailSender.createMimeMessage();
            Intrinsics.checkNotNullExpressionValue((Object)mimeMessage, (String)"createMimeMessage(...)");
            MimeMessage mimeMessage2 = mimeMessage;
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage2, true, "UTF-8");
            String string = this.fromEmail;
            if (string == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"fromEmail");
                string = null;
            }
            helper.setFrom(string);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text);
            Iterable $this$forEach$iv = attachments;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                EmailAttachment attachment = (EmailAttachment)element$iv;
                boolean bl = false;
                ByteArrayDataSource dataSource = new ByteArrayDataSource(attachment.getData(), attachment.getContentType());
                helper.addAttachment(attachment.getFilename(), (DataSource)dataSource);
            }
            EmailService.sendWithRetry$default(this, mimeMessage2, 0, 2, null);
            this.logger.info("Email with " + attachments.size() + " attachment(s) sent successfully to: " + to + " with subject: " + subject);
        }
        catch (Exception e) {
            this.logger.error("Failed to send email with attachments to: " + to + ". Error: " + e.getMessage(), (Throwable)e);
            throw new RuntimeException("Failed to send email with attachments: " + e.getMessage(), e);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void send72HourReminder(@NotNull Booking booking) {
        String string;
        Object object;
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter((Object)booking, (String)"booking");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        String formattedDate = booking.getSelectedDate().format(dateFormatter);
        String subject = "Reminder: Your Fishing Trip is in 3 Days - Jurassic Living Jewels";
        StringBuilder $this$send72HourReminder_u24lambda_u245 = stringBuilder = new StringBuilder();
        boolean bl = false;
        StringBuilder stringBuilder2 = $this$send72HourReminder_u24lambda_u245.append("Dear " + booking.getFirstName() + " " + booking.getLastName() + ",");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send72HourReminder_u24lambda_u245.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder3 = $this$send72HourReminder_u24lambda_u245.append("This is a friendly reminder that your fishing adventure with Jurassic Living Jewels");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder4 = $this$send72HourReminder_u24lambda_u245.append("is coming up in 3 days!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send72HourReminder_u24lambda_u245.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder5 = $this$send72HourReminder_u24lambda_u245.append("\ud83d\udcc5 ADD TO CALENDAR: An .ics calendar file is attached to this email.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder6 = $this$send72HourReminder_u24lambda_u245.append("Tap/click the attachment to add this trip to your calendar!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send72HourReminder_u24lambda_u245.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder7 = $this$send72HourReminder_u24lambda_u245.append("BOOKING DETAILS");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder8 = $this$send72HourReminder_u24lambda_u245.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder9 = $this$send72HourReminder_u24lambda_u245.append("Confirmation Number: " + booking.getConfirmationNumber());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder10 = $this$send72HourReminder_u24lambda_u245.append("Date: " + formattedDate);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder10, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder10.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder11 = $this$send72HourReminder_u24lambda_u245.append("Number of Guests: " + booking.getNumberOfGuests());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder11, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder11.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder12 = $this$send72HourReminder_u24lambda_u245;
        String string2 = booking.getPackageType().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        Object object2 = string2;
        if (((CharSequence)object2).length() > 0) {
            void it;
            char c = ((String)object2).charAt(0);
            StringBuilder stringBuilder13 = new StringBuilder();
            boolean bl2 = false;
            String string3 = String.valueOf((char)it);
            Intrinsics.checkNotNull((Object)string3, (String)"null cannot be cast to non-null type java.lang.String");
            String string4 = string3.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toUpperCase(...)");
            StringBuilder stringBuilder14 = stringBuilder13.append((Object)string4);
            object = object2;
            int n = 1;
            String string5 = ((String)object).substring(n);
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"substring(...)");
            string = stringBuilder14.append(string5).toString();
        } else {
            string = object2;
        }
        object2 = "Package: " + string;
        StringBuilder stringBuilder15 = stringBuilder12.append((String)object2);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send72HourReminder_u24lambda_u245.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder16 = $this$send72HourReminder_u24lambda_u245.append("PAYMENT INFORMATION");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder17 = $this$send72HourReminder_u24lambda_u245.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17.append('\n'), (String)"append(...)");
        stringBuilder12 = $this$send72HourReminder_u24lambda_u245;
        object = "%.2f";
        Object[] objectArray = new Object[]{booking.getDepositAmount()};
        String string6 = String.format((String)object, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"format(...)");
        object2 = "Deposit Paid: $" + string6;
        StringBuilder stringBuilder18 = stringBuilder12.append((String)object2);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18.append('\n'), (String)"append(...)");
        stringBuilder12 = $this$send72HourReminder_u24lambda_u245;
        object = "%.2f";
        objectArray = new Object[]{booking.getTotalAmount().subtract(booking.getDepositAmount())};
        String string7 = String.format((String)object, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"format(...)");
        object2 = "Balance Due on Trip Day: $" + string7;
        StringBuilder stringBuilder19 = stringBuilder12.append((String)object2);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send72HourReminder_u24lambda_u245.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder20 = $this$send72HourReminder_u24lambda_u245.append("WHAT TO BRING");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder21 = $this$send72HourReminder_u24lambda_u245.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder22 = $this$send72HourReminder_u24lambda_u245.append("\u2022 Your confirmation number: " + booking.getConfirmationNumber());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder23 = $this$send72HourReminder_u24lambda_u245.append("\u2022 Valid fishing license (required)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder24 = $this$send72HourReminder_u24lambda_u245.append("\u2022 Appropriate clothing for the weather");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder25 = $this$send72HourReminder_u24lambda_u245.append("\u2022 Sunscreen and sunglasses");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder26 = $this$send72HourReminder_u24lambda_u245.append("\u2022 Food and beverages for the day");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder27 = $this$send72HourReminder_u24lambda_u245.append("\u2022 Camera for capturing your catches!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send72HourReminder_u24lambda_u245.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder28 = $this$send72HourReminder_u24lambda_u245.append("CANCELLATION POLICY");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder29 = $this$send72HourReminder_u24lambda_u245.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder30 = $this$send72HourReminder_u24lambda_u245.append("If you need to reschedule or cancel, please contact us as soon as possible.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder31 = $this$send72HourReminder_u24lambda_u245.append("Rescheduling is available for bookings at least 10 days in advance.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder31, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder31.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send72HourReminder_u24lambda_u245.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder32 = $this$send72HourReminder_u24lambda_u245.append("QUESTIONS?");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder32, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder32.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder33 = $this$send72HourReminder_u24lambda_u245.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder33, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder33.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder34 = $this$send72HourReminder_u24lambda_u245.append("If you have any questions, please contact us:");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder34, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder34.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder35 = $this$send72HourReminder_u24lambda_u245.append("Email: info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder35, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder35.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder36 = $this$send72HourReminder_u24lambda_u245.append("Phone: " + booking.getPhone());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder36, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder36.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send72HourReminder_u24lambda_u245.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder37 = $this$send72HourReminder_u24lambda_u245.append("We're excited to have you on board!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder37, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder37.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send72HourReminder_u24lambda_u245.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder38 = $this$send72HourReminder_u24lambda_u245.append("Best regards,");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder38, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder38.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder39 = $this$send72HourReminder_u24lambda_u245.append("Jurassic Living Jewels Team");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder39, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder39.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder40 = $this$send72HourReminder_u24lambda_u245.append("info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder40, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder40.append('\n'), (String)"append(...)");
        String string8 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string8, (String)"toString(...)");
        String emailBody = string8;
        byte[] icsFile = this.icsCalendarService.generateIcsFile(booking);
        try {
            this.sendEmailWithAttachment(booking.getEmail(), subject, emailBody, icsFile, "Fishing_Trip_" + booking.getConfirmationNumber() + ".ics", "text/calendar");
            this.logger.info("72-hour reminder email with calendar file sent for booking ID: " + booking.getId() + ", confirmation: " + booking.getConfirmationNumber());
        }
        catch (Exception e) {
            this.logger.error("Failed to send 72-hour reminder email for booking ID: " + booking.getId(), (Throwable)e);
            throw e;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void send24HourReminder(@NotNull Booking booking) {
        String string;
        Object object;
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter((Object)booking, (String)"booking");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        String formattedDate = booking.getSelectedDate().format(dateFormatter);
        String subject = "Tomorrow's the Day! Your Fishing Trip with Jurassic Living Jewels";
        StringBuilder $this$send24HourReminder_u24lambda_u247 = stringBuilder = new StringBuilder();
        boolean bl = false;
        StringBuilder stringBuilder2 = $this$send24HourReminder_u24lambda_u247.append("Dear " + booking.getFirstName() + " " + booking.getLastName() + ",");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send24HourReminder_u24lambda_u247.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder3 = $this$send24HourReminder_u24lambda_u247.append("Get ready! Your fishing adventure with Jurassic Living Jewels is TOMORROW!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send24HourReminder_u24lambda_u247.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder4 = $this$send24HourReminder_u24lambda_u247.append("\ud83d\udcc5 ADD TO CALENDAR: An .ics calendar file is attached to this email.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder5 = $this$send24HourReminder_u24lambda_u247.append("Tap/click the attachment to add this trip to your calendar!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send24HourReminder_u24lambda_u247.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder6 = $this$send24HourReminder_u24lambda_u247.append("BOOKING DETAILS");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder7 = $this$send24HourReminder_u24lambda_u247.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder8 = $this$send24HourReminder_u24lambda_u247.append("Confirmation Number: " + booking.getConfirmationNumber());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder9 = $this$send24HourReminder_u24lambda_u247.append("Date: " + formattedDate);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder10 = $this$send24HourReminder_u24lambda_u247.append("Number of Guests: " + booking.getNumberOfGuests());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder10, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder10.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder11 = $this$send24HourReminder_u24lambda_u247;
        String string2 = booking.getPackageType().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        Object object2 = string2;
        if (((CharSequence)object2).length() > 0) {
            void it;
            char c = ((String)object2).charAt(0);
            StringBuilder stringBuilder12 = new StringBuilder();
            boolean bl2 = false;
            String string3 = String.valueOf((char)it);
            Intrinsics.checkNotNull((Object)string3, (String)"null cannot be cast to non-null type java.lang.String");
            String string4 = string3.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toUpperCase(...)");
            StringBuilder stringBuilder13 = stringBuilder12.append((Object)string4);
            object = object2;
            int n = 1;
            String string5 = ((String)object).substring(n);
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"substring(...)");
            string = stringBuilder13.append(string5).toString();
        } else {
            string = object2;
        }
        object2 = "Package: " + string;
        StringBuilder stringBuilder14 = stringBuilder11.append((String)object2);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder14, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder14.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send24HourReminder_u24lambda_u247.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder15 = $this$send24HourReminder_u24lambda_u247.append("FINAL REMINDERS");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder16 = $this$send24HourReminder_u24lambda_u247.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder17 = $this$send24HourReminder_u24lambda_u247.append("\u2713 Arrive 15 minutes early");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder18 = $this$send24HourReminder_u24lambda_u247.append("\u2713 Bring your confirmation number: " + booking.getConfirmationNumber());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18.append('\n'), (String)"append(...)");
        stringBuilder11 = $this$send24HourReminder_u24lambda_u247;
        object = "%.2f";
        Object[] objectArray = new Object[]{booking.getTotalAmount().subtract(booking.getDepositAmount())};
        String string6 = String.format((String)object, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"format(...)");
        object2 = "\u2713 Balance due: $" + string6;
        StringBuilder stringBuilder19 = stringBuilder11.append((String)object2);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder20 = $this$send24HourReminder_u24lambda_u247.append("\u2713 Valid fishing license required");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder21 = $this$send24HourReminder_u24lambda_u247.append("\u2713 Check weather and dress appropriately");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send24HourReminder_u24lambda_u247.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder22 = $this$send24HourReminder_u24lambda_u247.append("WHAT TO BRING");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder23 = $this$send24HourReminder_u24lambda_u247.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder24 = $this$send24HourReminder_u24lambda_u247.append("\u2022 Valid fishing license (REQUIRED)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder25 = $this$send24HourReminder_u24lambda_u247.append("\u2022 Weather-appropriate clothing");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder26 = $this$send24HourReminder_u24lambda_u247.append("\u2022 Sunscreen and sunglasses");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder27 = $this$send24HourReminder_u24lambda_u247.append("\u2022 Food and beverages");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder28 = $this$send24HourReminder_u24lambda_u247.append("\u2022 Camera to capture your trophy catches!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send24HourReminder_u24lambda_u247.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder29 = $this$send24HourReminder_u24lambda_u247.append("WEATHER CHECK");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder30 = $this$send24HourReminder_u24lambda_u247.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder31 = $this$send24HourReminder_u24lambda_u247.append("Please check the local weather forecast and plan accordingly.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder31, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder31.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder32 = $this$send24HourReminder_u24lambda_u247.append("If there are severe weather concerns, we will contact you directly.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder32, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder32.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send24HourReminder_u24lambda_u247.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder33 = $this$send24HourReminder_u24lambda_u247.append("LAST-MINUTE QUESTIONS?");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder33, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder33.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder34 = $this$send24HourReminder_u24lambda_u247.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder34, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder34.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder35 = $this$send24HourReminder_u24lambda_u247.append("Contact us immediately:");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder35, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder35.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder36 = $this$send24HourReminder_u24lambda_u247.append("Email: info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder36, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder36.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder37 = $this$send24HourReminder_u24lambda_u247.append("Phone: " + booking.getPhone());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder37, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder37.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send24HourReminder_u24lambda_u247.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder38 = $this$send24HourReminder_u24lambda_u247.append("We can't wait to see you tomorrow!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder38, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder38.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$send24HourReminder_u24lambda_u247.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder39 = $this$send24HourReminder_u24lambda_u247.append("Tight lines,");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder39, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder39.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder40 = $this$send24HourReminder_u24lambda_u247.append("Jurassic Living Jewels Team");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder40, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder40.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder41 = $this$send24HourReminder_u24lambda_u247.append("info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder41, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder41.append('\n'), (String)"append(...)");
        String string7 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"toString(...)");
        String emailBody = string7;
        byte[] icsFile = this.icsCalendarService.generateIcsFile(booking);
        try {
            this.sendEmailWithAttachment(booking.getEmail(), subject, emailBody, icsFile, "Fishing_Trip_" + booking.getConfirmationNumber() + ".ics", "text/calendar");
            this.logger.info("24-hour reminder email with calendar file sent for booking ID: " + booking.getId() + ", confirmation: " + booking.getConfirmationNumber());
        }
        catch (Exception e) {
            this.logger.error("Failed to send 24-hour reminder email for booking ID: " + booking.getId(), (Throwable)e);
            throw e;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void sendRescheduleConfirmation(@NotNull Booking booking, @NotNull LocalDate oldDate) {
        String string;
        Object object;
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter((Object)booking, (String)"booking");
        Intrinsics.checkNotNullParameter((Object)oldDate, (String)"oldDate");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        String oldDateFormatted = oldDate.format(dateFormatter);
        String newDateFormatted = booking.getSelectedDate().format(dateFormatter);
        String subject = "Booking Rescheduled - Jurassic Living Jewels";
        StringBuilder $this$sendRescheduleConfirmation_u24lambda_u249 = stringBuilder = new StringBuilder();
        boolean bl = false;
        StringBuilder stringBuilder2 = $this$sendRescheduleConfirmation_u24lambda_u249.append("Dear " + booking.getFirstName() + " " + booking.getLastName() + ",");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRescheduleConfirmation_u24lambda_u249.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder3 = $this$sendRescheduleConfirmation_u24lambda_u249.append("Your fishing trip has been successfully rescheduled!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRescheduleConfirmation_u24lambda_u249.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder4 = $this$sendRescheduleConfirmation_u24lambda_u249.append("\ud83d\udcc5 ADD TO CALENDAR: An updated .ics calendar file is attached.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder5 = $this$sendRescheduleConfirmation_u24lambda_u249.append("Tap/click the attachment to update your calendar with the new date!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRescheduleConfirmation_u24lambda_u249.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder6 = $this$sendRescheduleConfirmation_u24lambda_u249.append("RESCHEDULE DETAILS");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder7 = $this$sendRescheduleConfirmation_u24lambda_u249.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder8 = $this$sendRescheduleConfirmation_u24lambda_u249.append("Confirmation Number: " + booking.getConfirmationNumber());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder9 = $this$sendRescheduleConfirmation_u24lambda_u249.append("Original Date: " + oldDateFormatted);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder10 = $this$sendRescheduleConfirmation_u24lambda_u249.append("New Date: " + newDateFormatted);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder10, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder10.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder11 = $this$sendRescheduleConfirmation_u24lambda_u249.append("Number of Guests: " + booking.getNumberOfGuests());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder11, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder11.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder12 = $this$sendRescheduleConfirmation_u24lambda_u249;
        String string2 = booking.getPackageType().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        Object object2 = string2;
        if (((CharSequence)object2).length() > 0) {
            void it;
            char c = ((String)object2).charAt(0);
            StringBuilder stringBuilder13 = new StringBuilder();
            boolean bl2 = false;
            String string3 = String.valueOf((char)it);
            Intrinsics.checkNotNull((Object)string3, (String)"null cannot be cast to non-null type java.lang.String");
            String string4 = string3.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toUpperCase(...)");
            StringBuilder stringBuilder14 = stringBuilder13.append((Object)string4);
            object = object2;
            int n = 1;
            String string5 = ((String)object).substring(n);
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"substring(...)");
            string = stringBuilder14.append(string5).toString();
        } else {
            string = object2;
        }
        object2 = "Package: " + string;
        StringBuilder stringBuilder15 = stringBuilder12.append((String)object2);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRescheduleConfirmation_u24lambda_u249.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder16 = $this$sendRescheduleConfirmation_u24lambda_u249.append("PAYMENT INFORMATION");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder17 = $this$sendRescheduleConfirmation_u24lambda_u249.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17.append('\n'), (String)"append(...)");
        stringBuilder12 = $this$sendRescheduleConfirmation_u24lambda_u249;
        object = "%.2f";
        Object[] objectArray = new Object[]{booking.getDepositAmount()};
        String string6 = String.format((String)object, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"format(...)");
        object2 = "Deposit Paid: $" + string6;
        StringBuilder stringBuilder18 = stringBuilder12.append((String)object2);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18.append('\n'), (String)"append(...)");
        stringBuilder12 = $this$sendRescheduleConfirmation_u24lambda_u249;
        object = "%.2f";
        objectArray = new Object[]{booking.getTotalAmount()};
        String string7 = String.format((String)object, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"format(...)");
        object2 = "Total Amount: $" + string7;
        StringBuilder stringBuilder19 = stringBuilder12.append((String)object2);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19.append('\n'), (String)"append(...)");
        stringBuilder12 = $this$sendRescheduleConfirmation_u24lambda_u249;
        object = "%.2f";
        objectArray = new Object[]{booking.getTotalAmount().subtract(booking.getDepositAmount())};
        String string8 = String.format((String)object, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string8, (String)"format(...)");
        object2 = "Balance Due: $" + string8;
        StringBuilder stringBuilder20 = stringBuilder12.append((String)object2);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRescheduleConfirmation_u24lambda_u249.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder21 = $this$sendRescheduleConfirmation_u24lambda_u249.append("IMPORTANT REMINDERS");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder22 = $this$sendRescheduleConfirmation_u24lambda_u249.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder23 = $this$sendRescheduleConfirmation_u24lambda_u249.append("\u2022 The balance is due on the day of your fishing trip");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder24 = $this$sendRescheduleConfirmation_u24lambda_u249.append("\u2022 Please arrive 15 minutes before your scheduled time");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder25 = $this$sendRescheduleConfirmation_u24lambda_u249.append("\u2022 Bring your confirmation number: " + booking.getConfirmationNumber());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder26 = $this$sendRescheduleConfirmation_u24lambda_u249.append("\u2022 Valid fishing license required");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder27 = $this$sendRescheduleConfirmation_u24lambda_u249.append("\u2022 You will receive reminder emails 72 hours and 24 hours before your trip");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRescheduleConfirmation_u24lambda_u249.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder28 = $this$sendRescheduleConfirmation_u24lambda_u249.append("CONTACT INFORMATION");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder29 = $this$sendRescheduleConfirmation_u24lambda_u249.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder30 = $this$sendRescheduleConfirmation_u24lambda_u249.append("Email: " + booking.getEmail());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder31 = $this$sendRescheduleConfirmation_u24lambda_u249.append("Phone: " + booking.getPhone());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder31, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder31.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRescheduleConfirmation_u24lambda_u249.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder32 = $this$sendRescheduleConfirmation_u24lambda_u249.append("To view your booking details, visit:");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder32, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder32.append('\n'), (String)"append(...)");
        stringBuilder12 = $this$sendRescheduleConfirmation_u24lambda_u249;
        String string9 = this.frontendBaseUrl;
        if (string9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"frontendBaseUrl");
            string9 = null;
        }
        StringBuilder stringBuilder33 = stringBuilder12.append(string9 + "/bookings");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder33, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder33.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRescheduleConfirmation_u24lambda_u249.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder34 = $this$sendRescheduleConfirmation_u24lambda_u249.append("If you have any questions, please contact us at");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder34, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder34.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder35 = $this$sendRescheduleConfirmation_u24lambda_u249.append("info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder35, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder35.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRescheduleConfirmation_u24lambda_u249.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder36 = $this$sendRescheduleConfirmation_u24lambda_u249.append("We look forward to seeing you on " + newDateFormatted + "!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder36, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder36.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRescheduleConfirmation_u24lambda_u249.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder37 = $this$sendRescheduleConfirmation_u24lambda_u249.append("Best regards,");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder37, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder37.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder38 = $this$sendRescheduleConfirmation_u24lambda_u249.append("Jurassic Living Jewels Team");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder38, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder38.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder39 = $this$sendRescheduleConfirmation_u24lambda_u249.append("info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder39, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder39.append('\n'), (String)"append(...)");
        String string10 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string10, (String)"toString(...)");
        String emailBody = string10;
        byte[] icsFile = this.icsCalendarService.generateIcsFile(booking);
        try {
            this.sendEmailWithAttachment(booking.getEmail(), subject, emailBody, icsFile, "Fishing_Trip_" + booking.getConfirmationNumber() + "_Rescheduled.ics", "text/calendar");
            this.logger.info("Reschedule confirmation email sent for booking ID: " + booking.getId() + ", confirmation: " + booking.getConfirmationNumber());
        }
        catch (Exception e) {
            this.logger.error("Failed to send reschedule confirmation email for booking ID: " + booking.getId(), (Throwable)e);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void sendCancellationConfirmation(@NotNull Booking booking, @Nullable String cancellationReason) {
        String string;
        Object object;
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter((Object)booking, (String)"booking");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        String formattedDate = booking.getSelectedDate().format(dateFormatter);
        String subject = "Booking Cancelled - Jurassic Living Jewels";
        StringBuilder $this$sendCancellationConfirmation_u24lambda_u2411 = stringBuilder = new StringBuilder();
        boolean bl = false;
        StringBuilder stringBuilder2 = $this$sendCancellationConfirmation_u24lambda_u2411.append("Dear " + booking.getFirstName() + " " + booking.getLastName() + ",");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendCancellationConfirmation_u24lambda_u2411.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder3 = $this$sendCancellationConfirmation_u24lambda_u2411.append("Your fishing trip booking has been cancelled as requested.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendCancellationConfirmation_u24lambda_u2411.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder4 = $this$sendCancellationConfirmation_u24lambda_u2411.append("CANCELLED BOOKING DETAILS");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder5 = $this$sendCancellationConfirmation_u24lambda_u2411.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder6 = $this$sendCancellationConfirmation_u24lambda_u2411.append("Confirmation Number: " + booking.getConfirmationNumber());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder7 = $this$sendCancellationConfirmation_u24lambda_u2411.append("Date: " + formattedDate);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder8 = $this$sendCancellationConfirmation_u24lambda_u2411.append("Number of Guests: " + booking.getNumberOfGuests());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder9 = $this$sendCancellationConfirmation_u24lambda_u2411;
        String string2 = booking.getPackageType().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        Object object2 = string2;
        if (((CharSequence)object2).length() > 0) {
            void it;
            char c = ((String)object2).charAt(0);
            StringBuilder stringBuilder10 = new StringBuilder();
            boolean bl2 = false;
            String string3 = String.valueOf((char)it);
            Intrinsics.checkNotNull((Object)string3, (String)"null cannot be cast to non-null type java.lang.String");
            String string4 = string3.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toUpperCase(...)");
            StringBuilder stringBuilder11 = stringBuilder10.append((Object)string4);
            object = object2;
            int n = 1;
            String string5 = ((String)object).substring(n);
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"substring(...)");
            string = stringBuilder11.append(string5).toString();
        } else {
            string = object2;
        }
        object2 = "Package: " + string;
        StringBuilder stringBuilder12 = stringBuilder9.append((String)object2);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder12, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder12.append('\n'), (String)"append(...)");
        if (cancellationReason != null) {
            Intrinsics.checkNotNullExpressionValue((Object)$this$sendCancellationConfirmation_u24lambda_u2411.append('\n'), (String)"append(...)");
            StringBuilder stringBuilder13 = $this$sendCancellationConfirmation_u24lambda_u2411.append("Cancellation Reason: " + cancellationReason);
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder13, (String)"append(...)");
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder13.append('\n'), (String)"append(...)");
        }
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendCancellationConfirmation_u24lambda_u2411.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder14 = $this$sendCancellationConfirmation_u24lambda_u2411.append("REFUND INFORMATION");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder14, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder14.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder15 = $this$sendCancellationConfirmation_u24lambda_u2411.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15.append('\n'), (String)"append(...)");
        stringBuilder9 = $this$sendCancellationConfirmation_u24lambda_u2411;
        object = "%.2f";
        Object[] objectArray = new Object[]{booking.getDepositAmount()};
        String string6 = String.format((String)object, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"format(...)");
        object2 = "Deposit Paid: $" + string6;
        StringBuilder stringBuilder16 = stringBuilder9.append((String)object2);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16.append('\n'), (String)"append(...)");
        long daysUntilBooking = ChronoUnit.DAYS.between(LocalDate.now(), booking.getSelectedDate());
        if (daysUntilBooking >= 10L) {
            Intrinsics.checkNotNullExpressionValue((Object)$this$sendCancellationConfirmation_u24lambda_u2411.append('\n'), (String)"append(...)");
            StringBuilder stringBuilder17 = $this$sendCancellationConfirmation_u24lambda_u2411.append("\u2713 Your deposit is eligible for a full refund");
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17, (String)"append(...)");
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17.append('\n'), (String)"append(...)");
            StringBuilder stringBuilder18 = $this$sendCancellationConfirmation_u24lambda_u2411.append("  (Cancellation made 10+ days in advance)");
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18, (String)"append(...)");
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18.append('\n'), (String)"append(...)");
            Intrinsics.checkNotNullExpressionValue((Object)$this$sendCancellationConfirmation_u24lambda_u2411.append('\n'), (String)"append(...)");
            StringBuilder stringBuilder19 = $this$sendCancellationConfirmation_u24lambda_u2411.append("Refund will be processed to your original payment method within 5-7 business days.");
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19, (String)"append(...)");
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19.append('\n'), (String)"append(...)");
        } else {
            Intrinsics.checkNotNullExpressionValue((Object)$this$sendCancellationConfirmation_u24lambda_u2411.append('\n'), (String)"append(...)");
            StringBuilder stringBuilder20 = $this$sendCancellationConfirmation_u24lambda_u2411.append("\u26a0 Your deposit is non-refundable");
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20, (String)"append(...)");
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20.append('\n'), (String)"append(...)");
            StringBuilder stringBuilder21 = $this$sendCancellationConfirmation_u24lambda_u2411.append("  (Cancellation made less than 10 days in advance)");
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21, (String)"append(...)");
            Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21.append('\n'), (String)"append(...)");
        }
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendCancellationConfirmation_u24lambda_u2411.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder22 = $this$sendCancellationConfirmation_u24lambda_u2411.append("We're sorry to see you cancel your trip.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder23 = $this$sendCancellationConfirmation_u24lambda_u2411.append("We hope to see you in the future!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendCancellationConfirmation_u24lambda_u2411.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder24 = $this$sendCancellationConfirmation_u24lambda_u2411.append("If you have any questions about this cancellation or would like to");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder25 = $this$sendCancellationConfirmation_u24lambda_u2411.append("rebook for a future date, please contact us:");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder26 = $this$sendCancellationConfirmation_u24lambda_u2411.append("Email: info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder27 = $this$sendCancellationConfirmation_u24lambda_u2411.append("Phone: " + booking.getPhone());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendCancellationConfirmation_u24lambda_u2411.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder28 = $this$sendCancellationConfirmation_u24lambda_u2411.append("Best regards,");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder29 = $this$sendCancellationConfirmation_u24lambda_u2411.append("Jurassic Living Jewels Team");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder30 = $this$sendCancellationConfirmation_u24lambda_u2411.append("info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30.append('\n'), (String)"append(...)");
        String string7 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"toString(...)");
        String emailBody = string7;
        try {
            this.sendSimpleMessage(booking.getEmail(), subject, emailBody);
            this.logger.info("Cancellation confirmation email sent for booking ID: " + booking.getId() + ", confirmation: " + booking.getConfirmationNumber());
        }
        catch (Exception e) {
            this.logger.error("Failed to send cancellation confirmation email for booking ID: " + booking.getId(), (Throwable)e);
        }
    }

    public static /* synthetic */ void sendCancellationConfirmation$default(EmailService emailService, Booking booking, String string, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendCancellationConfirmation");
        }
        if ((n & 2) != 0) {
            string = null;
        }
        emailService.sendCancellationConfirmation(booking, string);
    }

    public void sendRefundConfirmation(@NotNull Booking booking, @NotNull BigDecimal refundedAmount) {
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter((Object)booking, (String)"booking");
        Intrinsics.checkNotNullParameter((Object)refundedAmount, (String)"refundedAmount");
        String subject = "Refund Processed - Jurassic Living Jewels";
        StringBuilder $this$sendRefundConfirmation_u24lambda_u2412 = stringBuilder = new StringBuilder();
        boolean bl = false;
        StringBuilder stringBuilder2 = $this$sendRefundConfirmation_u24lambda_u2412.append("Dear " + booking.getFirstName() + " " + booking.getLastName() + ",");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRefundConfirmation_u24lambda_u2412.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder3 = $this$sendRefundConfirmation_u24lambda_u2412.append("Your refund has been processed successfully.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRefundConfirmation_u24lambda_u2412.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder4 = $this$sendRefundConfirmation_u24lambda_u2412.append("REFUND DETAILS");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder5 = $this$sendRefundConfirmation_u24lambda_u2412.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder6 = $this$sendRefundConfirmation_u24lambda_u2412.append("Confirmation Number: " + booking.getConfirmationNumber());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder7 = $this$sendRefundConfirmation_u24lambda_u2412;
        String string = "%.2f";
        Object[] objectArray = new Object[]{refundedAmount};
        String string2 = String.format(string, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"format(...)");
        String string3 = "Refund Amount: $" + string2;
        StringBuilder stringBuilder8 = stringBuilder7.append(string3);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRefundConfirmation_u24lambda_u2412.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder9 = $this$sendRefundConfirmation_u24lambda_u2412.append("The funds should appear on your original payment method within 3-7 business days.");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRefundConfirmation_u24lambda_u2412.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder10 = $this$sendRefundConfirmation_u24lambda_u2412.append("If you have any questions, please reply to this email or contact us at info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder10, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder10.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendRefundConfirmation_u24lambda_u2412.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder11 = $this$sendRefundConfirmation_u24lambda_u2412.append("Best regards,");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder11, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder11.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder12 = $this$sendRefundConfirmation_u24lambda_u2412.append("Jurassic Living Jewels Team");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder12, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder12.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder13 = $this$sendRefundConfirmation_u24lambda_u2412.append("info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder13, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder13.append('\n'), (String)"append(...)");
        String string4 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toString(...)");
        String emailBody = string4;
        try {
            this.sendSimpleMessage(booking.getEmail(), subject, emailBody);
            this.logger.info("Refund confirmation email sent for booking ID: " + booking.getId() + ", confirmation: " + booking.getConfirmationNumber());
        }
        catch (Exception e) {
            this.logger.error("Failed to send refund confirmation email for booking ID: " + booking.getId(), (Throwable)e);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void sendBookingQueryResponse(@NotNull Booking booking, @NotNull String queryMessage, @NotNull String adminResponse) {
        String string;
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter((Object)booking, (String)"booking");
        Intrinsics.checkNotNullParameter((Object)queryMessage, (String)"queryMessage");
        Intrinsics.checkNotNullParameter((Object)adminResponse, (String)"adminResponse");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        String formattedDate = booking.getSelectedDate().format(dateFormatter);
        String subject = "Response to Your Booking Question - Jurassic Living Jewels";
        StringBuilder $this$sendBookingQueryResponse_u24lambda_u2414 = stringBuilder = new StringBuilder();
        boolean bl = false;
        StringBuilder stringBuilder2 = $this$sendBookingQueryResponse_u24lambda_u2414.append("Dear " + booking.getFirstName() + " " + booking.getLastName() + ",");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingQueryResponse_u24lambda_u2414.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder3 = $this$sendBookingQueryResponse_u24lambda_u2414.append("We've received your question about your fishing trip and have a response for you!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingQueryResponse_u24lambda_u2414.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder4 = $this$sendBookingQueryResponse_u24lambda_u2414.append("BOOKING DETAILS");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder5 = $this$sendBookingQueryResponse_u24lambda_u2414.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder6 = $this$sendBookingQueryResponse_u24lambda_u2414.append("Confirmation Number: " + booking.getConfirmationNumber());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder7 = $this$sendBookingQueryResponse_u24lambda_u2414.append("Date: " + formattedDate);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder8 = $this$sendBookingQueryResponse_u24lambda_u2414.append("Number of Guests: " + booking.getNumberOfGuests());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder9 = $this$sendBookingQueryResponse_u24lambda_u2414;
        String string2 = booking.getPackageType().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        Object object = string2;
        if (((CharSequence)object).length() > 0) {
            void it;
            char c = ((String)object).charAt(0);
            StringBuilder stringBuilder10 = new StringBuilder();
            boolean bl2 = false;
            String string3 = String.valueOf((char)it);
            Intrinsics.checkNotNull((Object)string3, (String)"null cannot be cast to non-null type java.lang.String");
            String string4 = string3.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toUpperCase(...)");
            StringBuilder stringBuilder11 = stringBuilder10.append((Object)string4);
            Object object2 = object;
            int n = 1;
            String string5 = ((String)object2).substring(n);
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"substring(...)");
            string = stringBuilder11.append(string5).toString();
        } else {
            string = object;
        }
        object = "Package: " + string;
        StringBuilder stringBuilder12 = stringBuilder9.append((String)object);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder12, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder12.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingQueryResponse_u24lambda_u2414.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder13 = $this$sendBookingQueryResponse_u24lambda_u2414.append("YOUR QUESTION");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder13, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder13.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder14 = $this$sendBookingQueryResponse_u24lambda_u2414.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder14, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder14.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder15 = $this$sendBookingQueryResponse_u24lambda_u2414.append(queryMessage);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingQueryResponse_u24lambda_u2414.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder16 = $this$sendBookingQueryResponse_u24lambda_u2414.append("OUR RESPONSE");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder17 = $this$sendBookingQueryResponse_u24lambda_u2414.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder18 = $this$sendBookingQueryResponse_u24lambda_u2414.append(adminResponse);
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingQueryResponse_u24lambda_u2414.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder19 = $this$sendBookingQueryResponse_u24lambda_u2414.append("NEED MORE HELP?");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder20 = $this$sendBookingQueryResponse_u24lambda_u2414.append("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder21 = $this$sendBookingQueryResponse_u24lambda_u2414.append("If you have additional questions, you can:");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder22 = $this$sendBookingQueryResponse_u24lambda_u2414.append("\u2022 Reply to this email directly");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder23 = $this$sendBookingQueryResponse_u24lambda_u2414.append("\u2022 Log in to your account and submit another question");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder24 = $this$sendBookingQueryResponse_u24lambda_u2414.append("\u2022 Call us at the phone number you provided: " + booking.getPhone());
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingQueryResponse_u24lambda_u2414.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder25 = $this$sendBookingQueryResponse_u24lambda_u2414.append("To view your booking details, visit:");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25.append('\n'), (String)"append(...)");
        stringBuilder9 = $this$sendBookingQueryResponse_u24lambda_u2414;
        String string6 = this.frontendBaseUrl;
        if (string6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"frontendBaseUrl");
            string6 = null;
        }
        StringBuilder stringBuilder26 = stringBuilder9.append(string6 + "/bookings");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingQueryResponse_u24lambda_u2414.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder27 = $this$sendBookingQueryResponse_u24lambda_u2414.append("We're here to help make your fishing adventure unforgettable!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)$this$sendBookingQueryResponse_u24lambda_u2414.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder28 = $this$sendBookingQueryResponse_u24lambda_u2414.append("Best regards,");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder29 = $this$sendBookingQueryResponse_u24lambda_u2414.append("Jurassic Living Jewels Team");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder30 = $this$sendBookingQueryResponse_u24lambda_u2414.append("info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30.append('\n'), (String)"append(...)");
        String string7 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"toString(...)");
        String emailBody = string7;
        try {
            this.sendSimpleMessage(booking.getEmail(), subject, emailBody);
            this.logger.info("Booking query response email sent for booking ID: " + booking.getId() + ", confirmation: " + booking.getConfirmationNumber());
        }
        catch (Exception e) {
            this.logger.error("Failed to send booking query response email for booking ID: " + booking.getId(), (Throwable)e);
        }
    }
}

