/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 *  org.springframework.web.multipart.MultipartFile
 */
package org.jurassic.server.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.dto.InstagramPostDto;
import org.jurassic.server.entity.BookingConfig;
import org.jurassic.server.entity.GalleryImage;
import org.jurassic.server.repository.BookingConfigRepository;
import org.jurassic.server.repository.GalleryImageRepository;
import org.jurassic.server.service.GcsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fH\u0017J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0017J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000fH\u0016J\u0014\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001bH\u0016J\u0016\u0010\u001c\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fH\u0017J\u0016\u0010\u001e\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u000fH\u0017J\u001c\u0010 \u001a\u00020\u00142\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001bH\u0017R\u000e\u0010\u000b\u001a\u00020\fX\u0092D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0092D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lorg/jurassic/server/service/SiteConfigService;", "", "gcsService", "Lorg/jurassic/server/service/GcsService;", "galleryImageRepository", "Lorg/jurassic/server/repository/GalleryImageRepository;", "bookingConfigRepository", "Lorg/jurassic/server/repository/BookingConfigRepository;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "(Lorg/jurassic/server/service/GcsService;Lorg/jurassic/server/repository/GalleryImageRepository;Lorg/jurassic/server/repository/BookingConfigRepository;Lcom/fasterxml/jackson/databind/ObjectMapper;)V", "INSTAGRAM_POSTS_CONFIG_KEY", "", "SITE_CONTENT_CONFIG_KEY", "addGalleryImages", "", "Lorg/jurassic/server/entity/GalleryImage;", "files", "Lorg/springframework/web/multipart/MultipartFile;", "deleteGalleryImage", "", "imageId", "", "getGalleryImages", "getInstagramPosts", "Lorg/jurassic/server/dto/InstagramPostDto;", "getSiteContent", "", "updateImageOrder", "imageIds", "updateInstagramPosts", "posts", "updateSiteContent", "content", "server"})
@SourceDebugExtension(value={"SMAP\nSiteConfigService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SiteConfigService.kt\norg/jurassic/server/service/SiteConfigService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Extensions.kt\ncom/fasterxml/jackson/module/kotlin/ExtensionsKt\n*L\n1#1,172:1\n1#2:173\n1549#3:174\n1620#3,3:175\n1194#3,2:178\n1222#3,4:180\n1864#3,3:184\n1045#3:189\n50#4:187\n43#4:188\n50#4:190\n43#4:191\n*S KotlinDebug\n*F\n+ 1 SiteConfigService.kt\norg/jurassic/server/service/SiteConfigService\n*L\n46#1:174\n46#1:175,3\n68#1:178,2\n68#1:180,4\n69#1:184,3\n96#1:189\n95#1:187\n95#1:188\n142#1:190\n142#1:191\n*E\n"})
public class SiteConfigService {
    @NotNull
    private final GcsService gcsService;
    @NotNull
    private final GalleryImageRepository galleryImageRepository;
    @NotNull
    private final BookingConfigRepository bookingConfigRepository;
    @NotNull
    private final ObjectMapper objectMapper;
    @NotNull
    private final String INSTAGRAM_POSTS_CONFIG_KEY;
    @NotNull
    private final String SITE_CONTENT_CONFIG_KEY;

    public SiteConfigService(@NotNull GcsService gcsService, @NotNull GalleryImageRepository galleryImageRepository, @NotNull BookingConfigRepository bookingConfigRepository, @NotNull ObjectMapper objectMapper) {
        Intrinsics.checkNotNullParameter((Object)gcsService, (String)"gcsService");
        Intrinsics.checkNotNullParameter((Object)galleryImageRepository, (String)"galleryImageRepository");
        Intrinsics.checkNotNullParameter((Object)bookingConfigRepository, (String)"bookingConfigRepository");
        Intrinsics.checkNotNullParameter((Object)objectMapper, (String)"objectMapper");
        this.gcsService = gcsService;
        this.galleryImageRepository = galleryImageRepository;
        this.bookingConfigRepository = bookingConfigRepository;
        this.objectMapper = objectMapper;
        this.INSTAGRAM_POSTS_CONFIG_KEY = "instagram_posts";
        this.SITE_CONTENT_CONFIG_KEY = "site_content";
    }

