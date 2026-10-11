package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tools.zip.UnixStat;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00103J\u0006\u00104\u001a\u00020\u0005J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020\u0005HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001J\u0016\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001d\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001e\u0010\u0016R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001f\u0010\u0016R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b \u0010\u0016R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b!\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010%¨\u0006@"}, d2 = {"Lcom/transsion/ad/monopoly/model/MbAdVideo;", "Landroid/os/Parcelable;", "id", "", "type", "", "definition", "url", "duration", "", "width", "height", "size", "fps", "bitrate", "bucket", "path", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDefinition", "getUrl", "getDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWidth", "getHeight", "getSize", "getFps", "getBitrate", "getBucket", "getPath", "setPath", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/ad/monopoly/model/MbAdVideo;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MbAdVideo implements Parcelable {
    public static final Parcelable.Creator<MbAdVideo> CREATOR = new a();
    private final Integer bitrate;
    private final String bucket;
    private final Integer definition;
    private final Long duration;
    private final Integer fps;
    private final Integer height;

    /* renamed from: id  reason: collision with root package name */
    private final String f51521id;
    private String path;
    private final Integer size;
    private final Integer type;
    private final String url;
    private final Integer width;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MbAdVideo createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            Long l11;
            Integer num3;
            Integer num4;
            Integer num5;
            Integer num6;
            Integer num7;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                l11 = null;
            } else {
                l11 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                num3 = null;
            } else {
                num3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num4 = null;
            } else {
                num4 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num5 = null;
            } else {
                num5 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num6 = null;
            } else {
                num6 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num7 = null;
            } else {
                num7 = Integer.valueOf(parcel.readInt());
            }
            return new MbAdVideo(readString, num, num2, readString2, l11, num3, num4, num5, num6, num7, parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final MbAdVideo[] newArray(int i11) {
            return new MbAdVideo[i11];
        }
    }

    public MbAdVideo() {
        this((String) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, UnixStat.PERM_MASK, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MbAdVideo copy$default(MbAdVideo mbAdVideo, String str, Integer num, Integer num2, String str2, Long l11, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, String str3, String str4, int i11, Object obj) {
        String str5;
        Integer num8;
        Integer num9;
        String str6;
        Long l12;
        Integer num10;
        Integer num11;
        Integer num12;
        Integer num13;
        Integer num14;
        String str7;
        String str8;
        MbAdVideo mbAdVideo2 = mbAdVideo;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str5 = mbAdVideo2.f51521id;
        } else {
            str5 = str;
        }
        if ((i12 & 2) != 0) {
            num8 = mbAdVideo2.type;
        } else {
            num8 = num;
        }
        if ((i12 & 4) != 0) {
            num9 = mbAdVideo2.definition;
        } else {
            num9 = num2;
        }
        if ((i12 & 8) != 0) {
            str6 = mbAdVideo2.url;
        } else {
            str6 = str2;
        }
        if ((i12 & 16) != 0) {
            l12 = mbAdVideo2.duration;
        } else {
            l12 = l11;
        }
        if ((i12 & 32) != 0) {
            num10 = mbAdVideo2.width;
        } else {
            num10 = num3;
        }
        if ((i12 & 64) != 0) {
            num11 = mbAdVideo2.height;
        } else {
            num11 = num4;
        }
        if ((i12 & 128) != 0) {
            num12 = mbAdVideo2.size;
        } else {
            num12 = num5;
        }
        if ((i12 & 256) != 0) {
            num13 = mbAdVideo2.fps;
        } else {
            num13 = num6;
        }
        if ((i12 & 512) != 0) {
            num14 = mbAdVideo2.bitrate;
        } else {
            num14 = num7;
        }
        if ((i12 & 1024) != 0) {
            str7 = mbAdVideo2.bucket;
        } else {
            str7 = str3;
        }
        if ((i12 & 2048) != 0) {
            str8 = mbAdVideo2.path;
        } else {
            str8 = str4;
        }
        return mbAdVideo.copy(str5, num8, num9, str6, l12, num10, num11, num12, num13, num14, str7, str8);
    }

    public final String component1() {
        return this.f51521id;
    }

    public final Integer component10() {
        return this.bitrate;
    }

    public final String component11() {
        return this.bucket;
    }

    public final String component12() {
        return this.path;
    }

    public final Integer component2() {
        return this.type;
    }

    public final Integer component3() {
        return this.definition;
    }

    public final String component4() {
        return this.url;
    }

    public final Long component5() {
        return this.duration;
    }

    public final Integer component6() {
        return this.width;
    }

    public final Integer component7() {
        return this.height;
    }

    public final Integer component8() {
        return this.size;
    }

    public final Integer component9() {
        return this.fps;
    }

    public final MbAdVideo copy(String str, Integer num, Integer num2, String str2, Long l11, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, String str3, String str4) {
        return new MbAdVideo(str, num, num2, str2, l11, num3, num4, num5, num6, num7, str3, str4);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MbAdVideo)) {
            return false;
        }
        MbAdVideo mbAdVideo = (MbAdVideo) obj;
        if (Intrinsics.c(this.f51521id, mbAdVideo.f51521id) && Intrinsics.c(this.type, mbAdVideo.type) && Intrinsics.c(this.definition, mbAdVideo.definition) && Intrinsics.c(this.url, mbAdVideo.url) && Intrinsics.c(this.duration, mbAdVideo.duration) && Intrinsics.c(this.width, mbAdVideo.width) && Intrinsics.c(this.height, mbAdVideo.height) && Intrinsics.c(this.size, mbAdVideo.size) && Intrinsics.c(this.fps, mbAdVideo.fps) && Intrinsics.c(this.bitrate, mbAdVideo.bitrate) && Intrinsics.c(this.bucket, mbAdVideo.bucket) && Intrinsics.c(this.path, mbAdVideo.path)) {
            return true;
        }
        return false;
    }

    public final Integer getBitrate() {
        return this.bitrate;
    }

    public final String getBucket() {
        return this.bucket;
    }

    public final Integer getDefinition() {
        return this.definition;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final Integer getFps() {
        return this.fps;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.f51521id;
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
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
        int i21;
        String str = this.f51521id;
        int i22 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i23 = i11 * 31;
        Integer num = this.type;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i24 = (i23 + i12) * 31;
        Integer num2 = this.definition;
        if (num2 == null) {
            i13 = 0;
        } else {
            i13 = num2.hashCode();
        }
        int i25 = (i24 + i13) * 31;
        String str2 = this.url;
        if (str2 == null) {
            i14 = 0;
        } else {
            i14 = str2.hashCode();
        }
        int i26 = (i25 + i14) * 31;
        Long l11 = this.duration;
        if (l11 == null) {
            i15 = 0;
        } else {
            i15 = l11.hashCode();
        }
        int i27 = (i26 + i15) * 31;
        Integer num3 = this.width;
        if (num3 == null) {
            i16 = 0;
        } else {
            i16 = num3.hashCode();
        }
        int i28 = (i27 + i16) * 31;
        Integer num4 = this.height;
        if (num4 == null) {
            i17 = 0;
        } else {
            i17 = num4.hashCode();
        }
        int i29 = (i28 + i17) * 31;
        Integer num5 = this.size;
        if (num5 == null) {
            i18 = 0;
        } else {
            i18 = num5.hashCode();
        }
        int i30 = (i29 + i18) * 31;
        Integer num6 = this.fps;
        if (num6 == null) {
            i19 = 0;
        } else {
            i19 = num6.hashCode();
        }
        int i31 = (i30 + i19) * 31;
        Integer num7 = this.bitrate;
        if (num7 == null) {
            i20 = 0;
        } else {
            i20 = num7.hashCode();
        }
        int i32 = (i31 + i20) * 31;
        String str3 = this.bucket;
        if (str3 == null) {
            i21 = 0;
        } else {
            i21 = str3.hashCode();
        }
        int i33 = (i32 + i21) * 31;
        String str4 = this.path;
        if (str4 != null) {
            i22 = str4.hashCode();
        }
        return i33 + i22;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public String toString() {
        String str = this.f51521id;
        Integer num = this.type;
        Integer num2 = this.definition;
        String str2 = this.url;
        Long l11 = this.duration;
        Integer num3 = this.width;
        Integer num4 = this.height;
        Integer num5 = this.size;
        Integer num6 = this.fps;
        Integer num7 = this.bitrate;
        String str3 = this.bucket;
        String str4 = this.path;
        return "MbAdVideo(id=" + str + ", type=" + num + ", definition=" + num2 + ", url=" + str2 + ", duration=" + l11 + ", width=" + num3 + ", height=" + num4 + ", size=" + num5 + ", fps=" + num6 + ", bitrate=" + num7 + ", bucket=" + str3 + ", path=" + str4 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f51521id);
        Integer num = this.type;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.definition;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.url);
        Long l11 = this.duration;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        Integer num3 = this.width;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        Integer num4 = this.height;
        if (num4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
        }
        Integer num5 = this.size;
        if (num5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num5.intValue());
        }
        Integer num6 = this.fps;
        if (num6 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num6.intValue());
        }
        Integer num7 = this.bitrate;
        if (num7 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num7.intValue());
        }
        parcel.writeString(this.bucket);
        parcel.writeString(this.path);
    }

    public MbAdVideo(String str, Integer num, Integer num2, String str2, Long l11, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, String str3, String str4) {
        this.f51521id = str;
        this.type = num;
        this.definition = num2;
        this.url = str2;
        this.duration = l11;
        this.width = num3;
        this.height = num4;
        this.size = num5;
        this.fps = num6;
        this.bitrate = num7;
        this.bucket = str3;
        this.path = str4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MbAdVideo(java.lang.String r14, java.lang.Integer r15, java.lang.Integer r16, java.lang.String r17, java.lang.Long r18, java.lang.Integer r19, java.lang.Integer r20, java.lang.Integer r21, java.lang.Integer r22, java.lang.Integer r23, java.lang.String r24, java.lang.String r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
        /*
            r13 = this;
            r0 = r26
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r14
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r15
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0019
        L_0x0017:
            r4 = r16
        L_0x0019:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001f
            r5 = r2
            goto L_0x0021
        L_0x001f:
            r5 = r17
        L_0x0021:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0027
            r6 = r2
            goto L_0x0029
        L_0x0027:
            r6 = r18
        L_0x0029:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002f
            r7 = r2
            goto L_0x0031
        L_0x002f:
            r7 = r19
        L_0x0031:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0037
            r8 = r2
            goto L_0x0039
        L_0x0037:
            r8 = r20
        L_0x0039:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003f
            r9 = r2
            goto L_0x0041
        L_0x003f:
            r9 = r21
        L_0x0041:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0047
            r10 = r2
            goto L_0x0049
        L_0x0047:
            r10 = r22
        L_0x0049:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x004f
            r11 = r2
            goto L_0x0051
        L_0x004f:
            r11 = r23
        L_0x0051:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0057
            r12 = r2
            goto L_0x0059
        L_0x0057:
            r12 = r24
        L_0x0059:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x005e
            goto L_0x0060
        L_0x005e:
            r2 = r25
        L_0x0060:
            r14 = r13
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r12
            r26 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.model.MbAdVideo.<init>(java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Long, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
