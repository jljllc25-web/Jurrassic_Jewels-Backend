/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.EnumType
 *  jakarta.persistence.Enumerated
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.Index
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
 *  jakarta.persistence.Table
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.entity.BookingStatus;
import org.jurassic.server.entity.PackageType;
import org.jurassic.server.entity.RefundStatus;
import org.jurassic.server.entity.User;

@Entity
@Table(name="bookings", indexes={@Index(name="idx_booking_date_status", columnList="selected_date, booking_status"), @Index(name="idx_booking_email_unsent", columnList="confirmation_email_sent, booking_status, payment_id")})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bg\b\u0087\b\u0018\u00002\u00020\u0001B\u00b9\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010$\u001a\u00020%\u0012\b\b\u0002\u0010&\u001a\u00020'\u0012\b\b\u0002\u0010(\u001a\u00020'\u0012\b\b\u0002\u0010)\u001a\u00020*\u0012\b\b\u0002\u0010+\u001a\u00020*\u0012\b\b\u0002\u0010,\u001a\u00020*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010/\u001a\u000200\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0002\u00104J\u0010\u0010j\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010FJ\u000b\u0010k\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\t\u0010n\u001a\u00020\rH\u00c6\u0003J\t\u0010o\u001a\u00020\rH\u00c6\u0003J\t\u0010p\u001a\u00020\u0017H\u00c6\u0003J\t\u0010q\u001a\u00020\u0017H\u00c6\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0017H\u00c6\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\t\u0010~\u001a\u00020%H\u00c6\u0003J\t\u0010\u007f\u001a\u00020'H\u00c6\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0007H\u00c6\u0003J\n\u0010\u0081\u0001\u001a\u00020'H\u00c6\u0003J\n\u0010\u0082\u0001\u001a\u00020*H\u00c6\u0003J\n\u0010\u0083\u0001\u001a\u00020*H\u00c6\u0003J\n\u0010\u0084\u0001\u001a\u00020*H\u00c6\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010'H\u00c6\u0003J\n\u0010\u0087\u0001\u001a\u000200H\u00c6\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0017H\u00c6\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010'H\u00c6\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\n\u0010\u008b\u0001\u001a\u00020\tH\u00c6\u0003J\n\u0010\u008c\u0001\u001a\u00020\u000bH\u00c6\u0003J\n\u0010\u008d\u0001\u001a\u00020\rH\u00c6\u0003J\n\u0010\u008e\u0001\u001a\u00020\rH\u00c6\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u00c4\u0003\u0010\u0091\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020*2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u00102\u001a\u0004\u0018\u00010'2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\rH\u00c6\u0001\u00a2\u0006\u0003\u0010\u0092\u0001J\u0015\u0010\u0093\u0001\u001a\u00020*2\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\n\u0010\u0095\u0001\u001a\u00020\tH\u00d6\u0001J\n\u0010\u0096\u0001\u001a\u00020\rH\u00d6\u0001R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00106R\u0018\u0010-\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00106R\u0018\u0010.\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u00106R\u0016\u0010)\u001a\u00020*8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0018\u0010\"\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u00106R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u00106R\u0016\u0010&\u001a\u00020'8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010:R\u0016\u0010\u0016\u001a\u00020\u00178\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0016\u0010\u0014\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u00106R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u00106R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010FR \u0010#\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bH\u00106\"\u0004\bI\u0010JR\u0016\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u00106R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010BR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u00106R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bR\u00106R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u00106R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bT\u00106R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bU\u00106R\u0018\u0010!\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u00106R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bW\u00106R\u0018\u0010 \u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bX\u00106R\u0016\u0010\u0015\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bY\u00106R\u0018\u00101\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u0010BR\u0018\u00103\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b[\u00106R\u0018\u00102\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\\\u0010:R\u0016\u0010/\u001a\u0002008\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0016\u0010,\u001a\u00020*8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b_\u0010=R\u0016\u0010+\u001a\u00020*8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b`\u0010=R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bc\u00106R\u0016\u0010$\u001a\u00020%8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bd\u0010eR\u0016\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bf\u0010BR\u0016\u0010(\u001a\u00020'8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bg\u0010:R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bh\u0010i\u00a8\u0006\u0097\u0001"}, d2={"Lorg/jurassic/server/entity/Booking;", "", "id", "", "user", "Lorg/jurassic/server/entity/User;", "selectedDate", "Ljava/time/LocalDate;", "numberOfGuests", "", "packageType", "Lorg/jurassic/server/entity/PackageType;", "firstName", "", "lastName", "addressLine1", "addressLine2", "city", "state", "country", "email", "phone", "depositAmount", "Ljava/math/BigDecimal;", "totalAmount", "paymentId", "paymentProvider", "paymentStatus", "paymentCurrency", "paymentAmount", "paymentDescription", "paymentCreatedAt", "paymentUpdatedAt", "paymentRealmId", "confirmationNumber", "invoiceId", "status", "Lorg/jurassic/server/entity/BookingStatus;", "createdAt", "Ljava/time/LocalDateTime;", "updatedAt", "confirmationEmailSent", "", "reminder72HrSent", "reminder24HrSent", "cancellationReason", "cancelledAt", "refundStatus", "Lorg/jurassic/server/entity/RefundStatus;", "refundAmount", "refundProcessedAt", "refundIntuitTid", "(Ljava/lang/Long;Lorg/jurassic/server/entity/User;Ljava/time/LocalDate;ILorg/jurassic/server/entity/PackageType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/entity/BookingStatus;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;ZZZLjava/lang/String;Ljava/time/LocalDateTime;Lorg/jurassic/server/entity/RefundStatus;Ljava/math/BigDecimal;Ljava/time/LocalDateTime;Ljava/lang/String;)V", "getAddressLine1", "()Ljava/lang/String;", "getAddressLine2", "getCancellationReason", "getCancelledAt", "()Ljava/time/LocalDateTime;", "getCity", "getConfirmationEmailSent", "()Z", "getConfirmationNumber", "getCountry", "getCreatedAt", "getDepositAmount", "()Ljava/math/BigDecimal;", "getEmail", "getFirstName", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInvoiceId", "setInvoiceId", "(Ljava/lang/String;)V", "getLastName", "getNumberOfGuests", "()I", "getPackageType", "()Lorg/jurassic/server/entity/PackageType;", "getPaymentAmount", "getPaymentCreatedAt", "getPaymentCurrency", "getPaymentDescription", "getPaymentId", "getPaymentProvider", "getPaymentRealmId", "getPaymentStatus", "getPaymentUpdatedAt", "getPhone", "getRefundAmount", "getRefundIntuitTid", "getRefundProcessedAt", "getRefundStatus", "()Lorg/jurassic/server/entity/RefundStatus;", "getReminder24HrSent", "getReminder72HrSent", "getSelectedDate", "()Ljava/time/LocalDate;", "getState", "getStatus", "()Lorg/jurassic/server/entity/BookingStatus;", "getTotalAmount", "getUpdatedAt", "getUser", "()Lorg/jurassic/server/entity/User;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Lorg/jurassic/server/entity/User;Ljava/time/LocalDate;ILorg/jurassic/server/entity/PackageType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/entity/BookingStatus;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;ZZZLjava/lang/String;Ljava/time/LocalDateTime;Lorg/jurassic/server/entity/RefundStatus;Ljava/math/BigDecimal;Ljava/time/LocalDateTime;Ljava/lang/String;)Lorg/jurassic/server/entity/Booking;", "equals", "other", "hashCode", "toString", "server"})
public final class Booking {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Nullable
    private final Long id;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id")
    @Nullable
    private final User user;
    @Column(name="selected_date", nullable=false)
    @NotNull
    private final LocalDate selectedDate;
    @Column(name="number_of_guests", nullable=false)
    private final int numberOfGuests;
    @Enumerated(value=EnumType.STRING)
    @Column(name="package_type", nullable=false)
    @NotNull
    private final PackageType packageType;
    @Column(name="first_name", nullable=false)
    @NotNull
    private final String firstName;
    @Column(name="last_name", nullable=false)
    @NotNull
    private final String lastName;
    @Column(name="address_line1")
    @Nullable
    private final String addressLine1;
    @Column(name="address_line2")
    @Nullable
    private final String addressLine2;
    @Column
    @Nullable
    private final String city;
    @Column
    @Nullable
    private final String state;
    @Column
    @Nullable
    private final String country;
    @Column(nullable=false)
    @NotNull
    private final String email;
    @Column(nullable=false)
    @NotNull
    private final String phone;
    @Column(name="deposit_amount", nullable=false)
    @NotNull
    private final BigDecimal depositAmount;
    @Column(name="total_amount", nullable=false)
    @NotNull
    private final BigDecimal totalAmount;
    @Column(name="payment_id")
    @Nullable
    private final String paymentId;
    @Column(name="payment_provider")
    @Nullable
    private final String paymentProvider;
    @Column(name="payment_status")
    @Nullable
    private final String paymentStatus;
    @Column(name="payment_currency")
    @Nullable
    private final String paymentCurrency;
    @Column(name="payment_amount")
    @Nullable
    private final BigDecimal paymentAmount;
    @Column(name="payment_description")
    @Nullable
    private final String paymentDescription;
    @Column(name="payment_created_at")
    @Nullable
    private final String paymentCreatedAt;
    @Column(name="payment_updated_at")
    @Nullable
    private final String paymentUpdatedAt;
    @Column(name="payment_realm_id")
    @Nullable
    private final String paymentRealmId;
    @Column(name="confirmation_number", unique=true)
    @Nullable
    private final String confirmationNumber;
    @Column(name="invoice_id")
    @Nullable
    private String invoiceId;
    @Enumerated(value=EnumType.STRING)
    @Column(name="booking_status", nullable=false)
    @NotNull
    private final BookingStatus status;
    @Column(name="created_at", nullable=false)
    @NotNull
    private final LocalDateTime createdAt;
    @Column(name="updated_at", nullable=false)
    @NotNull
    private final LocalDateTime updatedAt;
    @Column(name="confirmation_email_sent", nullable=false)
    private final boolean confirmationEmailSent;
    @Column(name="reminder_72hr_sent", nullable=false)
    private final boolean reminder72HrSent;
    @Column(name="reminder_24hr_sent", nullable=false)
    private final boolean reminder24HrSent;
    @Column(name="cancellation_reason")
    @Nullable
    private final String cancellationReason;
    @Column(name="cancelled_at")
    @Nullable
    private final LocalDateTime cancelledAt;
    @Enumerated(value=EnumType.STRING)
    @Column(name="refund_status", nullable=false)
    @NotNull
    private final RefundStatus refundStatus;
    @Column(name="refund_amount")
    @Nullable
    private final BigDecimal refundAmount;
    @Column(name="refund_processed_at")
    @Nullable
    private final LocalDateTime refundProcessedAt;
    @Column(name="refund_intuit_tid")
    @Nullable
    private final String refundIntuitTid;

