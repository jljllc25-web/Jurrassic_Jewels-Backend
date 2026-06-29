/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.springframework.data.domain.Page
 *  org.springframework.data.domain.PageRequest
 *  org.springframework.data.domain.Pageable
 *  org.springframework.data.domain.Sort
 *  org.springframework.data.domain.Sort$Direction
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package org.jurassic.server.service;

import java.lang.invoke.LambdaMetafactory;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.AdminEnquiryResponse;
import org.jurassic.server.dto.CreateEnquiryRequest;
import org.jurassic.server.dto.EnquiryResponse;
import org.jurassic.server.dto.EnquiryStats;
import org.jurassic.server.dto.UpdateEnquiryStatusRequest;
import org.jurassic.server.entity.Enquiry;
import org.jurassic.server.entity.EnquiryStatus;
import org.jurassic.server.repository.EnquiryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0017J\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0017J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0017J2\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012H\u0017J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u0017H\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0017J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0012J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001cH\u0012J*\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u001f\u001a\u00020\u00122\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0017J\u0018\u0010 \u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020!H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lorg/jurassic/server/service/EnquiryService;", "", "enquiryRepository", "Lorg/jurassic/server/repository/EnquiryRepository;", "(Lorg/jurassic/server/repository/EnquiryRepository;)V", "createEnquiry", "Lorg/jurassic/server/dto/EnquiryResponse;", "request", "Lorg/jurassic/server/dto/CreateEnquiryRequest;", "getAllEnquiries", "Lorg/springframework/data/domain/Page;", "Lorg/jurassic/server/dto/AdminEnquiryResponse;", "page", "", "size", "getEnquiriesByStatus", "", "status", "", "getEnquiriesFiltered", "search", "getEnquiryById", "id", "", "getEnquiryStats", "Lorg/jurassic/server/dto/EnquiryStats;", "mapToAdminResponse", "enquiry", "Lorg/jurassic/server/entity/Enquiry;", "mapToResponse", "searchEnquiries", "searchTerm", "updateEnquiryStatus", "Lorg/jurassic/server/dto/UpdateEnquiryStatusRequest;", "server"})
@SourceDebugExtension(value={"SMAP\nEnquiryService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnquiryService.kt\norg/jurassic/server/service/EnquiryService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1549#2:159\n1620#2,3:160\n1#3:163\n*S KotlinDebug\n*F\n+ 1 EnquiryService.kt\norg/jurassic/server/service/EnquiryService\n*L\n58#1:159\n58#1:160,3\n*E\n"})
public class EnquiryService {
    @NotNull
    private final EnquiryRepository enquiryRepository;

    public EnquiryService(@NotNull EnquiryRepository enquiryRepository) {
        Intrinsics.checkNotNullParameter((Object)enquiryRepository, (String)"enquiryRepository");
        this.enquiryRepository = enquiryRepository;
    }

