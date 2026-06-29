/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.entity.Booking;
import org.jurassic.server.entity.BookingStatus;
import org.jurassic.server.entity.RefundStatus;
import org.jurassic.server.entity.User;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b`\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u008e\u00012\u00020\u0001:\u0002\u008e\u0001B\u00f1\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010#\u001a\u00020$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010(\u001a\u00020)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020'\u0012\u0006\u0010/\u001a\u00020'\u00a2\u0006\u0002\u00100J\t\u0010a\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010g\u001a\u00020\u0006H\u00c6\u0003J\t\u0010h\u001a\u00020\u0006H\u00c6\u0003J\t\u0010i\u001a\u00020\u0017H\u00c6\u0003J\t\u0010j\u001a\u00020\u0017H\u00c6\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u0010\u0010l\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010_J\u000b\u0010m\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0017H\u00c6\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010v\u001a\u00020$H\u00c6\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010'H\u00c6\u0003J\t\u0010z\u001a\u00020)H\u00c6\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0017H\u00c6\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010'H\u00c6\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010~\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u007f\u001a\u00020'H\u00c6\u0003J\n\u0010\u0080\u0001\u001a\u00020'H\u00c6\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\n\u0010\u0082\u0001\u001a\u00020\tH\u00c6\u0003J\n\u0010\u0083\u0001\u001a\u00020\u000bH\u00c6\u0003J\n\u0010\u0084\u0001\u001a\u00020\u0006H\u00c6\u0003J\n\u0010\u0085\u0001\u001a\u00020\u0006H\u00c6\u0003J\n\u0010\u0086\u0001\u001a\u00020\u0006H\u00c6\u0003J\u00ba\u0003\u0010\u0087\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010(\u001a\u00020)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010+\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020'2\b\b\u0002\u0010/\u001a\u00020'H\u00c6\u0001\u00a2\u0006\u0003\u0010\u0088\u0001J\u0016\u0010\u0089\u0001\u001a\u00030\u008a\u00012\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\n\u0010\u008c\u0001\u001a\u00020\u000bH\u00d6\u0001J\n\u0010\u008d\u0001\u001a\u00020\u0006H\u00d6\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0013\u0010%\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00102R\u0013\u0010&\u001a\u0004\u0018\u00010'\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00102R\u0013\u0010!\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00102R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u00102R\u0011\u0010.\u001a\u00020'\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u00106R\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u0014\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u00102R\u0011\u0010\r\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u00102R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u00102R\u0011\u0010\u000e\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u00102R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0011\u0010-\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010@R\u0011\u0010\f\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u00102R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010<R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u00102R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u00102R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u00102R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u00102R\u0013\u0010 \u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bL\u00102R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u00102R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u00102R\u0011\u0010\u0015\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u00102R\u0013\u0010*\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010<R\u0013\u0010,\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u00102R\u0013\u0010+\u001a\u0004\u0018\u00010'\u00a2\u0006\b\n\u0000\u001a\u0004\bR\u00106R\u0011\u0010(\u001a\u00020)\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bW\u00102R\u0011\u0010#\u001a\u00020$\u00a2\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0011\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u0010<R\u0011\u0010/\u001a\u00020'\u00a2\u0006\b\n\u0000\u001a\u0004\b[\u00106R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\\\u00102R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u00102R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010`\u001a\u0004\b^\u0010_\u00a8\u0006\u008f\u0001"}, d2={"Lorg/jurassic/server/dto/AdminBookingDto;", "", "id", "", "userId", "userEmail", "", "userFullName", "selectedDate", "Ljava/time/LocalDate;", "numberOfGuests", "", "packageType", "firstName", "lastName", "addressLine1", "addressLine2", "city", "state", "country", "email", "phone", "depositAmount", "Ljava/math/BigDecimal;", "totalAmount", "paymentId", "paymentStatus", "paymentCurrency", "paymentAmount", "paymentDescription", "paymentCreatedAt", "paymentUpdatedAt", "paymentRealmId", "confirmationNumber", "invoiceId", "status", "Lorg/jurassic/server/entity/BookingStatus;", "cancellationReason", "cancelledAt", "Ljava/time/LocalDateTime;", "refundStatus", "Lorg/jurassic/server/entity/RefundStatus;", "refundAmount", "refundProcessedAt", "refundIntuitTid", "openQueryCount", "createdAt", "updatedAt", "(JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/entity/BookingStatus;Ljava/lang/String;Ljava/time/LocalDateTime;Lorg/jurassic/server/entity/RefundStatus;Ljava/math/BigDecimal;Ljava/time/LocalDateTime;Ljava/lang/String;JLjava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getAddressLine1", "()Ljava/lang/String;", "getAddressLine2", "getCancellationReason", "getCancelledAt", "()Ljava/time/LocalDateTime;", "getCity", "getConfirmationNumber", "getCountry", "getCreatedAt", "getDepositAmount", "()Ljava/math/BigDecimal;", "getEmail", "getFirstName", "getId", "()J", "getInvoiceId", "getLastName", "getNumberOfGuests", "()I", "getOpenQueryCount", "getPackageType", "getPaymentAmount", "getPaymentCreatedAt", "getPaymentCurrency", "getPaymentDescription", "getPaymentId", "getPaymentRealmId", "getPaymentStatus", "getPaymentUpdatedAt", "getPhone", "getRefundAmount", "getRefundIntuitTid", "getRefundProcessedAt", "getRefundStatus", "()Lorg/jurassic/server/entity/RefundStatus;", "getSelectedDate", "()Ljava/time/LocalDate;", "getState", "getStatus", "()Lorg/jurassic/server/entity/BookingStatus;", "getTotalAmount", "getUpdatedAt", "getUserEmail", "getUserFullName", "getUserId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/entity/BookingStatus;Ljava/lang/String;Ljava/time/LocalDateTime;Lorg/jurassic/server/entity/RefundStatus;Ljava/math/BigDecimal;Ljava/time/LocalDateTime;Ljava/lang/String;JLjava/time/LocalDateTime;Ljava/time/LocalDateTime;)Lorg/jurassic/server/dto/AdminBookingDto;", "equals", "", "other", "hashCode", "toString", "Companion", "server"})
public final class AdminBookingDto {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final long id;
    @Nullable
    private final Long userId;
    @Nullable
    private final String userEmail;
    @Nullable
    private final String userFullName;
    @NotNull
    private final LocalDate selectedDate;
    private final int numberOfGuests;
    @NotNull
    private final String packageType;
    @NotNull
    private final String firstName;
    @NotNull
    private final String lastName;
    @Nullable
    private final String addressLine1;
    @Nullable
    private final String addressLine2;
    @Nullable
    private final String city;
    @Nullable
    private final String state;
    @Nullable
    private final String country;
    @NotNull
    private final String email;
    @NotNull
    private final String phone;
    @NotNull
    private final BigDecimal depositAmount;
    @NotNull
    private final BigDecimal totalAmount;
    @Nullable
    private final String paymentId;
    @Nullable
    private final String paymentStatus;
    @Nullable
    private final String paymentCurrency;
    @Nullable
    private final BigDecimal paymentAmount;
    @Nullable
    private final String paymentDescription;
    @Nullable
    private final String paymentCreatedAt;
    @Nullable
    private final String paymentUpdatedAt;
    @Nullable
    private final String paymentRealmId;
    @Nullable
    private final String confirmationNumber;
    @Nullable
    private final String invoiceId;
    @NotNull
    private final BookingStatus status;
    @Nullable
    private final String cancellationReason;
    @Nullable
    private final LocalDateTime cancelledAt;
    @NotNull
    private final RefundStatus refundStatus;
    @Nullable
    private final BigDecimal refundAmount;
    @Nullable
    private final LocalDateTime refundProcessedAt;
    @Nullable
    private final String refundIntuitTid;
    private final long openQueryCount;
    @NotNull
    private final LocalDateTime createdAt;
    @NotNull
    private final LocalDateTime updatedAt;

