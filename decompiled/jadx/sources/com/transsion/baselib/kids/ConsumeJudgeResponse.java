package com.transsion.baselib.kids;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/transsion/baselib/kids/ConsumeJudgeResponse;", "", "list", "", "Lcom/transsion/baselib/kids/ConsumeJudgeItem;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ConsumeJudgeResponse {
    @SerializedName("list")
    private final List<ConsumeJudgeItem> list;

    public ConsumeJudgeResponse() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ConsumeJudgeResponse copy$default(ConsumeJudgeResponse consumeJudgeResponse, List<ConsumeJudgeItem> list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list2 = consumeJudgeResponse.list;
        }
        return consumeJudgeResponse.copy(list2);
    }

    public final List<ConsumeJudgeItem> component1() {
        return this.list;
    }

    public final ConsumeJudgeResponse copy(List<ConsumeJudgeItem> list2) {
        return new ConsumeJudgeResponse(list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ConsumeJudgeResponse) && Intrinsics.c(this.list, ((ConsumeJudgeResponse) obj).list)) {
            return true;
        }
        return false;
    }

    public final List<ConsumeJudgeItem> getList() {
        return this.list;
    }

    public int hashCode() {
        List<ConsumeJudgeItem> list2 = this.list;
        if (list2 == null) {
            return 0;
        }
        return list2.hashCode();
    }

    public String toString() {
        List<ConsumeJudgeItem> list2 = this.list;
        return "ConsumeJudgeResponse(list=" + list2 + ")";
    }

    public ConsumeJudgeResponse(List<ConsumeJudgeItem> list2) {
        this.list = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ConsumeJudgeResponse(List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list2);
    }
}
