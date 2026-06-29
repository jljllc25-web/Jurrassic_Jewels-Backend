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
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.QuickBooksReference;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017"}, d2={"Lorg/jurassic/server/dto/QuickBooksItem;", "", "name", "", "type", "incomeAccountRef", "Lorg/jurassic/server/dto/QuickBooksReference;", "(Ljava/lang/String;Ljava/lang/String;Lorg/jurassic/server/dto/QuickBooksReference;)V", "getIncomeAccountRef", "()Lorg/jurassic/server/dto/QuickBooksReference;", "getName", "()Ljava/lang/String;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksItem {
    @NotNull
    private final String name;
    @NotNull
    private final String type;
    @Nullable
    private final QuickBooksReference incomeAccountRef;

    public QuickBooksItem(@JsonProperty(value="Name") @NotNull String name, @JsonProperty(value="Type") @NotNull String type, @JsonProperty(value="IncomeAccountRef") @Nullable QuickBooksReference incomeAccountRef) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        this.name = name;
        this.type = type;
        this.incomeAccountRef = incomeAccountRef;
    }

    public /* synthetic */ QuickBooksItem(String string, String string2, QuickBooksReference quickBooksReference, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = "Service";
        }
        if ((n & 4) != 0) {
            quickBooksReference = null;
        }
        this(string, string2, quickBooksReference);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final QuickBooksReference getIncomeAccountRef() {
        return this.incomeAccountRef;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @Nullable
    public final QuickBooksReference component3() {
        return this.incomeAccountRef;
    }

    @NotNull
    public final QuickBooksItem copy(@JsonProperty(value="Name") @NotNull String name, @JsonProperty(value="Type") @NotNull String type, @JsonProperty(value="IncomeAccountRef") @Nullable QuickBooksReference incomeAccountRef) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        return new QuickBooksItem(name, type, incomeAccountRef);
    }

    public static /* synthetic */ QuickBooksItem copy$default(QuickBooksItem quickBooksItem, String string, String string2, QuickBooksReference quickBooksReference, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksItem.name;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksItem.type;
        }
        if ((n & 4) != 0) {
            quickBooksReference = quickBooksItem.incomeAccountRef;
        }
        return quickBooksItem.copy(string, string2, quickBooksReference);
    }

    @NotNull
    public String toString() {
        return "QuickBooksItem(name=" + this.name + ", type=" + this.type + ", incomeAccountRef=" + this.incomeAccountRef + ")";
    }

    public int hashCode() {
        int result2 = this.name.hashCode();
        result2 = result2 * 31 + this.type.hashCode();
        result2 = result2 * 31 + (this.incomeAccountRef == null ? 0 : this.incomeAccountRef.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksItem)) {
            return false;
        }
        QuickBooksItem quickBooksItem = (QuickBooksItem)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)quickBooksItem.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.type, (Object)quickBooksItem.type)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.incomeAccountRef, (Object)quickBooksItem.incomeAccountRef);
    }
}

