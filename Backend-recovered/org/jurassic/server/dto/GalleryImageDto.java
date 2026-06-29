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

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2={"Lorg/jurassic/server/dto/GalleryImageDto;", "", "id", "", "url", "", "displayOrder", "(ILjava/lang/String;I)V", "getDisplayOrder", "()I", "getId", "getUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "server"})
public final class GalleryImageDto {
    private final int id;
    @NotNull
    private final String url;
    private final int displayOrder;

    public GalleryImageDto(int id, @NotNull String url, int displayOrder) {
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        this.id = id;
        this.url = url;
        this.displayOrder = displayOrder;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final int component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.url;
    }

    public final int component3() {
        return this.displayOrder;
    }

    @NotNull
    public final GalleryImageDto copy(int id, @NotNull String url, int displayOrder) {
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        return new GalleryImageDto(id, url, displayOrder);
    }

    public static /* synthetic */ GalleryImageDto copy$default(GalleryImageDto galleryImageDto, int n, String string, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = galleryImageDto.id;
        }
        if ((n3 & 2) != 0) {
            string = galleryImageDto.url;
        }
        if ((n3 & 4) != 0) {
            n2 = galleryImageDto.displayOrder;
        }
        return galleryImageDto.copy(n, string, n2);
    }

    @NotNull
    public String toString() {
        return "GalleryImageDto(id=" + this.id + ", url=" + this.url + ", displayOrder=" + this.displayOrder + ")";
    }

    public int hashCode() {
        int result2 = Integer.hashCode(this.id);
        result2 = result2 * 31 + this.url.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.displayOrder);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryImageDto)) {
            return false;
        }
        GalleryImageDto galleryImageDto = (GalleryImageDto)other;
        if (this.id != galleryImageDto.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.url, (Object)galleryImageDto.url)) {
            return false;
        }
        return this.displayOrder == galleryImageDto.displayOrder;
    }
}

