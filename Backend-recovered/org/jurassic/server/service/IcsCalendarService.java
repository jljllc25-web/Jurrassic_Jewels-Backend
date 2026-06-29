/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.stereotype.Service
 */
package org.jurassic.server.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.entity.Booking;
import org.springframework.stereotype.Service;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0012J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0012J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0012J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016\u00a8\u0006\u000e"}, d2={"Lorg/jurassic/server/service/IcsCalendarService;", "", "()V", "buildDescriptionText", "", "booking", "Lorg/jurassic/server/entity/Booking;", "escapeIcsText", "text", "formatDateTimeForIcs", "dateTime", "Ljava/time/LocalDateTime;", "generateIcsFile", "", "server"})
@SourceDebugExtension(value={"SMAP\nIcsCalendarService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IcsCalendarService.kt\norg/jurassic/server/service/IcsCalendarService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n1#2:149\n*E\n"})
public class IcsCalendarService {
    @NotNull
    public byte[] generateIcsFile(@NotNull Booking booking) {
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter((Object)booking, (String)"booking");
        LocalDateTime startDateTime = booking.getSelectedDate().atTime(8, 0);
        LocalDateTime endDateTime = booking.getSelectedDate().atTime(16, 0);
        StringBuilder $this$generateIcsFile_u24lambda_u240 = stringBuilder = new StringBuilder();
        boolean bl = false;
        StringBuilder stringBuilder2 = $this$generateIcsFile_u24lambda_u240.append("BEGIN:VCALENDAR");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder2.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder3 = $this$generateIcsFile_u24lambda_u240.append("VERSION:2.0");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder3.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder4 = $this$generateIcsFile_u24lambda_u240.append("PRODID:-//Jurassic Living Jewels//Booking System//EN");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder4.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder5 = $this$generateIcsFile_u24lambda_u240.append("CALSCALE:GREGORIAN");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder5.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder6 = $this$generateIcsFile_u24lambda_u240.append("METHOD:PUBLISH");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder6.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder7 = $this$generateIcsFile_u24lambda_u240.append("X-WR-TIMEZONE:America/Denver");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder7.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder8 = $this$generateIcsFile_u24lambda_u240.append("BEGIN:VEVENT");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder8.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder9 = $this$generateIcsFile_u24lambda_u240.append("UID:" + UUID.randomUUID() + "@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder9.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder10 = $this$generateIcsFile_u24lambda_u240;
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        StringBuilder stringBuilder11 = stringBuilder10.append("DTSTAMP:" + this.formatDateTimeForIcs(localDateTime));
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder11, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder11.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNull((Object)startDateTime);
        StringBuilder stringBuilder12 = $this$generateIcsFile_u24lambda_u240.append("DTSTART:" + this.formatDateTimeForIcs(startDateTime));
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder12, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder12.append('\n'), (String)"append(...)");
        Intrinsics.checkNotNull((Object)endDateTime);
        StringBuilder stringBuilder13 = $this$generateIcsFile_u24lambda_u240.append("DTEND:" + this.formatDateTimeForIcs(endDateTime));
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder13, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder13.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder14 = $this$generateIcsFile_u24lambda_u240.append("SUMMARY:Fishing Trip - Jurassic Living Jewels");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder14, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder14.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder15 = $this$generateIcsFile_u24lambda_u240.append("LOCATION:Jurassic Living Jewels, Dinosaur, Colorado");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder15.append('\n'), (String)"append(...)");
        String description = this.buildDescriptionText(booking);
        StringBuilder stringBuilder16 = $this$generateIcsFile_u24lambda_u240.append("DESCRIPTION:" + this.escapeIcsText(description));
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder16.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder17 = $this$generateIcsFile_u24lambda_u240.append("ORGANIZER;CN=Jurassic Living Jewels:mailto:info@jurassiclivingjewelsusa.com");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder17.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder18 = $this$generateIcsFile_u24lambda_u240.append("STATUS:CONFIRMED");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder18.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder19 = $this$generateIcsFile_u24lambda_u240.append("PRIORITY:5");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder19.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder20 = $this$generateIcsFile_u24lambda_u240.append("BEGIN:VALARM");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder20.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder21 = $this$generateIcsFile_u24lambda_u240.append("TRIGGER:-PT24H");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder21.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder22 = $this$generateIcsFile_u24lambda_u240.append("ACTION:DISPLAY");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder22.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder23 = $this$generateIcsFile_u24lambda_u240.append("DESCRIPTION:Reminder: Your fishing trip with Jurassic Living Jewels is tomorrow!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder23.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder24 = $this$generateIcsFile_u24lambda_u240.append("END:VALARM");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder24.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder25 = $this$generateIcsFile_u24lambda_u240.append("BEGIN:VALARM");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder25.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder26 = $this$generateIcsFile_u24lambda_u240.append("TRIGGER:-PT1H");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder26.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder27 = $this$generateIcsFile_u24lambda_u240.append("ACTION:DISPLAY");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder27.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder28 = $this$generateIcsFile_u24lambda_u240.append("DESCRIPTION:Your fishing trip starts in 1 hour!");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder28.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder29 = $this$generateIcsFile_u24lambda_u240.append("END:VALARM");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder29.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder30 = $this$generateIcsFile_u24lambda_u240.append("END:VEVENT");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder30.append('\n'), (String)"append(...)");
        StringBuilder stringBuilder31 = $this$generateIcsFile_u24lambda_u240.append("END:VCALENDAR");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder31, (String)"append(...)");
        Intrinsics.checkNotNullExpressionValue((Object)stringBuilder31.append('\n'), (String)"append(...)");
        String string = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        String icsContent = string;
        byte[] byArray = icsContent.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
        return byArray;
    }

    private String formatDateTimeForIcs(LocalDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss");
        String string = dateTime.format(formatter);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"format(...)");
        return string;
    }

    /*
     * WARNING - void declaration
     */
    private String buildDescriptionText(Booking booking) {
        String string;
        String string2;
        StringBuilder stringBuilder;
        StringBuilder $this$buildDescriptionText_u24lambda_u242 = stringBuilder = new StringBuilder();
        boolean bl = false;
        $this$buildDescriptionText_u24lambda_u242.append("Fishing Trip with Jurassic Living Jewels\\n\\n");
        $this$buildDescriptionText_u24lambda_u242.append("Confirmation Number: " + booking.getConfirmationNumber() + "\\n");
        StringBuilder stringBuilder2 = $this$buildDescriptionText_u24lambda_u242;
        String string3 = booking.getPackageType().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        String string4 = string3;
        if (((CharSequence)string4).length() > 0) {
            void it;
            char c = string4.charAt(0);
            StringBuilder stringBuilder3 = new StringBuilder();
            StringBuilder stringBuilder4 = stringBuilder2;
            boolean bl2 = false;
            String string5 = String.valueOf((char)it);
            Intrinsics.checkNotNull((Object)string5, (String)"null cannot be cast to non-null type java.lang.String");
            String string6 = string5.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"toUpperCase(...)");
            String string7 = string6;
            stringBuilder2 = stringBuilder4;
            StringBuilder stringBuilder5 = stringBuilder3.append((Object)string7);
            string2 = string4;
            int n = 1;
            String string8 = string2.substring(n);
            Intrinsics.checkNotNullExpressionValue((Object)string8, (String)"substring(...)");
            string = stringBuilder5.append(string8).toString();
        } else {
            string = string4;
        }
        stringBuilder2.append("Package: " + string + "\\n");
        $this$buildDescriptionText_u24lambda_u242.append("Number of Guests: " + booking.getNumberOfGuests() + "\\n\\n");
        $this$buildDescriptionText_u24lambda_u242.append("IMPORTANT REMINDERS:\\n");
        $this$buildDescriptionText_u24lambda_u242.append("- Arrive 15 minutes early\\n");
        $this$buildDescriptionText_u24lambda_u242.append("- Bring valid fishing license (REQUIRED)\\n");
        $this$buildDescriptionText_u24lambda_u242.append("- Bring confirmation number\\n");
        string2 = "%.2f";
        Object[] objectArray = new Object[]{booking.getTotalAmount().subtract(booking.getDepositAmount())};
        String string9 = String.format(string2, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string9, (String)"format(...)");
        $this$buildDescriptionText_u24lambda_u242.append("- Balance due: $" + string9 + "\\n\\n");
        $this$buildDescriptionText_u24lambda_u242.append("Contact: info@jurassiclivingjewelsusa.com\\n");
        $this$buildDescriptionText_u24lambda_u242.append("Phone: " + booking.getPhone());
        String string10 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string10, (String)"toString(...)");
        return string10;
    }

    private String escapeIcsText(String text) {
        return StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)text, (String)"\\", (String)"\\\\", (boolean)false, (int)4, null), (String)";", (String)"\\;", (boolean)false, (int)4, null), (String)",", (String)"\\,", (boolean)false, (int)4, null), (String)"\r\n", (String)"\\n", (boolean)false, (int)4, null), (String)"\n", (String)"\\n", (boolean)false, (int)4, null), (String)"\r", (String)"\\n", (boolean)false, (int)4, null);
    }
}

