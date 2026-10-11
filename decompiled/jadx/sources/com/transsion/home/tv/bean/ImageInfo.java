package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jz\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00100J\u0006\u00101\u001a\u00020\u0006J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u00020\u0006HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001J\u0016\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u0012R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012¨\u0006="}, d2 = {"Lcom/transsion/home/tv/bean/ImageInfo;", "Landroid/os/Parcelable;", "id", "", "url", "width", "", "height", "size", "blurHash", "averageHueLight", "averageHueDark", "format", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getUrl", "setUrl", "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getHeight", "setHeight", "getSize", "setSize", "getBlurHash", "setBlurHash", "getAverageHueLight", "setAverageHueLight", "getAverageHueDark", "setAverageHueDark", "getFormat", "setFormat", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/home/tv/bean/ImageInfo;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ImageInfo implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<ImageInfo> CREATOR = new a();
    private String averageHueDark;
    private String averageHueLight;
    private String blurHash;
    private String format;
    private Integer height;

    /* renamed from: id  reason: collision with root package name */
    private String f54687id;
    private Integer size;
    private String url;
    private Integer width;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final ImageInfo createFromParcel(Parcel parcel) {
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
            return new ImageInfo(readString, readString2, num, num2, num3, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final ImageInfo[] newArray(int i11) {
            return new ImageInfo[i11];
        }
    }

    public ImageInfo() {
        this((String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ImageInfo copy$default(ImageInfo imageInfo, String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, int i11, Object obj) {
        String str7;
        String str8;
        Integer num4;
        Integer num5;
        Integer num6;
        String str9;
        String str10;
        String str11;
        String str12;
        ImageInfo imageInfo2 = imageInfo;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str7 = imageInfo2.f54687id;
        } else {
            str7 = str;
        }
        if ((i12 & 2) != 0) {
            str8 = imageInfo2.url;
        } else {
            str8 = str2;
        }
        if ((i12 & 4) != 0) {
            num4 = imageInfo2.width;
        } else {
            num4 = num;
        }
        if ((i12 & 8) != 0) {
            num5 = imageInfo2.height;
        } else {
            num5 = num2;
        }
        if ((i12 & 16) != 0) {
            num6 = imageInfo2.size;
        } else {
            num6 = num3;
        }
        if ((i12 & 32) != 0) {
            str9 = imageInfo2.blurHash;
        } else {
            str9 = str3;
        }
        if ((i12 & 64) != 0) {
            str10 = imageInfo2.averageHueLight;
        } else {
            str10 = str4;
        }
        if ((i12 & 128) != 0) {
            str11 = imageInfo2.averageHueDark;
        } else {
            str11 = str5;
        }
        if ((i12 & 256) != 0) {
            str12 = imageInfo2.format;
        } else {
            str12 = str6;
        }
        return imageInfo.copy(str7, str8, num4, num5, num6, str9, str10, str11, str12);
    }

    public final String component1() {
        return this.f54687id;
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
        return this.blurHash;
    }

    public final String component7() {
        return this.averageHueLight;
    }

    public final String component8() {
        return this.averageHueDark;
    }

    public final String component9() {
        return this.format;
    }

    public final ImageInfo copy(String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6) {
        return new ImageInfo(str, str2, num, num2, num3, str3, str4, str5, str6);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageInfo)) {
            return false;
        }
        ImageInfo imageInfo = (ImageInfo) obj;
        if (Intrinsics.c(this.f54687id, imageInfo.f54687id) && Intrinsics.c(this.url, imageInfo.url) && Intrinsics.c(this.width, imageInfo.width) && Intrinsics.c(this.height, imageInfo.height) && Intrinsics.c(this.size, imageInfo.size) && Intrinsics.c(this.blurHash, imageInfo.blurHash) && Intrinsics.c(this.averageHueLight, imageInfo.averageHueLight) && Intrinsics.c(this.averageHueDark, imageInfo.averageHueDark) && Intrinsics.c(this.format, imageInfo.format)) {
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

    public final String getFormat() {
        return this.format;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.f54687id;
    }

    public final Integer getSize() {
        return this.size;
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
        String str = this.f54687id;
        int i19 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i20 = i11 * 31;
        String str2 = this.url;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i21 = (i20 + i12) * 31;
        Integer num = this.width;
        if (num == null) {
            i13 = 0;
        } else {
            i13 = num.hashCode();
        }
        int i22 = (i21 + i13) * 31;
        Integer num2 = this.height;
        if (num2 == null) {
            i14 = 0;
        } else {
            i14 = num2.hashCode();
        }
        int i23 = (i22 + i14) * 31;
        Integer num3 = this.size;
        if (num3 == null) {
            i15 = 0;
        } else {
            i15 = num3.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        String str3 = this.blurHash;
        if (str3 == null) {
            i16 = 0;
        } else {
            i16 = str3.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        String str4 = this.averageHueLight;
        if (str4 == null) {
            i17 = 0;
        } else {
            i17 = str4.hashCode();
        }
        int i26 = (i25 + i17) * 31;
        String str5 = this.averageHueDark;
        if (str5 == null) {
            i18 = 0;
        } else {
            i18 = str5.hashCode();
        }
        int i27 = (i26 + i18) * 31;
        String str6 = this.format;
        if (str6 != null) {
            i19 = str6.hashCode();
        }
        return i27 + i19;
    }

    public final void setAverageHueDark(String str) {
        this.averageHueDark = str;
    }

    public final void setAverageHueLight(String str) {
        this.averageHueLight = str;
    }

    public final void setBlurHash(String str) {
        this.blurHash = str;
    }

    public final void setFormat(String str) {
        this.format = str;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setId(String str) {
        this.f54687id = str;
    }

    public final void setSize(Integer num) {
        this.size = num;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public String toString() {
        String str = this.f54687id;
        String str2 = this.url;
        Integer num = this.width;
        Integer num2 = this.height;
        Integer num3 = this.size;
        String str3 = this.blurHash;
        String str4 = this.averageHueLight;
        String str5 = this.averageHueDark;
        String str6 = this.format;
        return "ImageInfo(id=" + str + ", url=" + str2 + ", width=" + num + ", height=" + num2 + ", size=" + num3 + ", blurHash=" + str3 + ", averageHueLight=" + str4 + ", averageHueDark=" + str5 + ", format=" + str6 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f54687id);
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
        parcel.writeString(this.blurHash);
        parcel.writeString(this.averageHueLight);
        parcel.writeString(this.averageHueDark);
        parcel.writeString(this.format);
    }

    public ImageInfo(String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6) {
        this.f54687id = str;
        this.url = str2;
        this.width = num;
        this.height = num2;
        this.size = num3;
        this.blurHash = str3;
        this.averageHueLight = str4;
        this.averageHueDark = str5;
        this.format = str6;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ImageInfo(java.lang.String r11, java.lang.String r12, java.lang.Integer r13, java.lang.Integer r14, java.lang.Integer r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003c
            r9 = r2
            goto L_0x003e
        L_0x003c:
            r9 = r18
        L_0x003e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r2 = r19
        L_0x0045:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.tv.bean.ImageInfo.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
