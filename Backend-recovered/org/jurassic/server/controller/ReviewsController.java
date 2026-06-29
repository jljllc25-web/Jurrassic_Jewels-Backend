/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package org.jurassic.server.controller;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jurassic.server.service.ReviewsResponseDto;
import org.jurassic.server.service.ReviewsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/public"})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lorg/jurassic/server/controller/ReviewsController;", "", "reviewsService", "Lorg/jurassic/server/service/ReviewsService;", "(Lorg/jurassic/server/service/ReviewsService;)V", "getReviews", "Lorg/springframework/http/ResponseEntity;", "Lorg/jurassic/server/service/ReviewsResponseDto;", "server"})
public class ReviewsController {
    @NotNull
    private final ReviewsService reviewsService;

    public ReviewsController(@NotNull ReviewsService reviewsService) {
        Intrinsics.checkNotNullParameter((Object)reviewsService, (String)"reviewsService");
        this.reviewsService = reviewsService;
    }

    @GetMapping(value={"/reviews"})
    @NotNull
    public ResponseEntity<ReviewsResponseDto> getReviews() {
        ReviewsResponseDto resp = this.reviewsService.getReviews();
        ResponseEntity responseEntity = ResponseEntity.ok((Object)resp);
        Intrinsics.checkNotNullExpressionValue((Object)responseEntity, (String)"ok(...)");
        return responseEntity;
    }
}

