package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/transsion/rewardscenterapi/AdTaskInfo;", "Ljava/io/Serializable;", "list", "", "Lcom/transsion/rewardscenterapi/MemberTaskItem;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class AdTaskInfo implements Serializable {
    private final List<MemberTaskItem> list;

    public AdTaskInfo() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ AdTaskInfo copy$default(AdTaskInfo adTaskInfo, List<MemberTaskItem> list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list2 = adTaskInfo.list;
        }
        return adTaskInfo.copy(list2);
    }

    public final List<MemberTaskItem> component1() {
        return this.list;
    }

    public final AdTaskInfo copy(List<MemberTaskItem> list2) {
        return new AdTaskInfo(list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AdTaskInfo) && Intrinsics.c(this.list, ((AdTaskInfo) obj).list)) {
            return true;
        }
        return false;
    }

    public final List<MemberTaskItem> getList() {
        return this.list;
    }

    public int hashCode() {
        List<MemberTaskItem> list2 = this.list;
        if (list2 == null) {
            return 0;
        }
        return list2.hashCode();
    }

    public String toString() {
        List<MemberTaskItem> list2 = this.list;
        return "AdTaskInfo(list=" + list2 + ")";
    }

    public AdTaskInfo(List<MemberTaskItem> list2) {
        this.list = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AdTaskInfo(List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list2);
    }
}