    public Booking(@Nullable Long id, @Nullable User user, @NotNull LocalDate selectedDate, int numberOfGuests, @NotNull PackageType packageType, @NotNull String firstName, @NotNull String lastName, @Nullable String addressLine1, @Nullable String addressLine2, @Nullable String city, @Nullable String state, @Nullable String country, @NotNull String email, @NotNull String phone, @NotNull BigDecimal depositAmount, @NotNull BigDecimal totalAmount, @Nullable String paymentId, @Nullable String paymentProvider, @Nullable String paymentStatus, @Nullable String paymentCurrency, @Nullable BigDecimal paymentAmount, @Nullable String paymentDescription, @Nullable String paymentCreatedAt, @Nullable String paymentUpdatedAt, @Nullable String paymentRealmId, @Nullable String confirmationNumber, @Nullable String invoiceId, @NotNull BookingStatus status, @NotNull LocalDateTime createdAt, @NotNull LocalDateTime updatedAt, boolean confirmationEmailSent, boolean reminder72HrSent, boolean reminder24HrSent, @Nullable String cancellationReason, @Nullable LocalDateTime cancelledAt, @NotNull RefundStatus refundStatus, @Nullable BigDecimal refundAmount, @Nullable LocalDateTime refundProcessedAt, @Nullable String refundIntuitTid) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        Intrinsics.checkNotNullParameter((Object)((Object)packageType), (String)"packageType");
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)depositAmount, (String)"depositAmount");
        Intrinsics.checkNotNullParameter((Object)totalAmount, (String)"totalAmount");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        Intrinsics.checkNotNullParameter((Object)((Object)refundStatus), (String)"refundStatus");
        this.id = id;
        this.user = user;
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
        this.paymentProvider = paymentProvider;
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
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.confirmationEmailSent = confirmationEmailSent;
        this.reminder72HrSent = reminder72HrSent;
        this.reminder24HrSent = reminder24HrSent;
        this.cancellationReason = cancellationReason;
        this.cancelledAt = cancelledAt;
        this.refundStatus = refundStatus;
        this.refundAmount = refundAmount;
        this.refundProcessedAt = refundProcessedAt;
        this.refundIntuitTid = refundIntuitTid;
    }

    public /* synthetic */ Booking(Long l, User user, LocalDate localDate, int n, PackageType packageType, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, BigDecimal bigDecimal, BigDecimal bigDecimal2, String string10, String string11, String string12, String string13, BigDecimal bigDecimal3, String string14, String string15, String string16, String string17, String string18, String string19, BookingStatus bookingStatus, LocalDateTime localDateTime, LocalDateTime localDateTime2, boolean bl, boolean bl2, boolean bl3, String string20, LocalDateTime localDateTime3, RefundStatus refundStatus, BigDecimal bigDecimal4, LocalDateTime localDateTime4, String string21, int n2, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            l = null;
        }
        if ((n2 & 2) != 0) {
            user = null;
        }
        if ((n2 & 4) != 0) {
            LocalDate localDate2 = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDate2, (String)"now(...)");
            localDate = localDate2;
        }
        if ((n2 & 8) != 0) {
            n = 1;
        }
        if ((n2 & 0x10) != 0) {
            packageType = PackageType.STANDARD;
        }
        if ((n2 & 0x20) != 0) {
            string = "";
        }
        if ((n2 & 0x40) != 0) {
            string2 = "";
        }
        if ((n2 & 0x80) != 0) {
            string3 = null;
        }
        if ((n2 & 0x100) != 0) {
            string4 = null;
        }
        if ((n2 & 0x200) != 0) {
            string5 = null;
        }
        if ((n2 & 0x400) != 0) {
            string6 = null;
        }
        if ((n2 & 0x800) != 0) {
            string7 = null;
        }
        if ((n2 & 0x1000) != 0) {
            string8 = "";
        }
        if ((n2 & 0x2000) != 0) {
            string9 = "";
        }
        if ((n2 & 0x4000) != 0) {
            BigDecimal bigDecimal5 = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue((Object)bigDecimal5, (String)"ZERO");
            bigDecimal = bigDecimal5;
        }
        if ((n2 & 0x8000) != 0) {
            BigDecimal bigDecimal6 = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue((Object)bigDecimal6, (String)"ZERO");
            bigDecimal2 = bigDecimal6;
        }
        if ((n2 & 0x10000) != 0) {
            string10 = null;
        }
        if ((n2 & 0x20000) != 0) {
            string11 = null;
        }
        if ((n2 & 0x40000) != 0) {
            string12 = null;
        }
        if ((n2 & 0x80000) != 0) {
            string13 = null;
        }
        if ((n2 & 0x100000) != 0) {
            bigDecimal3 = null;
        }
        if ((n2 & 0x200000) != 0) {
            string14 = null;
        }
        if ((n2 & 0x400000) != 0) {
            string15 = null;
        }
        if ((n2 & 0x800000) != 0) {
            string16 = null;
        }
        if ((n2 & 0x1000000) != 0) {
            string17 = null;
        }
        if ((n2 & 0x2000000) != 0) {
            string18 = null;
        }
        if ((n2 & 0x4000000) != 0) {
            string19 = null;
        }
        if ((n2 & 0x8000000) != 0) {
            bookingStatus = BookingStatus.PENDING;
        }
        if ((n2 & 0x10000000) != 0) {
            LocalDateTime localDateTime5 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime5, (String)"now(...)");
            localDateTime = localDateTime5;
        }
        if ((n2 & 0x20000000) != 0) {
            LocalDateTime localDateTime6 = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime6, (String)"now(...)");
            localDateTime2 = localDateTime6;
        }
        if ((n2 & 0x40000000) != 0) {
            bl = false;
        }
        if ((n2 & Integer.MIN_VALUE) != 0) {
            bl2 = false;
        }
        if ((n3 & 1) != 0) {
            bl3 = false;
        }
        if ((n3 & 2) != 0) {
            string20 = null;
        }
        if ((n3 & 4) != 0) {
            localDateTime3 = null;
        }
        if ((n3 & 8) != 0) {
            refundStatus = RefundStatus.NONE;
        }
        if ((n3 & 0x10) != 0) {
            bigDecimal4 = null;
        }
        if ((n3 & 0x20) != 0) {
            localDateTime4 = null;
        }
        if ((n3 & 0x40) != 0) {
            string21 = null;
        }
        this(l, user, localDate, n, packageType, string, string2, string3, string4, string5, string6, string7, string8, string9, bigDecimal, bigDecimal2, string10, string11, string12, string13, bigDecimal3, string14, string15, string16, string17, string18, string19, bookingStatus, localDateTime, localDateTime2, bl, bl2, bl3, string20, localDateTime3, refundStatus, bigDecimal4, localDateTime4, string21);
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @Nullable
    public final User getUser() {
        return this.user;
    }

    @NotNull
    public final LocalDate getSelectedDate() {
        return this.selectedDate;
    }

    public final int getNumberOfGuests() {
        return this.numberOfGuests;
    }

    @NotNull
    public final PackageType getPackageType() {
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
    public final String getPaymentProvider() {
        return this.paymentProvider;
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

    public final void setInvoiceId(@Nullable String string) {
        this.invoiceId = string;
    }

    @NotNull
    public final BookingStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final boolean getConfirmationEmailSent() {
        return this.confirmationEmailSent;
    }

    public final boolean getReminder72HrSent() {
        return this.reminder72HrSent;
    }

    public final boolean getReminder24HrSent() {
        return this.reminder24HrSent;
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

    @Nullable
    public final Long component1() {
        return this.id;
    }

    @Nullable
    public final User component2() {
        return this.user;
    }

    @NotNull
    public final LocalDate component3() {
        return this.selectedDate;
    }

    public final int component4() {
        return this.numberOfGuests;
    }

    @NotNull
    public final PackageType component5() {
        return this.packageType;
    }

    @NotNull
    public final String component6() {
        return this.firstName;
    }

    @NotNull
    public final String component7() {
        return this.lastName;
    }

    @Nullable
    public final String component8() {
        return this.addressLine1;
    }

    @Nullable
    public final String component9() {
        return this.addressLine2;
    }

    @Nullable
    public final String component10() {
        return this.city;
    }

    @Nullable
    public final String component11() {
        return this.state;
    }

    @Nullable
    public final String component12() {
        return this.country;
    }

    @NotNull
    public final String component13() {
        return this.email;
    }

    @NotNull
    public final String component14() {
        return this.phone;
    }

    @NotNull
    public final BigDecimal component15() {
        return this.depositAmount;
    }

    @NotNull
    public final BigDecimal component16() {
        return this.totalAmount;
    }

    @Nullable
    public final String component17() {
        return this.paymentId;
    }

    @Nullable
    public final String component18() {
        return this.paymentProvider;
    }

    @Nullable
    public final String component19() {
        return this.paymentStatus;
    }

    @Nullable
    public final String component20() {
        return this.paymentCurrency;
    }

    @Nullable
    public final BigDecimal component21() {
        return this.paymentAmount;
    }

    @Nullable
    public final String component22() {
        return this.paymentDescription;
    }

    @Nullable
    public final String component23() {
        return this.paymentCreatedAt;
    }

    @Nullable
    public final String component24() {
        return this.paymentUpdatedAt;
    }

    @Nullable
    public final String component25() {
        return this.paymentRealmId;
    }

    @Nullable
    public final String component26() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String component27() {
        return this.invoiceId;
    }

    @NotNull
    public final BookingStatus component28() {
        return this.status;
    }

    @NotNull
    public final LocalDateTime component29() {
        return this.createdAt;
    }

    @NotNull
    public final LocalDateTime component30() {
        return this.updatedAt;
    }

    public final boolean component31() {
        return this.confirmationEmailSent;
    }

    public final boolean component32() {
        return this.reminder72HrSent;
    }

    public final boolean component33() {
        return this.reminder24HrSent;
    }

    @Nullable
    public final String component34() {
        return this.cancellationReason;
    }

    @Nullable
    public final LocalDateTime component35() {
        return this.cancelledAt;
    }

    @NotNull
    public final RefundStatus component36() {
        return this.refundStatus;
    }

    @Nullable
    public final BigDecimal component37() {
        return this.refundAmount;
    }

    @Nullable
    public final LocalDateTime component38() {
        return this.refundProcessedAt;
    }

    @Nullable
    public final String component39() {
        return this.refundIntuitTid;
    }

    @NotNull
    public final Booking copy(@Nullable Long id, @Nullable User user, @NotNull LocalDate selectedDate, int numberOfGuests, @NotNull PackageType packageType, @NotNull String firstName, @NotNull String lastName, @Nullable String addressLine1, @Nullable String addressLine2, @Nullable String city, @Nullable String state, @Nullable String country, @NotNull String email, @NotNull String phone, @NotNull BigDecimal depositAmount, @NotNull BigDecimal totalAmount, @Nullable String paymentId, @Nullable String paymentProvider, @Nullable String paymentStatus, @Nullable String paymentCurrency, @Nullable BigDecimal paymentAmount, @Nullable String paymentDescription, @Nullable String paymentCreatedAt, @Nullable String paymentUpdatedAt, @Nullable String paymentRealmId, @Nullable String confirmationNumber, @Nullable String invoiceId, @NotNull BookingStatus status, @NotNull LocalDateTime createdAt, @NotNull LocalDateTime updatedAt, boolean confirmationEmailSent, boolean reminder72HrSent, boolean reminder24HrSent, @Nullable String cancellationReason, @Nullable LocalDateTime cancelledAt, @NotNull RefundStatus refundStatus, @Nullable BigDecimal refundAmount, @Nullable LocalDateTime refundProcessedAt, @Nullable String refundIntuitTid) {
        Intrinsics.checkNotNullParameter((Object)selectedDate, (String)"selectedDate");
        Intrinsics.checkNotNullParameter((Object)((Object)packageType), (String)"packageType");
        Intrinsics.checkNotNullParameter((Object)firstName, (String)"firstName");
        Intrinsics.checkNotNullParameter((Object)lastName, (String)"lastName");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)phone, (String)"phone");
        Intrinsics.checkNotNullParameter((Object)depositAmount, (String)"depositAmount");
        Intrinsics.checkNotNullParameter((Object)totalAmount, (String)"totalAmount");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        Intrinsics.checkNotNullParameter((Object)((Object)refundStatus), (String)"refundStatus");
        return new Booking(id, user, selectedDate, numberOfGuests, packageType, firstName, lastName, addressLine1, addressLine2, city, state, country, email, phone, depositAmount, totalAmount, paymentId, paymentProvider, paymentStatus, paymentCurrency, paymentAmount, paymentDescription, paymentCreatedAt, paymentUpdatedAt, paymentRealmId, confirmationNumber, invoiceId, status, createdAt, updatedAt, confirmationEmailSent, reminder72HrSent, reminder24HrSent, cancellationReason, cancelledAt, refundStatus, refundAmount, refundProcessedAt, refundIntuitTid);
    }

    public static /* synthetic */ Booking copy$default(Booking booking, Long l, User user, LocalDate localDate, int n, PackageType packageType, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, BigDecimal bigDecimal, BigDecimal bigDecimal2, String string10, String string11, String string12, String string13, BigDecimal bigDecimal3, String string14, String string15, String string16, String string17, String string18, String string19, BookingStatus bookingStatus, LocalDateTime localDateTime, LocalDateTime localDateTime2, boolean bl, boolean bl2, boolean bl3, String string20, LocalDateTime localDateTime3, RefundStatus refundStatus, BigDecimal bigDecimal4, LocalDateTime localDateTime4, String string21, int n2, int n3, Object object) {
        if ((n2 & 1) != 0) {
            l = booking.id;
        }
        if ((n2 & 2) != 0) {
            user = booking.user;
        }
        if ((n2 & 4) != 0) {
            localDate = booking.selectedDate;
        }
        if ((n2 & 8) != 0) {
            n = booking.numberOfGuests;
        }
        if ((n2 & 0x10) != 0) {
            packageType = booking.packageType;
        }
        if ((n2 & 0x20) != 0) {
            string = booking.firstName;
        }
        if ((n2 & 0x40) != 0) {
            string2 = booking.lastName;
        }
        if ((n2 & 0x80) != 0) {
            string3 = booking.addressLine1;
        }
        if ((n2 & 0x100) != 0) {
            string4 = booking.addressLine2;
        }
        if ((n2 & 0x200) != 0) {
            string5 = booking.city;
        }
        if ((n2 & 0x400) != 0) {
            string6 = booking.state;
        }
        if ((n2 & 0x800) != 0) {
            string7 = booking.country;
        }
        if ((n2 & 0x1000) != 0) {
            string8 = booking.email;
        }
        if ((n2 & 0x2000) != 0) {
            string9 = booking.phone;
        }
        if ((n2 & 0x4000) != 0) {
            bigDecimal = booking.depositAmount;
        }
        if ((n2 & 0x8000) != 0) {
            bigDecimal2 = booking.totalAmount;
        }
        if ((n2 & 0x10000) != 0) {
            string10 = booking.paymentId;
        }
        if ((n2 & 0x20000) != 0) {
            string11 = booking.paymentProvider;
        }
        if ((n2 & 0x40000) != 0) {
            string12 = booking.paymentStatus;
        }
        if ((n2 & 0x80000) != 0) {
            string13 = booking.paymentCurrency;
        }
        if ((n2 & 0x100000) != 0) {
            bigDecimal3 = booking.paymentAmount;
        }
        if ((n2 & 0x200000) != 0) {
            string14 = booking.paymentDescription;
        }
        if ((n2 & 0x400000) != 0) {
            string15 = booking.paymentCreatedAt;
        }
        if ((n2 & 0x800000) != 0) {
            string16 = booking.paymentUpdatedAt;
        }
        if ((n2 & 0x1000000) != 0) {
            string17 = booking.paymentRealmId;
        }
        if ((n2 & 0x2000000) != 0) {
            string18 = booking.confirmationNumber;
        }
        if ((n2 & 0x4000000) != 0) {
            string19 = booking.invoiceId;
        }
        if ((n2 & 0x8000000) != 0) {
            bookingStatus = booking.status;
        }
        if ((n2 & 0x10000000) != 0) {
            localDateTime = booking.createdAt;
        }
        if ((n2 & 0x20000000) != 0) {
            localDateTime2 = booking.updatedAt;
        }
        if ((n2 & 0x40000000) != 0) {
            bl = booking.confirmationEmailSent;
        }
        if ((n2 & Integer.MIN_VALUE) != 0) {
            bl2 = booking.reminder72HrSent;
        }
        if ((n3 & 1) != 0) {
            bl3 = booking.reminder24HrSent;
        }
        if ((n3 & 2) != 0) {
            string20 = booking.cancellationReason;
        }
        if ((n3 & 4) != 0) {
            localDateTime3 = booking.cancelledAt;
        }
        if ((n3 & 8) != 0) {
            refundStatus = booking.refundStatus;
        }
        if ((n3 & 0x10) != 0) {
            bigDecimal4 = booking.refundAmount;
        }
        if ((n3 & 0x20) != 0) {
            localDateTime4 = booking.refundProcessedAt;
        }
        if ((n3 & 0x40) != 0) {
            string21 = booking.refundIntuitTid;
        }
        return booking.copy(l, user, localDate, n, packageType, string, string2, string3, string4, string5, string6, string7, string8, string9, bigDecimal, bigDecimal2, string10, string11, string12, string13, bigDecimal3, string14, string15, string16, string17, string18, string19, bookingStatus, localDateTime, localDateTime2, bl, bl2, bl3, string20, localDateTime3, refundStatus, bigDecimal4, localDateTime4, string21);
    }

    @NotNull
    public String toString() {
        return "Booking(id=" + this.id + ", user=" + this.user + ", selectedDate=" + this.selectedDate + ", numberOfGuests=" + this.numberOfGuests + ", packageType=" + this.packageType + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", addressLine1=" + this.addressLine1 + ", addressLine2=" + this.addressLine2 + ", city=" + this.city + ", state=" + this.state + ", country=" + this.country + ", email=" + this.email + ", phone=" + this.phone + ", depositAmount=" + this.depositAmount + ", totalAmount=" + this.totalAmount + ", paymentId=" + this.paymentId + ", paymentProvider=" + this.paymentProvider + ", paymentStatus=" + this.paymentStatus + ", paymentCurrency=" + this.paymentCurrency + ", paymentAmount=" + this.paymentAmount + ", paymentDescription=" + this.paymentDescription + ", paymentCreatedAt=" + this.paymentCreatedAt + ", paymentUpdatedAt=" + this.paymentUpdatedAt + ", paymentRealmId=" + this.paymentRealmId + ", confirmationNumber=" + this.confirmationNumber + ", invoiceId=" + this.invoiceId + ", status=" + this.status + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", confirmationEmailSent=" + this.confirmationEmailSent + ", reminder72HrSent=" + this.reminder72HrSent + ", reminder24HrSent=" + this.reminder24HrSent + ", cancellationReason=" + this.cancellationReason + ", cancelledAt=" + this.cancelledAt + ", refundStatus=" + this.refundStatus + ", refundAmount=" + this.refundAmount + ", refundProcessedAt=" + this.refundProcessedAt + ", refundIntuitTid=" + this.refundIntuitTid + ")";
    }

    public int hashCode() {
        int result2 = this.id == null ? 0 : ((Object)this.id).hashCode();
        result2 = result2 * 31 + (this.user == null ? 0 : this.user.hashCode());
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
        result2 = result2 * 31 + (this.paymentProvider == null ? 0 : this.paymentProvider.hashCode());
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
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + this.updatedAt.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.confirmationEmailSent);
        result2 = result2 * 31 + Boolean.hashCode(this.reminder72HrSent);
        result2 = result2 * 31 + Boolean.hashCode(this.reminder24HrSent);
        result2 = result2 * 31 + (this.cancellationReason == null ? 0 : this.cancellationReason.hashCode());
        result2 = result2 * 31 + (this.cancelledAt == null ? 0 : this.cancelledAt.hashCode());
        result2 = result2 * 31 + this.refundStatus.hashCode();
        result2 = result2 * 31 + (this.refundAmount == null ? 0 : this.refundAmount.hashCode());
        result2 = result2 * 31 + (this.refundProcessedAt == null ? 0 : this.refundProcessedAt.hashCode());
        result2 = result2 * 31 + (this.refundIntuitTid == null ? 0 : this.refundIntuitTid.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Booking)) {
            return false;
        }
        Booking booking = (Booking)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)booking.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.user, (Object)booking.user)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.selectedDate, (Object)booking.selectedDate)) {
            return false;
        }
        if (this.numberOfGuests != booking.numberOfGuests) {
            return false;
        }
        if (this.packageType != booking.packageType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)booking.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)booking.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addressLine1, (Object)booking.addressLine1)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.addressLine2, (Object)booking.addressLine2)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.city, (Object)booking.city)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.state, (Object)booking.state)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)booking.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)booking.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)booking.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.depositAmount, (Object)booking.depositAmount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.totalAmount, (Object)booking.totalAmount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentId, (Object)booking.paymentId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentProvider, (Object)booking.paymentProvider)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentStatus, (Object)booking.paymentStatus)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentCurrency, (Object)booking.paymentCurrency)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentAmount, (Object)booking.paymentAmount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentDescription, (Object)booking.paymentDescription)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentCreatedAt, (Object)booking.paymentCreatedAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentUpdatedAt, (Object)booking.paymentUpdatedAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.paymentRealmId, (Object)booking.paymentRealmId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.confirmationNumber, (Object)booking.confirmationNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.invoiceId, (Object)booking.invoiceId)) {
            return false;
        }
        if (this.status != booking.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)booking.createdAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updatedAt, (Object)booking.updatedAt)) {
            return false;
        }
        if (this.confirmationEmailSent != booking.confirmationEmailSent) {
            return false;
        }
        if (this.reminder72HrSent != booking.reminder72HrSent) {
            return false;
        }
        if (this.reminder24HrSent != booking.reminder24HrSent) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cancellationReason, (Object)booking.cancellationReason)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cancelledAt, (Object)booking.cancelledAt)) {
            return false;
        }
        if (this.refundStatus != booking.refundStatus) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.refundAmount, (Object)booking.refundAmount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.refundProcessedAt, (Object)booking.refundProcessedAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.refundIntuitTid, (Object)booking.refundIntuitTid);
    }

    public Booking() {
        this(null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, -1, 127, null);
    }
}

