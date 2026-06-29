/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.data.domain.Page
 *  org.springframework.http.ResponseEntity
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
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jurassic.server.dto.AdminEnquiryResponse;
import org.jurassic.server.dto.CreateEnquiryRequest;
import org.jurassic.server.dto.EnquiryResponse;
import org.jurassic.server.dto.EnquiryStats;
import org.jurassic.server.dto.UpdateEnquiryStatusRequest;
import org.jurassic.server.service.EnquiryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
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
@RequestMapping(value={"/api/enquiries"})
@CrossOrigin(origins={"*"})
@Validated
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0017J@\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\t2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u00112\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017J\u001e\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00170\t2\b\b\u0001\u0010\u0013\u001a\u00020\u0014H\u0017J\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u0017J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\tH\u0017J2\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\t2\b\b\u0001\u0010\u001e\u001a\u00020\u00142\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u0011H\u0017J\"\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\b\b\u0001\u0010\u0019\u001a\u00020\u001a2\b\b\u0001\u0010\u000b\u001a\u00020 H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lorg/jurassic/server/controller/EnquiryController;", "", "enquiryService", "Lorg/jurassic/server/service/EnquiryService;", "(Lorg/jurassic/server/service/EnquiryService;)V", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "createEnquiry", "Lorg/springframework/http/ResponseEntity;", "Lorg/jurassic/server/dto/EnquiryResponse;", "request", "Lorg/jurassic/server/dto/CreateEnquiryRequest;", "getAllEnquiries", "Lorg/springframework/data/domain/Page;", "Lorg/jurassic/server/dto/AdminEnquiryResponse;", "page", "", "size", "status", "", "search", "getEnquiriesByStatus", "", "getEnquiryById", "id", "", "getEnquiryStats", "Lorg/jurassic/server/dto/EnquiryStats;", "searchEnquiries", "q", "updateEnquiryStatus", "Lorg/jurassic/server/dto/UpdateEnquiryStatusRequest;", "server"})
public class EnquiryController {
    @NotNull
    private final EnquiryService enquiryService;
    private final Logger logger;

    public EnquiryController(@NotNull EnquiryService enquiryService) {
        Intrinsics.checkNotNullParameter((Object)enquiryService, (String)"enquiryService");
        this.enquiryService = enquiryService;
        this.logger = LoggerFactory.getLogger(EnquiryController.class);
    }

    @PostMapping
    @NotNull
    public ResponseEntity<EnquiryResponse> createEnquiry(@Valid @RequestBody @NotNull CreateEnquiryRequest request) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.info("Received enquiry from " + request.getFirstName() + " " + request.getLastName() + " (" + request.getEmail() + ")");
        try {
            EnquiryResponse response2 = this.enquiryService.createEnquiry(request);
            this.logger.info("Enquiry created successfully with ID: " + response2.getId());
            responseEntity = ResponseEntity.ok((Object)response2);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to create enquiry: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping
    @NotNull
    public ResponseEntity<Page<AdminEnquiryResponse>> getAllEnquiries(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size, @RequestParam(required=false) @Nullable String status, @RequestParam(required=false) @Nullable String search) {
        ResponseEntity responseEntity;
        this.logger.info("Retrieving enquiries - page: " + page + ", size: " + size + ", status: " + status + ", search: " + search);
        try {
            Page<AdminEnquiryResponse> enquiries = this.enquiryService.getEnquiriesFiltered(page, size, status, search);
            responseEntity = ResponseEntity.ok(enquiries);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to retrieve enquiries: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/{id}"})
    @NotNull
    public ResponseEntity<EnquiryResponse> getEnquiryById(@PathVariable long id) {
        ResponseEntity responseEntity;
        this.logger.info("Retrieving enquiry with ID: " + id);
        try {
            EnquiryResponse enquiry = this.enquiryService.getEnquiryById(id);
            responseEntity = enquiry != null ? ResponseEntity.ok((Object)enquiry) : ResponseEntity.notFound().build();
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to retrieve enquiry " + id + ": " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/status/{status}"})
    @NotNull
    public ResponseEntity<List<AdminEnquiryResponse>> getEnquiriesByStatus(@PathVariable @NotNull String status) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        this.logger.info("Retrieving enquiries with status: " + status);
        try {
            List<AdminEnquiryResponse> enquiries = this.enquiryService.getEnquiriesByStatus(status);
            responseEntity = ResponseEntity.ok(enquiries);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to retrieve enquiries by status " + status + ": " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @PutMapping(value={"/{id}/status"})
    @NotNull
    public ResponseEntity<AdminEnquiryResponse> updateEnquiryStatus(@PathVariable long id, @Valid @RequestBody @NotNull UpdateEnquiryStatusRequest request) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)request, (String)"request");
        this.logger.info("Updating enquiry " + id + " status to: " + request.getStatus());
        try {
            AdminEnquiryResponse response2 = this.enquiryService.updateEnquiryStatus(id, request);
            responseEntity = ResponseEntity.ok((Object)response2);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (IllegalArgumentException e) {
            this.logger.warn("Enquiry not found with ID: " + id);
            ResponseEntity responseEntity2 = ResponseEntity.notFound().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        catch (Exception e) {
            this.logger.error("Failed to update enquiry " + id + " status: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity3 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity3);
            responseEntity = responseEntity3;
        }
        return responseEntity;
    }

    @GetMapping(value={"/search"})
    @NotNull
    public ResponseEntity<Page<AdminEnquiryResponse>> searchEnquiries(@RequestParam @NotNull String q, @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size) {
        ResponseEntity responseEntity;
        Intrinsics.checkNotNullParameter((Object)q, (String)"q");
        this.logger.info("Searching enquiries with query: " + q);
        try {
            Page<AdminEnquiryResponse> enquiries = this.enquiryService.searchEnquiries(q, page, size);
            responseEntity = ResponseEntity.ok(enquiries);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to search enquiries: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }

    @GetMapping(value={"/stats"})
    @NotNull
    public ResponseEntity<EnquiryStats> getEnquiryStats() {
        ResponseEntity responseEntity;
        this.logger.info("Retrieving enquiry statistics");
        try {
            EnquiryStats stats = this.enquiryService.getEnquiryStats();
            responseEntity = ResponseEntity.ok((Object)stats);
            Intrinsics.checkNotNull((Object)responseEntity);
        }
        catch (Exception e) {
            this.logger.error("Failed to retrieve enquiry stats: " + e.getMessage(), (Throwable)e);
            ResponseEntity responseEntity2 = ResponseEntity.internalServerError().build();
            Intrinsics.checkNotNull((Object)responseEntity2);
            responseEntity = responseEntity2;
        }
        return responseEntity;
    }
}

