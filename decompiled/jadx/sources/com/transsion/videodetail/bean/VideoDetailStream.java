package com.transsion.videodetail.bean;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J_\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006+"}, d2 = {"Lcom/transsion/videodetail/bean/VideoDetailStream;", "Ljava/io/Serializable;", "format", "", "id", "url", "resolutions", "size", "duration", "signCookie", "extCaptions", "", "Lcom/transsion/videodetail/bean/ExtCaption;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getFormat", "()Ljava/lang/String;", "getId", "getUrl", "setUrl", "(Ljava/lang/String;)V", "getResolutions", "getSize", "getDuration", "getSignCookie", "getExtCaptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class VideoDetailStream implements Serializable {
    private final String duration;
    private final List<ExtCaption> extCaptions;
    private final String format;

    /* renamed from: id  reason: collision with root package name */
    private final String f69788id;
    private final String resolutions;
    private final String signCookie;
    private final String size;
    private String url;

    public VideoDetailStream(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<ExtCaption> list) {
        Intrinsics.h(str, "format");
        Intrinsics.h(str2, "id");
        Intrinsics.h(str3, "url");
        Intrinsics.h(str4, "resolutions");
        Intrinsics.h(str5, "size");
        Intrinsics.h(str6, "duration");
        Intrinsics.h(str7, "signCookie");
        Intrinsics.h(list, "extCaptions");
        this.format = str;
        this.f69788id = str2;
        this.url = str3;
        this.resolutions = str4;
        this.size = str5;
        this.duration = str6;
        this.signCookie = str7;
        this.extCaptions = list;
    }

    public static /* synthetic */ VideoDetailStream copy$default(VideoDetailStream videoDetailStream, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i11, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        List list2;
        VideoDetailStream videoDetailStream2 = videoDetailStream;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str8 = videoDetailStream2.format;
        } else {
            str8 = str;
        }
        if ((i12 & 2) != 0) {
            str9 = videoDetailStream2.f69788id;
        } else {
            str9 = str2;
        }
        if ((i12 & 4) != 0) {
            str10 = videoDetailStream2.url;
        } else {
            str10 = str3;
        }
        if ((i12 & 8) != 0) {
            str11 = videoDetailStream2.resolutions;
        } else {
            str11 = str4;
        }
        if ((i12 & 16) != 0) {
            str12 = videoDetailStream2.size;
        } else {
            str12 = str5;
        }
        if ((i12 & 32) != 0) {
            str13 = videoDetailStream2.duration;
        } else {
            str13 = str6;
        }
        if ((i12 & 64) != 0) {
            str14 = videoDetailStream2.signCookie;
        } else {
            str14 = str7;
        }
        if ((i12 & 128) != 0) {
            list2 = videoDetailStream2.extCaptions;
        } else {
            list2 = list;
        }
        return videoDetailStream.copy(str8, str9, str10, str11, str12, str13, str14, list2);
    }

    public final String component1() {
        return this.format;
    }

    public final String component2() {
        return this.f69788id;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.resolutions;
    }

    public final String component5() {
        return this.size;
    }

    public final String component6() {
        return this.duration;
    }

    public final String component7() {
        return this.signCookie;
    }

    public final List<ExtCaption> component8() {
        return this.extCaptions;
    }

    public final VideoDetailStream copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<ExtCaption> list) {
        Intrinsics.h(str, "format");
        Intrinsics.h(str2, "id");
        Intrinsics.h(str3, "url");
        Intrinsics.h(str4, "resolutions");
        Intrinsics.h(str5, "size");
        String str8 = str6;
        Intrinsics.h(str8, "duration");
        String str9 = str7;
        Intrinsics.h(str9, "signCookie");
        List<ExtCaption> list2 = list;
        Intrinsics.h(list2, "extCaptions");
        return new VideoDetailStream(str, str2, str3, str4, str5, str8, str9, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoDetailStream)) {
            return false;
        }
        VideoDetailStream videoDetailStream = (VideoDetailStream) obj;
        if (Intrinsics.c(this.format, videoDetailStream.format) && Intrinsics.c(this.f69788id, videoDetailStream.f69788id) && Intrinsics.c(this.url, videoDetailStream.url) && Intrinsics.c(this.resolutions, videoDetailStream.resolutions) && Intrinsics.c(this.size, videoDetailStream.size) && Intrinsics.c(this.duration, videoDetailStream.duration) && Intrinsics.c(this.signCookie, videoDetailStream.signCookie) && Intrinsics.c(this.extCaptions, videoDetailStream.extCaptions)) {
            return true;
        }
        return false;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final List<ExtCaption> getExtCaptions() {
        return this.extCaptions;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getId() {
        return this.f69788id;
    }

    public final String getResolutions() {
        return this.resolutions;
    }

    public final String getSignCookie() {
        return this.signCookie;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((((((((this.format.hashCode() * 31) + this.f69788id.hashCode()) * 31) + this.url.hashCode()) * 31) + this.resolutions.hashCode()) * 31) + this.size.hashCode()) * 31) + this.duration.hashCode()) * 31) + this.signCookie.hashCode()) * 31) + this.extCaptions.hashCode();
    }

    public final void setUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.url = str;
    }

    public String toString() {
        String str = this.format;
        String str2 = this.f69788id;
        String str3 = this.url;
        String str4 = this.resolutions;
        String str5 = this.size;
        String str6 = this.duration;
        String str7 = this.signCookie;
        List<ExtCaption> list = this.extCaptions;
        return "VideoDetailStream(format=" + str + ", id=" + str2 + ", url=" + str3 + ", resolutions=" + str4 + ", size=" + str5 + ", duration=" + str6 + ", signCookie=" + str7 + ", extCaptions=" + list + ")";
    }
}
