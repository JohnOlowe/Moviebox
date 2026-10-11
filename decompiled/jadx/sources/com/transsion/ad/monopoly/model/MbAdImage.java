package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tools.zip.UnixStat;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b2\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00106J\u0006\u00107\u001a\u00020\u0006J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020\u0006HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001J\u0016\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0013\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0013\"\u0004\b&\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0013\"\u0004\b(\u0010\u0016¨\u0006C"}, d2 = {"Lcom/transsion/ad/monopoly/model/MbAdImage;", "Landroid/os/Parcelable;", "id", "", "url", "width", "", "height", "size", "bucket", "format", "thumbnail", "blurHash", "path", "averageHueLight", "averageHueDark", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getUrl", "setUrl", "(Ljava/lang/String;)V", "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getHeight", "setHeight", "getSize", "getBucket", "getFormat", "getThumbnail", "getBlurHash", "getPath", "setPath", "getAverageHueLight", "setAverageHueLight", "getAverageHueDark", "setAverageHueDark", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/ad/monopoly/model/MbAdImage;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MbAdImage implements Parcelable {
    public static final Parcelable.Creator<MbAdImage> CREATOR = new a();
    private String averageHueDark;
    private String averageHueLight;
    private final String blurHash;
    private final String bucket;
    private final String format;
    private Integer height;

    /* renamed from: id  reason: collision with root package name */
    private final String f51520id;
    private String path;
    private final Integer size;
    private final String thumbnail;
    private String url;
    private Integer width;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MbAdImage createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            Integer num3;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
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
            if (parcel.readInt() == 0) {
                num3 = null;
            } else {
                num3 = Integer.valueOf(parcel.readInt());
            }
            return new MbAdImage(readString, readString2, num, num2, num3, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final MbAdImage[] newArray(int i11) {
            return new MbAdImage[i11];
        }
    }

    public MbAdImage() {
        this((String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, UnixStat.PERM_MASK, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MbAdImage copy$default(MbAdImage mbAdImage, String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i11, Object obj) {
        String str10;
        String str11;
        Integer num4;
        Integer num5;
        Integer num6;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        MbAdImage mbAdImage2 = mbAdImage;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str10 = mbAdImage2.f51520id;
        } else {
            str10 = str;
        }
        if ((i12 & 2) != 0) {
            str11 = mbAdImage2.url;
        } else {
            str11 = str2;
        }
        if ((i12 & 4) != 0) {
            num4 = mbAdImage2.width;
        } else {
            num4 = num;
        }
        if ((i12 & 8) != 0) {
            num5 = mbAdImage2.height;
        } else {
            num5 = num2;
        }
        if ((i12 & 16) != 0) {
            num6 = mbAdImage2.size;
        } else {
            num6 = num3;
        }
        if ((i12 & 32) != 0) {
            str12 = mbAdImage2.bucket;
        } else {
            str12 = str3;
        }
        if ((i12 & 64) != 0) {
            str13 = mbAdImage2.format;
        } else {
            str13 = str4;
        }
        if ((i12 & 128) != 0) {
            str14 = mbAdImage2.thumbnail;
        } else {
            str14 = str5;
        }
        if ((i12 & 256) != 0) {
            str15 = mbAdImage2.blurHash;
        } else {
            str15 = str6;
        }
        if ((i12 & 512) != 0) {
            str16 = mbAdImage2.path;
        } else {
            str16 = str7;
        }
        if ((i12 & 1024) != 0) {
            str17 = mbAdImage2.averageHueLight;
        } else {
            str17 = str8;
        }
        if ((i12 & 2048) != 0) {
            str18 = mbAdImage2.averageHueDark;
        } else {
            str18 = str9;
        }
        return mbAdImage.copy(str10, str11, num4, num5, num6, str12, str13, str14, str15, str16, str17, str18);
    }

    public final String component1() {
        return this.f51520id;
    }

    public final String component10() {
        return this.path;
    }

    public final String component11() {
        return this.averageHueLight;
    }

    public final String component12() {
        return this.averageHueDark;
    }

    public final String component2() {
        return this.url;
    }

    public final Integer component3() {
        return this.width;
    }

    public final Integer component4() {
        return this.height;
    }

    public final Integer component5() {
        return this.size;
    }

    public final String component6() {
        return this.bucket;
    }

    public final String component7() {
        return this.format;
    }

    public final String component8() {
        return this.thumbnail;
    }

    public final String component9() {
        return this.blurHash;
    }

    public final MbAdImage copy(String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        return new MbAdImage(str, str2, num, num2, num3, str3, str4, str5, str6, str7, str8, str9);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MbAdImage)) {
            return false;
        }
        MbAdImage mbAdImage = (MbAdImage) obj;
        if (Intrinsics.c(this.f51520id, mbAdImage.f51520id) && Intrinsics.c(this.url, mbAdImage.url) && Intrinsics.c(this.width, mbAdImage.width) && Intrinsics.c(this.height, mbAdImage.height) && Intrinsics.c(this.size, mbAdImage.size) && Intrinsics.c(this.bucket, mbAdImage.bucket) && Intrinsics.c(this.format, mbAdImage.format) && Intrinsics.c(this.thumbnail, mbAdImage.thumbnail) && Intrinsics.c(this.blurHash, mbAdImage.blurHash) && Intrinsics.c(this.path, mbAdImage.path) && Intrinsics.c(this.averageHueLight, mbAdImage.averageHueLight) && Intrinsics.c(this.averageHueDark, mbAdImage.averageHueDark)) {
            return true;
        }
        return false;
    }

    public final String getAverageHueDark() {
        return this.averageHueDark;
    }

    public final String getAverageHueLight() {
        return this.averageHueLight;
    }

    public final String getBlurHash() {
        return this.blurHash;
    }

    public final String getBucket() {
        return this.bucket;
    }

    public final String getFormat() {
        return this.format;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.f51520id;
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final String getThumbnail() {
        return this.thumbnail;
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
        String str = this.f51520id;
        int i22 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i23 = i11 * 31;
        String str2 = this.url;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i24 = (i23 + i12) * 31;
        Integer num = this.width;
        if (num == null) {
            i13 = 0;
        } else {
            i13 = num.hashCode();
        }
        int i25 = (i24 + i13) * 31;
        Integer num2 = this.height;
        if (num2 == null) {
            i14 = 0;
        } else {
            i14 = num2.hashCode();
        }
        int i26 = (i25 + i14) * 31;
        Integer num3 = this.size;
        if (num3 == null) {
            i15 = 0;
        } else {
            i15 = num3.hashCode();
        }
        int i27 = (i26 + i15) * 31;
        String str3 = this.bucket;
        if (str3 == null) {
            i16 = 0;
        } else {
            i16 = str3.hashCode();
        }
        int i28 = (i27 + i16) * 31;
        String str4 = this.format;
        if (str4 == null) {
            i17 = 0;
        } else {
            i17 = str4.hashCode();
        }
        int i29 = (i28 + i17) * 31;
        String str5 = this.thumbnail;
        if (str5 == null) {
            i18 = 0;
        } else {
            i18 = str5.hashCode();
        }
        int i30 = (i29 + i18) * 31;
        String str6 = this.blurHash;
        if (str6 == null) {
            i19 = 0;
        } else {
            i19 = str6.hashCode();
        }
        int i31 = (i30 + i19) * 31;
        String str7 = this.path;
        if (str7 == null) {
            i20 = 0;
        } else {
            i20 = str7.hashCode();
        }
        int i32 = (i31 + i20) * 31;
        String str8 = this.averageHueLight;
        if (str8 == null) {
            i21 = 0;
        } else {
            i21 = str8.hashCode();
        }
        int i33 = (i32 + i21) * 31;
        String str9 = this.averageHueDark;
        if (str9 != null) {
            i22 = str9.hashCode();
        }
        return i33 + i22;
    }

    public final void setAverageHueDark(String str) {
        this.averageHueDark = str;
    }

    public final void setAverageHueLight(String str) {
        this.averageHueLight = str;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public String toString() {
        String str = this.f51520id;
        String str2 = this.url;
        Integer num = this.width;
        Integer num2 = this.height;
        Integer num3 = this.size;
        String str3 = this.bucket;
        String str4 = this.format;
        String str5 = this.thumbnail;
        String str6 = this.blurHash;
        String str7 = this.path;
        String str8 = this.averageHueLight;
        String str9 = this.averageHueDark;
        return "MbAdImage(id=" + str + ", url=" + str2 + ", width=" + num + ", height=" + num2 + ", size=" + num3 + ", bucket=" + str3 + ", format=" + str4 + ", thumbnail=" + str5 + ", blurHash=" + str6 + ", path=" + str7 + ", averageHueLight=" + str8 + ", averageHueDark=" + str9 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f51520id);
        parcel.writeString(this.url);
        Integer num = this.width;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.height;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.size;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        parcel.writeString(this.bucket);
        parcel.writeString(this.format);
        parcel.writeString(this.thumbnail);
        parcel.writeString(this.blurHash);
        parcel.writeString(this.path);
        parcel.writeString(this.averageHueLight);
        parcel.writeString(this.averageHueDark);
    }

    public MbAdImage(String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.f51520id = str;
        this.url = str2;
        this.width = num;
        this.height = num2;
        this.size = num3;
        this.bucket = str3;
        this.format = str4;
        this.thumbnail = str5;
        this.blurHash = str6;
        this.path = str7;
        this.averageHueLight = str8;
        this.averageHueDark = str9;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MbAdImage(java.lang.String r14, java.lang.String r15, java.lang.Integer r16, java.lang.Integer r17, java.lang.Integer r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.model.MbAdImage.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
