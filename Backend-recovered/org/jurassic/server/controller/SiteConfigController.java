/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.http.ResponseEntity
 *  org.springframework.security.access.prepost.PreAuthorize
 *  org.springframework.web.bind.annotation.DeleteMapping
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.PutMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 *  org.springframework.web.multipart.MultipartFile
 */
package org.jurassic.server.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.dto.CreateFaqRequest;
import org.jurassic.server.dto.FaqDto;
import org.jurassic.server.dto.GalleryImageDto;
import org.jurassic.server.dto.InstagramPostDto;
import org.jurassic.server.dto.SiteConfigDto;
import org.jurassic.server.dto.UpdateImageOrderRequest;
import org.jurassic.server.entity.GalleryImage;
import org.jurassic.server.faq.FaqService;
import org.jurassic.server.service.SiteConfigService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value={"/api/site-config"})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0017J$\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\b2\u000e\b\u0001\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0017J\u0018\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\b\b\u0001\u0010\u0013\u001a\u00020\u0014H\u0017J\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\b\b\u0001\u0010\u0016\u001a\u00020\u0014H\u0017J\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\bH\u0017J\u0014\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\r0\bH\u0017J\u0014\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\bH\u0017J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\bH\u0017J\u001a\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e0\bH\u0017J\u0018\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\b2\b\b\u0001\u0010!\u001a\u00020\"H\u0017J$\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\r0\b2\u000e\b\u0001\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00190\rH\u0017J0\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e0\b2\u0014\b\u0001\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001eH\u0017J\f\u0010'\u001a\u00020\u000e*\u00020(H\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2={"Lorg/jurassic/server/controller/SiteConfigController;", "", "siteConfigService", "Lorg/jurassic/server/service/SiteConfigService;", "faqService", "Lorg/jurassic/server/faq/FaqService;", "(Lorg/jurassic/server/service/SiteConfigService;Lorg/jurassic/server/faq/FaqService;)V", "addFaq", "Lorg/springframework/http/ResponseEntity;", "Lorg/jurassic/server/dto/FaqDto;", "createFaqRequest", "Lorg/jurassic/server/dto/CreateFaqRequest;", "addGalleryImages", "", "Lorg/jurassic/server/dto/GalleryImageDto;", "files", "Lorg/springframework/web/multipart/MultipartFile;", "deleteFaq", "Ljava/lang/Void;", "faqId", "", "deleteGalleryImage", "imageId", "getGalleryImages", "getInstagramPosts", "Lorg/jurassic/server/dto/InstagramPostDto;", "getPublicGalleryImages", "getSiteConfig", "Lorg/jurassic/server/dto/SiteConfigDto;", "getSiteContent", "", "", "updateImageOrder", "request", "Lorg/jurassic/server/dto/UpdateImageOrderRequest;", "updateInstagramPosts", "posts", "updateSiteContent", "content", "toDto", "Lorg/jurassic/server/entity/GalleryImage;", "server"})
@SourceDebugExtension(value={"SMAP\nSiteConfigController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SiteConfigController.kt\norg/jurassic/server/controller/SiteConfigController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n1549#2:119\n1620#2,3:120\n1549#2:123\n1620#2,3:124\n1549#2:127\n1620#2,3:128\n1549#2:131\n1620#2,3:132\n*S KotlinDebug\n*F\n+ 1 SiteConfigController.kt\norg/jurassic/server/controller/SiteConfigController\n*L\n29#1:119\n29#1:120,3\n53#1:123\n53#1:124,3\n59#1:127\n59#1:128,3\n66#1:131\n66#1:132,3\n*E\n"})
public class SiteConfigController {
    @NotNull
    private final SiteConfigService siteConfigService;
    @NotNull
    private final FaqService faqService;

    public SiteConfigController(@NotNull SiteConfigService siteConfigService, @NotNull FaqService faqService) {
        Intrinsics.checkNotNullParameter((Object)siteConfigService, (String)"siteConfigService");
        Intrinsics.checkNotNullParameter((Object)faqService, (String)"faqService");
        this.siteConfigService = siteConfigService;
        this.faqService = faqService;
    }

    private GalleryImageDto toDto(GalleryImage $this$toDto) {
        return new GalleryImageDto($this$toDto.getId(), $this$toDto.getUrl(), $this$toDto.getDisplayOrder());
    }

