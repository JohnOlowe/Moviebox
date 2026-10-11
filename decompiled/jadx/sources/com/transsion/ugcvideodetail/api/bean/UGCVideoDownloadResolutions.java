package com.transsion.ugcvideodetail.api.bean;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDownloadResolutions;", "", "resolutions", "", "", "<init>", "(Ljava/util/List;)V", "getResolutions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCVideoDownloadResolutions {
    private final List<Integer> resolutions;

    public UGCVideoDownloadResolutions() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCVideoDownloadResolutions copy$default(UGCVideoDownloadResolutions uGCVideoDownloadResolutions, List<Integer> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = uGCVideoDownloadResolutions.resolutions;
        }
        return uGCVideoDownloadResolutions.copy(list);
    }

    public final List<Integer> component1() {
        return this.resolutions;
    }

    public final UGCVideoDownloadResolutions copy(List<Integer> list) {
        return new UGCVideoDownloadResolutions(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof UGCVideoDownloadResolutions) && Intrinsics.c(this.resolutions, ((UGCVideoDownloadResolutions) obj).resolutions)) {
            return true;
        }
        return false;
    }

    public final List<Integer> getResolutions() {
        return this.resolutions;
    }

    public int hashCode() {
        List<Integer> list = this.resolutions;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        List<Integer> list = this.resolutions;
        return "UGCVideoDownloadResolutions(resolutions=" + list + ")";
    }

    public UGCVideoDownloadResolutions(List<Integer> list) {
        this.resolutions = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UGCVideoDownloadResolutions(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }
}
