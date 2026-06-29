/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.MDC
 */
package org.jurassic.server.exception;

import java.time.LocalDateTime;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.MDC;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0017\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\fH\u00c6\u0003J_\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\fH\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020\u0005H\u00d6\u0001J\t\u0010%\u001a\u00020\u0007H\u00d6\u0001R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011\u00a8\u0006&"}, d2={"Lorg/jurassic/server/exception/ErrorResponse;", "", "timestamp", "Ljava/time/LocalDateTime;", "status", "", "error", "", "message", "path", "traceId", "details", "", "(Ljava/time/LocalDateTime;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getDetails", "()Ljava/util/Map;", "getError", "()Ljava/lang/String;", "getMessage", "getPath", "getStatus", "()I", "getTimestamp", "()Ljava/time/LocalDateTime;", "getTraceId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "server"})
public final class ErrorResponse {
    @NotNull
    private final LocalDateTime timestamp;
    private final int status;
    @NotNull
    private final String error;
    @NotNull
    private final String message;
    @NotNull
    private final String path;
    @Nullable
    private final String traceId;
    @Nullable
    private final Map<String, String> details;

    public ErrorResponse(@NotNull LocalDateTime timestamp, int status, @NotNull String error, @NotNull String message, @NotNull String path, @Nullable String traceId, @Nullable Map<String, String> details) {
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        Intrinsics.checkNotNullParameter((Object)error, (String)"error");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        Intrinsics.checkNotNullParameter((Object)path, (String)"path");
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.traceId = traceId;
        this.details = details;
    }

    public /* synthetic */ ErrorResponse(LocalDateTime localDateTime, int n, String string, String string2, String string3, String string4, Map map, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 0x20) != 0) {
            string4 = MDC.get((String)"traceId");
        }
        if ((n2 & 0x40) != 0) {
            map = null;
        }
        this(localDateTime, n, string, string2, string3, string4, map);
    }

    @NotNull
    public final LocalDateTime getTimestamp() {
        return this.timestamp;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @Nullable
    public final String getTraceId() {
        return this.traceId;
    }

    @Nullable
    public final Map<String, String> getDetails() {
        return this.details;
    }

    @NotNull
    public final LocalDateTime component1() {
        return this.timestamp;
    }

    public final int component2() {
        return this.status;
    }

    @NotNull
    public final String component3() {
        return this.error;
    }

    @NotNull
    public final String component4() {
        return this.message;
    }

    @NotNull
    public final String component5() {
        return this.path;
    }

    @Nullable
    public final String component6() {
        return this.traceId;
    }

    @Nullable
    public final Map<String, String> component7() {
        return this.details;
    }

    @NotNull
    public final ErrorResponse copy(@NotNull LocalDateTime timestamp, int status, @NotNull String error, @NotNull String message, @NotNull String path, @Nullable String traceId, @Nullable Map<String, String> details) {
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        Intrinsics.checkNotNullParameter((Object)error, (String)"error");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        Intrinsics.checkNotNullParameter((Object)path, (String)"path");
        return new ErrorResponse(timestamp, status, error, message, path, traceId, details);
    }

    public static /* synthetic */ ErrorResponse copy$default(ErrorResponse errorResponse, LocalDateTime localDateTime, int n, String string, String string2, String string3, String string4, Map map, int n2, Object object) {
        if ((n2 & 1) != 0) {
            localDateTime = errorResponse.timestamp;
        }
        if ((n2 & 2) != 0) {
            n = errorResponse.status;
        }
        if ((n2 & 4) != 0) {
            string = errorResponse.error;
        }
        if ((n2 & 8) != 0) {
            string2 = errorResponse.message;
        }
        if ((n2 & 0x10) != 0) {
            string3 = errorResponse.path;
        }
        if ((n2 & 0x20) != 0) {
            string4 = errorResponse.traceId;
        }
        if ((n2 & 0x40) != 0) {
            map = errorResponse.details;
        }
        return errorResponse.copy(localDateTime, n, string, string2, string3, string4, map);
    }

    @NotNull
    public String toString() {
        return "ErrorResponse(timestamp=" + this.timestamp + ", status=" + this.status + ", error=" + this.error + ", message=" + this.message + ", path=" + this.path + ", traceId=" + this.traceId + ", details=" + this.details + ")";
    }

    public int hashCode() {
        int result2 = this.timestamp.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.status);
        result2 = result2 * 31 + this.error.hashCode();
        result2 = result2 * 31 + this.message.hashCode();
        result2 = result2 * 31 + this.path.hashCode();
        result2 = result2 * 31 + (this.traceId == null ? 0 : this.traceId.hashCode());
        result2 = result2 * 31 + (this.details == null ? 0 : ((Object)this.details).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorResponse)) {
            return false;
        }
        ErrorResponse errorResponse = (ErrorResponse)other;
        if (!Intrinsics.areEqual((Object)this.timestamp, (Object)errorResponse.timestamp)) {
            return false;
        }
        if (this.status != errorResponse.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.error, (Object)errorResponse.error)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)errorResponse.message)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.path, (Object)errorResponse.path)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.traceId, (Object)errorResponse.traceId)) {
            return false;
        }
        return Intrinsics.areEqual(this.details, errorResponse.details);
    }
}

