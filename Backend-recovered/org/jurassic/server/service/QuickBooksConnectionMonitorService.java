/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.scheduling.annotation.Scheduled
 *  org.springframework.stereotype.Service
 */
package org.jurassic.server.service;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.dto.QuickBooksOAuthStatus;
import org.jurassic.server.service.EmailService;
import org.jurassic.server.service.QuickBooksOAuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0017J\b\u0010\u000f\u001a\u00020\bH\u0012R\u0012\u0010\u0007\u001a\u00020\b8\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\b8\u0012@\u0012X\u0093.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lorg/jurassic/server/service/QuickBooksConnectionMonitorService;", "", "quickBooksOAuthService", "Lorg/jurassic/server/service/QuickBooksOAuthService;", "emailService", "Lorg/jurassic/server/service/EmailService;", "(Lorg/jurassic/server/service/QuickBooksOAuthService;Lorg/jurassic/server/service/EmailService;)V", "adminAlertEmail", "", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "mailUsername", "checkQuickBooksConnection", "", "resolveAlertRecipient", "server"})
@SourceDebugExtension(value={"SMAP\nQuickBooksConnectionMonitorService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickBooksConnectionMonitorService.kt\norg/jurassic/server/service/QuickBooksConnectionMonitorService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
public class QuickBooksConnectionMonitorService {
    @NotNull
    private final QuickBooksOAuthService quickBooksOAuthService;
    @NotNull
    private final EmailService emailService;
    private final Logger logger;
    @Value(value="${admin.alert-email:}")
    private String adminAlertEmail;
    @Value(value="${spring.mail.username:}")
    private String mailUsername;

    public QuickBooksConnectionMonitorService(@NotNull QuickBooksOAuthService quickBooksOAuthService, @NotNull EmailService emailService) {
        Intrinsics.checkNotNullParameter((Object)quickBooksOAuthService, (String)"quickBooksOAuthService");
        Intrinsics.checkNotNullParameter((Object)emailService, (String)"emailService");
        this.quickBooksOAuthService = quickBooksOAuthService;
        this.emailService = emailService;
        this.logger = LoggerFactory.getLogger(QuickBooksConnectionMonitorService.class);
    }

    @Scheduled(fixedRate=15L, timeUnit=TimeUnit.MINUTES)
    public void checkQuickBooksConnection() {
        try {
            QuickBooksOAuthStatus status = this.quickBooksOAuthService.getOAuthStatus();
            if (!status.isConnected()) {
                StringBuilder stringBuilder;
                String to = this.resolveAlertRecipient();
                String subject = "ALERT: QuickBooks merchant disconnected";
                StringBuilder $this$checkQuickBooksConnection_u24lambda_u240 = stringBuilder = new StringBuilder();
                boolean bl = false;
                StringBuilder stringBuilder2 = $this$checkQuickBooksConnection_u24lambda_u240.append("QuickBooks connection appears to be DISCONNECTED.");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2, (String)"append(...)");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2.append('\n'), (String)"append(...)");
                Intrinsics.checkNotNullExpressionValue((Object)$this$checkQuickBooksConnection_u24lambda_u240.append('\n'), (String)"append(...)");
                StringBuilder stringBuilder3 = $this$checkQuickBooksConnection_u24lambda_u240.append("Details:");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3, (String)"append(...)");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3.append('\n'), (String)"append(...)");
                StringBuilder stringBuilder4 = $this$checkQuickBooksConnection_u24lambda_u240;
                String string = status.getMessage();
                if (string == null) {
                    string = "No additional details";
                }
                StringBuilder stringBuilder5 = stringBuilder4.append("- Message: " + string);
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5, (String)"append(...)");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5.append('\n'), (String)"append(...)");
                stringBuilder4 = $this$checkQuickBooksConnection_u24lambda_u240;
                String string2 = status.getRealmId();
                if (string2 == null) {
                    string2 = "Unknown";
                }
                StringBuilder stringBuilder6 = stringBuilder4.append("- Realm ID: " + string2);
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6, (String)"append(...)");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6.append('\n'), (String)"append(...)");
                Intrinsics.checkNotNullExpressionValue((Object)$this$checkQuickBooksConnection_u24lambda_u240.append('\n'), (String)"append(...)");
                StringBuilder stringBuilder7 = $this$checkQuickBooksConnection_u24lambda_u240.append("Recommended actions:");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7, (String)"append(...)");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7.append('\n'), (String)"append(...)");
                StringBuilder stringBuilder8 = $this$checkQuickBooksConnection_u24lambda_u240.append("1) Reconnect QuickBooks via the Admin Portal.");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8, (String)"append(...)");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8.append('\n'), (String)"append(...)");
                StringBuilder stringBuilder9 = $this$checkQuickBooksConnection_u24lambda_u240.append("2) Verify client credentials and OAuth redirect URI in server configuration.");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9, (String)"append(...)");
                Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9.append('\n'), (String)"append(...)");
                String string3 = stringBuilder.toString();
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toString(...)");
                String message = string3;
                this.emailService.sendSimpleMessage(to, subject, message);
                this.logger.warn("QuickBooks disconnected; alert email sent to " + to);
            } else {
                this.logger.debug("QuickBooks connection OK (realmId=" + status.getRealmId() + ")");
            }
        }
        catch (Exception e) {
            this.logger.error("Failed to execute QuickBooks connection check: " + e.getMessage(), (Throwable)e);
        }
    }

    private String resolveAlertRecipient() {
        String username;
        String string;
        String configured;
        String string2;
        String string3 = this.adminAlertEmail;
        if (string3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"adminAlertEmail");
            string3 = null;
        }
        String it = string2 = string3;
        boolean bl = false;
        String string4 = configured = !StringsKt.isBlank((CharSequence)it) ? string2 : null;
        if (string4 != null) {
            return string4;
        }
        String string5 = this.mailUsername;
        if (string5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"mailUsername");
            string5 = null;
        }
        String it2 = string = string5;
        boolean bl2 = false;
        String string6 = username = !StringsKt.isBlank((CharSequence)it2) ? string : null;
        if (string6 != null) {
            return string6;
        }
        return "info@jurassiclivingjewelsusa.com";
    }
}

