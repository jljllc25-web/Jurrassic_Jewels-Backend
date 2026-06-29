/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BS\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000fJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007H\u00c6\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007H\u00c6\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007H\u00c6\u0003Jb\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u0004H\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000f\u00a8\u0006 "}, d2={"Lorg/jurassic/server/dto/QuickBooksQueryResponse;", "T", "", "maxResults", "", "startPosition", "customer", "", "item", "salesReceipt", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCustomer", "()Ljava/util/List;", "getItem", "getMaxResults", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSalesReceipt", "getStartPosition", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lorg/jurassic/server/dto/QuickBooksQueryResponse;", "equals", "", "other", "hashCode", "toString", "", "server"})
public final class QuickBooksQueryResponse<T> {
    @Nullable
    private final Integer maxResults;
    @Nullable
    private final Integer startPosition;
    @Nullable
    private final List<T> customer;
    @Nullable
    private final List<T> item;
    @Nullable
    private final List<T> salesReceipt;

    public QuickBooksQueryResponse(@JsonProperty(value="maxResults") @Nullable Integer maxResults, @JsonProperty(value="startPosition") @Nullable Integer startPosition, @JsonProperty(value="Customer") @Nullable List<? extends T> customer, @JsonProperty(value="Item") @Nullable List<? extends T> item, @JsonProperty(value="SalesReceipt") @Nullable List<? extends T> salesReceipt) {
        this.maxResults = maxResults;
        this.startPosition = startPosition;
        this.customer = customer;
        this.item = item;
        this.salesReceipt = salesReceipt;
    }

    public /* synthetic */ QuickBooksQueryResponse(Integer n, Integer n2, List list, List list2, List list3, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n3 & 1) != 0) {
            n = null;
        }
        if ((n3 & 2) != 0) {
            n2 = null;
        }
        if ((n3 & 4) != 0) {
            list = null;
        }
        if ((n3 & 8) != 0) {
            list2 = null;
        }
        if ((n3 & 0x10) != 0) {
            list3 = null;
        }
        this(n, n2, list, list2, list3);
    }

    @Nullable
    public final Integer getMaxResults() {
        return this.maxResults;
    }

    @Nullable
    public final Integer getStartPosition() {
        return this.startPosition;
    }

    @Nullable
    public final List<T> getCustomer() {
        return this.customer;
    }

    @Nullable
    public final List<T> getItem() {
        return this.item;
    }

    @Nullable
    public final List<T> getSalesReceipt() {
        return this.salesReceipt;
    }

    @Nullable
    public final Integer component1() {
        return this.maxResults;
    }

    @Nullable
    public final Integer component2() {
        return this.startPosition;
    }

    @Nullable
    public final List<T> component3() {
        return this.customer;
    }

    @Nullable
    public final List<T> component4() {
        return this.item;
    }

    @Nullable
    public final List<T> component5() {
        return this.salesReceipt;
    }

    @NotNull
    public final QuickBooksQueryResponse<T> copy(@JsonProperty(value="maxResults") @Nullable Integer maxResults, @JsonProperty(value="startPosition") @Nullable Integer startPosition, @JsonProperty(value="Customer") @Nullable List<? extends T> customer, @JsonProperty(value="Item") @Nullable List<? extends T> item, @JsonProperty(value="SalesReceipt") @Nullable List<? extends T> salesReceipt) {
        return new QuickBooksQueryResponse<T>(maxResults, startPosition, customer, item, salesReceipt);
    }

    public static /* synthetic */ QuickBooksQueryResponse copy$default(QuickBooksQueryResponse quickBooksQueryResponse, Integer n, Integer n2, List list, List list2, List list3, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = quickBooksQueryResponse.maxResults;
        }
        if ((n3 & 2) != 0) {
            n2 = quickBooksQueryResponse.startPosition;
        }
        if ((n3 & 4) != 0) {
            list = quickBooksQueryResponse.customer;
        }
        if ((n3 & 8) != 0) {
            list2 = quickBooksQueryResponse.item;
        }
        if ((n3 & 0x10) != 0) {
            list3 = quickBooksQueryResponse.salesReceipt;
        }
        return quickBooksQueryResponse.copy(n, n2, list, list2, list3);
    }

    @NotNull
    public String toString() {
        return "QuickBooksQueryResponse(maxResults=" + this.maxResults + ", startPosition=" + this.startPosition + ", customer=" + this.customer + ", item=" + this.item + ", salesReceipt=" + this.salesReceipt + ")";
    }

    public int hashCode() {
        int result2 = this.maxResults == null ? 0 : ((Object)this.maxResults).hashCode();
        result2 = result2 * 31 + (this.startPosition == null ? 0 : ((Object)this.startPosition).hashCode());
        result2 = result2 * 31 + (this.customer == null ? 0 : ((Object)this.customer).hashCode());
        result2 = result2 * 31 + (this.item == null ? 0 : ((Object)this.item).hashCode());
        result2 = result2 * 31 + (this.salesReceipt == null ? 0 : ((Object)this.salesReceipt).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksQueryResponse)) {
            return false;
        }
        QuickBooksQueryResponse quickBooksQueryResponse = (QuickBooksQueryResponse)other;
        if (!Intrinsics.areEqual((Object)this.maxResults, (Object)quickBooksQueryResponse.maxResults)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.startPosition, (Object)quickBooksQueryResponse.startPosition)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.customer, quickBooksQueryResponse.customer)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.item, quickBooksQueryResponse.item)) {
            return false;
        }
        return Intrinsics.areEqual(this.salesReceipt, quickBooksQueryResponse.salesReceipt);
    }

    public QuickBooksQueryResponse() {
        this(null, null, null, null, null, 31, null);
    }
}

