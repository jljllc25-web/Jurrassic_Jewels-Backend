/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.data.domain.Page
 *  org.springframework.http.ResponseEntity
 *  org.springframework.http.ResponseEntity$BodyBuilder
 *  org.springframework.security.access.prepost.PreAuthorize
 *  org.springframework.security.core.Authentication
 *  org.springframework.security.core.GrantedAuthority
 *  org.springframework.security.core.context.SecurityContextHolder
 *  org.springframework.validation.annotation.Validated
 *  org.springframework.web.bind.annotation.CrossOrigin
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.PutMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 */
package org.jurassic.server.controller;

import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.dto.AdminBookingQueryResponse;
import org.jurassic.server.dto.BookingQueryResponse;
import org.jurassic.server.dto.BookingQueryStats;
import org.jurassic.server.dto.CreateBookingQueryRequest;
import org.jurassic.server.dto.UpdateBookingQueryStatusRequest;
import org.jurassic.server.security.CustomUserDetails;
import org.jurassic.server.service.BookingQueryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/booking-queries"})
@CrossOrigin(origins={"*"})
@Validated
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0017J(\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\t2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u0010H\u0017J\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0001\u0010\u0013\u001a\u00020\u0014H\u0017J\u001e\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00160\t2\b\b\u0001\u0010\u0017\u001a\u00020\u0018H\u0017J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\tH\u0017J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0017J2\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\t2\b\b\u0001\u0010\u001d\u001a\u00020\u00182\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u0010H\u0017J\"\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\b\b\u0001\u0010\u001f\u001a\u00020\u00142\b\b\u0001\u0010\n\u001a\u00020 H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lorg/jurassic/server/controller/BookingQueryController;", "", "bookingQueryService", "Lorg/jurassic/server/service/BookingQueryService;", "(Lorg/jurassic/server/service/BookingQueryService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "createBookingQuery", "Lorg/springframework/http/ResponseEntity;", "request", "Lorg/jurassic/server/dto/CreateBookingQueryRequest;", "getAllBookingQueries", "Lorg/springframework/data/domain/Page;", "Lorg/jurassic/server/dto/AdminBookingQueryResponse;", "page", "", "size", "getBookingQueriesByBookingId", "bookingId", "", "getBookingQueriesByStatus", "", "status", "", "getBookingQueryStats", "Lorg/jurassic/server/dto/BookingQueryStats;", "getUserBookingQueries", "searchBookingQueries", "q", "updateBookingQueryStatus", "id", "Lorg/jurassic/server/dto/UpdateBookingQueryStatusRequest;", "server"})
@SourceDebugExtension(value={"SMAP\nBookingQueryController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingQueryController.kt\norg/jurassic/server/controller/BookingQueryController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,203:1\n1549#2:204\n1620#2,3:205\n1747#2,3:208\n*S KotlinDebug\n*F\n+ 1 BookingQueryController.kt\norg/jurassic/server/controller/BookingQueryController\n*L\n68#1:204\n68#1:205,3\n69#1:208,3\n*E\n"})
public class BookingQueryController {
    @NotNull
    private final BookingQueryService bookingQueryService;
    private final Logger logger;

    public BookingQueryController(@NotNull BookingQueryService bookingQueryService) {
        Intrinsics.checkNotNullParameter((Object)bookingQueryService, (String)"bookingQueryService");
        this.bookingQueryService = bookingQueryService;
        this.logger = LoggerFactory.getLogger(BookingQueryController.class);
    }

    @PostMapping
    @NotNull
    public ResponseEntity<Object> createBookingQuery(@Valid @RequestBody @NotNull CreateBookingQueryRequest request) {
        ResponseEntity responseEntity;
        Authentication authentication;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to create booking queries"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        this.logger.info("Creating booking query for booking " + request.getBookingId() + " by user " + userId);
        try {
            BookingQueryResponse response2 = this.bookingQueryService.createBookingQuery(request, userId);
            responseEntity = ResponseEntity.ok((Object)response2);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to create booking query: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to create booking query");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity3 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    /*
     * WARNING - void declaration
     */
    @GetMapping(value={"/booking/{bookingId}"})
    @NotNull
    public ResponseEntity<Object> getBookingQueriesByBookingId(@PathVariable long bookingId) {
        ResponseEntity responseEntity;
        boolean bl;
        Object principal;
        block8: {
            void $this$mapTo$iv$iv;
            Authentication authentication;
            Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
            Object object = principal = authentication2 != null ? authentication2.getPrincipal() : null;
            if (!(principal instanceof CustomUserDetails)) {
                this.logger.warn("No authenticated user found");
                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to view booking queries"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
                ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
                Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
                return responseEntity2;
            }
            Iterable $this$map$iv = ((CustomUserDetails)principal).getAuthorities();
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void it;
                GrantedAuthority grantedAuthority = (GrantedAuthority)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl2 = false;
                collection.add(it.getAuthority());
            }
            List authorities = (List)destination$iv$iv;
            Iterable $this$any$iv = authorities;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    String it = (String)element$iv;
                    boolean bl3 = false;
                    if (!Intrinsics.areEqual((Object)it, (Object)"ROLE_ADMIN")) continue;
                    bl = true;
                    break block8;
                }
                bl = false;
            }
        }
        boolean isAdmin = bl;
        this.logger.info("Retrieving booking queries for booking " + bookingId + " by user " + ((CustomUserDetails)principal).getUserId() + " (admin=" + isAdmin + ")");
        try {
            List<BookingQueryResponse> queries = isAdmin ? this.bookingQueryService.getBookingQueriesByBookingIdAdmin(bookingId) : this.bookingQueryService.getBookingQueriesByBookingId(bookingId, ((CustomUserDetails)principal).getUserId());
            responseEntity = ResponseEntity.ok(queries);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to retrieve booking queries: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to retrieve booking queries");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity3 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @GetMapping(value={"/user"})
    @NotNull
    public ResponseEntity<Object> getUserBookingQueries() {
        ResponseEntity responseEntity;
        Authentication authentication;
        Authentication authentication2 = authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!((authentication2 != null ? authentication2.getPrincipal() : null) instanceof CustomUserDetails)) {
            this.logger.warn("No authenticated user found");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"error", (Object)"Authentication required"), TuplesKt.to((Object)"message", (Object)"User must be logged in to view booking queries"), TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis())};
            ResponseEntity responseEntity2 = ResponseEntity.status((int)401).body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNullExpressionValue((Object)responseEntity2, (String)"body(...)");
            return responseEntity2;
        }
        Object object = authentication.getPrincipal();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.jurassic.server.security.CustomUserDetails");
        Long userId = ((CustomUserDetails)object).getUserId();
        this.logger.info("Retrieving all booking queries for user " + userId);
        try {
            List<BookingQueryResponse> queries = this.bookingQueryService.getUserBookingQueries(userId);
            responseEntity = ResponseEntity.ok(queries);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to retrieve user booking queries: " + e.getMessage(), (Throwable)e);
            ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
            Pair[] pairArray = new Pair[3];
            pairArray[0] = TuplesKt.to((Object)"error", (Object)"Failed to retrieve booking queries");
            String string = e.getMessage();
            if (string == null) {
                string = "Unknown error occurred";
            }
            pairArray[1] = TuplesKt.to((Object)"message", (Object)string);
            pairArray[2] = TuplesKt.to((Object)"timestamp", (Object)System.currentTimeMillis());
            ResponseEntity responseEntity3 = bodyBuilder.body((Object)MapsKt.mapOf((Pair[])pairArray));
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @GetMapping(value={"/admin"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Page<AdminBookingQueryResponse>> getAllBookingQueries(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size) {
        ResponseEntity responseEntity;
        this.logger.info("Retrieving all booking queries - page: " + page + ", size: " + size);
        try {
            Page<AdminBookingQueryResponse> queries = this.bookingQueryService.getAllBookingQueries(page, size);
            responseEntity = ResponseEntity.ok(queries);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to retrieve booking queries: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/admin/status/{status}"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<List<AdminBookingQueryResponse>> getBookingQueriesByStatus(@PathVariable @NotNull String status) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        this.logger.info("Retrieving booking queries with status: " + status);
        try {
            List<AdminBookingQueryResponse> queries = this.bookingQueryService.getBookingQueriesByStatus(status);
            responseEntity = ResponseEntity.ok(queries);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to retrieve booking queries by status " + status + ": " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @PutMapping(value={"/admin/{id}/status"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<AdminBookingQueryResponse> updateBookingQueryStatus(@PathVariable long id, @Valid @RequestBody @NotNull UpdateBookingQueryStatusRequest request) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.info("Updating booking query " + id + " status to: " + request.getStatus());
        try {
            AdminBookingQueryResponse response2 = this.bookingQueryService.updateBookingQueryStatus(id, request);
            responseEntity = ResponseEntity.ok((Object)response2);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (IllegalArgumentException e) {
            this.logger.warn("Booking query not found with ID: " + id);
            ResponseEntity responseEntity2 = ResponseEntity.notFound().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        catch (Exception e) {
            this.logger.error("Failed to update booking query " + id + " status: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity3 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @GetMapping(value={"/admin/search"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<Page<AdminBookingQueryResponse>> searchBookingQueries(@RequestParam @NotNull String q, @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)q, (String)"q");
        this.logger.info("Searching booking queries with query: " + q);
        try {
            Page<AdminBookingQueryResponse> queries = this.bookingQueryService.searchBookingQueries(q, page, size);
            responseEntity = ResponseEntity.ok(queries);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to search booking queries: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/admin/stats"})
    @PreAuthorize(value="hasRole('ADMIN')")
    @NotNull
    public ResponseEntity<BookingQueryStats> getBookingQueryStats() {
        ResponseEntity responseEntity;
        this.logger.info("Retrieving booking query statistics");
        try {
            BookingQueryStats stats = this.bookingQueryService.getBookingQueryStats();
            responseEntity = ResponseEntity.ok((Object)stats);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to retrieve booking query stats: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }
}

