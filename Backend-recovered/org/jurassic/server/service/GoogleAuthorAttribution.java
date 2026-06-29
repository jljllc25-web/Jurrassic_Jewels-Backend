/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.service;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lorg/jurassic/server/service/GoogleAuthorAttribution;", "", "displayName", "", "uri", "photoUri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "getPhotoUri", "getUri", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class GoogleAuthorAttribution {
    @Nullable
    private final String displayName;
    @Nullable
    private final String uri;
    @Nullable
    private final String photoUri;

    public GoogleAuthorAttribution(@Nullable String displayName, @Nullable String uri, @Nullable String photoUri) {
        this.displayName = displayName;
        this.uri = uri;
        this.photoUri = photoUri;
    }

    public /* synthetic */ GoogleAuthorAttribution(String string, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        this(string, string2, string3);
    }

    @Nullable
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final String getUri() {
        return this.uri;
    }

    @Nullable
    public final String getPhotoUri() {
        return this.photoUri;
    }

    @Nullable
    public final String component1() {
        return this.displayName;
    }

    @Nullable
    public final String component2() {
        return this.uri;
    }

    @Nullable
    public final String component3() {
        return this.photoUri;
    }

    @NotNull
    public final GoogleAuthorAttribution copy(@Nullable String displayName, @Nullable String uri, @Nullable String photoUri) {
        return new GoogleAuthorAttribution(displayName, uri, photoUri);
    }

    public static /* synthetic */ GoogleAuthorAttribution copy$default(GoogleAuthorAttribution googleAuthorAttribution, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = googleAuthorAttribution.displayName;
        }
        if ((n & 2) != 0) {
            string2 = googleAuthorAttribution.uri;
        }
        if ((n & 4) != 0) {
            string3 = googleAuthorAttribution.photoUri;
        }
        return googleAuthorAttribution.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "GoogleAuthorAttribution(displayName=" + this.displayName + ", uri=" + this.uri + ", photoUri=" + this.photoUri + ")";
    }

    public int hashCode() {
        int result2 = this.displayName == null ? 0 : this.displayName.hashCode();
        result2 = result2 * 31 + (this.uri == null ? 0 : this.uri.hashCode());
        result2 = result2 * 31 + (this.photoUri == null ? 0 : this.photoUri.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoogleAuthorAttribution)) {
            return false;
        }
        GoogleAuthorAttribution googleAuthorAttribution = (GoogleAuthorAttribution)other;
        if (!Intrinsics.areEqual((Object)this.displayName, (Object)googleAuthorAttribution.displayName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.uri, (Object)googleAuthorAttribution.uri)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.photoUri, (Object)googleAuthorAttribution.photoUri);
    }

    public GoogleAuthorAttribution() {
        this(null, null, null, 7, null);
    }
}

