/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.ImageInfo$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ImageInfo
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String averageHueDark;
    private String averageHueLight;
    private String blurHash;
    private String format;
    private Integer height;
    private String id;
    private Integer size;
    private String url;
    private Integer width;

    static {
        ImageInfo$a imageInfo$a = new ImageInfo$a();
        CREATOR = imageInfo$a;
        $stable = 8;
    }

    public ImageInfo() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public ImageInfo(String string2, String string3, Integer n8, Integer n9, Integer n10, String string4, String string5, String string6, String string7) {
        this.id = string2;
        this.url = string3;
        this.width = n8;
        this.height = n9;
        this.size = n10;
        this.blurHash = string4;
        this.averageHueLight = string5;
        this.averageHueDark = string6;
        this.format = string7;
    }

    public /* synthetic */ ImageInfo(String object, String string2, Integer object2, Integer n8, Integer n9, String object3, String string3, String string4, String string5, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        String string6;
        String string7;
        String string8;
        Integer n11;
        Integer n12;
        Integer n13;
        String string9;
        String string10;
        int n14 = n10;
        int n15 = n10 & 1;
        String string11 = null;
        if (n15 != 0) {
            n15 = 0;
            string10 = null;
        } else {
            string10 = object;
        }
        int n16 = n14 & 2;
        if (n16 != 0) {
            n16 = 0;
            string9 = null;
        } else {
            string9 = string2;
        }
        int n17 = n14 & 4;
        if (n17 != 0) {
            n17 = 0;
            n13 = null;
        } else {
            n13 = object2;
        }
        int n18 = n14 & 8;
        if (n18 != 0) {
            n18 = 0;
            n12 = null;
        } else {
            n12 = n8;
        }
        int n19 = n14 & 0x10;
        if (n19 != 0) {
            n19 = 0;
            n11 = null;
        } else {
            n11 = n9;
        }
        int n20 = n14 & 0x20;
        if (n20 != 0) {
            n20 = 0;
            string8 = null;
        } else {
            string8 = object3;
        }
        int n21 = n14 & 0x40;
        if (n21 != 0) {
            n21 = 0;
            string7 = null;
        } else {
            string7 = string3;
        }
        int n22 = n14 & 0x80;
        if (n22 != 0) {
            n22 = 0;
            string6 = null;
        } else {
            string6 = string4;
        }
        if ((n14 &= 0x100) == 0) {
            string11 = string5;
        }
        object = this;
        string2 = string10;
        object2 = string9;
        n8 = n13;
        n9 = n12;
        object3 = n11;
        string3 = string8;
        string4 = string7;
        string5 = string6;
        this(string10, string9, n13, n12, n11, string8, string7, string6, string11);
    }

    public static /* synthetic */ ImageInfo copy$default(ImageInfo imageInfo, String string2, String string3, Integer n8, Integer n9, Integer n10, String string4, String string5, String string6, String string7, int n11, Object object) {
        ImageInfo imageInfo2 = imageInfo;
        int n12 = n11;
        int n13 = n11 & 1;
        String string8 = n13 != 0 ? imageInfo.id : string2;
        int n14 = n12 & 2;
        String string9 = n14 != 0 ? imageInfo2.url : string3;
        int n15 = n12 & 4;
        Integer n16 = n15 != 0 ? imageInfo2.width : n8;
        int n17 = n12 & 8;
        Integer n18 = n17 != 0 ? imageInfo2.height : n9;
        int n19 = n12 & 0x10;
        Integer n20 = n19 != 0 ? imageInfo2.size : n10;
        int n21 = n12 & 0x20;
        String string10 = n21 != 0 ? imageInfo2.blurHash : string4;
        int n22 = n12 & 0x40;
        String string11 = n22 != 0 ? imageInfo2.averageHueLight : string5;
        int n23 = n12 & 0x80;
        String string12 = n23 != 0 ? imageInfo2.averageHueDark : string6;
        String string13 = (n12 &= 0x100) != 0 ? imageInfo2.format : string7;
        string2 = string8;
        string3 = string9;
        n8 = n16;
        n9 = n18;
        n10 = n20;
        string4 = string10;
        string5 = string11;
        string6 = string12;
        string7 = string13;
        return imageInfo.copy(string8, string9, n16, n18, n20, string10, string11, string12, string13);
    }

    public final String component1() {
        return this.id;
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

    public final ImageInfo copy(String string2, String string3, Integer n8, Integer n9, Integer n10, String string4, String string5, String string6, String string7) {
        ImageInfo imageInfo = new ImageInfo(string2, string3, n8, n9, n10, string4, string5, string6, string7);
        return imageInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ImageInfo;
        if (!bl2) {
            return false;
        }
        object = (ImageInfo)object;
        Object object2 = this.id;
        Object object3 = ((ImageInfo)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((ImageInfo)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.width;
        object3 = ((ImageInfo)object).width;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.height;
        object3 = ((ImageInfo)object).height;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((ImageInfo)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.blurHash;
        object3 = ((ImageInfo)object).blurHash;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.averageHueLight;
        object3 = ((ImageInfo)object).averageHueLight;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.averageHueDark;
        object3 = ((ImageInfo)object).averageHueDark;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.format;
        object = ((ImageInfo)object).format;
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
        return this.id;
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
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.url;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.width;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.height;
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
        object = this.blurHash;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.format;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setAverageHueDark(String string2) {
        this.averageHueDark = string2;
    }

    public final void setAverageHueLight(String string2) {
        this.averageHueLight = string2;
    }

    public final void setBlurHash(String string2) {
        this.blurHash = string2;
    }

    public final void setFormat(String string2) {
        this.format = string2;
    }

    public final void setHeight(Integer n8) {
        this.height = n8;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setSize(Integer n8) {
        this.size = n8;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setWidth(Integer n8) {
        this.width = n8;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.url;
        Integer n8 = this.width;
        Integer n9 = this.height;
        Integer n10 = this.size;
        String string4 = this.blurHash;
        String string5 = this.averageHueLight;
        String string6 = this.averageHueDark;
        String string7 = this.format;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ImageInfo(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", url=");
        stringBuilder.append(string3);
        stringBuilder.append(", width=");
        stringBuilder.append(n8);
        stringBuilder.append(", height=");
        stringBuilder.append(n9);
        stringBuilder.append(", size=");
        stringBuilder.append(n10);
        stringBuilder.append(", blurHash=");
        stringBuilder.append(string4);
        stringBuilder.append(", averageHueLight=");
        stringBuilder.append(string5);
        stringBuilder.append(", averageHueDark=");
        stringBuilder.append(string6);
        stringBuilder.append(", format=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.url;
        parcel.writeString((String)object);
        object = this.width;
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
        object = this.blurHash;
        parcel.writeString((String)object);
        object = this.averageHueLight;
        parcel.writeString((String)object);
        object = this.averageHueDark;
        parcel.writeString((String)object);
        object = this.format;
        parcel.writeString((String)object);
    }
}

