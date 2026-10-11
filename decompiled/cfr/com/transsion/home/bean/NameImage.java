/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.NameImage$a;
import kotlin.jvm.internal.Intrinsics;

public final class NameImage
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private Integer height;
    private String url;
    private Integer width;

    static {
        NameImage$a nameImage$a = new NameImage$a();
        CREATOR = nameImage$a;
        $stable = 8;
    }

    public NameImage(String string2, Integer n8, Integer n9) {
        this.url = string2;
        this.width = n8;
        this.height = n9;
    }

    public static /* synthetic */ NameImage copy$default(NameImage nameImage, String string2, Integer n8, Integer n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = nameImage.url;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = nameImage.width;
        }
        if ((n10 &= 4) != 0) {
            n9 = nameImage.height;
        }
        return nameImage.copy(string2, n8, n9);
    }

    public final String component1() {
        return this.url;
    }

    public final Integer component2() {
        return this.width;
    }

    public final Integer component3() {
        return this.height;
    }

    public final NameImage copy(String string2, Integer n8, Integer n9) {
        NameImage nameImage = new NameImage(string2, n8, n9);
        return nameImage;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof NameImage;
        if (!bl2) {
            return false;
        }
        object = (NameImage)object;
        Object object2 = this.url;
        Object object3 = ((NameImage)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.width;
        object3 = ((NameImage)object).width;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.height;
        object = ((NameImage)object).height;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getHeight() {
        return this.height;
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
        String string2 = this.url;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Integer n11 = this.width;
        if (n11 == null) {
            n8 = 0;
            n11 = null;
        } else {
            n8 = ((Object)n11).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n11 = this.height;
        if (n11 != null) {
            n10 = ((Object)n11).hashCode();
        }
        return n9 + n10;
    }

    public final void setHeight(Integer n8) {
        this.height = n8;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setWidth(Integer n8) {
        this.width = n8;
    }

    public String toString() {
        String string2 = this.url;
        Integer n8 = this.width;
        Integer n9 = this.height;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NameImage(url=");
        stringBuilder.append(string2);
        stringBuilder.append(", width=");
        stringBuilder.append(n8);
        stringBuilder.append(", height=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.url;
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
    }
}

