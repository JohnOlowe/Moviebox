/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$FirstImage$a;
import com.transsion.shorttv_pugc.bean.GifBean;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$FirstImage
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String averageHueDark;
    private final String averageHueLight;
    private final String format;
    private final GifBean gif;
    private final int height;
    private final int size;
    private final String thumbnail;
    private final String url;
    private final int width;

    static {
        ShorttvModel$FirstImage$a shorttvModel$FirstImage$a = new ShorttvModel$FirstImage$a();
        CREATOR = shorttvModel$FirstImage$a;
    }

    public ShorttvModel$FirstImage(String string2, int n8, int n9, int n10, String string3, String string4, GifBean gifBean, String string5, String string6) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "format");
        Intrinsics.h(string4, "thumbnail");
        Intrinsics.h(gifBean, "gif");
        Intrinsics.h(string5, "averageHueLight");
        Intrinsics.h(string6, "averageHueDark");
        this.url = string2;
        this.width = n8;
        this.height = n9;
        this.size = n10;
        this.format = string3;
        this.thumbnail = string4;
        this.gif = gifBean;
        this.averageHueLight = string5;
        this.averageHueDark = string6;
    }

    public static /* synthetic */ ShorttvModel$FirstImage copy$default(ShorttvModel$FirstImage shorttvModel$FirstImage, String string2, int n8, int n9, int n10, String string3, String string4, GifBean gifBean, String string5, String string6, int n11, Object object) {
        ShorttvModel$FirstImage shorttvModel$FirstImage2 = shorttvModel$FirstImage;
        int n12 = n11;
        int n13 = n11 & 1;
        String string7 = n13 != 0 ? shorttvModel$FirstImage.url : string2;
        int n14 = n12 & 2;
        n14 = n14 != 0 ? shorttvModel$FirstImage2.width : n8;
        int n15 = n12 & 4;
        n15 = n15 != 0 ? shorttvModel$FirstImage2.height : n9;
        int n16 = n12 & 8;
        n16 = n16 != 0 ? shorttvModel$FirstImage2.size : n10;
        int n17 = n12 & 0x10;
        String string8 = n17 != 0 ? shorttvModel$FirstImage2.format : string3;
        int n18 = n12 & 0x20;
        String string9 = n18 != 0 ? shorttvModel$FirstImage2.thumbnail : string4;
        int n19 = n12 & 0x40;
        GifBean gifBean2 = n19 != 0 ? shorttvModel$FirstImage2.gif : gifBean;
        int n20 = n12 & 0x80;
        String string10 = n20 != 0 ? shorttvModel$FirstImage2.averageHueLight : string5;
        String string11 = (n12 &= 0x100) != 0 ? shorttvModel$FirstImage2.averageHueDark : string6;
        string2 = string7;
        n8 = n14;
        n9 = n15;
        n10 = n16;
        string3 = string8;
        string4 = string9;
        gifBean = gifBean2;
        string5 = string10;
        string6 = string11;
        return shorttvModel$FirstImage.copy(string7, n14, n15, n16, string8, string9, gifBean2, string10, string11);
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

    public final GifBean component7() {
        return this.gif;
    }

    public final String component8() {
        return this.averageHueLight;
    }

    public final String component9() {
        return this.averageHueDark;
    }

    public final ShorttvModel$FirstImage copy(String string2, int n8, int n9, int n10, String string3, String string4, GifBean gifBean, String string5, String string6) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "format");
        Intrinsics.h(string4, "thumbnail");
        Intrinsics.h(gifBean, "gif");
        Intrinsics.h(string5, "averageHueLight");
        Intrinsics.h(string6, "averageHueDark");
        ShorttvModel$FirstImage shorttvModel$FirstImage = new ShorttvModel$FirstImage(string2, n8, n9, n10, string3, string4, gifBean, string5, string6);
        return shorttvModel$FirstImage;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ShorttvModel$FirstImage;
        if (n8 == 0) {
            return false;
        }
        object = (ShorttvModel$FirstImage)object;
        Object object2 = this.url;
        Object object3 = ((ShorttvModel$FirstImage)object).url;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.width;
        int n9 = ((ShorttvModel$FirstImage)object).width;
        if (n8 != n9) {
            return false;
        }
        n8 = this.height;
        n9 = ((ShorttvModel$FirstImage)object).height;
        if (n8 != n9) {
            return false;
        }
        n8 = this.size;
        n9 = ((ShorttvModel$FirstImage)object).size;
        if (n8 != n9) {
            return false;
        }
        object2 = this.format;
        object3 = ((ShorttvModel$FirstImage)object).format;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.thumbnail;
        object3 = ((ShorttvModel$FirstImage)object).thumbnail;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.gif;
        object3 = ((ShorttvModel$FirstImage)object).gif;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.averageHueLight;
        object3 = ((ShorttvModel$FirstImage)object).averageHueLight;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.averageHueDark;
        object = ((ShorttvModel$FirstImage)object).averageHueDark;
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

    public final GifBean getGif() {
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
        int n8 = this.url.hashCode() * 31;
        int n9 = this.width;
        n8 = (n8 + n9) * 31;
        n9 = this.height;
        n8 = (n8 + n9) * 31;
        n9 = this.size;
        n8 = (n8 + n9) * 31;
        n9 = this.format.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.thumbnail.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.gif.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.averageHueLight.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.averageHueDark.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.url;
        int n8 = this.width;
        int n9 = this.height;
        int n10 = this.size;
        String string3 = this.format;
        String string4 = this.thumbnail;
        GifBean gifBean = this.gif;
        String string5 = this.averageHueLight;
        String string6 = this.averageHueDark;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FirstImage(url=");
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
        Object object = this.url;
        parcel.writeString((String)object);
        n8 = this.width;
        parcel.writeInt(n8);
        n8 = this.height;
        parcel.writeInt(n8);
        n8 = this.size;
        parcel.writeInt(n8);
        object = this.format;
        parcel.writeString((String)object);
        object = this.thumbnail;
        parcel.writeString((String)object);
        object = this.gif;
        parcel.writeSerializable((Serializable)object);
        object = this.averageHueLight;
        parcel.writeString((String)object);
        object = this.averageHueDark;
        parcel.writeString((String)object);
    }
}

