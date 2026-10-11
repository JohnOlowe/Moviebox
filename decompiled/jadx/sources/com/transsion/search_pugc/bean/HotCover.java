package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.moviedetailapi.bean.GifBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003Jz\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u00103J\u0006\u00104\u001a\u00020\u0003J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020\u0003HÖ\u0001J\t\u0010:\u001a\u00020\u0007HÖ\u0001J\u0016\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0003R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR \u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R \u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR \u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001c¨\u0006@"}, d2 = {"Lcom/transsion/search_pugc/bean/HotCover;", "Landroid/os/Parcelable;", "width", "", "height", "size", "url", "", "format", "thumbnail", "gifBean", "Lcom/transsion/moviedetailapi/bean/GifBean;", "averageHueLight", "averageHueDark", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/GifBean;Ljava/lang/String;Ljava/lang/String;)V", "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getHeight", "setHeight", "getSize", "setSize", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getFormat", "setFormat", "getThumbnail", "setThumbnail", "getGifBean", "()Lcom/transsion/moviedetailapi/bean/GifBean;", "setGifBean", "(Lcom/transsion/moviedetailapi/bean/GifBean;)V", "getAverageHueLight", "setAverageHueLight", "getAverageHueDark", "setAverageHueDark", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/GifBean;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/search_pugc/bean/HotCover;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HotCover implements Parcelable {
    public static final Parcelable.Creator<HotCover> CREATOR = new a();
    @SerializedName("averageHueDark")
    private String averageHueDark;
    @SerializedName("averageHueLight")
    private String averageHueLight;
    @SerializedName("format")
    private String format;
    @SerializedName("gif")
    private GifBean gifBean;
    @SerializedName("height")
    private Integer height;
    @SerializedName("size")
    private Integer size;
    @SerializedName(alternate = {"blurHash"}, value = "thumbnail")
    private String thumbnail;
    @SerializedName("url")
    private String url;
    @SerializedName("width")
    private Integer width;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final HotCover createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            Integer num3;
            Intrinsics.h(parcel, "parcel");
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
            return new HotCover(num, num2, num3, parcel.readString(), parcel.readString(), parcel.readString(), (GifBean) parcel.readSerializable(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final HotCover[] newArray(int i11) {
            return new HotCover[i11];
        }
    }

    public HotCover(Integer num, Integer num2, Integer num3, String str, String str2, String str3, GifBean gifBean2, String str4, String str5) {
        this.width = num;
        this.height = num2;
        this.size = num3;
        this.url = str;
        this.format = str2;
        this.thumbnail = str3;
        this.gifBean = gifBean2;
        this.averageHueLight = str4;
        this.averageHueDark = str5;
    }

    public static /* synthetic */ HotCover copy$default(HotCover hotCover, Integer num, Integer num2, Integer num3, String str, String str2, String str3, GifBean gifBean2, String str4, String str5, int i11, Object obj) {
        Integer num4;
        Integer num5;
        Integer num6;
        String str6;
        String str7;
        String str8;
        GifBean gifBean3;
        String str9;
        String str10;
        HotCover hotCover2 = hotCover;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            num4 = hotCover2.width;
        } else {
            num4 = num;
        }
        if ((i12 & 2) != 0) {
            num5 = hotCover2.height;
        } else {
            num5 = num2;
        }
        if ((i12 & 4) != 0) {
            num6 = hotCover2.size;
        } else {
            num6 = num3;
        }
        if ((i12 & 8) != 0) {
            str6 = hotCover2.url;
        } else {
            str6 = str;
        }
        if ((i12 & 16) != 0) {
            str7 = hotCover2.format;
        } else {
            str7 = str2;
        }
        if ((i12 & 32) != 0) {
            str8 = hotCover2.thumbnail;
        } else {
            str8 = str3;
        }
        if ((i12 & 64) != 0) {
            gifBean3 = hotCover2.gifBean;
        } else {
            gifBean3 = gifBean2;
        }
        if ((i12 & 128) != 0) {
            str9 = hotCover2.averageHueLight;
        } else {
            str9 = str4;
        }
        if ((i12 & 256) != 0) {
            str10 = hotCover2.averageHueDark;
        } else {
            str10 = str5;
        }
        return hotCover.copy(num4, num5, num6, str6, str7, str8, gifBean3, str9, str10);
    }

    public final Integer component1() {
        return this.width;
    }

    public final Integer component2() {
        return this.height;
    }

    public final Integer component3() {
        return this.size;
    }

    public final String component4() {
        return this.url;
    }

    public final String component5() {
        return this.format;
    }

    public final String component6() {
        return this.thumbnail;
    }

    public final GifBean component7() {
        return this.gifBean;
    }

    public final String component8() {
        return this.averageHueLight;
    }

    public final String component9() {
        return this.averageHueDark;
    }

    public final HotCover copy(Integer num, Integer num2, Integer num3, String str, String str2, String str3, GifBean gifBean2, String str4, String str5) {
        return new HotCover(num, num2, num3, str, str2, str3, gifBean2, str4, str5);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotCover)) {
            return false;
        }
        HotCover hotCover = (HotCover) obj;
        if (Intrinsics.c(this.width, hotCover.width) && Intrinsics.c(this.height, hotCover.height) && Intrinsics.c(this.size, hotCover.size) && Intrinsics.c(this.url, hotCover.url) && Intrinsics.c(this.format, hotCover.format) && Intrinsics.c(this.thumbnail, hotCover.thumbnail) && Intrinsics.c(this.gifBean, hotCover.gifBean) && Intrinsics.c(this.averageHueLight, hotCover.averageHueLight) && Intrinsics.c(this.averageHueDark, hotCover.averageHueDark)) {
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

    public final GifBean getGifBean() {
        return this.gifBean;
    }

    public final Integer getHeight() {
        return this.height;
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
        Integer num = this.width;
        int i19 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i20 = i11 * 31;
        Integer num2 = this.height;
        if (num2 == null) {
            i12 = 0;
        } else {
            i12 = num2.hashCode();
        }
        int i21 = (i20 + i12) * 31;
        Integer num3 = this.size;
        if (num3 == null) {
            i13 = 0;
        } else {
            i13 = num3.hashCode();
        }
        int i22 = (i21 + i13) * 31;
        String str = this.url;
        if (str == null) {
            i14 = 0;
        } else {
            i14 = str.hashCode();
        }
        int i23 = (i22 + i14) * 31;
        String str2 = this.format;
        if (str2 == null) {
            i15 = 0;
        } else {
            i15 = str2.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        String str3 = this.thumbnail;
        if (str3 == null) {
            i16 = 0;
        } else {
            i16 = str3.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        GifBean gifBean2 = this.gifBean;
        if (gifBean2 == null) {
            i17 = 0;
        } else {
            i17 = gifBean2.hashCode();
        }
        int i26 = (i25 + i17) * 31;
        String str4 = this.averageHueLight;
        if (str4 == null) {
            i18 = 0;
        } else {
            i18 = str4.hashCode();
        }
        int i27 = (i26 + i18) * 31;
        String str5 = this.averageHueDark;
        if (str5 != null) {
            i19 = str5.hashCode();
        }
        return i27 + i19;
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

    public final void setGifBean(GifBean gifBean2) {
        this.gifBean = gifBean2;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setSize(Integer num) {
        this.size = num;
    }

    public final void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public String toString() {
        Integer num = this.width;
        Integer num2 = this.height;
        Integer num3 = this.size;
        String str = this.url;
        String str2 = this.format;
        String str3 = this.thumbnail;
        GifBean gifBean2 = this.gifBean;
        String str4 = this.averageHueLight;
        String str5 = this.averageHueDark;
        return "HotCover(width=" + num + ", height=" + num2 + ", size=" + num3 + ", url=" + str + ", format=" + str2 + ", thumbnail=" + str3 + ", gifBean=" + gifBean2 + ", averageHueLight=" + str4 + ", averageHueDark=" + str5 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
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
        parcel.writeString(this.url);
        parcel.writeString(this.format);
        parcel.writeString(this.thumbnail);
        parcel.writeSerializable(this.gifBean);
        parcel.writeString(this.averageHueLight);
        parcel.writeString(this.averageHueDark);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ HotCover(java.lang.Integer r14, java.lang.Integer r15, java.lang.Integer r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, com.transsion.moviedetailapi.bean.GifBean r20, java.lang.String r21, java.lang.String r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
        /*
            r13 = this;
            r0 = r23
            r1 = r0 & 128(0x80, float:1.8E-43)
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r11 = r2
            goto L_0x000b
        L_0x0009:
            r11 = r21
        L_0x000b:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0011
            r12 = r2
            goto L_0x0013
        L_0x0011:
            r12 = r22
        L_0x0013:
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.bean.HotCover.<init>(java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, com.transsion.moviedetailapi.bean.GifBean, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
