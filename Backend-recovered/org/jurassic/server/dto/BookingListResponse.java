/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.BookingResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J7\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u001b"}, d2={"Lorg/jurassic/server/dto/BookingListResponse;", "", "bookings", "", "Lorg/jurassic/server/dto/BookingResponse;", "totalCount", "", "page", "pageSize", "(Ljava/util/List;III)V", "getBookings", "()Ljava/util/List;", "getPage", "()I", "getPageSize", "getTotalCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "server"})
public final class BookingListResponse {
    @NotNull
    private final List<BookingResponse> bookings;
    private final int totalCount;
    private final int page;
    private final int pageSize;

    public BookingListResponse(@NotNull List<BookingResponse> bookings, int totalCount, int page, int pageSize) {
        Intrinsics.checkNotNullParameter(bookings, (String)"bookings");
        this.bookings = bookings;
        this.totalCount = totalCount;
        this.page = page;
        this.pageSize = pageSize;
    }

    @NotNull
    public final List<BookingResponse> getBookings() {
        return this.bookings;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final List<BookingResponse> component1() {
        return this.bookings;
    }

    public final int component2() {
        return this.totalCount;
    }

    public final int component3() {
        return this.page;
    }

    public final int component4() {
        return this.pageSize;
    }

    @NotNull
    public final BookingListResponse copy(@NotNull List<BookingResponse> bookings, int totalCount, int page, int pageSize) {
        Intrinsics.checkNotNullParameter(bookings, (String)"bookings");
        return new BookingListResponse(bookings, totalCount, page, pageSize);
    }

    public static /* synthetic */ BookingListResponse copy$default(BookingListResponse bookingListResponse, List list, int n, int n2, int n3, int n4, Object object) {
        if ((n4 & 1) != 0) {
            list = bookingListResponse.bookings;
        }
        if ((n4 & 2) != 0) {
            n = bookingListResponse.totalCount;
        }
        if ((n4 & 4) != 0) {
            n2 = bookingListResponse.page;
        }
        if ((n4 & 8) != 0) {
            n3 = bookingListResponse.pageSize;
        }
        return bookingListResponse.copy(list, n, n2, n3);
    }

    @NotNull
    public String toString() {
        return "BookingListResponse(bookings=" + this.bookings + ", totalCount=" + this.totalCount + ", page=" + this.page + ", pageSize=" + this.pageSize + ")";
    }

    public int hashCode() {
        int result2 = ((Object)this.bookings).hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.totalCount);
        result2 = result2 * 31 + Integer.hashCode(this.page);
        result2 = result2 * 31 + Integer.hashCode(this.pageSize);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingListResponse)) {
            return false;
        }
        BookingListResponse bookingListResponse = (BookingListResponse)other;
        if (!Intrinsics.areEqual(this.bookings, bookingListResponse.bookings)) {
            return false;
        }
        if (this.totalCount != bookingListResponse.totalCount) {
            return false;
        }
        if (this.page != bookingListResponse.page) {
            return false;
        }
        return this.pageSize == bookingListResponse.pageSize;
    }
}

