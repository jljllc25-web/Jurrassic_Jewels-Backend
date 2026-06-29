/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.jurassic.server.dto;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0016"}, d2={"Lorg/jurassic/server/dto/CreateFaqRequest;", "", "question", "", "answer", "displayOrder", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getAnswer", "()Ljava/lang/String;", "getDisplayOrder", "()I", "getQuestion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "server"})
public final class CreateFaqRequest {
    @NotNull
    private final String question;
    @NotNull
    private final String answer;
    private final int displayOrder;

    public CreateFaqRequest(@NotNull String question, @NotNull String answer, int displayOrder) {
        Intrinsics.checkNotNullParameter((Object)question, (String)"question");
        Intrinsics.checkNotNullParameter((Object)answer, (String)"answer");
        this.question = question;
        this.answer = answer;
        this.displayOrder = displayOrder;
    }

    @NotNull
    public final String getQuestion() {
        return this.question;
    }

    @NotNull
    public final String getAnswer() {
        return this.answer;
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    @NotNull
    public final String component1() {
        return this.question;
    }

    @NotNull
    public final String component2() {
        return this.answer;
    }

    public final int component3() {
        return this.displayOrder;
    }

    @NotNull
    public final CreateFaqRequest copy(@NotNull String question, @NotNull String answer, int displayOrder) {
        Intrinsics.checkNotNullParameter((Object)question, (String)"question");
        Intrinsics.checkNotNullParameter((Object)answer, (String)"answer");
        return new CreateFaqRequest(question, answer, displayOrder);
    }

    public static /* synthetic */ CreateFaqRequest copy$default(CreateFaqRequest createFaqRequest, String string, String string2, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = createFaqRequest.question;
        }
        if ((n2 & 2) != 0) {
            string2 = createFaqRequest.answer;
        }
        if ((n2 & 4) != 0) {
            n = createFaqRequest.displayOrder;
        }
        return createFaqRequest.copy(string, string2, n);
    }

    @NotNull
    public String toString() {
        return "CreateFaqRequest(question=" + this.question + ", answer=" + this.answer + ", displayOrder=" + this.displayOrder + ")";
    }

    public int hashCode() {
        int result2 = this.question.hashCode();
        result2 = result2 * 31 + this.answer.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.displayOrder);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateFaqRequest)) {
            return false;
        }
        CreateFaqRequest createFaqRequest = (CreateFaqRequest)other;
        if (!Intrinsics.areEqual((Object)this.question, (Object)createFaqRequest.question)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.answer, (Object)createFaqRequest.answer)) {
            return false;
        }
        return this.displayOrder == createFaqRequest.displayOrder;
    }
}

