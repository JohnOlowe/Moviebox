package com.transsion.shorttv_pugc.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.utils.h;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bo\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010%\u001a\u0004\u0018\u00010\u000eJ\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003HÆ\u0003J\u0001\u00105\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\fHÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR&\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R&\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R \u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R&\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016¨\u0006="}, d2 = {"Lcom/transsion/shorttv_pugc/bean/Media;", "Ljava/io/Serializable;", "audio", "", "Lcom/transsion/shorttv_pugc/bean/Audio;", "cover", "Lcom/transsion/shorttv_pugc/bean/Cover;", "firstFrame", "Lcom/transsion/shorttv_pugc/bean/FirstFrame;", "image", "Lcom/transsion/shorttv_pugc/bean/Image;", "mediaType", "", "video", "Lcom/transsion/shorttv_pugc/bean/Video;", "videoAddress", "addressList", "<init>", "(Ljava/util/List;Lcom/transsion/shorttv_pugc/bean/Cover;Lcom/transsion/shorttv_pugc/bean/FirstFrame;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/transsion/shorttv_pugc/bean/Video;Ljava/util/List;)V", "getAudio", "()Ljava/util/List;", "setAudio", "(Ljava/util/List;)V", "getCover", "()Lcom/transsion/shorttv_pugc/bean/Cover;", "setCover", "(Lcom/transsion/shorttv_pugc/bean/Cover;)V", "getFirstFrame", "()Lcom/transsion/shorttv_pugc/bean/FirstFrame;", "setFirstFrame", "(Lcom/transsion/shorttv_pugc/bean/FirstFrame;)V", "getImage", "setImage", "getMediaType", "()Ljava/lang/String;", "setMediaType", "(Ljava/lang/String;)V", "getVideo", "setVideo", "getVideoAddress", "()Lcom/transsion/shorttv_pugc/bean/Video;", "setVideoAddress", "(Lcom/transsion/shorttv_pugc/bean/Video;)V", "getAddressList", "setAddressList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Media implements Serializable {
    @SerializedName("addressList")
    private List<Video> addressList;
    @SerializedName("audio")
    private List<Audio> audio;
    @SerializedName("cover")
    private Cover cover;
    @SerializedName("firstFrame")
    private FirstFrame firstFrame;
    @SerializedName("image")
    private List<Image> image;
    @SerializedName("mediaType")
    private String mediaType;
    @SerializedName("video")
    private List<Video> video;
    @SerializedName("videoAddress")
    private Video videoAddress;

    public Media(List<Audio> list, Cover cover2, FirstFrame firstFrame2, List<Image> list2, String str, List<Video> list3, Video video2, List<Video> list4) {
        this.audio = list;
        this.cover = cover2;
        this.firstFrame = firstFrame2;
        this.image = list2;
        this.mediaType = str;
        this.video = list3;
        this.videoAddress = video2;
        this.addressList = list4;
    }

    public static /* synthetic */ Media copy$default(Media media, List list, Cover cover2, FirstFrame firstFrame2, List list2, String str, List list3, Video video2, List list4, int i11, Object obj) {
        List list5;
        Cover cover3;
        FirstFrame firstFrame3;
        List list6;
        String str2;
        List list7;
        Video video3;
        List list8;
        Media media2 = media;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            list5 = media2.audio;
        } else {
            list5 = list;
        }
        if ((i12 & 2) != 0) {
            cover3 = media2.cover;
        } else {
            cover3 = cover2;
        }
        if ((i12 & 4) != 0) {
            firstFrame3 = media2.firstFrame;
        } else {
            firstFrame3 = firstFrame2;
        }
        if ((i12 & 8) != 0) {
            list6 = media2.image;
        } else {
            list6 = list2;
        }
        if ((i12 & 16) != 0) {
            str2 = media2.mediaType;
        } else {
            str2 = str;
        }
        if ((i12 & 32) != 0) {
            list7 = media2.video;
        } else {
            list7 = list3;
        }
        if ((i12 & 64) != 0) {
            video3 = media2.videoAddress;
        } else {
            video3 = video2;
        }
        if ((i12 & 128) != 0) {
            list8 = media2.addressList;
        } else {
            list8 = list4;
        }
        return media.copy(list5, cover3, firstFrame3, list6, str2, list7, video3, list8);
    }

    public final List<Audio> component1() {
        return this.audio;
    }

    public final Cover component2() {
        return this.cover;
    }

    public final FirstFrame component3() {
        return this.firstFrame;
    }

    public final List<Image> component4() {
        return this.image;
    }

    public final String component5() {
        return this.mediaType;
    }

    public final List<Video> component6() {
        return this.video;
    }

    public final Video component7() {
        return this.videoAddress;
    }

    public final List<Video> component8() {
        return this.addressList;
    }

    public final Media copy(List<Audio> list, Cover cover2, FirstFrame firstFrame2, List<Image> list2, String str, List<Video> list3, Video video2, List<Video> list4) {
        return new Media(list, cover2, firstFrame2, list2, str, list3, video2, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Media)) {
            return false;
        }
        Media media = (Media) obj;
        if (Intrinsics.c(this.audio, media.audio) && Intrinsics.c(this.cover, media.cover) && Intrinsics.c(this.firstFrame, media.firstFrame) && Intrinsics.c(this.image, media.image) && Intrinsics.c(this.mediaType, media.mediaType) && Intrinsics.c(this.video, media.video) && Intrinsics.c(this.videoAddress, media.videoAddress) && Intrinsics.c(this.addressList, media.addressList)) {
            return true;
        }
        return false;
    }

    public final List<Video> getAddressList() {
        return this.addressList;
    }

    public final List<Audio> getAudio() {
        return this.audio;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final FirstFrame getFirstFrame() {
        return this.firstFrame;
    }

    public final List<Image> getImage() {
        return this.image;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    /* renamed from: getVideo  reason: collision with other method in class */
    public final List<Video> m207getVideo() {
        return this.video;
    }

    public final Video getVideoAddress() {
        return this.videoAddress;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        List<Audio> list = this.audio;
        int i18 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i19 = i11 * 31;
        Cover cover2 = this.cover;
        if (cover2 == null) {
            i12 = 0;
        } else {
            i12 = cover2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        FirstFrame firstFrame2 = this.firstFrame;
        if (firstFrame2 == null) {
            i13 = 0;
        } else {
            i13 = firstFrame2.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        List<Image> list2 = this.image;
        if (list2 == null) {
            i14 = 0;
        } else {
            i14 = list2.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str = this.mediaType;
        if (str == null) {
            i15 = 0;
        } else {
            i15 = str.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        List<Video> list3 = this.video;
        if (list3 == null) {
            i16 = 0;
        } else {
            i16 = list3.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        Video video2 = this.videoAddress;
        if (video2 == null) {
            i17 = 0;
        } else {
            i17 = video2.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        List<Video> list4 = this.addressList;
        if (list4 != null) {
            i18 = list4.hashCode();
        }
        return i25 + i18;
    }

    public final void setAddressList(List<Video> list) {
        this.addressList = list;
    }

    public final void setAudio(List<Audio> list) {
        this.audio = list;
    }

    public final void setCover(Cover cover2) {
        this.cover = cover2;
    }

    public final void setFirstFrame(FirstFrame firstFrame2) {
        this.firstFrame = firstFrame2;
    }

    public final void setImage(List<Image> list) {
        this.image = list;
    }

    public final void setMediaType(String str) {
        this.mediaType = str;
    }

    public final void setVideo(List<Video> list) {
        this.video = list;
    }

    public final void setVideoAddress(Video video2) {
        this.videoAddress = video2;
    }

    public String toString() {
        List<Audio> list = this.audio;
        Cover cover2 = this.cover;
        FirstFrame firstFrame2 = this.firstFrame;
        List<Image> list2 = this.image;
        String str = this.mediaType;
        List<Video> list3 = this.video;
        Video video2 = this.videoAddress;
        List<Video> list4 = this.addressList;
        return "Media(audio=" + list + ", cover=" + cover2 + ", firstFrame=" + firstFrame2 + ", image=" + list2 + ", mediaType=" + str + ", video=" + list3 + ", videoAddress=" + video2 + ", addressList=" + list4 + ")";
    }

    public final Video getVideo() {
        Collection collection = this.addressList;
        if (collection == null || collection.isEmpty()) {
            return this.videoAddress;
        }
        int i11 = h.f66653a.f().getInt("k_short_tv_resolution", 0);
        List<Video> list = this.addressList;
        if (list != null) {
            return ShortTvExtKt.g(list, i11);
        }
        return null;
    }
}
