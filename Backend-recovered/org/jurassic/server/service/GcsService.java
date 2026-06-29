/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.cloud.storage.BlobId
 *  com.google.cloud.storage.BlobInfo
 *  com.google.cloud.storage.Storage
 *  com.google.cloud.storage.Storage$BlobTargetOption
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Service
 *  org.springframework.web.multipart.MultipartFile
 */
package org.jurassic.server.service;

import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0012J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lorg/jurassic/server/service/GcsService;", "", "storage", "Lcom/google/cloud/storage/Storage;", "bucketName", "", "(Lcom/google/cloud/storage/Storage;Ljava/lang/String;)V", "getPublicUrl", "objectName", "uploadImage", "file", "Lorg/springframework/web/multipart/MultipartFile;", "server"})
@SourceDebugExtension(value={"SMAP\nGcsService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GcsService.kt\norg/jurassic/server/service/GcsService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
public class GcsService {
    @NotNull
    private final Storage storage;
    @NotNull
    private final String bucketName;

    public GcsService(@NotNull Storage storage, @Value(value="${gcs.bucket.name}") @NotNull String bucketName) {
        Intrinsics.checkNotNullParameter((Object)storage, (String)"storage");
        Intrinsics.checkNotNullParameter((Object)bucketName, (String)"bucketName");
        this.storage = storage;
        this.bucketName = bucketName;
    }

    @NotNull
    public String uploadImage(@NotNull MultipartFile file) {
        Intrinsics.checkNotNullParameter((Object)file, (String)"file");
        if (!(!file.isEmpty())) {
            boolean $i$a$-require-GcsService$uploadImage$32 = false;
            String $i$a$-require-GcsService$uploadImage$32 = "Cannot upload an empty file.";
            throw new IllegalArgumentException($i$a$-require-GcsService$uploadImage$32.toString());
        }
        String string = file.getContentType();
        if (!(string != null ? StringsKt.startsWith$default((String)string, (String)"image/", (boolean)false, (int)2, null) : false)) {
            boolean $i$a$-require-GcsService$uploadImage$42 = false;
            String $i$a$-require-GcsService$uploadImage$42 = "Invalid content type: " + file.getContentType();
            throw new IllegalArgumentException($i$a$-require-GcsService$uploadImage$42.toString());
        }
        String string2 = file.getOriginalFilename();
        if (string2 == null) {
            string2 = "unnamed";
        }
        String originalFilename = string2;
        String extension = StringsKt.substringAfterLast((String)originalFilename, (char)'.', (String)"");
        String uniqueFilename = UUID.randomUUID() + "." + extension;
        BlobId blobId = BlobId.of((String)this.bucketName, (String)uniqueFilename);
        BlobInfo blobInfo = BlobInfo.newBuilder((BlobId)blobId).setContentType(file.getContentType()).build();
        this.storage.create(blobInfo, file.getBytes(), new Storage.BlobTargetOption[0]);
        return this.getPublicUrl(uniqueFilename);
    }

    private String getPublicUrl(String objectName) {
        String encodedObjectName = URLEncoder.encode(objectName, StandardCharsets.UTF_8.toString());
        return "https://storage.googleapis.com/" + this.bucketName + "/" + encodedObjectName;
    }
}

