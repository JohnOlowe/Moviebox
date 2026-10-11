package com.transsion.ugcvideodetail.api.bean;

import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Cover;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDownload;", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "resources", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDownloadResource;", "<init>", "(Ljava/util/List;)V", "getResources", "()Ljava/util/List;", "resource", "getResource", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDownloadResource;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCVideoDownload extends UGCVideo {
    private final List<UGCVideoDownloadResource> resources;

    public UGCVideoDownload() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCVideoDownload copy$default(UGCVideoDownload uGCVideoDownload, List<UGCVideoDownloadResource> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = uGCVideoDownload.resources;
        }
        return uGCVideoDownload.copy(list);
    }

    public final List<UGCVideoDownloadResource> component1() {
        return this.resources;
    }

    public final UGCVideoDownload copy(List<UGCVideoDownloadResource> list) {
        return new UGCVideoDownload(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof UGCVideoDownload) && Intrinsics.c(this.resources, ((UGCVideoDownload) obj).resources)) {
            return true;
        }
        return false;
    }

    public final UGCVideoDownloadResource getResource() {
        List<UGCVideoDownloadResource> list = this.resources;
        if (list != null) {
            return (UGCVideoDownloadResource) CollectionsKt.k0(list);
        }
        return null;
    }

    public final List<UGCVideoDownloadResource> getResources() {
        return this.resources;
    }

    public int hashCode() {
        List<UGCVideoDownloadResource> list = this.resources;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        List<UGCVideoDownloadResource> list = this.resources;
        return "UGCVideoDownload(resources=" + list + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UGCVideoDownload(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }

    public UGCVideoDownload(List<UGCVideoDownloadResource> list) {
        super((String) null, (String) null, (String) null, (List) null, (Cover) null, (Cover) null, (String) null, (Long) null, (String) null, (String) null, (Long) null, (String) null, (UGCVideoCreator) null, (UGCVideoInteractiveInfo) null, (UGCVideoBelongToCollection) null, (String) null, (String) null, (List) null, (UGCVideoDescImage) null, (String) null, (String) null, (List) null, (Integer) null, 0, false, (UGCVideoCategory) null, (UGCVideoCategory) null, (UGCVideoCategory) null, (UGCVideoCategory) null, 536870911, (DefaultConstructorMarker) null);
        this.resources = list;
    }
}
