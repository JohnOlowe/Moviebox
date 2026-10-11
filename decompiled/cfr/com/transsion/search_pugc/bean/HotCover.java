/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.search_pugc.bean.HotCover$a;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HotCover
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String averageHueDark;
    private String averageHueLight;
    private String format;
    private GifBean gifBean;
    private Integer height;
    private Integer size;
    private String thumbnail;
    private String url;
    private Integer width;

    static {
        HotCover$a hotCover$a = new HotCover$a();
        CREATOR = hotCover$a;
    }

    public HotCover(Integer n8, Integer n9, Integer n10, String string2, String string3, String string4, GifBean gifBean, String string5, String string6) {
        this.width = n8;
        this.height = n9;
        this.size = n10;
        this.url = string2;
        this.format = string3;
        this.thumbnail = string4;
        this.gifBean = gifBean;
        this.averageHueLight = string5;
        this.averageHueDark = string6;
    }

    public /* synthetic */ HotCover(Integer n8, Integer n9, Integer n10, String string2, String string3, String string4, GifBean gifBean, String string5, String string6, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        int n12 = n11;
        int n13 = n11 & 0x80;
        String string7 = n13 != 0 ? null : string5;
        String string8 = (n12 &= 0x100) != 0 ? null : string6;
        this(n8, n9, n10, string2, string3, string4, gifBean, string7, string8);
    }

    public static /* synthetic */ HotCover copy$default(HotCover hotCover, Integer n8, Integer n9, Integer n10, String string2, String string3, String string4, GifBean gifBean, String string5, String string6, int n11, Object object) {
        HotCover hotCover2 = hotCover;
        int n12 = n11;
        int n13 = n11 & 1;
        Integer n14 = n13 != 0 ? hotCover.width : n8;
        int n15 = n12 & 2;
        Integer n16 = n15 != 0 ? hotCover2.height : n9;
        int n17 = n12 & 4;
        Integer n18 = n17 != 0 ? hotCover2.size : n10;
        int n19 = n12 & 8;
        String string7 = n19 != 0 ? hotCover2.url : string2;
        int n20 = n12 & 0x10;
        String string8 = n20 != 0 ? hotCover2.format : string3;
        int n21 = n12 & 0x20;
        String string9 = n21 != 0 ? hotCover2.thumbnail : string4;
        int n22 = n12 & 0x40;
        GifBean gifBean2 = n22 != 0 ? hotCover2.gifBean : gifBean;
        int n23 = n12 & 0x80;
        String string10 = n23 != 0 ? hotCover2.averageHueLight : string5;
        String string11 = (n12 &= 0x100) != 0 ? hotCover2.averageHueDark : string6;
        n8 = n14;
        n9 = n16;
        n10 = n18;
        string2 = string7;
        string3 = string8;
        string4 = string9;
        gifBean = gifBean2;
        string5 = string10;
        string6 = string11;
        return hotCover.copy(n14, n16, n18, string7, string8, string9, gifBean2, string10, string11);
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

    public final HotCover copy(Integer n8, Integer n9, Integer n10, String string2, String string3, String string4, GifBean gifBean, String string5, String string6) {
        HotCover hotCover = new HotCover(n8, n9, n10, string2, string3, string4, gifBean, string5, string6);
        return hotCover;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HotCover;
        if (!bl2) {
            return false;
        }
        object = (HotCover)object;
        Object object2 = this.width;
        Object object3 = ((HotCover)object).width;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.height;
        object3 = ((HotCover)object).height;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((HotCover)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((HotCover)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.format;
        object3 = ((HotCover)object).format;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.thumbnail;
        object3 = ((HotCover)object).thumbnail;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.gifBean;
        object3 = ((HotCover)object).gifBean;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.averageHueLight;
        object3 = ((HotCover)object).averageHueLight;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.averageHueDark;
        object = ((HotCover)object).averageHueDark;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        int n8;
        int n9;
        Integer n10 = this.width;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.height;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.size;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.url;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.format;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.thumbnail;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.gifBean;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((GifBean)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.averageHueLight;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.averageHueDark;
        if (object != null) {
            n11 = ((String)object).hashCode();
        }
        return n9 + n11;
    }

    public final void setAverageHueDark(String string2) {
        this.averageHueDark = string2;
    }

    public final void setAverageHueLight(String string2) {
        this.averageHueLight = string2;
    }

    public final void setFormat(String string2) {
        this.format = string2;
    }

    public final void setGifBean(GifBean gifBean) {
        this.gifBean = gifBean;
    }

    public final void setHeight(Integer n8) {
        this.height = n8;
    }

    public final void setSize(Integer n8) {
        this.size = n8;
    }

    public final void setThumbnail(String string2) {
        this.thumbnail = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setWidth(Integer n8) {
        this.width = n8;
    }

    public String toString() {
        Integer n8 = this.width;
        Integer n9 = this.height;
        Integer n10 = this.size;
        String string2 = this.url;
        String string3 = this.format;
        String string4 = this.thumbnail;
        GifBean gifBean = this.gifBean;
        String string5 = this.averageHueLight;
        String string6 = this.averageHueDark;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HotCover(width=");
        stringBuilder.append(n8);
        stringBuilder.append(", height=");
        stringBuilder.append(n9);
        stringBuilder.append(", size=");
        stringBuilder.append(n10);
        stringBuilder.append(", url=");
        stringBuilder.append(string2);
        stringBuilder.append(", format=");
        stringBuilder.append(string3);
        stringBuilder.append(", thumbnail=");
        stringBuilder.append(string4);
        stringBuilder.append(", gifBean=");
        stringBuilder.append(gifBean);
        stringBuilder.append(", averageHueLight=");
        stringBuilder.append(string5);
        stringBuilder.append(", averageHueDark=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.width;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.height;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.size;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.url;
        parcel.writeString((String)object);
        object = this.format;
        parcel.writeString((String)object);
        object = this.thumbnail;
        parcel.writeString((String)object);
        object = this.gifBean;
        parcel.writeSerializable((Serializable)object);
        object = this.averageHueLight;
        parcel.writeString((String)object);
        object = this.averageHueDark;
        parcel.writeString((String)object);
    }
}

