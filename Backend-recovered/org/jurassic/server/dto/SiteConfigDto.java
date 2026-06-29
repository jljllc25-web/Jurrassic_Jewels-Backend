/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.FaqDto;
import org.jurassic.server.dto.GalleryImageDto;
import org.jurassic.server.dto.InstagramPostDto;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u0002\u0010\u000eJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u00c6\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u00c6\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0003Je\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u000bH\u00d6\u0001R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012\u00a8\u0006!"}, d2={"Lorg/jurassic/server/dto/SiteConfigDto;", "", "galleryImages", "", "Lorg/jurassic/server/dto/GalleryImageDto;", "faqs", "Lorg/jurassic/server/dto/FaqDto;", "instagramPosts", "Lorg/jurassic/server/dto/InstagramPostDto;", "features", "", "", "", "content", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "getContent", "()Ljava/util/Map;", "getFaqs", "()Ljava/util/List;", "getFeatures", "getGalleryImages", "getInstagramPosts", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "server"})
public final class SiteConfigDto {
    @NotNull
    private final List<GalleryImageDto> galleryImages;
    @NotNull
    private final List<FaqDto> faqs;
    @NotNull
    private final List<InstagramPostDto> instagramPosts;
    @NotNull
    private final Map<String, Boolean> features;
    @NotNull
    private final Map<String, String> content;

    public SiteConfigDto(@NotNull List<GalleryImageDto> galleryImages, @NotNull List<FaqDto> faqs, @NotNull List<InstagramPostDto> instagramPosts, @NotNull Map<String, Boolean> features, @NotNull Map<String, String> content) {
        Intrinsics.checkNotNullParameter(galleryImages, (String)"galleryImages");
        Intrinsics.checkNotNullParameter(faqs, (String)"faqs");
        Intrinsics.checkNotNullParameter(instagramPosts, (String)"instagramPosts");
        Intrinsics.checkNotNullParameter(features, (String)"features");
        Intrinsics.checkNotNullParameter(content, (String)"content");
        this.galleryImages = galleryImages;
        this.faqs = faqs;
        this.instagramPosts = instagramPosts;
        this.features = features;
        this.content = content;
    }

    public /* synthetic */ SiteConfigDto(List list, List list2, List list3, Map map, Map map2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x10) != 0) {
            map2 = MapsKt.emptyMap();
        }
        this(list, list2, list3, map, map2);
    }

    @NotNull
    public final List<GalleryImageDto> getGalleryImages() {
        return this.galleryImages;
    }

    @NotNull
    public final List<FaqDto> getFaqs() {
        return this.faqs;
    }

    @NotNull
    public final List<InstagramPostDto> getInstagramPosts() {
        return this.instagramPosts;
    }

    @NotNull
    public final Map<String, Boolean> getFeatures() {
        return this.features;
    }

    @NotNull
    public final Map<String, String> getContent() {
        return this.content;
    }

    @NotNull
    public final List<GalleryImageDto> component1() {
        return this.galleryImages;
    }

    @NotNull
    public final List<FaqDto> component2() {
        return this.faqs;
    }

    @NotNull
    public final List<InstagramPostDto> component3() {
        return this.instagramPosts;
    }

    @NotNull
    public final Map<String, Boolean> component4() {
        return this.features;
    }

    @NotNull
    public final Map<String, String> component5() {
        return this.content;
    }

    @NotNull
    public final SiteConfigDto copy(@NotNull List<GalleryImageDto> galleryImages, @NotNull List<FaqDto> faqs, @NotNull List<InstagramPostDto> instagramPosts, @NotNull Map<String, Boolean> features, @NotNull Map<String, String> content) {
        Intrinsics.checkNotNullParameter(galleryImages, (String)"galleryImages");
        Intrinsics.checkNotNullParameter(faqs, (String)"faqs");
        Intrinsics.checkNotNullParameter(instagramPosts, (String)"instagramPosts");
        Intrinsics.checkNotNullParameter(features, (String)"features");
        Intrinsics.checkNotNullParameter(content, (String)"content");
        return new SiteConfigDto(galleryImages, faqs, instagramPosts, features, content);
    }

    public static /* synthetic */ SiteConfigDto copy$default(SiteConfigDto siteConfigDto, List list, List list2, List list3, Map map, Map map2, int n, Object object) {
        if ((n & 1) != 0) {
            list = siteConfigDto.galleryImages;
        }
        if ((n & 2) != 0) {
            list2 = siteConfigDto.faqs;
        }
        if ((n & 4) != 0) {
            list3 = siteConfigDto.instagramPosts;
        }
        if ((n & 8) != 0) {
            map = siteConfigDto.features;
        }
        if ((n & 0x10) != 0) {
            map2 = siteConfigDto.content;
        }
        return siteConfigDto.copy(list, list2, list3, map, map2);
    }

    @NotNull
    public String toString() {
        return "SiteConfigDto(galleryImages=" + this.galleryImages + ", faqs=" + this.faqs + ", instagramPosts=" + this.instagramPosts + ", features=" + this.features + ", content=" + this.content + ")";
    }

    public int hashCode() {
        int result2 = ((Object)this.galleryImages).hashCode();
        result2 = result2 * 31 + ((Object)this.faqs).hashCode();
        result2 = result2 * 31 + ((Object)this.instagramPosts).hashCode();
        result2 = result2 * 31 + ((Object)this.features).hashCode();
        result2 = result2 * 31 + ((Object)this.content).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SiteConfigDto)) {
            return false;
        }
        SiteConfigDto siteConfigDto = (SiteConfigDto)other;
        if (!Intrinsics.areEqual(this.galleryImages, siteConfigDto.galleryImages)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.faqs, siteConfigDto.faqs)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.instagramPosts, siteConfigDto.instagramPosts)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.features, siteConfigDto.features)) {
            return false;
        }
        return Intrinsics.areEqual(this.content, siteConfigDto.content);
    }
}