    /*
     * WARNING - void declaration
     */
    @GetMapping
    @NotNull
    public ResponseEntity<SiteConfigDto> getSiteConfig() {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = this.siteConfigService.getGalleryImages();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            GalleryImage galleryImage = (GalleryImage)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toDto((GalleryImage)it));
        }
        List galleryImages = (List)destination$iv$iv;
        List<FaqDto> faqs = this.faqService.getAllFaqs();
        List<InstagramPostDto> instagramPosts = this.siteConfigService.getInstagramPosts();
        Map<String, String> content = this.siteConfigService.getSiteContent();
        SiteConfigDto siteConfig = new SiteConfigDto(galleryImages, faqs, instagramPosts, MapsKt.emptyMap(), content);
        ResponseEntity responseEntity = ResponseEntity.ok((Object)siteConfig);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PostMapping(value={"/faqs"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<FaqDto> addFaq(@RequestBody @NotNull CreateFaqRequest createFaqRequest) {
        Intrinsics.checkNotNullParameter((Object)createFaqRequest, (String)"createFaqRequest");
        FaqDto newFaq = this.faqService.addFaq(createFaqRequest);
        ResponseEntity responseEntity = ResponseEntity.ok((Object)newFaq);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @DeleteMapping(value={"/faqs/{faqId}"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Void> deleteFaq(@PathVariable int faqId) {
        this.faqService.deleteFaq(faqId);
        ResponseEntity responseEntity = ResponseEntity.ok().build();
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"build(...)");
        return responseEntity;
    }

    /*
     * WARNING - void declaration
     */
    @GetMapping(value={"/gallery"})
    @NotNull
    public ResponseEntity<List<GalleryImageDto>> getGalleryImages() {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = this.siteConfigService.getGalleryImages();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            GalleryImage galleryImage = (GalleryImage)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toDto((GalleryImage)it));
        }
        List images = (List)destination$iv$iv;
        ResponseEntity responseEntity = ResponseEntity.ok((Object)images);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    /*
     * WARNING - void declaration
     */
    @GetMapping(value={"/gallery/public"})
    @NotNull
    public ResponseEntity<List<GalleryImageDto>> getPublicGalleryImages() {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = this.siteConfigService.getGalleryImages();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            GalleryImage galleryImage = (GalleryImage)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toDto((GalleryImage)it));
        }
        List images = (List)destination$iv$iv;
        ResponseEntity responseEntity = ResponseEntity.ok((Object)images);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    /*
     * WARNING - void declaration
     */
    @PostMapping(value={"/gallery/upload"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<List<GalleryImageDto>> addGalleryImages(@RequestParam(value="files") @NotNull List<? extends MultipartFile> files) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter(files, (String)"files");
        Iterable $this$map$iv = this.siteConfigService.addGalleryImages(files);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            GalleryImage galleryImage = (GalleryImage)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toDto((GalleryImage)it));
        }
        List newImages = (List)destination$iv$iv;
        ResponseEntity responseEntity = ResponseEntity.ok((Object)newImages);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PutMapping(value={"/gallery/order"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Void> updateImageOrder(@RequestBody @NotNull UpdateImageOrderRequest request) {
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.siteConfigService.updateImageOrder(request.getImageIds());
        ResponseEntity responseEntity = ResponseEntity.ok().build();
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"build(...)");
        return responseEntity;
    }

    @DeleteMapping(value={"/gallery/{imageId}"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Void> deleteGalleryImage(@PathVariable int imageId) {
        this.siteConfigService.deleteGalleryImage(imageId);
        ResponseEntity responseEntity = ResponseEntity.ok().build();
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"build(...)");
        return responseEntity;
    }

    @GetMapping(value={"/instagram"})
    @NotNull
    public ResponseEntity<List<InstagramPostDto>> getInstagramPosts() {
        List<InstagramPostDto> posts = this.siteConfigService.getInstagramPosts();
        ResponseEntity responseEntity = ResponseEntity.ok(posts);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PutMapping(value={"/instagram"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<List<InstagramPostDto>> updateInstagramPosts(@RequestBody @NotNull List<InstagramPostDto> posts) {
        Intrinsics.checkNotNullParameter(posts, (String)"posts");
        this.siteConfigService.updateInstagramPosts(posts);
        ResponseEntity responseEntity = ResponseEntity.ok(posts);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @GetMapping(value={"/content"})
    @NotNull
    public ResponseEntity<Map<String, String>> getSiteContent() {
        Map<String, String> content = this.siteConfigService.getSiteContent();
        ResponseEntity responseEntity = ResponseEntity.ok(content);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }

    @PutMapping(value={"/content"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Map<String, String>> updateSiteContent(@RequestBody @NotNull Map<String, String> content) {
        Intrinsics.checkNotNullParameter(content, (String)"content");
        this.siteConfigService.updateSiteContent(content);
        ResponseEntity responseEntity = ResponseEntity.ok(content);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }
}

