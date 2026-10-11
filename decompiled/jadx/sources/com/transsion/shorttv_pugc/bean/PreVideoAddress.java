package com.transsion.shorttv_pugc.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b3\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u00105\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020\u0003HÖ\u0001J\t\u0010B\u001a\u00020\u0005HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u0015R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\"\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015R\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R \u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010\u001aR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001aR\"\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010\u0015R \u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0018\"\u0004\b/\u0010\u001a¨\u0006C"}, d2 = {"Lcom/transsion/shorttv_pugc/bean/PreVideoAddress;", "Ljava/io/Serializable;", "bitrate", "", "definition", "", "duration", "fps", "height", "size", "", "type", "url", "videoId", "width", "resolution", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getBitrate", "()Ljava/lang/Integer;", "setBitrate", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getDefinition", "()Ljava/lang/String;", "setDefinition", "(Ljava/lang/String;)V", "getDuration", "setDuration", "getFps", "setFps", "getHeight", "setHeight", "getSize", "()Ljava/lang/Long;", "setSize", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getType", "setType", "getUrl", "setUrl", "getVideoId", "setVideoId", "getWidth", "setWidth", "getResolution", "setResolution", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/transsion/shorttv_pugc/bean/PreVideoAddress;", "equals", "", "other", "", "hashCode", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PreVideoAddress implements Serializable {
    @SerializedName("bitrate")
    private Integer bitrate;
    @SerializedName("definition")
    private String definition;
    @SerializedName("duration")
    private Integer duration;
    @SerializedName("fps")
    private Integer fps;
    @SerializedName("height")
    private Integer height;
    @SerializedName("resolution")
    private String resolution;
    @SerializedName("size")
    private Long size;
    @SerializedName("type")
    private Integer type;
    @SerializedName("url")
    private String url;
    @SerializedName("videoId")
    private String videoId;
    @SerializedName("width")
    private Integer width;

    public PreVideoAddress(Integer num, String str, Integer num2, Integer num3, Integer num4, Long l11, Integer num5, String str2, String str3, Integer num6, String str4) {
        this.bitrate = num;
        this.definition = str;
        this.duration = num2;
        this.fps = num3;
        this.height = num4;
        this.size = l11;
        this.type = num5;
        this.url = str2;
        this.videoId = str3;
        this.width = num6;
        this.resolution = str4;
    }

    public static /* synthetic */ PreVideoAddress copy$default(PreVideoAddress preVideoAddress, Integer num, String str, Integer num2, Integer num3, Integer num4, Long l11, Integer num5, String str2, String str3, Integer num6, String str4, int i11, Object obj) {
        Integer num7;
        String str5;
        Integer num8;
        Integer num9;
        Integer num10;
        Long l12;
        Integer num11;
        String str6;
        String str7;
        Integer num12;
        String str8;
        PreVideoAddress preVideoAddress2 = preVideoAddress;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            num7 = preVideoAddress2.bitrate;
        } else {
            num7 = num;
        }
        if ((i12 & 2) != 0) {
            str5 = preVideoAddress2.definition;
        } else {
            str5 = str;
        }
        if ((i12 & 4) != 0) {
            num8 = preVideoAddress2.duration;
        } else {
            num8 = num2;
        }
        if ((i12 & 8) != 0) {
            num9 = preVideoAddress2.fps;
        } else {
            num9 = num3;
        }
        if ((i12 & 16) != 0) {
            num10 = preVideoAddress2.height;
        } else {
            num10 = num4;
        }
        if ((i12 & 32) != 0) {
            l12 = preVideoAddress2.size;
        } else {
            l12 = l11;
        }
        if ((i12 & 64) != 0) {
            num11 = preVideoAddress2.type;
        } else {
            num11 = num5;
        }
        if ((i12 & 128) != 0) {
            str6 = preVideoAddress2.url;
        } else {
            str6 = str2;
        }
        if ((i12 & 256) != 0) {
            str7 = preVideoAddress2.videoId;
        } else {
            str7 = str3;
        }
        if ((i12 & 512) != 0) {
            num12 = preVideoAddress2.width;
        } else {
            num12 = num6;
        }
        if ((i12 & 1024) != 0) {
            str8 = preVideoAddress2.resolution;
        } else {
            str8 = str4;
        }
        return preVideoAddress.copy(num7, str5, num8, num9, num10, l12, num11, str6, str7, num12, str8);
    }

    public final Integer component1() {
        return this.bitrate;
    }

    public final Integer component10() {
        return this.width;
    }

    public final String component11() {
        return this.resolution;
    }

    public final String component2() {
        return this.definition;
    }

    public final Integer component3() {
        return this.duration;
    }

    public final Integer component4() {
        return this.fps;
    }

    public final Integer component5() {
        return this.height;
    }

    public final Long component6() {
        return this.size;
    }

    public final Integer component7() {
        return this.type;
    }

    public final String component8() {
        return this.url;
    }

    public final String component9() {
        return this.videoId;
    }

    public final PreVideoAddress copy(Integer num, String str, Integer num2, Integer num3, Integer num4, Long l11, Integer num5, String str2, String str3, Integer num6, String str4) {
        return new PreVideoAddress(num, str, num2, num3, num4, l11, num5, str2, str3, num6, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreVideoAddress)) {
            return false;
        }
        PreVideoAddress preVideoAddress = (PreVideoAddress) obj;
        if (Intrinsics.c(this.bitrate, preVideoAddress.bitrate) && Intrinsics.c(this.definition, preVideoAddress.definition) && Intrinsics.c(this.duration, preVideoAddress.duration) && Intrinsics.c(this.fps, preVideoAddress.fps) && Intrinsics.c(this.height, preVideoAddress.height) && Intrinsics.c(this.size, preVideoAddress.size) && Intrinsics.c(this.type, preVideoAddress.type) && Intrinsics.c(this.url, preVideoAddress.url) && Intrinsics.c(this.videoId, preVideoAddress.videoId) && Intrinsics.c(this.width, preVideoAddress.width) && Intrinsics.c(this.resolution, preVideoAddress.resolution)) {
            return true;
        }
        return false;
    }

    public final Integer getBitrate() {
        return this.bitrate;
    }

    public final String getDefinition() {
        return this.definition;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Integer getFps() {
        return this.fps;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final Long getSize() {
        return this.size;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Integer num = this.bitrate;
        int i21 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i22 = i11 * 31;
        String str = this.definition;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i23 = (i22 + i12) * 31;
        Integer num2 = this.duration;
        if (num2 == null) {
            i13 = 0;
        } else {
            i13 = num2.hashCode();
        }
        int i24 = (i23 + i13) * 31;
        Integer num3 = this.fps;
        if (num3 == null) {
            i14 = 0;
        } else {
            i14 = num3.hashCode();
        }
        int i25 = (i24 + i14) * 31;
        Integer num4 = this.height;
        if (num4 == null) {
            i15 = 0;
        } else {
            i15 = num4.hashCode();
        }
        int i26 = (i25 + i15) * 31;
        Long l11 = this.size;
        if (l11 == null) {
            i16 = 0;
        } else {
            i16 = l11.hashCode();
        }
        int i27 = (i26 + i16) * 31;
        Integer num5 = this.type;
        if (num5 == null) {
            i17 = 0;
        } else {
            i17 = num5.hashCode();
        }
        int i28 = (i27 + i17) * 31;
        String str2 = this.url;
        if (str2 == null) {
            i18 = 0;
        } else {
            i18 = str2.hashCode();
        }
        int i29 = (i28 + i18) * 31;
        String str3 = this.videoId;
        if (str3 == null) {
            i19 = 0;
        } else {
            i19 = str3.hashCode();
        }
        int i30 = (i29 + i19) * 31;
        Integer num6 = this.width;
        if (num6 == null) {
            i20 = 0;
        } else {
            i20 = num6.hashCode();
        }
        int i31 = (i30 + i20) * 31;
        String str4 = this.resolution;
        if (str4 != null) {
            i21 = str4.hashCode();
        }
        return i31 + i21;
    }

    public final void setBitrate(Integer num) {
        this.bitrate = num;
    }

    public final void setDefinition(String str) {
        this.definition = str;
    }

    public final void setDuration(Integer num) {
        this.duration = num;
    }

    public final void setFps(Integer num) {
        this.fps = num;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setResolution(String str) {
        this.resolution = str;
    }

    public final void setSize(Long l11) {
        this.size = l11;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public String toString() {
        Integer num = this.bitrate;
        String str = this.definition;
        Integer num2 = this.duration;
        Integer num3 = this.fps;
        Integer num4 = this.height;
        Long l11 = this.size;
        Integer num5 = this.type;
        String str2 = this.url;
        String str3 = this.videoId;
        Integer num6 = this.width;
        String str4 = this.resolution;
        return "PreVideoAddress(bitrate=" + num + ", definition=" + str + ", duration=" + num2 + ", fps=" + num3 + ", height=" + num4 + ", size=" + l11 + ", type=" + num5 + ", url=" + str2 + ", videoId=" + str3 + ", width=" + num6 + ", resolution=" + str4 + ")";
    }
}
