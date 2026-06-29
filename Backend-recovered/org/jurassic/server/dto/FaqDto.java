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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u0019"}, d2={"Lorg/jurassic/server/dto/FaqDto;", "", "id", "", "question", "", "answer", "displayOrder", "(ILjava/lang/String;Ljava/lang/String;I)V", "getAnswer", "()Ljava/lang/String;", "getDisplayOrder", "()I", "getId", "getQuestion", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "server"})
public final class FaqDto {
    private final int id;
    @NotNull
    private final String question;
    @NotNull
    private final String answer;
    private final int displayOrder;

    public FaqDto(int id, @NotNull String question, @NotNull String answer, int displayOrder) {
        Intrinsics.checkNotNullParameter((Object)question, (String)"question");
        Intrinsics.checkNotNullParameter((Object)answer, (String)"answer");
        this.id = id;
        this.question = question;
        this.answer = answer;
        this.displayOrder = displayOrder;
    }

    public final int getId() {
        return this.id;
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

    public final int component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.question;
    }

    @NotNull
    public final String component3() {
        return this.answer;
    }

    public final int component4() {
        return this.displayOrder;
    }

    @NotNull
    public final FaqDto copy(int id, @NotNull String question, @NotNull String answer, int displayOrder) {
        Intrinsics.checkNotNullParameter((Object)question, (String)"question");
        Intrinsics.checkNotNullParameter((Object)answer, (String)"answer");
        return new FaqDto(id, question, answer, displayOrder);
    }

    public static /* synthetic */ FaqDto copy$default(FaqDto faqDto, int n, String string, String string2, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = faqDto.id;
        }
        if ((n3 & 2) != 0) {
            string = faqDto.question;
        }
        if ((n3 & 4) != 0) {
            string2 = faqDto.answer;
        }
        if ((n3 & 8) != 0) {
            n2 = faqDto.displayOrder;
        }
        return faqDto.copy(n, string, string2, n2);
    }

    @NotNull
    public String toString() {
        return "FaqDto(id=" + this.id + ", question=" + this.question + ", answer=" + this.answer + ", displayOrder=" + this.displayOrder + ")";
    }

    public int hashCode() {
        int result2 = Integer.hashCode(this.id);
        result2 = result2 * 31 + this.question.hashCode();
        result2 = result2 * 31 + this.answer.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.displayOrder);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FaqDto)) {
            return false;
        }
        FaqDto faqDto = (FaqDto)other;
        if (this.id != faqDto.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.question, (Object)faqDto.question)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.answer, (Object)faqDto.answer)) {
            return false;
        }
        return this.displayOrder == faqDto.displayOrder;
    }
}

