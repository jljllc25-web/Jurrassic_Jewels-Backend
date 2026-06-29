/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package org.jurassic.server.faq;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.dto.CreateFaqRequest;
import org.jurassic.server.dto.FaqDto;
import org.jurassic.server.faq.Faq;
import org.jurassic.server.faq.FaqRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0016J\f\u0010\u000f\u001a\u00020\u0006*\u00020\u0010H\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lorg/jurassic/server/faq/FaqService;", "", "faqRepository", "Lorg/jurassic/server/faq/FaqRepository;", "(Lorg/jurassic/server/faq/FaqRepository;)V", "addFaq", "Lorg/jurassic/server/dto/FaqDto;", "request", "Lorg/jurassic/server/dto/CreateFaqRequest;", "deleteFaq", "", "faqId", "", "getAllFaqs", "", "toDto", "Lorg/jurassic/server/faq/Faq;", "server"})
@SourceDebugExtension(value={"SMAP\nFaqService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaqService.kt\norg/jurassic/server/faq/FaqService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1549#2:37\n1620#2,3:38\n*S KotlinDebug\n*F\n+ 1 FaqService.kt\norg/jurassic/server/faq/FaqService\n*L\n13#1:37\n13#1:38,3\n*E\n"})
public class FaqService {
    @NotNull
    private final FaqRepository faqRepository;

    public FaqService(@NotNull FaqRepository faqRepository) {
        Intrinsics.checkNotNullParameter((Object)faqRepository, (String)"faqRepository");
        this.faqRepository = faqRepository;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public List<FaqDto> getAllFaqs() {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = this.faqRepository.findAllByOrderByDisplayOrderAsc();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Faq faq = (Faq)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toDto((Faq)it));
        }
        return (List)destination$iv$iv;
    }

    @NotNull
    public FaqDto addFaq(@NotNull CreateFaqRequest request) {
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        Faq newFaq = new Faq(0, request.getQuestion(), request.getAnswer(), request.getDisplayOrder(), 1, null);
        Object object = this.faqRepository.save(newFaq);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        return this.toDto((Faq)object);
    }

    public void deleteFaq(int faqId) {
        this.faqRepository.deleteById(faqId);
    }

    private FaqDto toDto(Faq $this$toDto) {
        return new FaqDto($this$toDto.getId(), $this$toDto.getQuestion(), $this$toDto.getAnswer(), $this$toDto.getDisplayOrder());
    }
}

