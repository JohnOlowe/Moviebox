package com.transsion.moviedetailapi.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B_\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jo\u00101\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\fHÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR&\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R&\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R \u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00069"}, d2 = {"Lcom/transsion/moviedetailapi/bean/Media;", "Ljava/io/Serializable;", "audio", "", "Lcom/transsion/moviedetailapi/bean/Audio;", "cover", "Lcom/transsion/moviedetailapi/bean/Cover;", "firstFrame", "Lcom/transsion/moviedetailapi/bean/FirstFrame;", "image", "Lcom/transsion/moviedetailapi/bean/Image;", "mediaType", "", "video", "Lcom/transsion/moviedetailapi/bean/Video;", "videoAddress", "<init>", "(Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Cover;Lcom/transsion/moviedetailapi/bean/FirstFrame;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Video;)V", "getAudio", "()Ljava/util/List;", "setAudio", "(Ljava/util/List;)V", "getCover", "()Lcom/transsion/moviedetailapi/bean/Cover;", "setCover", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "getFirstFrame", "()Lcom/transsion/moviedetailapi/bean/FirstFrame;", "setFirstFrame", "(Lcom/transsion/moviedetailapi/bean/FirstFrame;)V", "getImage", "setImage", "getMediaType", "()Ljava/lang/String;", "setMediaType", "(Ljava/lang/String;)V", "getVideo", "setVideo", "getVideoAddress", "()Lcom/transsion/moviedetailapi/bean/Video;", "setVideoAddress", "(Lcom/transsion/moviedetailapi/bean/Video;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Media implements Serializable {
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

    public Media(List<Audio> list, Cover cover2, FirstFrame firstFrame2, List<Image> list2, String str, List<Video> list3, Video video2) {
        this.audio = list;
        this.cover = cover2;
        this.firstFrame = firstFrame2;
        this.image = list2;
        this.mediaType = str;
        this.video = list3;
        this.videoAddress = video2;
    }

    public static /* synthetic */ Media copy$default(Media media, List<Audio> list, Cover cover2, FirstFrame firstFrame2, List<Image> list2, String str, List<Video> list3, Video video2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = media.audio;
        }
        if ((i11 & 2) != 0) {
            cover2 = media.cover;
        }
        Cover cover3 = cover2;
        if ((i11 & 4) != 0) {
            firstFrame2 = media.firstFrame;
        }
        FirstFrame firstFrame3 = firstFrame2;
        if ((i11 & 8) != 0) {
            list2 = media.image;
        }
        List<Image> list4 = list2;
        if ((i11 & 16) != 0) {
            str = media.mediaType;
        }
        String str2 = str;
        if ((i11 & 32) != 0) {
            list3 = media.video;
        }
        List<Video> list5 = list3;
        if ((i11 & 64) != 0) {
            video2 = media.videoAddress;
        }
        return media.copy(list, cover3, firstFrame3, list4, str2, list5, video2);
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

    public final Media copy(List<Audio> list, Cover cover2, FirstFrame firstFrame2, List<Image> list2, String str, List<Video> list3, Video video2) {
        return new Media(list, cover2, firstFrame2, list2, str, list3, video2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Media)) {
            return false;
        }
        Media media = (Media) obj;
        if (Intrinsics.c(this.audio, media.audio) && Intrinsics.c(this.cover, media.cover) && Intrinsics.c(this.firstFrame, media.firstFrame) && Intrinsics.c(this.image, media.image) && Intrinsics.c(this.mediaType, media.mediaType) && Intrinsics.c(this.video, media.video) && Intrinsics.c(this.videoAddress, media.videoAddress)) {
            return true;
        }
        return false;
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

    public final List<Video> getVideo() {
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
        List<Audio> list = this.audio;
        int i17 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i18 = i11 * 31;
        Cover cover2 = this.cover;
        if (cover2 == null) {
            i12 = 0;
        } else {
            i12 = cover2.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        FirstFrame firstFrame2 = this.firstFrame;
        if (firstFrame2 == null) {
            i13 = 0;
        } else {
            i13 = firstFrame2.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        List<Image> list2 = this.image;
        if (list2 == null) {
            i14 = 0;
        } else {
            i14 = list2.hashCode();
        }
        int i21 = (i20 + i14) * 31;
        String str = this.mediaType;
        if (str == null) {
            i15 = 0;
        } else {
            i15 = str.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        List<Video> list3 = this.video;
        if (list3 == null) {
            i16 = 0;
        } else {
            i16 = list3.hashCode();
        }
        int i23 = (i22 + i16) * 31;
        Video video2 = this.videoAddress;
        if (video2 != null) {
            i17 = video2.hashCode();
        }
        return i23 + i17;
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
        return "Media(audio=" + list + ", cover=" + cover2 + ", firstFrame=" + firstFrame2 + ", image=" + list2 + ", mediaType=" + str + ", video=" + list3 + ", videoAddress=" + video2 + ")";
    }
}