    public AdminBookingDto(long id, @Nullable Long userId, @Nullable String userEmail, @Nullable String userFullName, @NotNull LocalDate selectedDate, int numberOfGuests, @NotNull String packageType, @NotNull String firstName, @NotNull String lastName, @Nullable String addressLine1, @Nullable String addressLine2, @Nullable String city, @Nullable String state, @Nullable String country, @NotNull String email, @NotNull String phone, @NotNull BigDecimal depositAmount, @NotNull BigDecimal totalAmount, @Nullable String paymentId, @Nullable String paymentStatus, @Nullable String paymentCurrency, @Nullable BigDecimal paymentAmount, @Nullable String paymentDescription, @Nullable String paymentCreatedAt, @Nullable String paymentUpdatedAt, @Nullable String paymentRealmId, @Nullable String confirmationNumber, @Nullable String invoiceId, @NotNull BookingStatus status, @Nullable String cancellationReason, @Nullable LocalDateTime cancelledAt, @NotNull RefundStatus refundStatus, @Nullable BigDecimal refundAmount, @Nullable LocalDateTime refundProcessedAt, @Nullable String refundIntuitTid, long openQueryCount, @NotNull LocalDateTime createdAt, @NotNull LocalDateTime updatedAt) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        Intrinsics.checkNotNullParameter((Object)packageType, (String)"packageType");
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)depositAmount, (String)"depositAmount");
        Intrinsics.checkNotNullParameter((Object)totalAmount, (String)"totalAmount");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)((Object)refundStatus), (String)"refundStatus");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.id = id;
        this.userId = userId;
        this.userEmail = userEmail;
        this.userFullName = userFullName;
        this.selectedDate = selectedDate;
        this.numberOfGuests = numberOfGuests;
        this.packageType = packageType;
        this.firstName = firstName;
        this.lastName = lastName;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.city = city;
        this.state = state;
        this.country = country;
        this.email = email;
        this.phone = phone;
        this.depositAmount = depositAmount;
        this.totalAmount = totalAmount;
        this.paymentId = paymentId;
        this.paymentStatus = paymentStatus;
        this.paymentCurrency = paymentCurrency;
        this.paymentAmount = paymentAmount;
        this.paymentDescription = paymentDescription;
        this.paymentCreatedAt = paymentCreatedAt;
        this.paymentUpdatedAt = paymentUpdatedAt;
        this.paymentRealmId = paymentRealmId;
        this.confirmationNumber = confirmationNumber;
        this.invoiceId = invoiceId;
        this.status = status;
        this.cancellationReason = cancellationReason;
        this.cancelledAt = cancelledAt;
        this.refundStatus = refundStatus;
        this.refundAmount = refundAmount;
        this.refundProcessedAt = refundProcessedAt;
        this.refundIntuitTid = refundIntuitTid;
        this.openQueryCount = openQueryCount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public /* synthetic */ AdminBookingDto(long l, Long l2, String string, String string2, LocalDate localDate, int n, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, BigDecimal bigDecimal, BigDecimal bigDecimal2, String string13, String string14, String string15, BigDecimal bigDecimal3, String string16, String string17, String string18, String string19, String string20, String string21, BookingStatus bookingStatus, String string22, LocalDateTime localDateTime, RefundStatus refundStatus, BigDecimal bigDecimal4, LocalDateTime localDateTime2, String string23, long l3, LocalDateTime localDateTime3, LocalDateTime localDateTime4, int n2, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 0x20000000) != 0) {
            string22 = null;
        }
        if ((n2 & 0x40000000) != 0) {
            localDateTime = null;
        }
        if ((n2 & Integer.MIN_VALUE) != 0) {
            refundStatus = RefundStatus.NONE;
        }
        if ((n3 & 1) != 0) {
            bigDecimal4 = null;
        }
        if ((n3 & 2) != 0) {
            localDateTime2 = null;
        }
        if ((n3 & 4) != 0) {
            string23 = null;
        }
        if ((n3 & 8) != 0) {
            l3 = 0L;
        }
        this(l, l2, string, string2, localDate, n, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, bigDecimal, bigDecimal2, string13, string14, string15, bigDecimal3, string16, string17, string18, string19, string20, string21, bookingStatus, string22, localDateTime, refundStatus, bigDecimal4, localDateTime2, string23, l3, localDateTime3, localDateTime4);
    }

    public final long getId() {
        return this.id;
    }

    @Nullable
    public final Long getUserId() {
        return this.userId;
    }

    @Nullable
    public final String getUserEmail() {
        return this.userEmail;
    }

    @Nullable
    public final String getUserFullName() {
        return this.userFullName;
    }

    @NotNull
    public final LocalDate getSelectedDate() {
        return this.selectedDate;
    }

    public final int getNumberOfGuests() {
        return this.numberOfGuests;
    }

    @NotNull
    public final String getPackageType() {
        return this.packageType;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getAddressLine1() {
        return this.addressLine1;
    }

    @Nullable
    public final String getAddressLine2() {
        return this.addressLine2;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final BigDecimal getDepositAmount() {
        return this.depositAmount;
    }

    @NotNull
    public final BigDecimal getTotalAmount() {
        return this.totalAmount;
    }

    @Nullable
    public final String getPaymentId() {
        return this.paymentId;
    }

    @Nullable
    public final String getPaymentStatus() {
        return this.paymentStatus;
    }

    @Nullable
    public final String getPaymentCurrency() {
        return this.paymentCurrency;
    }

    @Nullable
    public final BigDecimal getPaymentAmount() {
        return this.paymentAmount;
    }

    @Nullable
    public final String getPaymentDescription() {
        return this.paymentDescription;
    }

    @Nullable
    public final String getPaymentCreatedAt() {
        return this.paymentCreatedAt;
    }

    @Nullable
    public final String getPaymentUpdatedAt() {
        return this.paymentUpdatedAt;
    }

    @Nullable
    public final String getPaymentRealmId() {
        return this.paymentRealmId;
    }

    @Nullable
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String getInvoiceId() {
        return this.invoiceId;
    }

    @NotNull
    public final BookingStatus getStatus() {
        return this.status;
    }

    @Nullable
    public final String getCancellationReason() {
        return this.cancellationReason;
    }

    @Nullable
    public final LocalDateTime getCancelledAt() {
        return this.cancelledAt;
    }

    @NotNull
    public final RefundStatus getRefundStatus() {
        return this.refundStatus;
    }

    @Nullable
    public final BigDecimal getRefundAmount() {
        return this.refundAmount;
    }

    @Nullable
    public final LocalDateTime getRefundProcessedAt() {
        return this.refundProcessedAt;
    }

    @Nullable
    public final String getRefundIntuitTid() {
        return this.refundIntuitTid;
    }

    public final long getOpenQueryCount() {
        return this.openQueryCount;
    }

    @NotNull
    public final LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final long component1() {
        return this.id;
    }

    @Nullable
    public final Long component2() {
        return this.userId;
    }

    @Nullable
    public final String component3() {
        return this.userEmail;
    }

    @Nullable
    public final String component4() {
        return this.userFullName;
    }

    @NotNull
    public final LocalDate component5() {
        return this.selectedDate;
    }

    public final int component6() {
        return this.numberOfGuests;
    }

    @NotNull
    public final String component7() {
        return this.packageType;
    }

    @NotNull
    public final String component8() {
        return this.firstName;
    }

    @NotNull
    public final String component9() {
        return this.lastName;
    }

    @Nullable
    public final String component10() {
        return this.addressLine1;
    }

    @Nullable
    public final String component11() {
        return this.addressLine2;
    }

    @Nullable
    public final String component12() {
        return this.city;
    }

    @Nullable
    public final String component13() {
        return this.state;
    }

    @Nullable
    public final String component14() {
        return this.country;
    }

    @NotNull
    public final String component15() {
        return this.email;
    }

    @NotNull
    public final String component16() {
        return this.phone;
    }

    @NotNull
    public final BigDecimal component17() {
        return this.depositAmount;
    }

    @NotNull
    public final BigDecimal component18() {
        return this.totalAmount;
    }

    @Nullable
    public final String component19() {
        return this.paymentId;
    }

    @Nullable
    public final String component20() {
        return this.paymentStatus;
    }

    @Nullable
    public final String component21() {
        return this.paymentCurrency;
    }

    @Nullable
    public final BigDecimal component22() {
        return this.paymentAmount;
    }

    @Nullable
    public final String component23() {
        return this.paymentDescription;
    }

    @Nullable
    public final String component24() {
        return this.paymentCreatedAt;
    }

    @Nullable
    public final String component25() {
        return this.paymentUpdatedAt;
    }

    @Nullable
    public final String component26() {
        return this.paymentRealmId;
    }

    @Nullable
    public final String component27() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String component28() {
        return this.invoiceId;
    }

    @NotNull
    public final BookingStatus component29() {
        return this.status;
    }

    @Nullable
    public final String component30() {
        return this.cancellationReason;
    }

    @Nullable
    public final LocalDateTime component31() {
        return this.cancelledAt;
    }

    @NotNull
    public final RefundStatus component32() {
        return this.refundStatus;
    }

    @Nullable
    public final BigDecimal component33() {
        return this.refundAmount;
    }

    @Nullable
    public final LocalDateTime component34() {
        return this.refundProcessedAt;
    }

    @Nullable
    public final String component35() {
        return this.refundIntuitTid;
    }

    public final long component36() {
        return this.openQueryCount;
    }

    @NotNull
    public final LocalDateTime component37() {
        return this.createdAt;
    }

    @NotNull
    public final LocalDateTime component38() {
        return this.updatedAt;
    }

    @NotNull
    public final AdminBookingDto copy(long id, @Nullable Long userId, @Nullable String userEmail, @Nullable String userFullName, @NotNull LocalDate selectedDate, int numberOfGuests, @NotNull String packageType, @NotNull String firstName, @NotNull String lastName, @Nullable String addressLine1, @Nullable String addressLine2, @Nullable String city, @Nullable String state, @Nullable String country, @NotNull String email, @NotNull String phone, @NotNull BigDecimal depositAmount, @NotNull BigDecimal totalAmount, @Nullable String paymentId, @Nullable String paymentStatus, @Nullable String paymentCurrency, @Nullable BigDecimal paymentAmount, @Nullable String paymentDescription, @Nullable String paymentCreatedAt, @Nullable String paymentUpdatedAt, @Nullable String paymentRealmId, @Nullable String confirmationNumber, @Nullable String invoiceId, @NotNull BookingStatus status, @Nullable String cancellationReason, @Nullable LocalDateTime cancelledAt, @NotNull RefundStatus refundStatus, @Nullable BigDecimal refundAmount, @Nullable LocalDateTime refundProcessedAt, @Nullable String refundIntuitTid, long openQueryCount, @NotNull LocalDateTime createdAt, @NotNull LocalDateTime updatedAt) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        Intrinsics.checkNotNullParameter((Object)packageType, (String)"packageType");
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)depositAmount, (String)"depositAmount");
        Intrinsics.checkNotNullParameter((Object)totalAmount, (String)"totalAmount");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)((Object)refundStatus), (String)"refundStatus");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new AdminBookingDto(id, userId, userEmail, userFullName, selectedDate, numberOfGuests, packageType, firstName, lastName, addressLine1, addressLine2, city, state, country, email, phone, depositAmount, totalAmount, paymentId, paymentStatus, paymentCurrency, paymentAmount, paymentDescription, paymentCreatedAt, paymentUpdatedAt, paymentRealmId, confirmationNumber, invoiceId, status, cancellationReason, cancelledAt, refundStatus, refundAmount, refundProcessedAt, refundIntuitTid, openQueryCount, createdAt, updatedAt);
    }

    public static /* synthetic */ AdminBookingDto copy$default(AdminBookingDto adminBookingDto, long l, Long l2, String string, String string2, LocalDate localDate, int n, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, BigDecimal bigDecimal, BigDecimal bigDecimal2, String string13, String string14, String string15, BigDecimal bigDecimal3, String string16, String string17, String string18, String string19, String string20, String string21, BookingStatus bookingStatus, String string22, LocalDateTime localDateTime, RefundStatus refundStatus, BigDecimal bigDecimal4, LocalDateTime localDateTime2, String string23, long l3, LocalDateTime localDateTime3, LocalDateTime localDateTime4, int n2, int n3, Object object) {
        if ((n2 & 1) != 0) {
            l = adminBookingDto.id;
        }
        if ((n2 & 2) != 0) {
            l2 = adminBookingDto.userId;
        }
        if ((n2 & 4) != 0) {
            string = adminBookingDto.userEmail;
        }
        if ((n2 & 8) != 0) {
            string2 = adminBookingDto.userFullName;
        }
        if ((n2 & 0x10) != 0) {
            localDate = adminBookingDto.selectedDate;
        }
        if ((n2 & 0x20) != 0) {
            n = adminBookingDto.numberOfGuests;
        }
        if ((n2 & 0x40) != 0) {
            string3 = adminBookingDto.packageType;
        }
        if ((n2 & 0x80) != 0) {
            string4 = adminBookingDto.firstName;
        }
        if ((n2 & 0x100) != 0) {
            string5 = adminBookingDto.lastName;
        }
        if ((n2 & 0x200) != 0) {
            string6 = adminBookingDto.addressLine1;
        }
        if ((n2 & 0x400) != 0) {
            string7 = adminBookingDto.addressLine2;
        }
        if ((n2 & 0x800) != 0) {
            string8 = adminBookingDto.city;
        }
        if ((n2 & 0x1000) != 0) {
            string9 = adminBookingDto.state;
        }
        if ((n2 & 0x2000) != 0) {
            string10 = adminBookingDto.country;
        }
        if ((n2 & 0x4000) != 0) {
            string11 = adminBookingDto.email;
        }
        if ((n2 & 0x8000) != 0) {
            string12 = adminBookingDto.phone;
        }
        if ((n2 & 0x10000) != 0) {
            bigDecimal = adminBookingDto.depositAmount;
        }
        if ((n2 & 0x20000) != 0) {
            bigDecimal2 = adminBookingDto.totalAmount;
        }
        if ((n2 & 0x40000) != 0) {
            string13 = adminBookingDto.paymentId;
        }
        if ((n2 & 0x80000) != 0) {
            string14 = adminBookingDto.paymentStatus;
        }
        if ((n2 & 0x100000) != 0) {
            string15 = adminBookingDto.paymentCurrency;
        }
        if ((n2 & 0x200000) != 0) {
            bigDecimal3 = adminBookingDto.paymentAmount;
        }
        if ((n2 & 0x400000) != 0) {
            string16 = adminBookingDto.paymentDescription;
        }
        if ((n2 & 0x800000) != 0) {
            string17 = adminBookingDto.paymentCreatedAt;
        }
        if ((n2 & 0x1000000) != 0) {
            string18 = adminBookingDto.paymentUpdatedAt;
        }
        if ((n2 & 0x2000000) != 0) {
            string19 = adminBookingDto.paymentRealmId;
        }
        if ((n2 & 0x4000000) != 0) {
            string20 = adminBookingDto.confirmationNumber;
        }
        if ((n2 & 0x8000000) != 0) {
            string21 = adminBookingDto.invoiceId;
        }
        if ((n2 & 0x10000000) != 0) {
            bookingStatus = adminBookingDto.status;
        }
        if ((n2 & 0x20000000) != 0) {
            string22 = adminBookingDto.cancellationReason;
        }
        if ((n2 & 0x40000000) != 0) {
            localDateTime = adminBookingDto.cancelledAt;
        }
        if ((n2 & Integer.MIN_VALUE) != 0) {
            refundStatus = adminBookingDto.refundStatus;
        }
        if ((n3 & 1) != 0) {
            bigDecimal4 = adminBookingDto.refundAmount;
        }
        if ((n3 & 2) != 0) {
            localDateTime2 = adminBookingDto.refundProcessedAt;
        }
        if ((n3 & 4) != 0) {
            string23 = adminBookingDto.refundIntuitTid;
        }
        if ((n3 & 8) != 0) {
            l3 = adminBookingDto.openQueryCount;
        }
        if ((n3 & 0x10) != 0) {
            localDateTime3 = adminBookingDto.createdAt;
        }
        if ((n3 & 0x20) != 0) {
            localDateTime4 = adminBookingDto.updatedAt;
        }
        return adminBookingDto.copy(l, l2, string, string2, localDate, n, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, bigDecimal, bigDecimal2, string13, string14, string15, bigDecimal3, string16, string17, string18, string19, string20, string21, bookingStatus, string22, localDateTime, refundStatus, bigDecimal4, localDateTime2, string23, l3, localDateTime3, localDateTime4);
    }

    @NotNull
    public String toString() {
        return "AdminBookingDto(id=" + this.id + ", userId=" + this.userId + ", userEmail=" + this.userEmail + ", userFullName=" + this.userFullName + ", selectedDate=" + this.selectedDate + ", numberOfGuests=" + this.numberOfGuests + ", packageType=" + this.packageType + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", addressLine1=" + this.addressLine1 + ", addressLine2=" + this.addressLine2 + ", city=" + this.city + ", state=" + this.state + ", country=" + this.country + ", email=" + this.email + ", phone=" + this.phone + ", depositAmount=" + this.depositAmount + ", totalAmount=" + this.totalAmount + ", paymentId=" + this.paymentId + ", paymentStatus=" + this.paymentStatus + ", paymentCurrency=" + this.paymentCurrency + ", paymentAmount=" + this.paymentAmount + ", paymentDescription=" + this.paymentDescription + ", paymentCreatedAt=" + this.paymentCreatedAt + ", paymentUpdatedAt=" + this.paymentUpdatedAt + ", paymentRealmId=" + this.paymentRealmId + ", confirmationNumber=" + this.confirmationNumber + ", invoiceId=" + this.invoiceId + ", status=" + this.status + ", cancellationReason=" + this.cancellationReason + ", cancelledAt=" + this.cancelledAt + ", refundStatus=" + this.refundStatus + ", refundAmount=" + this.refundAmount + ", refundProcessedAt=" + this.refundProcessedAt + ", refundIntuitTid=" + this.refundIntuitTid + ", openQueryCount=" + this.openQueryCount + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.id);
        result2 = result2 * 31 + (this.userId == null ? 0 : ((Object)this.userId).hashCode());
        result2 = result2 * 31 + (this.userEmail == null ? 0 : this.userEmail.hashCode());
        result2 = result2 * 31 + (this.userFullName == null ? 0 : this.userFullName.hashCode());
        result2 = result2 * 31 + this.selectedDate.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.numberOfGuests);
        result2 = result2 * 31 + this.packageType.hashCode();
        result2 = result2 * 31 + this.firstName.hashCode();
        result2 = result2 * 31 + this.lastName.hashCode();
        result2 = result2 * 31 + (this.addressLine1 == null ? 0 : this.addressLine1.hashCode());
        result2 = result2 * 31 + (this.addressLine2 == null ? 0 : this.addressLine2.hashCode());
        result2 = result2 * 31 + (this.city == null ? 0 : this.city.hashCode());
        result2 = result2 * 31 + (this.state == null ? 0 : this.state.hashCode());
        result2 = result2 * 31 + (this.country == null ? 0 : this.country.hashCode());
        result2 = result2 * 31 + this.email.hashCode();
        result2 = result2 * 31 + this.phone.hashCode();
        result2 = result2 * 31 + this.depositAmount.hashCode();
        result2 = result2 * 31 + this.totalAmount.hashCode();
        result2 = result2 * 31 + (this.paymentId == null ? 0 : this.paymentId.hashCode());
        result2 = result2 * 31 + (this.paymentStatus == null ? 0 : this.paymentStatus.hashCode());
        result2 = result2 * 31 + (this.paymentCurrency == null ? 0 : this.paymentCurrency.hashCode());
        result2 = result2 * 31 + (this.paymentAmount == null ? 0 : this.paymentAmount.hashCode());
        result2 = result2 * 31 + (this.paymentDescription == null ? 0 : this.paymentDescription.hashCode());
        result2 = result2 * 31 + (this.paymentCreatedAt == null ? 0 : this.paymentCreatedAt.hashCode());
        result2 = result2 * 31 + (this.paymentUpdatedAt == null ? 0 : this.paymentUpdatedAt.hashCode());
        result2 = result2 * 31 + (this.paymentRealmId == null ? 0 : this.paymentRealmId.hashCode());
        result2 = result2 * 31 + (this.confirmationNumber == null ? 0 : this.confirmationNumber.hashCode());
        result2 = result2 * 31 + (this.invoiceId == null ? 0 : this.invoiceId.hashCode());
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + (this.cancellationReason == null ? 0 : this.cancellationReason.hashCode());
        result2 = result2 * 31 + (this.cancelledAt == null ? 0 : this.cancelledAt.hashCode());
        result2 = result2 * 31 + this.refundStatus.hashCode();
        result2 = result2 * 31 + (this.refundAmount == null ? 0 : this.refundAmount.hashCode());
        result2 = result2 * 31 + (this.refundProcessedAt == null ? 0 : this.refundProcessedAt.hashCode());
        result2 = result2 * 31 + (this.refundIntuitTid == null ? 0 : this.refundIntuitTid.hashCode());
        result2 = result2 * 31 + Long.hashCode(this.openQueryCount);
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + this.updatedAt.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdminBookingDto)) {
            return false;
        }
        AdminBookingDto adminBookingDto = (AdminBookingDto)other;
        if (this.id != adminBookingDto.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userId, (Object)adminBookingDto.userId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userEmail, (Object)adminBookingDto.userEmail)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userFullName, (Object)adminBookingDto.userFullName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.selectedDate, (Object)adminBookingDto.selectedDate)) {
            return false;
        }
        if (this.numberOfGuests != adminBookingDto.numberOfGuests) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.packageType, (Object)adminBookingDto.packageType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)adminBookingDto.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)adminBookingDto.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addressLine1, (Object)adminBookingDto.addressLine1)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addressLine2, (Object)adminBookingDto.addressLine2)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.city, (Object)adminBookingDto.city)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.state, (Object)adminBookingDto.state)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)adminBookingDto.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)adminBookingDto.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)adminBookingDto.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.depositAmount, (Object)adminBookingDto.depositAmount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.totalAmount, (Object)adminBookingDto.totalAmount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentId, (Object)adminBookingDto.paymentId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentStatus, (Object)adminBookingDto.paymentStatus)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentCurrency, (Object)adminBookingDto.paymentCurrency)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentAmount, (Object)adminBookingDto.paymentAmount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentDescription, (Object)adminBookingDto.paymentDescription)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentCreatedAt, (Object)adminBookingDto.paymentCreatedAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentUpdatedAt, (Object)adminBookingDto.paymentUpdatedAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentRealmId, (Object)adminBookingDto.paymentRealmId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.confirmationNumber, (Object)adminBookingDto.confirmationNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.invoiceId, (Object)adminBookingDto.invoiceId)) {
            return false;
        }
        if (this.status != adminBookingDto.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cancellationReason, (Object)adminBookingDto.cancellationReason)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cancelledAt, (Object)adminBookingDto.cancelledAt)) {
            return false;
        }
        if (this.refundStatus != adminBookingDto.refundStatus) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.refundAmount, (Object)adminBookingDto.refundAmount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.refundProcessedAt, (Object)adminBookingDto.refundProcessedAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.refundIntuitTid, (Object)adminBookingDto.refundIntuitTid)) {
            return false;
        }
        if (this.openQueryCount != adminBookingDto.openQueryCount) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)adminBookingDto.createdAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)adminBookingDto.updatedAt);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a8\u0006\t"}, d2={"Lorg/jurassic/server/dto/AdminBookingDto$Companion;", "", "()V", "fromBooking", "Lorg/jurassic/server/dto/AdminBookingDto;", "booking", "Lorg/jurassic/server/entity/Booking;", "openQueryCount", "", "server"})
    @SourceDebugExtension(value={"SMAP\nAdminBookingDto.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdminBookingDto.kt\norg/jurassic/server/dto/AdminBookingDto$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AdminBookingDto fromBooking(@NotNull Booking booking, long openQueryCount) {
            String string;
            Intrinsics.checkNotNullParameter((Object)booking, (String)"booking");
            Long l = booking.getId();
            Intrinsics.checkNotNull((Object)l);
            long l2 = l;
            User user = booking.getUser();
            Long l3 = user != null ? user.getId() : null;
            User user2 = booking.getUser();
            String string2 = user2 != null ? user2.getEmail() : null;
            User user3 = booking.getUser();
            if (user3 != null) {
                String string3;
                User it = user3;
                boolean bl = false;
                String string4 = it.getFirstName();
                if (string4 == null) {
                    string4 = "";
                }
                if ((string3 = it.getLastName()) == null) {
                    string3 = "";
                }
                string = ((Object)StringsKt.trim((CharSequence)(string4 + " " + string3))).toString();
            } else {
                string = null;
            }
            String string5 = string;
            LocalDate localDate = booking.getSelectedDate();
            int n = booking.getNumberOfGuests();
            String string6 = booking.getPackageType().name();
            String string7 = booking.getFirstName();
            String string8 = booking.getLastName();
            String string9 = booking.getAddressLine1();
            String string10 = booking.getAddressLine2();
            String string11 = booking.getCity();
            String string12 = booking.getState();
            String string13 = booking.getCountry();
            String string14 = booking.getEmail();
            String string15 = booking.getPhone();
            BigDecimal bigDecimal = booking.getDepositAmount();
            BigDecimal bigDecimal2 = booking.getTotalAmount();
            String string16 = booking.getPaymentId();
            String string17 = booking.getPaymentStatus();
            String string18 = booking.getPaymentCurrency();
            BigDecimal bigDecimal3 = booking.getPaymentAmount();
            String string19 = booking.getPaymentDescription();
            String string20 = booking.getPaymentCreatedAt();
            String string21 = booking.getPaymentUpdatedAt();
            String string22 = booking.getPaymentRealmId();
            String string23 = booking.getConfirmationNumber();
            BookingStatus bookingStatus = booking.getStatus();
            String string24 = booking.getCancellationReason();
            LocalDateTime localDateTime = booking.getCancelledAt();
            RefundStatus refundStatus = booking.getRefundStatus();
            BigDecimal bigDecimal4 = booking.getRefundAmount();
            LocalDateTime localDateTime2 = booking.getRefundProcessedAt();
            String string25 = booking.getRefundIntuitTid();
            String string26 = booking.getInvoiceId();
            LocalDateTime localDateTime3 = booking.getCreatedAt();
            LocalDateTime localDateTime4 = booking.getUpdatedAt();
            return new AdminBookingDto(l2, l3, string2, string5, localDate, n, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, bigDecimal, bigDecimal2, string16, string17, string18, bigDecimal3, string19, string20, string21, string22, string23, string26, bookingStatus, string24, localDateTime, refundStatus, bigDecimal4, localDateTime2, string25, openQueryCount, localDateTime3, localDateTime4);
        }

        public static /* synthetic */ AdminBookingDto fromBooking$default(Companion companion, Booking booking, long l, int n, Object object) {
            if ((n & 2) != 0) {
                l = 0L;
            }
            return companion.fromBooking(booking, l);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

