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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lorg/jurassic/server/dto/QuickBooksReference;", "", "value", "", "name", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class QuickBooksReference {
    @NotNull
    private final String value;
    @Nullable
    private final String name;

    public QuickBooksReference(@JsonProperty(value="value") @NotNull String value, @JsonProperty(value="name") @Nullable String name) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        this.value = value;
        this.name = name;
    }

    public /* synthetic */ QuickBooksReference(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = null;
        }
        this(string, string2);
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String component1() {
        return this.value;
    }

    @Nullable
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final QuickBooksReference copy(@JsonProperty(value="value") @NotNull String value, @JsonProperty(value="name") @Nullable String name) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        return new QuickBooksReference(value, name);
    }

    public static /* synthetic */ QuickBooksReference copy$default(QuickBooksReference quickBooksReference, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = quickBooksReference.value;
        }
        if ((n & 2) != 0) {
            string2 = quickBooksReference.name;
        }
        return quickBooksReference.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "QuickBooksReference(value=" + this.value + ", name=" + this.name + ")";
    }

    public int hashCode() {
        int result2 = this.value.hashCode();
        result2 = result2 * 31 + (this.name == null ? 0 : this.name.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickBooksReference)) {
            return false;
        }
        QuickBooksReference quickBooksReference = (QuickBooksReference)other;
        if (!Intrinsics.areEqual((Object)this.value, (Object)quickBooksReference.value)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.name, (Object)quickBooksReference.name);
    }
}

