/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.moviedetailapi.bean.GifBean;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Cover
implements Serializable {
    private String averageHueDark;
    private String averageHueLight;
    private String format;
    private GifBean gifBean;
    private Integer height;
    private Integer size;
    private String thumbnail;
    private String url;
    private Integer width;

    public Cover() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public Cover(Integer n8, Integer n9, Integer n10, String string2, String string3, String string4, GifBean gifBean, String string5, String string6) {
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

    public /* synthetic */ Cover(Integer serializable, Integer n8, Integer n9, String object, String string2, String string3, GifBean object2, String object3, String string4, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        String string5;
        GifBean gifBean;
        String string6;
        String string7;
        String string8;
        Integer n11;
        Integer n12;
        Integer n13;
        int n14 = n10;
        int n15 = n10 & 1;
        String string9 = null;
        if (n15 != 0) {
            n15 = 0;
            n13 = null;
        } else {
            n13 = serializable;
        }
        int n16 = n14 & 2;
        if (n16 != 0) {
            n16 = 0;
            n12 = null;
        } else {
            n12 = n8;
        }
        int n17 = n14 & 4;
        if (n17 != 0) {
            n17 = 0;
            n11 = null;
        } else {
            n11 = n9;
        }
        int n18 = n14 & 8;
        if (n18 != 0) {
            n18 = 0;
            string8 = null;
        } else {
            string8 = object;
        }
        int n19 = n14 & 0x10;
        if (n19 != 0) {
            n19 = 0;
            string7 = null;
        } else {
            string7 = string2;
        }
        int n20 = n14 & 0x20;
        if (n20 != 0) {
            n20 = 0;
            string6 = null;
        } else {
            string6 = string3;
        }
        int n21 = n14 & 0x40;
        if (n21 != 0) {
            n21 = 0;
            gifBean = null;
        } else {
            gifBean = object2;
        }
        int n22 = n14 & 0x80;
        if (n22 != 0) {
            n22 = 0;
            string5 = null;
        } else {
            string5 = object3;
        }
        if ((n14 &= 0x100) == 0) {
            string9 = string4;
        }
        serializable = this;
        n8 = n13;
        n9 = n12;
        object = n11;
        string2 = string8;
        string3 = string7;
        object2 = string6;
        object3 = gifBean;
        string4 = string5;
        this(n13, n12, n11, string8, string7, string6, gifBean, string5, string9);
    }

    public static /* synthetic */ Cover copy$default(Cover cover, Integer n8, Integer n9, Integer n10, String string2, String string3, String string4, GifBean gifBean, String string5, String string6, int n11, Object object) {
        Cover cover2 = cover;
        int n12 = n11;
        int n13 = n11 & 1;
        Integer n14 = n13 != 0 ? cover.width : n8;
        int n15 = n12 & 2;
        Integer n16 = n15 != 0 ? cover2.height : n9;
        int n17 = n12 & 4;
        Integer n18 = n17 != 0 ? cover2.size : n10;
        int n19 = n12 & 8;
        String string7 = n19 != 0 ? cover2.url : string2;
        int n20 = n12 & 0x10;
        String string8 = n20 != 0 ? cover2.format : string3;
        int n21 = n12 & 0x20;
        String string9 = n21 != 0 ? cover2.thumbnail : string4;
        int n22 = n12 & 0x40;
        GifBean gifBean2 = n22 != 0 ? cover2.gifBean : gifBean;
        int n23 = n12 & 0x80;
        String string10 = n23 != 0 ? cover2.averageHueLight : string5;
        String string11 = (n12 &= 0x100) != 0 ? cover2.averageHueDark : string6;
        n8 = n14;
        n9 = n16;
        n10 = n18;
        string2 = string7;
        string3 = string8;
        string4 = string9;
        gifBean = gifBean2;
        string5 = string10;
        string6 = string11;
        return cover.copy(n14, n16, n18, string7, string8, string9, gifBean2, string10, string11);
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

    public final Cover copy(Integer n8, Integer n9, Integer n10, String string2, String string3, String string4, GifBean gifBean, String string5, String string6) {
        Cover cover = new Cover(n8, n9, n10, string2, string3, string4, gifBean, string5, string6);
        return cover;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Cover;
        if (!bl2) {
            return false;
        }
        object = (Cover)object;
        Object object2 = this.width;
        Object object3 = ((Cover)object).width;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.height;
        object3 = ((Cover)object).height;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((Cover)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((Cover)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.format;
        object3 = ((Cover)object).format;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.thumbnail;
        object3 = ((Cover)object).thumbnail;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.gifBean;
        object3 = ((Cover)object).gifBean;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.averageHueLight;
        object3 = ((Cover)object).averageHueLight;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.averageHueDark;
        object = ((Cover)object).averageHueDark;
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
        stringBuilder.append("Cover(width=");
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
}

