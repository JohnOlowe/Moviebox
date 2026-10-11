/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.MbAdImage$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MbAdImage
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String averageHueDark;
    private String averageHueLight;
    private final String blurHash;
    private final String bucket;
    private final String format;
    private Integer height;
    private final String id;
    private String path;
    private final Integer size;
    private final String thumbnail;
    private String url;
    private Integer width;

    static {
        MbAdImage$a mbAdImage$a = new MbAdImage$a();
        CREATOR = mbAdImage$a;
    }

    public MbAdImage() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public MbAdImage(String string2, String string3, Integer n8, Integer n9, Integer n10, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
        this.id = string2;
        this.url = string3;
        this.width = n8;
        this.height = n9;
        this.size = n10;
        this.bucket = string4;
        this.format = string5;
        this.thumbnail = string6;
        this.blurHash = string7;
        this.path = string8;
        this.averageHueLight = string9;
        this.averageHueDark = string10;
    }

    public /* synthetic */ MbAdImage(String object, String string2, Integer object2, Integer n8, Integer n9, String object3, String string3, String string4, String string5, String string6, String string7, String string8, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        Integer n11;
        Integer n12;
        Integer n13;
        String string15;
        String string16;
        int n14 = n10;
        int n15 = n10 & 1;
        String string17 = null;
        if (n15 != 0) {
            n15 = 0;
            string16 = null;
        } else {
            string16 = object;
        }
        int n16 = n14 & 2;
        if (n16 != 0) {
            n16 = 0;
            string15 = null;
        } else {
            string15 = string2;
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
            string14 = null;
        } else {
            string14 = object3;
        }
        int n21 = n14 & 0x40;
        if (n21 != 0) {
            n21 = 0;
            string13 = null;
        } else {
            string13 = string3;
        }
        int n22 = n14 & 0x80;
        if (n22 != 0) {
            n22 = 0;
            string12 = null;
        } else {
            string12 = string4;
        }
        int n23 = n14 & 0x100;
        if (n23 != 0) {
            n23 = 0;
            string11 = null;
        } else {
            string11 = string5;
        }
        int n24 = n14 & 0x200;
        if (n24 != 0) {
            n24 = 0;
            string10 = null;
        } else {
            string10 = string6;
        }
        int n25 = n14 & 0x400;
        if (n25 != 0) {
            n25 = 0;
            string9 = null;
        } else {
            string9 = string7;
        }
        if ((n14 &= 0x800) == 0) {
            string17 = string8;
        }
        object = this;
        string2 = string16;
        object2 = string15;
        n8 = n13;
        n9 = n12;
        object3 = n11;
        string3 = string14;
        string4 = string13;
        string5 = string12;
        string6 = string11;
        string7 = string10;
        string8 = string9;
        this(string16, string15, n13, n12, n11, string14, string13, string12, string11, string10, string9, string17);
    }

    public static /* synthetic */ MbAdImage copy$default(MbAdImage mbAdImage, String string2, String string3, Integer n8, Integer n9, Integer n10, String string4, String string5, String string6, String string7, String string8, String string9, String string10, int n11, Object object) {
        MbAdImage mbAdImage2 = mbAdImage;
        int n12 = n11;
        int n13 = n11 & 1;
        String string11 = n13 != 0 ? mbAdImage.id : string2;
        int n14 = n12 & 2;
        String string12 = n14 != 0 ? mbAdImage2.url : string3;
        int n15 = n12 & 4;
        Integer n16 = n15 != 0 ? mbAdImage2.width : n8;
        int n17 = n12 & 8;
        Integer n18 = n17 != 0 ? mbAdImage2.height : n9;
        int n19 = n12 & 0x10;
        Integer n20 = n19 != 0 ? mbAdImage2.size : n10;
        int n21 = n12 & 0x20;
        String string13 = n21 != 0 ? mbAdImage2.bucket : string4;
        int n22 = n12 & 0x40;
        String string14 = n22 != 0 ? mbAdImage2.format : string5;
        int n23 = n12 & 0x80;
        String string15 = n23 != 0 ? mbAdImage2.thumbnail : string6;
        int n24 = n12 & 0x100;
        String string16 = n24 != 0 ? mbAdImage2.blurHash : string7;
        int n25 = n12 & 0x200;
        String string17 = n25 != 0 ? mbAdImage2.path : string8;
        int n26 = n12 & 0x400;
        String string18 = n26 != 0 ? mbAdImage2.averageHueLight : string9;
        String string19 = (n12 &= 0x800) != 0 ? mbAdImage2.averageHueDark : string10;
        string2 = string11;
        string3 = string12;
        n8 = n16;
        n9 = n18;
        n10 = n20;
        string4 = string13;
        string5 = string14;
        string6 = string15;
        string7 = string16;
        string8 = string17;
        string9 = string18;
        string10 = string19;
        return mbAdImage.copy(string11, string12, n16, n18, n20, string13, string14, string15, string16, string17, string18, string19);
    }

    public final String component1() {
        return this.id;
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

    public final MbAdImage copy(String string2, String string3, Integer n8, Integer n9, Integer n10, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
        MbAdImage mbAdImage = new MbAdImage(string2, string3, n8, n9, n10, string4, string5, string6, string7, string8, string9, string10);
        return mbAdImage;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MbAdImage;
        if (!bl2) {
            return false;
        }
        object = (MbAdImage)object;
        Object object2 = this.id;
        Object object3 = ((MbAdImage)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((MbAdImage)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.width;
        object3 = ((MbAdImage)object).width;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.height;
        object3 = ((MbAdImage)object).height;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((MbAdImage)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.bucket;
        object3 = ((MbAdImage)object).bucket;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.format;
        object3 = ((MbAdImage)object).format;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.thumbnail;
        object3 = ((MbAdImage)object).thumbnail;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.blurHash;
        object3 = ((MbAdImage)object).blurHash;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.path;
        object3 = ((MbAdImage)object).path;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.averageHueLight;
        object3 = ((MbAdImage)object).averageHueLight;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.averageHueDark;
        object = ((MbAdImage)object).averageHueDark;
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
        return this.id;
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
        object = this.bucket;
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
        object = this.blurHash;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.path;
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

    public final void setHeight(Integer n8) {
        this.height = n8;
    }

    public final void setPath(String string2) {
        this.path = string2;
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
        String string4 = this.bucket;
        String string5 = this.format;
        String string6 = this.thumbnail;
        String string7 = this.blurHash;
        String string8 = this.path;
        String string9 = this.averageHueLight;
        String string10 = this.averageHueDark;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MbAdImage(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", url=");
        stringBuilder.append(string3);
        stringBuilder.append(", width=");
        stringBuilder.append(n8);
        stringBuilder.append(", height=");
        stringBuilder.append(n9);
        stringBuilder.append(", size=");
        stringBuilder.append(n10);
        stringBuilder.append(", bucket=");
        stringBuilder.append(string4);
        stringBuilder.append(", format=");
        stringBuilder.append(string5);
        stringBuilder.append(", thumbnail=");
        stringBuilder.append(string6);
        stringBuilder.append(", blurHash=");
        stringBuilder.append(string7);
        stringBuilder.append(", path=");
        stringBuilder.append(string8);
        stringBuilder.append(", averageHueLight=");
        stringBuilder.append(string9);
        stringBuilder.append(", averageHueDark=");
        stringBuilder.append(string10);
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
        object = this.bucket;
        parcel.writeString((String)object);
        object = this.format;
        parcel.writeString((String)object);
        object = this.thumbnail;
        parcel.writeString((String)object);
        object = this.blurHash;
        parcel.writeString((String)object);
        object = this.path;
        parcel.writeString((String)object);
        object = this.averageHueLight;
        parcel.writeString((String)object);
        object = this.averageHueDark;
        parcel.writeString((String)object);
    }
}

