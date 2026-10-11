package com.transsion.moviedetailapi.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\bHÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/transsion/moviedetailapi/bean/Audio;", "Ljava/io/Serializable;", "bitrate", "", "duration", "", "size", "url", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)V", "getBitrate", "()Ljava/lang/Integer;", "setBitrate", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getDuration", "()Ljava/lang/Long;", "setDuration", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getSize", "setSize", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)Lcom/transsion/moviedetailapi/bean/Audio;", "equals", "", "other", "", "hashCode", "toString", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Audio implements Serializable {
    @SerializedName("bitrate")
    private Integer bitrate;
    @SerializedName("duration")
    private Long duration;
    @SerializedName("size")
    private Integer size;
    @SerializedName("url")
    private String url;

    public Audio(Integer num, Long l11, Integer num2, String str) {
        this.bitrate = num;
        this.duration = l11;
        this.size = num2;
        this.url = str;
    }

    public static /* synthetic */ Audio copy$default(Audio audio, Integer num, Long l11, Integer num2, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = audio.bitrate;
        }
        if ((i11 & 2) != 0) {
            l11 = audio.duration;
        }
        if ((i11 & 4) != 0) {
            num2 = audio.size;
        }
        if ((i11 & 8) != 0) {
            str = audio.url;
        }
        return audio.copy(num, l11, num2, str);
    }

    public final Integer component1() {
        return this.bitrate;
    }

    public final Long component2() {
        return this.duration;
    }

    public final Integer component3() {
        return this.size;
    }

    public final String component4() {
        return this.url;
    }

    public final Audio copy(Integer num, Long l11, Integer num2, String str) {
        return new Audio(num, l11, num2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Audio)) {
            return false;
        }
        Audio audio = (Audio) obj;
        if (Intrinsics.c(this.bitrate, audio.bitrate) && Intrinsics.c(this.duration, audio.duration) && Intrinsics.c(this.size, audio.size) && Intrinsics.c(this.url, audio.url)) {
            return true;
        }
        return false;
    }

    public final Integer getBitrate() {
        return this.bitrate;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        Integer num = this.bitrate;
        int i14 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i15 = i11 * 31;
        Long l11 = this.duration;
        if (l11 == null) {
            i12 = 0;
        } else {
            i12 = l11.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        Integer num2 = this.size;
        if (num2 == null) {
            i13 = 0;
        } else {
            i13 = num2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str = this.url;
        if (str != null) {
            i14 = str.hashCode();
        }
        return i17 + i14;
    }

    public final void setBitrate(Integer num) {
        this.bitrate = num;
    }

    public final void setDuration(Long l11) {
        this.duration = l11;
    }

    public final void setSize(Integer num) {
        this.size = num;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        Integer num = this.bitrate;
        Long l11 = this.duration;
        Integer num2 = this.size;
        String str = this.url;
        return "Audio(bitrate=" + num + ", duration=" + l11 + ", size=" + num2 + ", url=" + str + ")";
    }
}