    @Transactional
    @NotNull
    public EnquiryResponse createEnquiry(@NotNull CreateEnquiryRequest request) {
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        String string = request.getFirstName();
        String string2 = request.getLastName();
        String string3 = request.getEmail();
        String string4 = request.getPhone();
        String string5 = request.getCountry();
        String string6 = request.getMessage();
        LocalDateTime localDateTime = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"now(...)");
        Enquiry enquiry = new Enquiry(null, string, string2, string3, string4, string5, string6, EnquiryStatus.NEW, null, localDateTime, null, null, 3329, null);
        Object object = this.enquiryRepository.save(enquiry);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        Enquiry savedEnquiry = (Enquiry)object;
        return this.mapToResponse(savedEnquiry);
    }

    @Transactional(readOnly=true)
    @NotNull
    public Page<AdminEnquiryResponse> getAllEnquiries(int page, int size) {
        String[] stringArray = new String[]{"createdAt"};
        PageRequest pageRequest = PageRequest.of((int)page, (int)size, (Sort)Sort.by((Sort.Direction)Sort.Direction.DESC, (String[])stringArray));
        Intrinsics.checkNotNullExpressionValue((Object)pageRequest, (String)"of(...)");
        Pageable pageable = (Pageable)pageRequest;
        Page<Enquiry> enquiries = this.enquiryRepository.findAllOrderByCreatedAtDesc(pageable);
        Page page2 = enquiries.map(arg_0 -> EnquiryService.getAllEnquiries$lambda$0((Function1)new Function1<Enquiry, AdminEnquiryResponse>(this){
            final /* synthetic */ EnquiryService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final AdminEnquiryResponse invoke(Enquiry it) {
                Intrinsics.checkNotNull((Object)it);
                return EnquiryService.access$mapToAdminResponse(this.this$0, it);
            }
        }, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)page2, (String)"map(...)");
        return page2;
    }

    public static /* synthetic */ Page getAllEnquiries$default(EnquiryService enquiryService, int n, int n2, int n3, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAllEnquiries");
        }
        if ((n3 & 1) != 0) {
            n = 0;
        }
        if ((n3 & 2) != 0) {
            n2 = 20;
        }
        return enquiryService.getAllEnquiries(n, n2);
    }

    @Transactional(readOnly=true)
    @Nullable
    public EnquiryResponse getEnquiryById(long id) {
        return this.enquiryRepository.findById(id).map(arg_0 -> EnquiryService.getEnquiryById$lambda$1((Function1)new Function1<Enquiry, EnquiryResponse>(this){
            final /* synthetic */ EnquiryService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final EnquiryResponse invoke(Enquiry it) {
                Intrinsics.checkNotNull((Object)it);
                return EnquiryService.access$mapToResponse(this.this$0, it);
            }
        }, arg_0)).orElse(null);
    }

    /*
     * WARNING - void declaration
     */
    @Transactional(readOnly=true)
    @NotNull
    public List<AdminEnquiryResponse> getEnquiriesByStatus(@NotNull String status) {
        void $this$mapTo$iv$iv;
        EnquiryStatus enquiryStatus;
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        try {
            String string = status.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
            enquiryStatus = EnquiryStatus.valueOf(string);
        }
        catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
        EnquiryStatus enquiryStatus2 = enquiryStatus;
        List<Enquiry> enquiries = this.enquiryRepository.findByStatusOrderByCreatedAtDesc(enquiryStatus2);
        Iterable $this$map$iv = enquiries;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Enquiry enquiry = (Enquiry)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.mapToAdminResponse((Enquiry)it));
        }
        return (List)destination$iv$iv;
    }

    @Transactional
    @NotNull
    public AdminEnquiryResponse updateEnquiryStatus(long id, @NotNull UpdateEnquiryStatusRequest request) {
        EnquiryStatus enquiryStatus;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        Enquiry enquiry = (Enquiry)this.enquiryRepository.findById(id).orElseThrow(() -> EnquiryService.updateEnquiryStatus$lambda$3(id));
        try {
            String string = request.getStatus().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
            enquiryStatus = EnquiryStatus.valueOf(string);
        }
        catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status: " + request.getStatus());
        }
        EnquiryStatus enquiryStatus2 = enquiryStatus;
        Intrinsics.checkNotNull((Object)enquiry);
        Enquiry updatedEnquiry = Enquiry.copy$default(enquiry, null, null, null, null, null, null, null, enquiryStatus2, request.getAdminNotes(), null, LocalDateTime.now(), enquiryStatus2 == EnquiryStatus.RESPONDED ? LocalDateTime.now() : enquiry.getRespondedAt(), 639, null);
        Object object = this.enquiryRepository.save(updatedEnquiry);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"save(...)");
        Enquiry savedEnquiry = (Enquiry)object;
        return this.mapToAdminResponse(savedEnquiry);
    }

    @Transactional(readOnly=true)
    @NotNull
    public Page<AdminEnquiryResponse> searchEnquiries(@NotNull String searchTerm, int page, int size) {
        Intrinsics.checkNotNullParameter((Object)searchTerm, (String)"searchTerm");
        String[] stringArray = new String[]{"createdAt"};
        PageRequest pageRequest = PageRequest.of((int)page, (int)size, (Sort)Sort.by((Sort.Direction)Sort.Direction.DESC, (String[])stringArray));
        Intrinsics.checkNotNullExpressionValue((Object)pageRequest, (String)"of(...)");
        Pageable pageable = (Pageable)pageRequest;
        Page<Enquiry> enquiries = this.enquiryRepository.searchEnquiries(searchTerm, pageable);
        Page page2 = enquiries.map(arg_0 -> EnquiryService.searchEnquiries$lambda$4((Function1)new Function1<Enquiry, AdminEnquiryResponse>(this){
            final /* synthetic */ EnquiryService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final AdminEnquiryResponse invoke(Enquiry it) {
                Intrinsics.checkNotNull((Object)it);
                return EnquiryService.access$mapToAdminResponse(this.this$0, it);
            }
        }, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)page2, (String)"map(...)");
        return page2;
    }

    public static /* synthetic */ Page searchEnquiries$default(EnquiryService enquiryService, String string, int n, int n2, int n3, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchEnquiries");
        }
        if ((n3 & 2) != 0) {
            n = 0;
        }
        if ((n3 & 4) != 0) {
            n2 = 20;
        }
        return enquiryService.searchEnquiries(string, n, n2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Transactional(readOnly=true)
    @NotNull
    public Page<AdminEnquiryResponse> getEnquiriesFiltered(int page, int size, @Nullable String status, @Nullable String search) {
        var7_5 = new String[]{"createdAt"};
        v0 = PageRequest.of((int)page, (int)size, (Sort)Sort.by((Sort.Direction)Sort.Direction.DESC, (String[])var7_5));
        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"of(...)");
        pageable = (Pageable)v0;
        v1 = status;
        if (v1 == null) ** GOTO lbl-1000
        it = var8_7 /* !! */  = v1;
        $i$a$-takeIf-EnquiryService$getEnquiriesFiltered$enquiryStatus$1 = false;
        v1 = !StringsKt.isBlank((CharSequence)it) != false ? var8_7 /* !! */  : null;
        if (v1 != null) {
            it = v1;
            $i$a$-let-EnquiryService$getEnquiriesFiltered$enquiryStatus$2 = false;
            try {
                v2 = it.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"toUpperCase(...)");
                var11_10 = EnquiryStatus.valueOf(v2);
            }
            catch (IllegalArgumentException e) {
                var11_10 = null;
            }
            v3 = var11_10;
        } else lbl-1000:
        // 2 sources

        {
            v3 = null;
        }
        enquiryStatus = v3;
        enquiries = enquiryStatus != null && ((var8_7 /* !! */  = (CharSequence)search) == null || StringsKt.isBlank((CharSequence)var8_7 /* !! */ ) != false) == false ? this.enquiryRepository.searchEnquiriesByStatus(search, enquiryStatus, pageable) : (enquiryStatus != null ? this.enquiryRepository.findByStatusPaged(enquiryStatus, pageable) : (((var8_7 /* !! */  = (CharSequence)search) == null || StringsKt.isBlank((CharSequence)var8_7 /* !! */ ) != false) == false ? this.enquiryRepository.searchEnquiries(search, pageable) : this.enquiryRepository.findAllOrderByCreatedAtDesc(pageable)));
        v4 = enquiries.map((Function<Object, AdminEnquiryResponse>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, getEnquiriesFiltered$lambda$7(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Lorg/jurassic/server/dto/AdminEnquiryResponse;)((Function1)((Function1)new Function1<Enquiry, AdminEnquiryResponse>(this){
            final /* synthetic */ EnquiryService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final AdminEnquiryResponse invoke(Enquiry it) {
                Intrinsics.checkNotNull((Object)it);
                return EnquiryService.access$mapToAdminResponse(this.this$0, it);
            }
        })));
        Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"map(...)");
        return v4;
    }

    @Transactional(readOnly=true)
    @NotNull
    public EnquiryStats getEnquiryStats() {
        return new EnquiryStats(this.enquiryRepository.count(), this.enquiryRepository.countByStatus(EnquiryStatus.NEW), this.enquiryRepository.countByStatus(EnquiryStatus.IN_PROGRESS), this.enquiryRepository.countByStatus(EnquiryStatus.RESPONDED), this.enquiryRepository.countByStatus(EnquiryStatus.CLOSED), this.enquiryRepository.countByStatus(EnquiryStatus.SPAM));
    }

    private EnquiryResponse mapToResponse(Enquiry enquiry) {
        Long l = enquiry.getId();
        Intrinsics.checkNotNull((Object)l);
        return new EnquiryResponse(l, enquiry.getFirstName(), enquiry.getLastName(), enquiry.getEmail(), enquiry.getPhone(), enquiry.getCountry(), enquiry.getMessage(), enquiry.getStatus().name(), enquiry.getAdminNotes(), enquiry.getCreatedAt(), enquiry.getUpdatedAt(), enquiry.getRespondedAt());
    }

    private AdminEnquiryResponse mapToAdminResponse(Enquiry enquiry) {
        Long l = enquiry.getId();
        Intrinsics.checkNotNull((Object)l);
        return new AdminEnquiryResponse(l, enquiry.getFirstName(), enquiry.getLastName(), enquiry.getEmail(), enquiry.getPhone(), enquiry.getCountry(), enquiry.getMessage(), enquiry.getStatus().name(), enquiry.getAdminNotes(), enquiry.getCreatedAt(), enquiry.getUpdatedAt(), enquiry.getRespondedAt(), enquiry.getFirstName() + " " + enquiry.getLastName());
    }

    private static final AdminEnquiryResponse getAllEnquiries$lambda$0(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (AdminEnquiryResponse)$tmp0.invoke(p0);
    }

    private static final EnquiryResponse getEnquiryById$lambda$1(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (EnquiryResponse)$tmp0.invoke(p0);
    }

    private static final IllegalArgumentException updateEnquiryStatus$lambda$3(long $id) {
        return new IllegalArgumentException("Enquiry not found with id: " + $id);
    }

    private static final AdminEnquiryResponse searchEnquiries$lambda$4(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (AdminEnquiryResponse)$tmp0.invoke(p0);
    }

    private static final AdminEnquiryResponse getEnquiriesFiltered$lambda$7(Function1 $tmp0, Object p0) {
        Intrinsics.checkNotNullParameter((Object)$tmp0, (String)"$tmp0");
        return (AdminEnquiryResponse)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ AdminEnquiryResponse access$mapToAdminResponse(EnquiryService $this, Enquiry enquiry) {
        return $this.mapToAdminResponse(enquiry);
    }

    public static final /* synthetic */ EnquiryResponse access$mapToResponse(EnquiryService $this, Enquiry enquiry) {
        return $this.mapToResponse(enquiry);
    }
}

