package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u00102\u001a\u00020\u0005J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u00020\u0005HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013¨\u0006>"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/CoverTrending;", "Landroid/os/Parcelable;", "url", "", "width", "", "height", "size", "format", "thumbnail", "gif", "Lcom/transsion/room/sub/bean/subscription/GifTrending;", "averageHueLight", "averageHueDark", "<init>", "(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Lcom/transsion/room/sub/bean/subscription/GifTrending;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getWidth", "()I", "setWidth", "(I)V", "getHeight", "setHeight", "getSize", "setSize", "getFormat", "setFormat", "getThumbnail", "setThumbnail", "getGif", "()Lcom/transsion/room/sub/bean/subscription/GifTrending;", "setGif", "(Lcom/transsion/room/sub/bean/subscription/GifTrending;)V", "getAverageHueLight", "setAverageHueLight", "getAverageHueDark", "setAverageHueDark", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CoverTrending implements Parcelable {
    public static final Parcelable.Creator<CoverTrending> CREATOR = new a();
    private String averageHueDark;
    private String averageHueLight;
    private String format;
    private GifTrending gif;
    private int height;
    private int size;
    private String thumbnail;
    private String url;
    private int width;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final CoverTrending createFromParcel(Parcel parcel) {
            GifTrending gifTrending;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                gifTrending = null;
            } else {
                gifTrending = GifTrending.CREATOR.createFromParcel(parcel);
            }
            return new CoverTrending(readString, readInt, readInt2, readInt3, readString2, readString3, gifTrending, parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final CoverTrending[] newArray(int i11) {
            return new CoverTrending[i11];
        }
    }

    public CoverTrending() {
        this((String) null, 0, 0, 0, (String) null, (String) null, (GifTrending) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ CoverTrending copy$default(CoverTrending coverTrending, String str, int i11, int i12, int i13, String str2, String str3, GifTrending gifTrending, String str4, String str5, int i14, Object obj) {
        String str6;
        int i15;
        int i16;
        int i17;
        String str7;
        String str8;
        GifTrending gifTrending2;
        String str9;
        String str10;
        CoverTrending coverTrending2 = coverTrending;
        int i18 = i14;
        if ((i18 & 1) != 0) {
            str6 = coverTrending2.url;
        } else {
            str6 = str;
        }
        if ((i18 & 2) != 0) {
            i15 = coverTrending2.width;
        } else {
            i15 = i11;
        }
        if ((i18 & 4) != 0) {
            i16 = coverTrending2.height;
        } else {
            i16 = i12;
        }
        if ((i18 & 8) != 0) {
            i17 = coverTrending2.size;
        } else {
            i17 = i13;
        }
        if ((i18 & 16) != 0) {
            str7 = coverTrending2.format;
        } else {
            str7 = str2;
        }
        if ((i18 & 32) != 0) {
            str8 = coverTrending2.thumbnail;
        } else {
            str8 = str3;
        }
        if ((i18 & 64) != 0) {
            gifTrending2 = coverTrending2.gif;
        } else {
            gifTrending2 = gifTrending;
        }
        if ((i18 & 128) != 0) {
            str9 = coverTrending2.averageHueLight;
        } else {
            str9 = str4;
        }
        if ((i18 & 256) != 0) {
            str10 = coverTrending2.averageHueDark;
        } else {
            str10 = str5;
        }
        return coverTrending.copy(str6, i15, i16, i17, str7, str8, gifTrending2, str9, str10);
    }

    public final String component1() {
        return this.url;
    }

    public final int component2() {
        return this.width;
    }

    public final int component3() {
        return this.height;
    }

    public final int component4() {
        return this.size;
    }

    public final String component5() {
        return this.format;
    }

    public final String component6() {
        return this.thumbnail;
    }

    public final GifTrending component7() {
        return this.gif;
    }

    public final String component8() {
        return this.averageHueLight;
    }

    public final String component9() {
        return this.averageHueDark;
    }

    public final CoverTrending copy(String str, int i11, int i12, int i13, String str2, String str3, GifTrending gifTrending, String str4, String str5) {
        return new CoverTrending(str, i11, i12, i13, str2, str3, gifTrending, str4, str5);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverTrending)) {
            return false;
        }
        CoverTrending coverTrending = (CoverTrending) obj;
        if (Intrinsics.c(this.url, coverTrending.url) && this.width == coverTrending.width && this.height == coverTrending.height && this.size == coverTrending.size && Intrinsics.c(this.format, coverTrending.format) && Intrinsics.c(this.thumbnail, coverTrending.thumbnail) && Intrinsics.c(this.gif, coverTrending.gif) && Intrinsics.c(this.averageHueLight, coverTrending.averageHueLight) && Intrinsics.c(this.averageHueDark, coverTrending.averageHueDark)) {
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

    public final String getFormat() {
        return this.format;
    }

    public final GifTrending getGif() {
        return this.gif;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getSize() {
        return this.size;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str = this.url;
        int i16 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i17 = ((((((i11 * 31) + this.width) * 31) + this.height) * 31) + this.size) * 31;
        String str2 = this.format;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        String str3 = this.thumbnail;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        GifTrending gifTrending = this.gif;
        if (gifTrending == null) {
            i14 = 0;
        } else {
            i14 = gifTrending.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        String str4 = this.averageHueLight;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        String str5 = this.averageHueDark;
        if (str5 != null) {
            i16 = str5.hashCode();
        }
        return i21 + i16;
    }

    public final void setAverageHueDark(String str) {
        this.averageHueDark = str;
    }

    public final void setAverageHueLight(String str) {
        this.averageHueLight = str;
    }

    public final void setFormat(String str) {
        this.format = str;
    }

    public final void setGif(GifTrending gifTrending) {
        this.gif = gifTrending;
    }

    public final void setHeight(int i11) {
        this.height = i11;
    }

    public final void setSize(int i11) {
        this.size = i11;
    }

    public final void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setWidth(int i11) {
        this.width = i11;
    }

    public String toString() {
        String str = this.url;
        int i11 = this.width;
        int i12 = this.height;
        int i13 = this.size;
        String str2 = this.format;
        String str3 = this.thumbnail;
        GifTrending gifTrending = this.gif;
        String str4 = this.averageHueLight;
        String str5 = this.averageHueDark;
        return "CoverTrending(url=" + str + ", width=" + i11 + ", height=" + i12 + ", size=" + i13 + ", format=" + str2 + ", thumbnail=" + str3 + ", gif=" + gifTrending + ", averageHueLight=" + str4 + ", averageHueDark=" + str5 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.url);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.size);
        parcel.writeString(this.format);
        parcel.writeString(this.thumbnail);
        GifTrending gifTrending = this.gif;
        if (gifTrending == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            gifTrending.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.averageHueLight);
        parcel.writeString(this.averageHueDark);
    }

    public CoverTrending(String str, int i11, int i12, int i13, String str2, String str3, GifTrending gifTrending, String str4, String str5) {
        this.url = str;
        this.width = i11;
        this.height = i12;
        this.size = i13;
        this.format = str2;
        this.thumbnail = str3;
        this.gif = gifTrending;
        this.averageHueLight = str4;
        this.averageHueDark = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CoverTrending(java.lang.String r11, int r12, int r13, int r14, java.lang.String r15, java.lang.String r16, com.transsion.room.sub.bean.subscription.GifTrending r17, java.lang.String r18, java.lang.String r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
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
            r4 = 0
            if (r3 == 0) goto L_0x0011
            r3 = r4
            goto L_0x0012
        L_0x0011:
            r3 = r12
        L_0x0012:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x0018
            r5 = r4
            goto L_0x0019
        L_0x0018:
            r5 = r13
        L_0x0019:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x001e
            goto L_0x001f
        L_0x001e:
            r4 = r14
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
            r14 = r5
            r15 = r4
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.sub.bean.subscription.CoverTrending.<init>(java.lang.String, int, int, int, java.lang.String, java.lang.String, com.transsion.room.sub.bean.subscription.GifTrending, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
