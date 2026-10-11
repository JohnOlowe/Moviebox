package com.transsion.videodetail.bean;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0006HÖ\u0001J\t\u0010\"\u001a\u00020\tHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/transsion/videodetail/bean/VideoDetailStreamList;", "Ljava/io/Serializable;", "streams", "", "Lcom/transsion/videodetail/bean/VideoDetailStream;", "se", "", "ep", "title", "", "<init>", "(Ljava/util/List;IILjava/lang/String;)V", "getStreams", "()Ljava/util/List;", "getSe", "()I", "setSe", "(I)V", "getEp", "setEp", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class VideoDetailStreamList implements Serializable {

    /* renamed from: ep  reason: collision with root package name */
    private int f69789ep;

    /* renamed from: se  reason: collision with root package name */
    private int f69790se;
    private final List<VideoDetailStream> streams;
    private String title;

    public VideoDetailStreamList(List<VideoDetailStream> list, int i11, int i12, String str) {
        Intrinsics.h(list, "streams");
        this.streams = list;
        this.f69790se = i11;
        this.f69789ep = i12;
        this.title = str;
    }

    public static /* synthetic */ VideoDetailStreamList copy$default(VideoDetailStreamList videoDetailStreamList, List<VideoDetailStream> list, int i11, int i12, String str, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            list = videoDetailStreamList.streams;
        }
        if ((i13 & 2) != 0) {
            i11 = videoDetailStreamList.f69790se;
        }
        if ((i13 & 4) != 0) {
            i12 = videoDetailStreamList.f69789ep;
        }
        if ((i13 & 8) != 0) {
            str = videoDetailStreamList.title;
        }
        return videoDetailStreamList.copy(list, i11, i12, str);
    }

    public final List<VideoDetailStream> component1() {
        return this.streams;
    }

    public final int component2() {
        return this.f69790se;
    }

    public final int component3() {
        return this.f69789ep;
    }

    public final String component4() {
        return this.title;
    }

    public final VideoDetailStreamList copy(List<VideoDetailStream> list, int i11, int i12, String str) {
        Intrinsics.h(list, "streams");
        return new VideoDetailStreamList(list, i11, i12, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoDetailStreamList)) {
            return false;
        }
        VideoDetailStreamList videoDetailStreamList = (VideoDetailStreamList) obj;
        if (Intrinsics.c(this.streams, videoDetailStreamList.streams) && this.f69790se == videoDetailStreamList.f69790se && this.f69789ep == videoDetailStreamList.f69789ep && Intrinsics.c(this.title, videoDetailStreamList.title)) {
            return true;
        }
        return false;
    }

    public final int getEp() {
        return this.f69789ep;
    }

    public final int getSe() {
        return this.f69790se;
    }

    public final List<VideoDetailStream> getStreams() {
        return this.streams;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int hashCode = ((((this.streams.hashCode() * 31) + this.f69790se) * 31) + this.f69789ep) * 31;
        String str = this.title;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return hashCode + i11;
    }

    public final void setEp(int i11) {
        this.f69789ep = i11;
    }

    public final void setSe(int i11) {
        this.f69790se = i11;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        List<VideoDetailStream> list = this.streams;
        int i11 = this.f69790se;
        int i12 = this.f69789ep;
        String str = this.title;
        return "VideoDetailStreamList(streams=" + list + ", se=" + i11 + ", ep=" + i12 + ", title=" + str + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VideoDetailStreamList(List list, int i11, int i12, String str, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? 0 : i12, (i13 & 8) != 0 ? null : str);
    }
}