    @NotNull
    public List<GalleryImage> getGalleryImages() {
        return this.galleryImageRepository.findAllByOrderByDisplayOrderAsc();
    }

    /*
     * WARNING - void declaration
     */
    @Transactional
    @NotNull
    public List<GalleryImage> addGalleryImages(@NotNull List<? extends MultipartFile> files) {
        void $this$mapTo$iv$iv;
        Object it;
        Object object;
        Intrinsics.checkNotNullParameter(files, (String)"files");
        List list = this.galleryImageRepository.findAll();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"findAll(...)");
        List existingImages = list;
        int maxOrder = 0;
        Iterator iterator = ((Iterable)existingImages).iterator();
        if (!iterator.hasNext()) {
            object = null;
        } else {
            it = (GalleryImage)iterator.next();
            boolean bl = false;
            it = ((GalleryImage)it).getDisplayOrder();
            while (iterator.hasNext()) {
                Object it2 = (GalleryImage)iterator.next();
                $i$a$-maxOfOrNull-SiteConfigService$addGalleryImages$maxOrder$1 = false;
                if (it.compareTo(it2 = (Comparable)Integer.valueOf(((GalleryImage)it2).getDisplayOrder())) >= 0) continue;
                it = it2;
            }
            object = it;
        }
        Integer n = (Integer)object;
        maxOrder = n != null ? n : 0;
        Iterable $this$map$iv = files;
        boolean $i$f$map = false;
        it = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void file;
            MultipartFile multipartFile = (MultipartFile)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            String imageUrl = this.gcsService.uploadImage((MultipartFile)file);
            collection.add(new GalleryImage(0, imageUrl, ++maxOrder, null, 9, null));
        }
        List newImages = (List)destination$iv$iv;
        List list2 = this.galleryImageRepository.saveAll(newImages);
        Intrinsics.checkNotNullExpressionValue((Object)list2, (String)"saveAll(...)");
        return list2;
    }

    /*
     * WARNING - void declaration
     */
    @Transactional
    public void updateImageOrder(@NotNull List<Integer> imageIds) {
        void $this$associateByTo$iv$iv;
        Intrinsics.checkNotNullParameter(imageIds, (String)"imageIds");
        List list = this.galleryImageRepository.findAllById(imageIds);
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"findAllById(...)");
        List images = list;
        if (images.size() != imageIds.size()) {
            throw new IllegalArgumentException("Some image IDs provided were not found.");
        }
        Iterable $this$associateBy$iv = images;
        boolean $i$f$associateBy = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
        Iterable iterable = $this$associateBy$iv;
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv : $this$associateByTo$iv$iv) {
            void it;
            GalleryImage galleryImage = (GalleryImage)element$iv$iv;
            Map map = destination$iv$iv;
            boolean bl = false;
            map.put(it.getId(), element$iv$iv);
        }
        Map imageMap = destination$iv$iv;
        Iterable $this$forEachIndexed$iv = imageIds;
        boolean $i$f$forEachIndexed = false;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            void id;
            int n;
            if ((n = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int n2 = ((Number)item$iv).intValue();
            int index = n;
            boolean bl = false;
            GalleryImage galleryImage = (GalleryImage)imageMap.get((int)id);
            if (galleryImage == null) continue;
            galleryImage.setDisplayOrder(index);
        }
        this.galleryImageRepository.saveAll(images);
    }

    @Transactional
    public void deleteGalleryImage(int imageId) {
        this.galleryImageRepository.deleteById(imageId);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public List<InstagramPostDto> getInstagramPosts() {
        Object object;
        BookingConfig config = this.bookingConfigRepository.findByConfigKey(this.INSTAGRAM_POSTS_CONFIG_KEY);
        if (config != null && !StringsKt.isBlank((CharSequence)config.getConfigValue())) {
            Object object2;
            try {
                void $this$readValue$iv;
                object2 = this.objectMapper;
                String content$iv = config.getConfigValue();
                boolean $i$f$readValue = false;
                boolean $i$f$jacksonTypeRef = false;
                Iterable $this$sortedBy$iv = (Iterable)$this$readValue$iv.readValue(content$iv, (TypeReference)new TypeReference<List<? extends InstagramPostDto>>(){});
                boolean $i$f$sortedBy = false;
                object2 = CollectionsKt.sortedWith((Iterable)$this$sortedBy$iv, (Comparator)new Comparator(){

                    public final int compare(T a, T b) {
                        InstagramPostDto it = (InstagramPostDto)a;
                        boolean bl = false;
                        Comparable comparable = Integer.valueOf(it.getDisplayOrder());
                        it = (InstagramPostDto)b;
                        Comparable comparable2 = comparable;
                        bl = false;
                        return ComparisonsKt.compareValues((Comparable)comparable2, (Comparable)Integer.valueOf(it.getDisplayOrder()));
                    }
                });
            }
            catch (Exception e) {
                object2 = CollectionsKt.emptyList();
            }
            object = object2;
        } else {
            Object[] objectArray = new InstagramPostDto[]{new InstagramPostDto("1", "DKr1AwlOS3Q", 1), new InstagramPostDto("2", "DNQdrHFNP7w", 2), new InstagramPostDto("3", "DLqe8cmuu9S", 3)};
            object = CollectionsKt.listOf((Object[])objectArray);
        }
        return object;
    }

    @Transactional
    public void updateInstagramPosts(@NotNull List<InstagramPostDto> posts) {
        Intrinsics.checkNotNullParameter(posts, (String)"posts");
        String jsonValue = this.objectMapper.writeValueAsString(posts);
        BookingConfig config = this.bookingConfigRepository.findByConfigKey(this.INSTAGRAM_POSTS_CONFIG_KEY);
        if (config != null) {
            Intrinsics.checkNotNull((Object)jsonValue);
            BookingConfig updatedConfig = BookingConfig.copy$default(config, null, null, jsonValue, null, null, LocalDateTime.now(), 27, null);
            this.bookingConfigRepository.save(updatedConfig);
        } else {
            Intrinsics.checkNotNull((Object)jsonValue);
            BookingConfig newConfig = new BookingConfig(null, this.INSTAGRAM_POSTS_CONFIG_KEY, jsonValue, "Instagram post URLs displayed on the website", null, null, 49, null);
            this.bookingConfigRepository.save(newConfig);
        }
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public Map<String, String> getSiteContent() {
        Map map;
        BookingConfig config = this.bookingConfigRepository.findByConfigKey(this.SITE_CONTENT_CONFIG_KEY);
        if (config != null && !StringsKt.isBlank((CharSequence)config.getConfigValue())) {
            Object object;
            try {
                void $this$readValue$iv;
                object = this.objectMapper;
                String content$iv = config.getConfigValue();
                boolean $i$f$readValue = false;
                boolean $i$f$jacksonTypeRef = false;
                object = (Map)$this$readValue$iv.readValue(content$iv, (TypeReference)new TypeReference<Map<String, ? extends String>>(){});
            }
            catch (Exception e) {
                object = MapsKt.emptyMap();
            }
            map = object;
        } else {
            map = MapsKt.emptyMap();
        }
        return map;
    }

    @Transactional
    public void updateSiteContent(@NotNull Map<String, String> content) {
        Intrinsics.checkNotNullParameter(content, (String)"content");
        String jsonValue = this.objectMapper.writeValueAsString(content);
        BookingConfig config = this.bookingConfigRepository.findByConfigKey(this.SITE_CONTENT_CONFIG_KEY);
        if (config != null) {
            Intrinsics.checkNotNull((Object)jsonValue);
            BookingConfig updatedConfig = BookingConfig.copy$default(config, null, null, jsonValue, null, null, LocalDateTime.now(), 27, null);
            this.bookingConfigRepository.save(updatedConfig);
        } else {
            Intrinsics.checkNotNull((Object)jsonValue);
            BookingConfig newConfig = new BookingConfig(null, this.SITE_CONTENT_CONFIG_KEY, jsonValue, "Editable website text content displayed on the public site", null, null, 49, null);
            this.bookingConfigRepository.save(newConfig);
        }
    }
}

