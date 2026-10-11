/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CoverTrending$a;
import com.transsion.room.sub.bean.subscription.GifTrending;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CoverTrending
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String averageHueDark;
    private String averageHueLight;
    private String format;
    private GifTrending gif;
    private int height;
    private int size;
    private String thumbnail;
    private String url;
    private int width;

    static {
        CoverTrending$a coverTrending$a = new CoverTrending$a();
        CREATOR = coverTrending$a;
    }

    public CoverTrending() {
        this(null, 0, 0, 0, null, null, null, null, null, 511, null);
    }

    public CoverTrending(String string2, int n8, int n9, int n10, String string3, String string4, GifTrending gifTrending, String string5, String string6) {
        this.url = string2;
        this.width = n8;
        this.height = n9;
        this.size = n10;
        this.format = string3;
        this.thumbnail = string4;
        this.gif = gifTrending;
        this.averageHueLight = string5;
        this.averageHueDark = string6;
    }

    public /* synthetic */ CoverTrending(String object, int n8, int n9, int n10, String string2, String string3, GifTrending object2, String object3, String string4, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        String string5;
        GifTrending gifTrending;
        String string6;
        String string7;
        String string8;
        int n12 = n11;
        int n13 = n11 & 1;
        String string9 = null;
        if (n13 != 0) {
            n13 = 0;
            string8 = null;
        } else {
            string8 = object;
        }
        int n14 = n12 & 2;
        int n15 = 0;
        n14 = n14 != 0 ? 0 : n8;
        int n16 = n12 & 4;
        n16 = n16 != 0 ? 0 : n9;
        int n17 = n12 & 8;
        if (n17 == 0) {
            n15 = n10;
        }
        n17 = n12 & 0x10;
        if (n17 != 0) {
            n17 = 0;
            string7 = null;
        } else {
            string7 = string2;
        }
        int n18 = n12 & 0x20;
        if (n18 != 0) {
            n18 = 0;
            string6 = null;
        } else {
            string6 = string3;
        }
        int n19 = n12 & 0x40;
        if (n19 != 0) {
            n19 = 0;
            gifTrending = null;
        } else {
            gifTrending = object2;
        }
        int n20 = n12 & 0x80;
        if (n20 != 0) {
            n20 = 0;
            string5 = null;
        } else {
            string5 = object3;
        }
        if ((n12 &= 0x100) == 0) {
            string9 = string4;
        }
        object = this;
        n9 = n14;
        n10 = n16;
        string3 = string7;
        object2 = string6;
        object3 = gifTrending;
        string4 = string5;
        this(string8, n14, n16, n15, string7, string6, gifTrending, string5, string9);
    }

    public static /* synthetic */ CoverTrending copy$default(CoverTrending coverTrending, String string2, int n8, int n9, int n10, String string3, String string4, GifTrending gifTrending, String string5, String string6, int n11, Object object) {
        CoverTrending coverTrending2 = coverTrending;
        int n12 = n11;
        int n13 = n11 & 1;
        String string7 = n13 != 0 ? coverTrending.url : string2;
        int n14 = n12 & 2;
        n14 = n14 != 0 ? coverTrending2.width : n8;
        int n15 = n12 & 4;
        n15 = n15 != 0 ? coverTrending2.height : n9;
        int n16 = n12 & 8;
        n16 = n16 != 0 ? coverTrending2.size : n10;
        int n17 = n12 & 0x10;
        String string8 = n17 != 0 ? coverTrending2.format : string3;
        int n18 = n12 & 0x20;
        String string9 = n18 != 0 ? coverTrending2.thumbnail : string4;
        int n19 = n12 & 0x40;
        GifTrending gifTrending2 = n19 != 0 ? coverTrending2.gif : gifTrending;
        int n20 = n12 & 0x80;
        String string10 = n20 != 0 ? coverTrending2.averageHueLight : string5;
        String string11 = (n12 &= 0x100) != 0 ? coverTrending2.averageHueDark : string6;
        string2 = string7;
        n8 = n14;
        n9 = n15;
        n10 = n16;
        string3 = string8;
        string4 = string9;
        gifTrending = gifTrending2;
        string5 = string10;
        string6 = string11;
        return coverTrending.copy(string7, n14, n15, n16, string8, string9, gifTrending2, string10, string11);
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

    public final CoverTrending copy(String string2, int n8, int n9, int n10, String string3, String string4, GifTrending gifTrending, String string5, String string6) {
        CoverTrending coverTrending = new CoverTrending(string2, n8, n9, n10, string3, string4, gifTrending, string5, string6);
        return coverTrending;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof CoverTrending;
        if (n8 == 0) {
            return false;
        }
        object = (CoverTrending)object;
        Object object2 = this.url;
        Object object3 = ((CoverTrending)object).url;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.width;
        int n9 = ((CoverTrending)object).width;
        if (n8 != n9) {
            return false;
        }
        n8 = this.height;
        n9 = ((CoverTrending)object).height;
        if (n8 != n9) {
            return false;
        }
        n8 = this.size;
        n9 = ((CoverTrending)object).size;
        if (n8 != n9) {
            return false;
        }
        object2 = this.format;
        object3 = ((CoverTrending)object).format;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.thumbnail;
        object3 = ((CoverTrending)object).thumbnail;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.gif;
        object3 = ((CoverTrending)object).gif;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.averageHueLight;
        object3 = ((CoverTrending)object).averageHueLight;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.averageHueDark;
        object = ((CoverTrending)object).averageHueDark;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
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
        int n8;
        String string2 = this.url;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        int n10 = this.width;
        n8 = (n8 + n10) * 31;
        n10 = this.height;
        n8 = (n8 + n10) * 31;
        n10 = this.size;
        n8 = (n8 + n10) * 31;
        Object object = this.format;
        if (object == null) {
            n10 = 0;
            object = null;
        } else {
            n10 = ((String)object).hashCode();
        }
        n8 = (n8 + n10) * 31;
        object = this.thumbnail;
        if (object == null) {
            n10 = 0;
            object = null;
        } else {
            n10 = ((String)object).hashCode();
        }
        n8 = (n8 + n10) * 31;
        object = this.gif;
        if (object == null) {
            n10 = 0;
            object = null;
        } else {
            n10 = ((GifTrending)object).hashCode();
        }
        n8 = (n8 + n10) * 31;
        object = this.averageHueLight;
        if (object == null) {
            n10 = 0;
            object = null;
        } else {
            n10 = ((String)object).hashCode();
        }
        n8 = (n8 + n10) * 31;
        object = this.averageHueDark;
        if (object != null) {
            n9 = ((String)object).hashCode();
        }
        return n8 + n9;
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

    public final void setGif(GifTrending gifTrending) {
        this.gif = gifTrending;
    }

    public final void setHeight(int n8) {
        this.height = n8;
    }

    public final void setSize(int n8) {
        this.size = n8;
    }

    public final void setThumbnail(String string2) {
        this.thumbnail = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setWidth(int n8) {
        this.width = n8;
    }

    public String toString() {
        String string2 = this.url;
        int n8 = this.width;
        int n9 = this.height;
        int n10 = this.size;
        String string3 = this.format;
        String string4 = this.thumbnail;
        GifTrending gifTrending = this.gif;
        String string5 = this.averageHueLight;
        String string6 = this.averageHueDark;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CoverTrending(url=");
        stringBuilder.append(string2);
        stringBuilder.append(", width=");
        stringBuilder.append(n8);
        stringBuilder.append(", height=");
        stringBuilder.append(n9);
        stringBuilder.append(", size=");
        stringBuilder.append(n10);
        stringBuilder.append(", format=");
        stringBuilder.append(string3);
        stringBuilder.append(", thumbnail=");
        stringBuilder.append(string4);
        stringBuilder.append(", gif=");
        stringBuilder.append(gifTrending);
        stringBuilder.append(", averageHueLight=");
        stringBuilder.append(string5);
        stringBuilder.append(", averageHueDark=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        String string2;
        Intrinsics.h(parcel, "dest");
        Object object = this.url;
        parcel.writeString((String)object);
        int n9 = this.width;
        parcel.writeInt(n9);
        n9 = this.height;
        parcel.writeInt(n9);
        n9 = this.size;
        parcel.writeInt(n9);
        object = this.format;
        parcel.writeString((String)object);
        object = this.thumbnail;
        parcel.writeString((String)object);
        object = this.gif;
        if (object == null) {
            n8 = 0;
            string2 = null;
            parcel.writeInt(0);
        } else {
            int n10 = 1;
            parcel.writeInt(n10);
            ((GifTrending)object).writeToParcel(parcel, n8);
        }
        string2 = this.averageHueLight;
        parcel.writeString(string2);
        string2 = this.averageHueDark;
        parcel.writeString(string2);
    }
}

