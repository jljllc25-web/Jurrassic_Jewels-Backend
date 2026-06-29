/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.service;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0017"}, d2={"Lorg/jurassic/server/service/EmailAttachment;", "", "data", "", "filename", "", "contentType", "([BLjava/lang/String;Ljava/lang/String;)V", "getContentType", "()Ljava/lang/String;", "getData", "()[B", "getFilename", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "server"})
public final class EmailAttachment {
    @NotNull
    private final byte[] data;
    @NotNull
    private final String filename;
    @NotNull
    private final String contentType;

    public EmailAttachment(@NotNull byte[] data, @NotNull String filename, @NotNull String contentType) {
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        Intrinsics.checkNotNullParameter((Object)filename, (String)"filename");
        Intrinsics.checkNotNullParameter((Object)contentType, (String)"contentType");
        this.data = data;
        this.filename = filename;
        this.contentType = contentType;
    }

    @NotNull
    public final byte[] getData() {
        return this.data;
    }

    @NotNull
    public final String getFilename() {
        return this.filename;
    }

    @NotNull
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    public final byte[] component1() {
        return this.data;
    }

    @NotNull
    public final String component2() {
        return this.filename;
    }

    @NotNull
    public final String component3() {
        return this.contentType;
    }

    @NotNull
    public final EmailAttachment copy(@NotNull byte[] data, @NotNull String filename, @NotNull String contentType) {
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        Intrinsics.checkNotNullParameter((Object)filename, (String)"filename");
        Intrinsics.checkNotNullParameter((Object)contentType, (String)"contentType");
        return new EmailAttachment(data, filename, contentType);
    }

    public static /* synthetic */ EmailAttachment copy$default(EmailAttachment emailAttachment, byte[] byArray, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            byArray = emailAttachment.data;
        }
        if ((n & 2) != 0) {
            string = emailAttachment.filename;
        }
        if ((n & 4) != 0) {
            string2 = emailAttachment.contentType;
        }
        return emailAttachment.copy(byArray, string, string2);
    }

    @NotNull
    public String toString() {
        return "EmailAttachment(data=" + Arrays.toString(this.data) + ", filename=" + this.filename + ", contentType=" + this.contentType + ")";
    }

    public int hashCode() {
        int result2 = Arrays.hashCode(this.data);
        result2 = result2 * 31 + this.filename.hashCode();
        result2 = result2 * 31 + this.contentType.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmailAttachment)) {
            return false;
        }
        EmailAttachment emailAttachment = (EmailAttachment)other;
        if (!Intrinsics.areEqual((Object)this.data, (Object)emailAttachment.data)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.filename, (Object)emailAttachment.filename)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.contentType, (Object)emailAttachment.contentType);
    }
}

